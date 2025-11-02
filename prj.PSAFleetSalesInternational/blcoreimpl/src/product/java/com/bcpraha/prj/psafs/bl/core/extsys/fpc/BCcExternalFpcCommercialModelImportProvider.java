package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCommercialCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcCommercialModel;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcCommercialModel;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCommercialCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcCommercialModelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcCommercialModelImportProvider}
 * </p>
 * <p>
 * Description: FPC commercial car model import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 14:56
 */
@Service
public class BCcExternalFpcCommercialModelImportProvider
		extends BCcExternalFpcMarketMandantDependantDataImportProvider<BCiFpcCommercialModel, BCcFpcCommercialModelEO>
		implements BCiExternalFpcCommonAfterImportProvider {

	private static final Map<String, Function<BCiFpcCommercialModel, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcCommercialModel, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcCommercialModel::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiFpcCommercialModel::getMandantCode);
		map.put(
				BCcgEntityMetadata.FPC_COMMERCIAL_MODEL_EO.COMMERCIAL_MODEL_CODE,
				BCiFpcCommercialModel::getCommercialModelCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcCommercialModel, Object>> getMandatoryFieldMap(BCiFpcCommercialModel aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcCommercialModelEO findExternalRecord(BCcDataId aMarketMandantId, BCiFpcCommercialModel aImportData) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcCommercialModelEO fpcCommercialModelEO = fpcDAO.findFpcCommercialModel(aMarketMandantId, aImportData.getCommercialModelCode());
		return fpcCommercialModelEO;
	}

	@Override
	protected BCcFpcCommercialModelEO createNewExternalRecord(BCiFpcCommercialModel aImportData, BCcMarketMandantEO aMarketMandantEO) {
		BCcFpcCommercialModelEO fpcCommercialModelEO = new BCcFpcCommercialModelEO();
		fpcCommercialModelEO.setMarketMandant(aMarketMandantEO);
		fpcCommercialModelEO.setCommercialModelCode(aImportData.getCommercialModelCode());
		return fpcCommercialModelEO;
	}

	@Override
	protected void insertExternalRecord(BCcFpcCommercialModelEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcCommercialModel(aExternalRecord);
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcCommercialModel aSource,
			BCcFpcCommercialModelEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(
				aSource.getCommercialModelsCodeDescription(),
				aExternalRecordEO.getCommercialModelsCodeDescription(),
				aExternalRecordEO::setCommercialModelsCodeDescription,
				false);
		isChanged = updateValue(
				aSource.getVehicleTypeCode(),
				aExternalRecordEO.getVehicleTypeCode(),
				aExternalRecordEO::setVehicleTypeCode,
				isChanged);
		isChanged = updateValue(
				aSource.getSortOrder(),
				aExternalRecordEO.getSortOrder(),
				aExternalRecordEO::setSortOrder,
				isChanged);
		isChanged = updateValue(
				aSource.getFlagLimitedSeries(),
				aExternalRecordEO.getLimitedSeries(),
				aExternalRecordEO::setLimitedSeries,
				isChanged);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);

		if (aExternalRecordEO.getFpcCommercialModelId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return false;
	}

	@Override
	protected Class<? extends BCiFpcCommercialModel> getExportDataClass() {
		return BCcFpcCommercialModel.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.COMMERCIAL_MODEL;
	}

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFpcDAO fpcDAO = daoManager.getFpcDAO();

		BCsExternalFpcImportUtils.processData(
				() -> fpcDAO.getExternalFpcCommercialCarModelItemList(
						aConfiguration.getFpcMarketMandantId(),
						aConfiguration.getMarketMandantId(),
						aConfiguration.getVehicleTypeCode(),
						aExternalSystemLogIdCollection, true),
				aExternalFpcCarModelVersionOptionItemList -> updateImportedData(
						aExternalSystemLogId,
						aExternalFpcCarModelVersionOptionItemList,
						aViolationCollector),
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void updateImportedData(
			BCcDataId aExternalSystemLogId,
			List<BCiExternalFpcCommercialCarModelItemOTO> aExternalFpcCommercialCarModelItemList,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		for (BCiExternalFpcCommercialCarModelItemOTO externalFpcCommercialCarModelItemOTO : aExternalFpcCommercialCarModelItemList) {

			BCcExternalCommercialCarModelEO externalCommercialCarModelEO = null;
			if (externalFpcCommercialCarModelItemOTO.getExternalCarLineId() != null) {
				externalCommercialCarModelEO = carModelDAO.findExternalCommercialCarModel(
						externalFpcCommercialCarModelItemOTO.getExternalCarLineId(),
						externalFpcCommercialCarModelItemOTO.getCommercialCarModelCode());
			}

			if (externalCommercialCarModelEO == null) {
				externalCommercialCarModelEO = new BCcExternalCommercialCarModelEO();

				if (externalFpcCommercialCarModelItemOTO.getExternalCarLineId() != null) {
					BCcExternalCarLineEO externalCarLineEO = carModelDAO.getExternalCarLine(
							externalFpcCommercialCarModelItemOTO.getExternalCarLineId(),
							LockMode.NONE);
					externalCommercialCarModelEO.setExternalCarLine(externalCarLineEO);
					externalCommercialCarModelEO.setState(BCnCarModelAttributeState.OPEN);
					externalCommercialCarModelEO.setSortOrder(1);
					externalCommercialCarModelEO.setCommercialCarModelCode(externalFpcCommercialCarModelItemOTO.getCommercialCarModelCode());
				}

				boolean changed = updateValue(
						externalFpcCommercialCarModelItemOTO.getCommercialCarModelName(),
						externalCommercialCarModelEO.getCommercialCarModelName(),
						externalCommercialCarModelEO::setCommercialCarModelName,
						false);
				if (changed || externalCommercialCarModelEO.getExternalCommercialCarModelId() == null) {
					externalCommercialCarModelEO.setImportDate(externalSystemLogEO.getPerformedAt());
				}

				validateAndInsertOrUpdate(
						externalCommercialCarModelEO,
						List.of(externalFpcCommercialCarModelItemOTO.getCommercialCarModelCode()),
						carModelDAO::insertExternalCommercialCarModel,
						aViolationCollector);
			}

		}

	}
}
