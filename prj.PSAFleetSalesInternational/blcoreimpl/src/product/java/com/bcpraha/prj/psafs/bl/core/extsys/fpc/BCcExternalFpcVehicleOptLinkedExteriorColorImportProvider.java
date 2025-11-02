package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcOptLinkedExteriorColor;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcOptLinkedExteriorColor;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcOptLinkedExteriorColorEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcVehicleOptLinkedExteriorColorImportProvider}
 * </p>
 * <p>
 * Description: FPC vehicle opt import provider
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
public class BCcExternalFpcVehicleOptLinkedExteriorColorImportProvider
		extends BCcExternalFpcMarketMandantDependantDataImportProvider<BCiFpcOptLinkedExteriorColor, BCcFpcOptLinkedExteriorColorEO> {

	private static final Map<String, Function<BCiFpcOptLinkedExteriorColor, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcOptLinkedExteriorColor, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcOptLinkedExteriorColor::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiFpcOptLinkedExteriorColor::getMarketCode);
		map.put(
				BCcgEntityMetadata.FPC_OPT_LINKED_EXTERIOR_COLOR_EO.BMVS_CODE,
				BCiFpcOptLinkedExteriorColor::getBmvssCode);
		map.put(
				BCcgEntityMetadata.FPC_OPT_LINKED_EXTERIOR_COLOR_EO.OPTIONAL_LINKED_CODE,
				BCiFpcOptLinkedExteriorColor::getOptionalLikedCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcOptLinkedExteriorColor, Object>> getMandatoryFieldMap(BCiFpcOptLinkedExteriorColor aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcOptLinkedExteriorColorEO findExternalRecord(
			BCcDataId aMarketMandantId,
			BCiFpcOptLinkedExteriorColor aImportData) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcOptLinkedExteriorColorEO fpcOptLinkedExteriorColorEO = fpcDAO.findFpcOptLinkedExteriorColor(
				aMarketMandantId,
				aImportData.getBmvssCode(),
				aImportData.getOptionalLikedCode());
		return fpcOptLinkedExteriorColorEO;
	}

	@Override
	protected BCcFpcOptLinkedExteriorColorEO createNewExternalRecord(
			BCiFpcOptLinkedExteriorColor aImportData, BCcMarketMandantEO aMarketMandantEO) {
		BCcFpcOptLinkedExteriorColorEO fpcOptLinkedExteriorColorEO = new BCcFpcOptLinkedExteriorColorEO();
		fpcOptLinkedExteriorColorEO.setMarketMandant(aMarketMandantEO);
		fpcOptLinkedExteriorColorEO.setBmvsCode(aImportData.getBmvssCode());
		fpcOptLinkedExteriorColorEO.setOptionalLinkedCode(aImportData.getOptionalLikedCode());
		return fpcOptLinkedExteriorColorEO;
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcOptLinkedExteriorColor aSource, BCcFpcOptLinkedExteriorColorEO aExternalRecordEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(
				aSource.getExteriorColorCode(),
				aExternalRecordEO.getExteriorColorCode(),
				aExternalRecordEO::setExteriorColorCode,
				false);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);
		if (aExternalRecordEO.getDataId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	protected void insertExternalRecord(BCcFpcOptLinkedExteriorColorEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcOptLinkedExteriorColor(aExternalRecord);
	}

	@Override
	protected Class<? extends BCiFpcOptLinkedExteriorColor> getExportDataClass() {
		return BCcFpcOptLinkedExteriorColor.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.VEHICLE_OPT_LINKED_EXTERIOR_C;
	}
}
