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
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcVehicleType;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcVehicleType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcVehicleTypeImportProvider}
 * </p>
 * <p>
 * Description: External fpc car utilization import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 14:05
 */
@Service
public class BCcExternalFpcVehicleTypeImportProvider extends BCcExternalFpcCommonImportProvider<BCiFpcVehicleType, BCcFpcVehicleTypeEO>
		implements BCiExternalFpcCommonImportProvider<BCiFpcVehicleType>, BCiExternalFpcCommonAfterImportProvider {

	private static final Map<String, Function<BCiFpcVehicleType, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcVehicleType, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcVehicleType::getMarketCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_TYPE_EO.VEHICLE_TYPE_CODE,
				BCiFpcVehicleType::getVehicleTypeCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcVehicleType, Object>> getMandatoryFieldMap(BCiFpcVehicleType aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcVehicleTypeEO findExternalRecord(BCcDataId aMarketId, BCiFpcVehicleType aImportData) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcVehicleTypeEO fpcVehicleTypeEO = fpcDAO.findFpcVehicleType(
				aMarketId,
				aImportData.getVehicleTypeCode());
		return fpcVehicleTypeEO;
	}

	@Override
	protected BCcFpcVehicleTypeEO createNewExternalRecord(BCiFpcVehicleType aImportData, BCcMarketEO aMarketEO) {
		BCcFpcVehicleTypeEO fpcVehicleTypeEO = new BCcFpcVehicleTypeEO();
		fpcVehicleTypeEO.setMarket(aMarketEO);
		fpcVehicleTypeEO.setVehicleTypeCode(aImportData.getVehicleTypeCode());
		return fpcVehicleTypeEO;
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcVehicleType aSource,
			BCcFpcVehicleTypeEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(
				aSource.getVehicleTypeDescription(),
				aExternalRecordEO.getVehicleTypeDescription(),
				aExternalRecordEO::setVehicleTypeDescription,
				false);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);

		if (aExternalRecordEO.getFpcVehicleTypeId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected void insertExternalRecord(BCcFpcVehicleTypeEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcVehicleType(aExternalRecord);
	}

	@Override
	protected Class<? extends BCiFpcVehicleType> getExportDataClass() {
		return BCcFpcVehicleType.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.VEHICLE_TYPE;
	}

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		getTransactionalConcurrencyMediator().execute(() -> importCarUtilization(
				aConfiguration,
				aExternalSystemLogId,
				aExternalSystemLogIdCollection,
				aViolationCollector), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Car utilization import");

	}

	private void importCarUtilization(
			BCiExternalFpcAfterImportConfiguration aConfiguration,
			BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiFpcDAO fpcDAO = daoManager.getFpcDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aConfiguration.getMarketMandantId());
		BCcMarketMandantEO fpcMarketMandantEO = systemDAO.getMarketMandant(aConfiguration.getFpcMarketMandantId());
		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		List<BCcFpcVehicleTypeEO> fpcVehicleTypeList = fpcDAO.getFpcVehicleTypeList(
				fpcMarketMandantEO.getMarketId(),
				marketMandantEO.getMarketMandantId(),
				aExternalSystemLogIdCollection,
				aConfiguration.getVehicleTypeCode(),
				true);

		for (BCcFpcVehicleTypeEO fpcVehicleTypeEO : fpcVehicleTypeList) {
			BCcExternalCarUtilizationEO externalCarUtilizationEO = carModelDAO.findExternalCarUtilization(
					marketMandantEO.getMarketMandantId(),
					fpcVehicleTypeEO.getVehicleTypeCode());

			if (externalCarUtilizationEO == null) {
				externalCarUtilizationEO = new BCcExternalCarUtilizationEO();
				externalCarUtilizationEO.setMarketMandant(marketMandantEO);
				externalCarUtilizationEO.setCarUtilizationCode(fpcVehicleTypeEO.getVehicleTypeCode());
				externalCarUtilizationEO.setSortOrder(1);
				externalCarUtilizationEO.setState(BCnCarModelAttributeState.OPEN);
			}

			boolean changed = updateValue(
					fpcVehicleTypeEO.getVehicleTypeDescription(),
					externalCarUtilizationEO.getCarUtilizationName(),
					externalCarUtilizationEO::setCarUtilizationName,
					false);
			if (changed || externalCarUtilizationEO.getExternalCarUtilizationId() == null) {
				externalCarUtilizationEO.setImportDate(externalSystemLogEO.getPerformedAt());
			}
			validateAndInsertOrUpdate(
					externalCarUtilizationEO,
					fpcVehicleTypeEO.getFpcVehicleTypeId(),
					carModelDAO::insertExternalCarUtilization,
					aViolationCollector);
		}
	}
}
