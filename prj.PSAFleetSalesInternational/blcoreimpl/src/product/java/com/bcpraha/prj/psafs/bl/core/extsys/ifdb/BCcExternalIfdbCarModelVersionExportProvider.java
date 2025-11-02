package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.io.OutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnExternalCarModelType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbCarModelVersion;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbCarModelVersion;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbCarModelVersionExportProvider}
 * </p>
 * <p>
 * Description: Ifdb car model export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.11.2020 18:03
 */
@Service
public class BCcExternalIfdbCarModelVersionExportProvider
		extends BCcExternalIfdbCommonExportProvider<BCiIfdbCarModelVersion, BCcExternalCarModelEO>
		implements BCiExternalIfdbCarModelVersionExportProvider {

	private static final int CAR_MODEL_NAME_LENGTH = 30;

	@Override
	protected Integer exportMarketMandantData(
			BCcDataId aMarketMandantId,
			OutputStream aOutputStream,
			BCiCsvSerializer<BCiIfdbCarModelVersion> aCsvSerializer,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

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
						BCcExternalCarModelEO dataEO = loadExportedData(aDataId);
						boolean isValid = validateExportedEntity(dataEO);

						if (!isValid) {
							return Collections.emptyList();
						}

						BCcCarModelEO carModelEO = dataEO.getCarModel();

						Map<BCcDataId, Integer> availableForDealersCarModelMap = aExportContextHolder.getAvailableForDealersCarModelMap(aMarketMandantId);
						boolean availableForDealers = availableForDealersCarModelMap.containsKey(carModelEO.getCarModelId());
						int sortOrder = resolveCarModelSortOrder(aExportContextHolder, carModelEO);

						Collection<BCcCarModelVersionEO> carModelVersionCollection = carModelEO.getCarModelVersionCollection();
						List<BCiIfdbCarModelVersion> ifdbCarModelVersionList = carModelVersionCollection.stream()
								.filter(e -> !e.isDeleted())
								.map(e -> {
									counter.getAndIncrement();
									return convertRecord(dataEO, e.getExternalCarModelVersion(), sortOrder, availableForDealers, aExportContextHolder);
								})
								.collect(Collectors.toList());

						processExportedEntity(dataEO, externalSystemLogEO, aExportContextHolder);

						return ifdbCarModelVersionList;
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

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		List<BCcDataId> externalCarModelIdList = carModelDAO.getExternalCarModelIdList(
				aMarketMandantId,
				BCnExternalSystemType.IFDB.getItemCode(),
				BCnExternalCarModelType.CAR_MODEL_VERSION,
				aIsExportRequired,
				aLastExportLogId);

		return externalCarModelIdList;
	}

	@Override
	protected BCcExternalCarModelEO loadExportedData(BCcDataId aDataId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcExternalCarModelEO externalCarModelEO = carModelDAO.getExternalCarModel(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalCarModelEO;
	}

	@Override
	protected BCiIfdbCarModelVersion convertRecord(
			BCcExternalCarModelEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException();
	}

	private BCiIfdbCarModelVersion convertRecord(
			BCcExternalCarModelEO aExternalCarModelEO,
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
			int aSortOrder,
			boolean aIsAvailableForDealers,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCcCarModelEO carModelEO = aExternalCarModelEO.getCarModel();

		BCnCarModelAttributeState state = aExternalCarModelVersionEO.getState();
		boolean isAvailable = resolveIsCarModelAvailable(carModelEO)
				&& (BCnCarModelAttributeState.OPEN.equals(state) || BCnCarModelAttributeState.DEPRECATED.equals(state));

		String carModelName = StringUtils.substring(carModelEO.getCarModelName(), 0, CAR_MODEL_NAME_LENGTH);

		BCcIfdbCarModelVersion ifdbCarModelVersion = new BCcIfdbCarModelVersion();
		ifdbCarModelVersion.setCarModelVersionCode(aExternalCarModelVersionEO.getCarModelVersionCode());
		ifdbCarModelVersion.setCarModelCode(resolveCarModelCode(carModelEO));
		ifdbCarModelVersion.setCarModelName(carModelName);
		ifdbCarModelVersion.setCarModelLongName(resolveCarModelLongName(carModelEO, aExternalCarModelVersionEO));
		ifdbCarModelVersion.setCountryCode(resolveMarketCode(aExportContextHolder, carModelEO.getMarketId()));
		ifdbCarModelVersion.setMandantCode(resolveMandantCode(
				aExportContextHolder,
				carModelEO.getMandant().getMandant()));
		ifdbCarModelVersion.setCarModelVersionStateCode(resolveCarModelVersionStateCode(state));
		ifdbCarModelVersion.setAvailable(isAvailable);
		ifdbCarModelVersion.setSortOrder(aSortOrder);
		ifdbCarModelVersion.setAvailableForDealer(aIsAvailableForDealers);
		ifdbCarModelVersion.setParentCarLineCode(null);

		return ifdbCarModelVersion;
	}

	private String resolveCarModelLongName(BCcCarModelEO aCarModelEO, BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {
		String carModelDescription =
				aCarModelEO.getCarModelName() + " [" + aExternalCarModelVersionEO.getCarUtilizationCode() + "]";
		return carModelDescription;
	}

	private String resolveCarModelVersionStateCode(BCnCarModelAttributeState aCarModelAttributeState) {
		if (BCnCarModelAttributeState.NEVER_OPENED.equals(aCarModelAttributeState)) {
			return "Future";
		}
		else if (BCnCarModelAttributeState.OPEN.equals(aCarModelAttributeState)) {
			return "Open";
		}
		else if (BCnCarModelAttributeState.DEPRECATED.equals(aCarModelAttributeState)) {
			return "Closedwithstock";
		}
		else if (BCnCarModelAttributeState.CLOSED.equals(aCarModelAttributeState)) {
			return "Closed";
		}
		return StringUtils.EMPTY;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalCarModelEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		/* HPTASK simon.kohout 18.01.2021 10:12 once exported car must be exported again... */
		aDataEO.setExportRequired(true);

		BCcExternalCarModelLogEO externalCarModelLogEO = new BCcExternalCarModelLogEO();
		externalCarModelLogEO.setExternalCarModel(aDataEO);
		externalCarModelLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalCarModelLogEO = carModelDAO.insertExternalCarModelLog(externalCarModelLogEO);
		aDataEO.setLastExternalExportLog(externalCarModelLogEO);
	}

	@Override
	protected void rollbackExport(
			BCcExternalCarModelEO aDataEO, BCcExternalSystemLogEO aExternalSystemLogEO, BCiExternalIfdbExportContextHolder aExportContextHolder) {
		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getCarModelDAO().deleteExternalCarModelLog(e));
	}

	@Override
	protected Class<BCiIfdbCarModelVersion> getExportDataClass() {
		return BCiIfdbCarModelVersion.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.CAR_MODEL_VERSION;
	}

}
