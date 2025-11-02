package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.OutputStream;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonNotificationBasedExportProvider}
 * </p>
 * <p>
 * Description: External notification based export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 9:57
 */
public abstract class BCcExternalCommonNotificationBasedExportProvider<Target, Source extends BCcCommonPersistentEO, ContextHolder extends BCiExternalMarketMandantExportContextHolder, ExportMetadata extends BCiExternalCommonExportMetadata>
		extends BCcExternalCommonExportProvider implements BCiExternalCommonNotificationBasedExportProvider<ContextHolder, ExportMetadata> {

	@Override
	public final ExportMetadata exportData(
			BCiSessionUser aSessionUser, OutputStream aOutputStream,
			ContextHolder aExportContextHolder) {

		int recordCount = executeExport(aOutputStream, aExportContextHolder);

		createExternalSystemLogItem(
				aExportContextHolder.getExternalSystemLogId(),
				aExportContextHolder.getPrimaryMarketMandantId(),
				resolveExportContextCode(),
				recordCount);

		ExportMetadata result = resolveExportMetadata(aSessionUser, aExportContextHolder, recordCount);
		return result;
	}

	protected final int executeExport(
			OutputStream aOutputStream,
			ContextHolder aExportContextHolder) {

		BCiCsvSerializer<Target> csvSerializer = createCsvSerializer();
		try {
			csvSerializer.generateHeader(aOutputStream);
			csvSerializer.setGenerateHeader(false);
		}
		catch (Exception aException) {
			throw new RuntimeException(aException);
		}

		int count;
		if (isOnlyPrimaryContextSupported()) {
			count = exportMarketMandantData(
					aExportContextHolder.getPrimaryMarketMandantId(),
					aOutputStream,
					csvSerializer,
					aExportContextHolder
			);
		}
		else {
			count = aExportContextHolder.getMarketMandantIdSet().stream().mapToInt(e -> exportMarketMandantData(
					e,
					aOutputStream,
					csvSerializer,
					aExportContextHolder
			)).sum();
		}

		return count;
	}

	protected Integer exportMarketMandantData(
			BCcDataId aMarketMandantId,
			OutputStream aOutputStream,
			BCiCsvSerializer<Target> aCsvSerializer,
			ContextHolder aExportContextHolder) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		List<BCcDataId> dataIdList = getTransactionalConcurrencyMediator().execute(
				() -> resolveExportedEntityIdList(aMarketMandantId, aExportContextHolder, true, null),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"EXPORT");

		AtomicInteger counter = new AtomicInteger(0);

		if (!dataIdList.isEmpty()) {
			executeInBatch(dataIdList, aBuffer -> {
				BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
						aExportContextHolder.getExternalSystemLogId(),
						LockMode.NONE);

				try {
					serializeData(aMarketMandantId, aOutputStream, aCsvSerializer, aExportContextHolder, aBuffer, externalSystemLogEO, counter);
				}
				catch (Exception aException) {
					throw new RuntimeException(aException);
				}

			}, getBufferSize());
		}
		return counter.get();
	}

	protected void serializeData(
			BCcDataId aMarketMandantId,
			OutputStream aOutputStream,
			BCiCsvSerializer<Target> aCsvSerializer,
			ContextHolder aExportContextHolder,
			List<BCcDataId> aBuffer,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			AtomicInteger aCounter) throws Exception {

		aCsvSerializer.serialize(aOutputStream, aBuffer, aSourceData -> {
			Source dataEO;
			try {
				dataEO = loadExportedData(aSourceData);
			}
			catch (BCxDataNotFoundException aException) {
				dataEO = null;
				getLogger().warn("The EO can not be loaded. The record [" + aSourceData + "] is skipped!", aException);
			}

			boolean isValid = dataEO != null && validateExportedEntity(dataEO);
			if (isValid) {
				Target dataBean = convertRecord(dataEO, aMarketMandantId, aExportContextHolder);
				if (dataBean == null) {
					return null;
				}
				aCounter.incrementAndGet();
				processExportedEntity(dataEO, aExternalSystemLogEO, aExportContextHolder);
				return dataBean;
			}
			else {
				return null;
			}

		});
	}

	protected abstract List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			ContextHolder aExportContextHolder,
			Boolean aIsExportRequired, BCcDataId aLastExportLogId);

	protected abstract Source loadExportedData(BCcDataId aDataId);

	protected boolean validateExportedEntity(Source aDataEO) {
		return true;
	}

	protected abstract Target convertRecord(
			Source aDataEO,
			BCcDataId aMarketMandantId,
			ContextHolder aExportContextHolder);

	protected abstract void processExportedEntity(
			Source aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			ContextHolder aExportContextHolder);

	protected abstract BCiCsvSerializer<Target> createCsvSerializer();

	protected String resolveMarketCode(ContextHolder aContextHolder, BCcDataId aMarketId) {
		return aContextHolder.resolveMarketCode(aMarketId);
	}

	protected String resolveMandantCode(ContextHolder aContextHolder, BCnMandant aMandant) {
		return aContextHolder.resolveMandantCode(aMandant, resolveExportContextCode());
	}

	protected String resolveCountryCode(ContextHolder aContextHolder, BCcDataId aMarketId) {
		return aContextHolder.resolveCountryCode(aMarketId);
	}

	protected String resolveCustomerBusinessTypeCode(BCcCustomerEO aCustomerEO) {

		BCcCustomerBusinessTypeEO customerBusinessTypeEO = aCustomerEO.getCustomerBusinessType();
		if (customerBusinessTypeEO == null) {
			return null;
		}

		String customerBusinessTypeCode = customerBusinessTypeEO.getCustomerBusinessTypeCode();
		if ("Campers".equals(customerBusinessTypeCode)) {
			return "Key Account";
		}
		else if ("International Key Account".equals(customerBusinessTypeCode)) {
			return "Key Account";
		}

		return customerBusinessTypeEO.getExternalItemCodeOrDefault();
	}

	protected final String resolveInvoiceCode(BCcProtocolTypeEO aProtocolTypeEO) {
		return BCsCommonDaoUtils.resolveInvoiceCode(aProtocolTypeEO);
	}

	protected final BCcProtocolTypeEO resolveProtocolType(BCcCustomerEO aCustomerEO, BCcDataId aMarketMandantId) {
		List<BCcProtocolTypeEO> protocolTypeList = aCustomerEO.getProtocolCollection().stream().filter(e ->
						!BCnProtocolState.CANCELED.equals(e.getProtocolState())
								&& !BCnProtocolState.REFUSED.equals(e.getProtocolState()))
				.filter(e -> BCsObjectUtils.objectsEqual(
						e.getProtocolBaseCondition().getProtocolType().getMarketMandant().getMarketMandantId(),
						aMarketMandantId))
				.map(e -> e.getProtocolBaseCondition().getProtocolType())
				.distinct()
				.limit(2)
				.collect(Collectors.toList());

		if (protocolTypeList.size() != 1) {
			return null;
		}
		return protocolTypeList.get(0);
	}

	protected String resolveProtocolTypeCode(BCcProtocolEO aProtocolEO) {
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCnProtocolLevel protocolLevel = protocolTypeEO.getProtocolLevel();

		if (BCnProtocolLevel.NATIONAL.equals(protocolLevel)) {
			return "National";
		}
		if (BCnProtocolLevel.LOCAL.equals(protocolLevel)) {
			return "Local";
		}
		return null;
	}

	protected BCcDataValidityPeriod resolveDataValidityPeriod(Date aValidSince, Date aValidUntil, boolean aIsDeleted) {
		if (aIsDeleted) {
			return new BCcDataValidityPeriod(
					aValidSince,
					BCsCommonUtils.normalizeValidUntil(aValidSince, -1));
		}
		return new BCcDataValidityPeriod(aValidSince, aValidUntil);
	}

	protected BCcDataValidityPeriod resolveProtocolBasedDataValidityPeriod(
			BCcProtocolEO aProtocolEO,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsDeleted) {

		return resolveDataValidityPeriod(
				aValidSince,
				aValidUntil,
				aIsDeleted || !aProtocolEO.getProtocolState().isValid() || aProtocolEO.isConfidential());
	}

	protected <T extends BCiExternalSystemExportableDataEO<S>, S extends BCiExternalSystemDataLogEO> void revertExternalSystemExportableData(
			T aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			Consumer<S> aExternalSystemDataLogDeleteFunction) {

		S lastExternalExportLogEO = aDataEO.getLastExternalExportLog();
		if (BCsObjectUtils.objectsEqual(lastExternalExportLogEO.getExternalSystemLog(), aExternalSystemLogEO)) {
			aDataEO.setExportRequired(true);
		}

		aDataEO.getExternalLogCollection().stream().filter(e -> BCsObjectUtils.objectsEqual(
						e.getExternalSystemLog(),
						aExternalSystemLogEO))
				.findFirst()
				.ifPresent(aExternalSystemDataLogDeleteFunction);

	}

	@Override
	public void performRollback(ContextHolder aExportContextHolder) {

		List<BCcDataId> dataIdList = getTransactionalConcurrencyMediator().execute(
				() -> resolveExportedEntityIdList(null, aExportContextHolder, null, aExportContextHolder.getExternalSystemLogId()),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"EXPORT - ROLLBACK");

		if (!dataIdList.isEmpty()) {
			executeInBatch(dataIdList, aBuffer -> {

				BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

				for (BCcDataId dataId : aBuffer) {
					BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
							aExportContextHolder.getExternalSystemLogId(),
							LockMode.NONE);

					Source dataEO = loadExportedData(dataId);
					rollbackExport(dataEO, externalSystemLogEO, aExportContextHolder);
				}

			}, getBufferSize());

		}
	}

	protected abstract void rollbackExport(
			Source aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			ContextHolder aExportContextHolder);

	protected boolean isOnlyPrimaryContextSupported() {
		return false;
	}

	protected String resolveExportName(BCiSessionUser aSessionUser, ContextHolder aExportContextHolder, String aExportNameCode) {
		String date = BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"YYYYMMdd",
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		return date + "_" + aExportNameCode + "_" + resolveMandantCode(aExportContextHolder, null)
				+ resolveMarketCode(aExportContextHolder, null)
				+ ".csv";
	}

	protected abstract ExportMetadata resolveExportMetadata(BCiSessionUser aSessionUser, ContextHolder aContextHolder, int aRecordCount);

	protected abstract String resolveExportContextCode();

	protected abstract Class<Target> getExportDataClass();

	protected abstract int getBufferSize();

	protected static final class BCcDataValidityPeriod {

		private final Date validSince;
		private final Date validUntil;

		public BCcDataValidityPeriod(Date aValidSince, Date aValidUntil) {
			validSince = aValidSince;
			validUntil = aValidUntil;
		}

		public Date getValidSince() {
			return validSince;
		}

		public Date getValidUntil() {
			return validUntil;
		}
	}

	protected static class BCcExternalCommonExportMetadata implements BCiExternalCommonExportMetadata {

		private final Integer recordCount;

		public BCcExternalCommonExportMetadata(Integer aRecordCount) {
			recordCount = aRecordCount;
		}

		@Override
		public Integer getRecordCount() {
			return recordCount;
		}

	}

}
