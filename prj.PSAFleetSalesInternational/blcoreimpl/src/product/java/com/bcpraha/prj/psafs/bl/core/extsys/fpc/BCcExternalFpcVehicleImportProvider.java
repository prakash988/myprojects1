package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcVehicle;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcVehicle;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcVehicleImportProvider}
 * </p>
 * <p>
 * Description: FPC car model version import provider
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
public class BCcExternalFpcVehicleImportProvider
		extends BCcExternalFpcMarketMandantDependantDataImportProvider<BCiFpcVehicle, BCcFpcVehicleEO> {

	private static final Map<String, Function<BCiFpcVehicle, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcVehicle, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcVehicle::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiFpcVehicle::getMandantCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_EO.BMVS_CODE,
				BCiFpcVehicle::getBmvssCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcVehicle, Object>> getMandatoryFieldMap(BCiFpcVehicle aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcVehicleEO findExternalRecord(BCcDataId aMarketMandantId, BCiFpcVehicle aImportData) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcVehicleEO fpcVehicleEO = fpcDAO.findFpcVehicle(aMarketMandantId, aImportData.getBmvssCode());
		return fpcVehicleEO;
	}

	@Override
	protected BCcFpcVehicleEO createNewExternalRecord(BCiFpcVehicle aImportData, BCcMarketMandantEO aMarketMandantEO) {
		BCcFpcVehicleEO fpcVehicleEO = new BCcFpcVehicleEO();
		fpcVehicleEO.setMarketMandant(aMarketMandantEO);
		fpcVehicleEO.setBmvsCode(aImportData.getBmvssCode());
		return fpcVehicleEO;
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcVehicle aSource,
			BCcFpcVehicleEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getModelCode(), aExternalRecordEO.getModelCode(), aExternalRecordEO::setModelCode, false);
		isChanged = updateValue(aSource.getVersionCode(), aExternalRecordEO.getVersionCode(), aExternalRecordEO::setVersionCode, isChanged);

		isChanged = updateValue(aSource.getSerieCode(), aExternalRecordEO.getSerieCode(), aExternalRecordEO::setSerieCode, isChanged);
		isChanged = updateValue(
				aSource.getSpecialSerieCode(),
				aExternalRecordEO.getSpecialSerieCode(),
				aExternalRecordEO::setSpecialSerieCode,
				isChanged);
		isChanged = updateValue(aSource.getDescrVehicle(), aExternalRecordEO.getDescrVehicle(), aExternalRecordEO::setDescrVehicle, isChanged);
		isChanged = updateValue(
				aSource.getCommercialModelCode(),
				aExternalRecordEO.getCommercialModelCode(),
				aExternalRecordEO::setCommercialModelCode,
				isChanged);
		isChanged = updateValue(
				aSource.getCommercialVersionCode(),
				aExternalRecordEO.getCommercialVersionCode(),
				aExternalRecordEO::setCommercialVersionCode,
				isChanged);
		isChanged = updateValue(
				aSource.getVehicleTypeCode(),
				aExternalRecordEO.getVehicleTypeCode(),
				aExternalRecordEO::setVehicleTypeCode,
				isChanged);
		isChanged = updateValue(aSource.getSortOrder(), aExternalRecordEO.getSortOrder(), aExternalRecordEO::setSortOrder, isChanged);
		isChanged = updateValue(aSource.getFlagHidden(), aExternalRecordEO.getHidden(), aExternalRecordEO::setHidden, isChanged);
		isChanged = updateValue(
				BCsCommonUtils.normalizeValidSince(aSource.getStartDateOrder()),
				aExternalRecordEO.getStartDateOrder(),
				aExternalRecordEO::setStartDateOrder,
				isChanged);
		isChanged = updateValue(
				BCsCommonUtils.normalizeValidUntil(aSource.getEndDateOrder()),
				aExternalRecordEO.getEndDateOrder(),
				aExternalRecordEO::setEndDateOrder,
				isChanged);
		isChanged = updateValue(
				BCsCommonUtils.normalizeValidSince(aSource.getStartDateSales()),
				aExternalRecordEO.getStartDateSales(),
				aExternalRecordEO::setStartDateSales,
				isChanged);
		isChanged = updateValue(
				BCsCommonUtils.normalizeValidUntil(aSource.getEndDateSales()),
				aExternalRecordEO.getEndDateSales(),
				aExternalRecordEO::setEndDateSales,
				isChanged);
		isChanged = updateValue(aSource.getFamProg(), aExternalRecordEO.getFamProg(), aExternalRecordEO::setFamProg, isChanged);
		isChanged = updateValue(aSource.getFamBudget(), aExternalRecordEO.getFamBudget(), aExternalRecordEO::setFamBudget, isChanged);
		isChanged = updateValue(aSource.getFlagFocus(), aExternalRecordEO.getFocus(), aExternalRecordEO::setFocus, isChanged);
		isChanged = updateValue(aSource.getFlagBodyCar(), aExternalRecordEO.getBodyCar(), aExternalRecordEO::setBodyCar, isChanged);
		isChanged = updateValue(
				BCsCommonUtils.normalizeValidUntil(aSource.getEndDateValstk()),
				aExternalRecordEO.getEndDateValstk(),
				aExternalRecordEO::setEndDateValstk,
				isChanged);
		isChanged = updateValue(
				BCsCommonUtils.normalizeValidSince(aSource.getStartDateVisibility()),
				aExternalRecordEO.getStartDateVisibility(),
				aExternalRecordEO::setStartDateVisibility,
				isChanged);
		isChanged = updateValue(
				BCsCommonUtils.normalizeValidUntil(aSource.getEndDateVisibility()),
				aExternalRecordEO.getEndDateVisibility(),
				aExternalRecordEO::setEndDateVisibility,
				isChanged);
		isChanged = updateValue(aSource.getFlagStock(), aExternalRecordEO.getStock(), aExternalRecordEO::setStock, isChanged);
		isChanged = updateValue(aSource.getFlagTablet(), aExternalRecordEO.getTablet(), aExternalRecordEO::setTablet, isChanged);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);

		if (aExternalRecordEO.getDataId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected void insertExternalRecord(BCcFpcVehicleEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcVehicle(aExternalRecord);
	}

	@Override
	protected Class<? extends BCiFpcVehicle> getExportDataClass() {
		return BCcFpcVehicle.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.VEHICLE;
	}
}
