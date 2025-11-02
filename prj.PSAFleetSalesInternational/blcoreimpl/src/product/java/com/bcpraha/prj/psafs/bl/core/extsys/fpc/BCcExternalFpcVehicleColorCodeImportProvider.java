package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcVehicleExteriorColorCode;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcVehicleExteriorColorCode;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleExteriorColorCodeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcVehicleColorCodeImportProvider}
 * </p>
 * <p>
 * Description: FPC import provider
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
public class BCcExternalFpcVehicleColorCodeImportProvider
		extends BCcExternalFpcMarketMandantDependantDataImportProvider<BCiFpcVehicleExteriorColorCode, BCcFpcVehicleExteriorColorCodeEO> {

	private static final Map<String, Function<BCiFpcVehicleExteriorColorCode, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcVehicleExteriorColorCode, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcVehicleExteriorColorCode::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiFpcVehicleExteriorColorCode::getMarketCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_EXTERIOR_COLOR_CODE_EO.BMVS_CODE,
				BCiFpcVehicleExteriorColorCode::getBmvssCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_EXTERIOR_COLOR_CODE_EO.EXTERIOR_COLOR_CODE,
				BCiFpcVehicleExteriorColorCode::getExteriorColorCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcVehicleExteriorColorCode, Object>> getMandatoryFieldMap(BCiFpcVehicleExteriorColorCode aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcVehicleExteriorColorCodeEO findExternalRecord(
			BCcDataId aMarketMandantId,
			BCiFpcVehicleExteriorColorCode aImportData) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcVehicleExteriorColorCodeEO fpcVehicleExteriorColorCodeEO = fpcDAO.findFpcVehicleExteriorColorCode(
				aMarketMandantId,
				aImportData.getBmvssCode(),
				aImportData.getExteriorColorCode());
		return fpcVehicleExteriorColorCodeEO;
	}

	@Override
	protected BCcFpcVehicleExteriorColorCodeEO createNewExternalRecord(
			BCiFpcVehicleExteriorColorCode aImportData, BCcMarketMandantEO aMarketMandantEO) {
		BCcFpcVehicleExteriorColorCodeEO fpcVehicleExteriorColorCodeEO = new BCcFpcVehicleExteriorColorCodeEO();
		fpcVehicleExteriorColorCodeEO.setMarketMandant(aMarketMandantEO);
		fpcVehicleExteriorColorCodeEO.setBmvsCode(aImportData.getBmvssCode());
		fpcVehicleExteriorColorCodeEO.setExteriorColorCode(aImportData.getExteriorColorCode());
		return fpcVehicleExteriorColorCodeEO;
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcVehicleExteriorColorCode aSource,
			BCcFpcVehicleExteriorColorCodeEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(
				aSource.getExteriorColorCode(),
				aExternalRecordEO.getExteriorColorDescription(),
				aExternalRecordEO::setExteriorColorDescription,
				false);
		isChanged = updateValue(
				aSource.getColorTypeCode(),
				aExternalRecordEO.getColorTypeCode(),
				aExternalRecordEO::setColorTypeCode,
				isChanged);
		isChanged = updateValue(
				aSource.getCodeCategoryExtColor(),
				aExternalRecordEO.getCodeCategoryExtColor(),
				aExternalRecordEO::setCodeCategoryExtColor,
				isChanged);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);
		if (aExternalRecordEO.getDataId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	protected void insertExternalRecord(BCcFpcVehicleExteriorColorCodeEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcVehicleExteriorColorCode(aExternalRecord);
	}

	@Override
	protected Class<? extends BCiFpcVehicleExteriorColorCode> getExportDataClass() {
		return BCcFpcVehicleExteriorColorCode.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.VEHICLE_EXTERIOR_COLOR_CODE;
	}
}
