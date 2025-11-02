package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.function.BCiProcedure;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvSimpleWriter;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationBuyBackType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFinancingType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalDefaultExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.data.BCiExternalEssorCommonExportData;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.BCcExternalProfleetsConfiguration;
import com.bcpraha.prj.psafs.bl.core.resource.BCsResourceUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalEssorCommonExportProvider}
 * </p>
 * <p>
 * Description: External essor export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.09.2019 13:24
 */
public abstract class BCcExternalEssorCommonExportProvider<T extends BCiExternalEssorCommonExportData, S extends BCiExternalEssorExportContextHolder>
		extends BCcExternalCommonExportProvider
		implements BCiExternalEssorExportProvider {

	private static final String DATA_EXTENSION = "csv";

	private static final int BUFFER_SIZE = 10;

	@Override
	public BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aDataExportType,
			BCiExternalExportLogCommand aExportLogCommand,
			BCcProcessTask<BCcDataId> aProcessTask) {

		S exportContextHolder = resolveExportContextHolder(
				aSessionUser,
				aExternalSystemId,
				aDataExportType,
				aExportLogCommand);

		BCiExternalExportResult externalExportResult;
		Set<BCcDataId> processedIdSet = new HashSet<>();
		AtomicInteger exportedRecordCount = new AtomicInteger();

		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			performExport(baos, processedIdSet, exportedRecordCount, exportContextHolder, aProcessTask);

			byte[] data = baos.toByteArray();
			externalExportResult = saveExportResult(data, exportedRecordCount.get(), exportContextHolder);
		}
		catch (Exception aE) {
			boolean success = performRollback(processedIdSet, exportContextHolder);
			String msg = success ? "Rollback has been successful" : "Rollback has failed. !";
			throw new RuntimeException("Data export has failed!" + msg + " [" + exportContextHolder.getExternalSystemLogId() + "]", aE);
		}

		return externalExportResult;
	}

	private S resolveExportContextHolder(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		S exportContextHolder = getTransactionalConcurrencyMediator().execute(() -> {
			BCcDataId externalSystemLogId = aExportLogCommand.logExport(
					aExternalSystemId,
					aSessionUser.getUserId(),
					BCnExternalSystemOperationType.DATA_EXPORT,
					aExportType,
					0,
					null);

			BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(aExternalSystemId);
			return createExportContextHolder(externalSystemEO, externalSystemLogId, aExportType);

		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "ESSOR export - init");

		return exportContextHolder;
	}

	protected abstract S createExportContextHolder(
			BCcExternalSystemEO aExternalSystemEO,
			BCcDataId aExternalSystemLogId,
			BCnExternalSystemDataExportType aExportType);

	private void performExport(
			OutputStream aOutputStream,
			Set<BCcDataId> aProcessedIdSet,
			AtomicInteger aExportedRecordCount,
			S aExportContextHolder,
			BCcProcessTask<BCcDataId> aProcessTask) throws Exception {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<BCcDataId> carBonusApplicationIdList = getTransactionalConcurrencyMediator().execute(() -> getCarBonusApplicationIdListForExport(
				aExportContextHolder),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Essor export - loading data");

		BCiProgressHolder progressHolder = new BCcProgressHolder(aProcessTask, carBonusApplicationIdList.size());
		BCiCsvSerializer<T> csvSerializer = createCsvSerializer();

		Map<BCcDataId, Integer> carBonusApplicationCountMap = new HashMap<>();
		csvSerializer.serializeDataSource(
				aOutputStream,
				carBonusApplicationIdList,
				(aCarBonusApplicationId) -> getTransactionalConcurrencyMediator().execute(() -> {
					progressHolder.update();

					BCcCarBonusApplicationEO carBonusApplicationEO = carDAO.getCarBonusApplication(
							aCarBonusApplicationId,
							LockMode.PESSIMISTIC_WRITE);

					boolean isValid = resolveIsValid(carBonusApplicationEO);
					if (!isValid) {
						return Collections.emptyList();
					}

					aProcessedIdSet.add(aCarBonusApplicationId);
					executeBeforeExportProcess(carBonusApplicationEO, aExportContextHolder);

					List<T> exportDataList = resolveExportData(carBonusApplicationEO, carBonusApplicationCountMap, aExportContextHolder);
					if (exportDataList != null && !exportDataList.isEmpty()) {
						executeAfterExportProcess(carBonusApplicationEO, exportDataList, aExportContextHolder);

						aExportedRecordCount.getAndAdd(exportDataList.size());
					}

					return exportDataList;

				}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "ESSOR export [" + aCarBonusApplicationId + "]"));

	}

	private boolean performRollback(
			Set<BCcDataId> aCarBonusApplicationIdSet,
			S aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		Consumer<List<BCcDataId>> rollbackCommand = (aBuffer) -> getTransactionalConcurrencyMediator().execute(() -> {
			List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(aBuffer);
			for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {
				executeRollbackProcess(carBonusApplicationEO, aExportContextHolder);
			}
		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "ESSOR EXPORT ROLLBACK");

		BCiProcedure logDeletionCommand = () -> getTransactionalConcurrencyMediator().execute(() -> {
			BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
					aExportContextHolder.getExternalSystemLogId(),
					LockMode.PESSIMISTIC_WRITE);
			externalSystemDAO.deleteExternalSystemLog(externalSystemLogEO);

		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "ESSOR EXPORT ROLLBACK");

		try {
			getLogger().error("Essor export failed! Rollback initiated...");

			List<BCcDataId> buffer = new ArrayList<>(BUFFER_SIZE);
			for (BCcDataId dataId : aCarBonusApplicationIdSet) {
				buffer.add(dataId);

				if (buffer.size() >= BUFFER_SIZE) {
					rollbackCommand.accept(buffer);
					buffer.clear();
				}
			}

			if (buffer.size() > 0) {
				rollbackCommand.accept(buffer);
			}
			logDeletionCommand.execute();

			getLogger().error("Essor export rollback finished!");
			return true;
		}
		catch (Throwable aException) {
			return false;
		}
	}

	private BCiExternalExportResult saveExportResult(
			byte[] aData, Integer aProcessedRecordCount, S aExportContextHolder) {

		byte[] leadBytes = BCcExternalEssorConfiguration.getLeadBytesArray();
		byte[] res = Arrays.copyOf(leadBytes, leadBytes.length + aData.length);
		System.arraycopy(aData, 0, res, leadBytes.length, aData.length);

		BCiDocumentOTO newDocumentOTO = createDocumentOTO(res, DATA_EXTENSION);

		BCiExternalExportResult exportResult = getTransactionalConcurrencyMediator().execute(() -> {
			BCcDocumentEO documentEO = BCsResourceUtils.insertDocument(getDaoManager(), newDocumentOTO, false);

			BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
			BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
					aExportContextHolder.getExternalSystemLogId(),
					LockMode.PESSIMISTIC_WRITE);
			externalSystemLogEO.setDocument(documentEO);
			externalSystemLogEO.setProcessedRecordCount(aProcessedRecordCount);

			return new BCcExternalDefaultExportResult(newDocumentOTO, aProcessedRecordCount);

		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "ESSOR EXPORT - saving result");

		return exportResult;
	}

	protected abstract List<BCcDataId> getCarBonusApplicationIdListForExport(
			S aExportContextHolder);

	protected boolean resolveIsValid(BCcCarBonusApplicationEO aCarBonusApplicationEO) {
		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO.getExternalCar();

		if (StringUtils.isEmpty(externalCarEO.getVin()) || externalCarEO.getRegistrationDate() == null) {
			return false;
		}
		return true;
	}

	protected abstract List<T> resolveExportData(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			Map<BCcDataId, Integer> aCarBonusApplicationCountMap,
			S aExportContextHolder);

	protected abstract void executeBeforeExportProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO, S aExportContextHolder);

	protected abstract void executeAfterExportProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			List<T> aExportDataList, S aExportContextHolder);

	protected abstract void executeRollbackProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			S aExportContextHolder);

	protected void updateCarBonusApplicationDealer(BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		BCcDealerEO dealerEO = aCarBonusApplicationEO.getDealer();
		BCcDealerEO mainDealerEO = dealerEO.getMainDealer();
		if (mainDealerEO != null) {
			getLogger().info(
					"Swapping a subsidiary dealer for a main one! subsDealerId: [" + dealerEO.getDealerId() + "], mainDealerId: ["
							+ mainDealerEO.getDealerId() + "], CBAId: [" + aCarBonusApplicationEO.getCarBonusApplicationId() + "]");
			dealerEO = mainDealerEO;
			aCarBonusApplicationEO.setDealer(dealerEO);
			/* HPTASK marketa.jarkovska 3/18/2019 4:00 PM  carCoreService.updateCarBonusApplicationState(carBonusApplicationEO.getCarBonusApplicationId());*/
		}
	}

	protected void fillExportData(
			BCiExternalEssorCommonExportData aEssorCommonExportData,
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			String aDealerNumber) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = aCarBonusApplicationEO.getCustomer();
		BCcUserEO userEO = systemDAO.getCreateEntityUser(aCarBonusApplicationEO);

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = aCarBonusApplicationEO.getCustomerContractCarModelBonus();
		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractCarModelBonusEO.getCustomerContractPeriod();
		BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();
		BCcCustomerContractTypeEO customerContractTypeEO = customerContractConditionEO.getCustomerContractType();

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel();
		BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();

		BCcExternalCarEO externalCarEO = aCarBonusApplicationEO.getExternalCar();
		BCnCarBonusApplicationFinancingType carBonusApplicationFinancingType = aCarBonusApplicationEO.getCarBonusApplicationFinancingType();

		String financingInfo;
		if (BCnCarBonusApplicationFinancingType.NONE.equals(carBonusApplicationFinancingType)) {
			BCnCarBonusApplicationBuyBackType buyBackType = aCarBonusApplicationEO.getBuyBackType();
			financingInfo = buyBackType == null ? null
					: BCnCarBonusApplicationBuyBackType.OTHER.equals(buyBackType) ? aCarBonusApplicationEO.getOtherBuyBackParty()
							: BCsLocalizator.getText(buyBackType.getLocalizationKey());
		}
		else if (BCnCarBonusApplicationFinancingType.BANK_PRODUCT.equals(carBonusApplicationFinancingType)) {
			financingInfo = aCarBonusApplicationEO.getBankProductNumber();
		}
		else if (BCnCarBonusApplicationFinancingType.FINANCING_PROVIDER.equals(carBonusApplicationFinancingType)) {
			BCcFinancingProviderEO financingProviderEO = aCarBonusApplicationEO.getFinancingProvider();
			financingInfo = financingProviderEO == null ? null : financingProviderEO.getFinancingProviderName();
		}
		else if (BCnCarBonusApplicationFinancingType.OTHER.equals(carBonusApplicationFinancingType)) {
			financingInfo = BCsLocalizator.getText(carBonusApplicationFinancingType.getLocalizationKey());
		}
		else {
			throw new IllegalArgumentException("Unknown financing type [" + carBonusApplicationFinancingType + "] !");
		}

		aEssorCommonExportData.setCarBonusApplicationNumber(aCarBonusApplicationEO.getCarBonusApplicationNumber());
		aEssorCommonExportData.setDealerNumber(aDealerNumber);
		aEssorCommonExportData.setBusinessCustomerNumber(customerEO.getBusinessCustomerNumber());
		aEssorCommonExportData.setCustomerName(customerEO.getCustomerName());
		aEssorCommonExportData.setCustomerContractTypeName(customerContractTypeEO.getItemName());
		aEssorCommonExportData.setVin(externalCarEO.getVin());
		aEssorCommonExportData.setCarModelName(carModelEO.getCarModelName());
		aEssorCommonExportData.setFinancingInfo(financingInfo);
		aEssorCommonExportData.setCarBonusApplicationCreateAt(aCarBonusApplicationEO.getCreateDate());
		aEssorCommonExportData.setCarBonusApplicationCreateBy(
				userEO != null ? BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName()) : null);
		aEssorCommonExportData.setSalesContractDate(aCarBonusApplicationEO.getSalesContractDate());
		aEssorCommonExportData.setEmployeeCertificateNumber(aCarBonusApplicationEO.getEmployeeCertificateNumber());

	}

	protected BCiCsvSerializer<T> createCsvSerializer() {

		BCcCsvAnnotationTranslateMappingStrategy<T> strategy = new BCcCsvAnnotationTranslateMappingStrategy<>(
				getExportDataClass());
		BCiCsvSerializer<T> serializer = new BCcCsvSerializer<>(
				strategy,
				BCcCsvSimpleWriter.class,
				Charset.forName(BCcExternalProfleetsConfiguration.getEncoding()));

		if (BCcExternalEssorConfiguration.getDelimiter() == null || BCcExternalEssorConfiguration.getDelimiter().length() != 1) {
			throw new IllegalStateException("Invalid delimiter");
		}

		char delimiter = BCcExternalEssorConfiguration.getDelimiter().charAt(0);

		serializer.setDelimiter(delimiter);
		serializer.setLineBreak(BCcExternalEssorConfiguration.getLineBreak());
		serializer.setGenerateHeader(true);
		serializer.setCharset(Charset.forName(BCcExternalEssorConfiguration.getEncoding()));

		serializer.registerSerializer(Boolean.class, (aValue, aMetadata) -> {
					if (aValue == null) {
						return StringUtils.EMPTY;
					}
					else {
						return aValue ? "Ja" : "Nein";
					}
				}
		);
		serializer.registerSerializer(BigDecimal.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			String formattedValue = BCsCommonUtils.formatNumberForExport(aValue);
			return formattedValue;
		});

		return serializer;
	}

	protected abstract Class<T> getExportDataClass();

}
