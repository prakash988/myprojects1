package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcVehicleTechnicalSheetCode;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcVehicleTechnicalSheetCode;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleTechnicalSheetCodeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcVehicleTechnicalSheetCodeImportProvider}
 * </p>
 * <p>
 * Description: FPC car model attribut assignment import provider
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
public class BCcExternalFpcVehicleTechnicalSheetCodeImportProvider
		extends BCcExternalFpcMarketMandantDependantDataImportProvider<BCiFpcVehicleTechnicalSheetCode, BCcFpcVehicleTechnicalSheetCodeEO> {

	private static final Map<String, Function<BCiFpcVehicleTechnicalSheetCode, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcVehicleTechnicalSheetCode, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcVehicleTechnicalSheetCode::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiFpcVehicleTechnicalSheetCode::getMandantCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_TECHNICAL_SHEET_CODE_EO.BMVS_CODE,
				BCiFpcVehicleTechnicalSheetCode::getBmvssCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_TECHNICAL_SHEET_CODE_EO.TECHNICAL_DATA_TYPE_CODE,
				BCiFpcVehicleTechnicalSheetCode::getTechnicalDataTypeCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_TECHNICAL_SHEET_CODE_EO.TECHNICAL_DATA_CODE,
				BCiFpcVehicleTechnicalSheetCode::getTechnicalDataCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcVehicleTechnicalSheetCode, Object>> getMandatoryFieldMap(BCiFpcVehicleTechnicalSheetCode aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcVehicleTechnicalSheetCodeEO findExternalRecord(
			BCcDataId aMarketMandantId,
			BCiFpcVehicleTechnicalSheetCode aImportData) {

		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcVehicleTechnicalSheetCodeEO fpcVehicleTechnicalSheetCodeEO = fpcDAO.findFpcVehicleTechnicalSheetCode(
				aMarketMandantId,
				aImportData.getBmvssCode(),
				aImportData.getTechnicalDataTypeCode());

		return fpcVehicleTechnicalSheetCodeEO;
	}

	@Override
	protected BCcFpcVehicleTechnicalSheetCodeEO createNewExternalRecord(
			BCiFpcVehicleTechnicalSheetCode aImportData,
			BCcMarketMandantEO aMarketMandantEO) {
		BCcFpcVehicleTechnicalSheetCodeEO fpcVehicleTechnicalSheetCodeEO = new BCcFpcVehicleTechnicalSheetCodeEO();
		fpcVehicleTechnicalSheetCodeEO.setMarketMandant(aMarketMandantEO);
		fpcVehicleTechnicalSheetCodeEO.setBmvsCode(aImportData.getBmvssCode());
		fpcVehicleTechnicalSheetCodeEO.setTechnicalDataTypeCode(aImportData.getTechnicalDataTypeCode());
		return fpcVehicleTechnicalSheetCodeEO;
	}

	@Override
	protected void insertExternalRecord(BCcFpcVehicleTechnicalSheetCodeEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcVehicleTechnicalSheetCode(aExternalRecord);
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcVehicleTechnicalSheetCode aSource,
			BCcFpcVehicleTechnicalSheetCodeEO aExternalRecord,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		aExternalRecord.setDeleted(false);
		boolean changed = updateValue(
				aSource.getTechnicalDataCode(),
				aExternalRecord.getTechnicalDataCode(),
				aExternalRecord::setTechnicalDataCode,
				false);
		if (changed || aExternalRecord.getFpcVehicleTechnicalSheetCodeId() == null) {
			aExternalRecord.setLastExternalSystemLog(aExternalSystemLogEO);
			return true;
		}
		return false;
	}

	@Override
	public Predicate<BCiFpcVehicleTechnicalSheetCode> createImportFilter() {
		return aFpcCarModelAttribute -> BCsExternalFpcImportUtils.resolveCarModelAttributeType(aFpcCarModelAttribute.getTechnicalDataTypeCode())
				!= null;
	}

	@Override
	protected Class<? extends BCiFpcVehicleTechnicalSheetCode> getExportDataClass() {
		return BCcFpcVehicleTechnicalSheetCode.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.VEHICLE_TECHNICAL_SHEET_CODE;
	}
}
