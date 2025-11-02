package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.io.OutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnExternalProtocolCarModelType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbProtocolCarModelOption;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbProtocolCarModelOption;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbProtocolCarModelOptionExportProvider}
 * </p>
 * <p>
 * Description: External IFDB Protocol Car Model Option Export Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 14.12.2021 16:29
 */
@Service
public class BCcExternalIfdbProtocolCarModelOptionExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbProtocolCarModelOption, BCcExternalProtocolCarModelEO>
		implements BCiExternalIfdbProtocolCarModelOptionExportProvider {

	@Override
	protected Integer exportMarketMandantData(
			BCcDataId aMarketMandantId,
			OutputStream aOutputStream,
			BCiCsvSerializer<BCiIfdbProtocolCarModelOption> aCsvSerializer,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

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
					aCsvSerializer.serializeDataSource(aOutputStream, aBuffer, aDataId -> {
						BCcExternalProtocolCarModelEO dataEO = loadExportedData(aDataId);
						boolean isValid = validateExportedEntity(dataEO);

						if (!isValid) {
							return Collections.emptyList();
						}

						Collection<BCcProtocolCarModelOptionEO> protocolCarModelOptionCollection =
								dataEO.getProtocolCarModel().getProtocolCarModelOptionCollection();

						List<BCiIfdbProtocolCarModelOption> ifdbProtocolCarModelOptionList = protocolCarModelOptionCollection.stream()
								.map(this::convertRecord)
								.collect(Collectors.toList());

						processExportedEntity(dataEO, externalSystemLogEO, aExportContextHolder);
						counter.getAndAdd(protocolCarModelOptionCollection.size());

						return ifdbProtocolCarModelOptionList;
					});

				}
				catch (Exception aException) {
					throw new RuntimeException(aException);
				}

			}, getBufferSize());
		}
		return counter.get();
	}

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcDataId> externalProtocolCarModelIdList = protocolDAO.getExternalProtocolCarModelIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				BCnExternalProtocolCarModelType.PROTOCOL_CAR_MODEL_OPTION,
				aIsExportRequired,
				aLastExportLogId);
		return externalProtocolCarModelIdList;
	}

	@Override
	protected BCcExternalProtocolCarModelEO loadExportedData(BCcDataId aDataId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcExternalProtocolCarModelEO externalProtocolCarModelEO = protocolDAO.getExternalProtocolCarModel(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalProtocolCarModelEO;
	}

	@Override
	protected BCiIfdbProtocolCarModelOption convertRecord(
			BCcExternalProtocolCarModelEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException();
	}

	private BCiIfdbProtocolCarModelOption convertRecord(BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO) {

		BCcProtocolCarModelEO protocolCarModelEO = aProtocolCarModelOptionEO.getProtocolCarModel();
		BCcCarModelOptionEO carModelOptionEO = aProtocolCarModelOptionEO.getCarModelOption();

		String protocolCarModelCode = protocolCarModelEO.getProtocolCarModelCode();
		String carModelOptionCode = carModelOptionEO.getExternalCarModelOption().getCarModelOptionCode();
		/* HPTASK simon.kohout 17.12.2021 13:46 special field? */
		String protocolCarModelOptionCode = String.join("_", protocolCarModelCode, carModelOptionCode);

		/* HPTASK simon.kohout 17.12.2021 13:46 will we use the option validSince? */
//		Date validSince = BCsCommonUtils.resolveMaxValue(protocolCarModelEO.getValidSince(), carModelOptionEO.getValidSince());
//		Date validUntil = BCsCommonUtils.resolveMinValue(protocolCarModelEO.getValidUntil(), carModelOptionEO.getValidUntil());
//		BCcDataValidityPeriod period = resolveDataValidityPeriod(validSince, validUntil, protocolCarModelEO.isDeleted());

		BCcDataValidityPeriod period = resolveProtocolBasedDataValidityPeriod(
				protocolCarModelEO.getProtocol(),
				protocolCarModelEO.getValidSince(),
				protocolCarModelEO.getValidUntil(),
				protocolCarModelEO.isDeleted());

		BCcIfdbProtocolCarModelOption ifdbProtocolCarModelOption = new BCcIfdbProtocolCarModelOption();
		ifdbProtocolCarModelOption.setProtocolCarModelCode(protocolCarModelCode);
		ifdbProtocolCarModelOption.setProtocolCarModelOptionCode(protocolCarModelOptionCode);
		ifdbProtocolCarModelOption.setCarModelOptionCode(carModelOptionCode);
		ifdbProtocolCarModelOption.setValidSince(period.getValidSince());
		ifdbProtocolCarModelOption.setValidUntil(period.getValidUntil());
		ifdbProtocolCarModelOption.setDiscount(aProtocolCarModelOptionEO.getDiscount());
		ifdbProtocolCarModelOption.setDiscountAmount(aProtocolCarModelOptionEO.getDiscountAmount());

		return ifdbProtocolCarModelOption;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalProtocolCarModelEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		aDataEO.setExportRequired(false);

		BCcExternalProtocolCarModelLogEO externalProtocolCarModelLogEO = new BCcExternalProtocolCarModelLogEO();
		externalProtocolCarModelLogEO.setExternalProtocolCarModel(aDataEO);
		externalProtocolCarModelLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalProtocolCarModelLogEO = protocolDAO.insertExternalProtocolCarModelLog(externalProtocolCarModelLogEO);
		aDataEO.setLastExternalExportLog(externalProtocolCarModelLogEO);
	}

	@Override
	protected void rollbackExport(
			BCcExternalProtocolCarModelEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getProtocolDAO().deleteExternalProtocolCarModelLog(e));
	}

	@Override
	protected Class<BCiIfdbProtocolCarModelOption> getExportDataClass() {
		return BCiIfdbProtocolCarModelOption.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.PROTOCOL_CAR_MODEL_OPTION;
	}

}
