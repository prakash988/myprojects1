package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcVehicleOpt;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcVehicleOpt;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleOptEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcVehicleOptImportProvider}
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
public class BCcExternalFpcVehicleOptImportProvider
		extends BCcExternalFpcMarketMandantDependantDataImportProvider<BCiFpcVehicleOpt, BCcFpcVehicleOptEO> {

	private static final Map<String, Function<BCiFpcVehicleOpt, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcVehicleOpt, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcVehicleOpt::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiFpcVehicleOpt::getMandantCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_OPT_EO.BMVS_CODE,
				BCiFpcVehicleOpt::getBmvssCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_OPT_EO.OPTIONAL_CODE,
				BCiFpcVehicleOpt::getOptionalCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcVehicleOpt, Object>> getMandatoryFieldMap(BCiFpcVehicleOpt aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcVehicleOptEO findExternalRecord(BCcDataId aMarketMandantId, BCiFpcVehicleOpt aImportData) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcVehicleOptEO fpcVehicleOptEO = fpcDAO.findFpcVehicleOpt(
				aMarketMandantId,
				aImportData.getBmvssCode(),
				aImportData.getOptionalCode());
		return fpcVehicleOptEO;
	}

	@Override
	protected BCcFpcVehicleOptEO createNewExternalRecord(BCiFpcVehicleOpt aImportData, BCcMarketMandantEO aMarketMandantEO) {
		BCcFpcVehicleOptEO fpcVehicleOptEO = new BCcFpcVehicleOptEO();
		fpcVehicleOptEO.setMarketMandant(aMarketMandantEO);
		fpcVehicleOptEO.setBmvsCode(aImportData.getBmvssCode());
		fpcVehicleOptEO.setOptionalCode(aImportData.getOptionalCode());
		return fpcVehicleOptEO;
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcVehicleOpt aSource,
			BCcFpcVehicleOptEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(
				aSource.getAvailabilityType(),
				aExternalRecordEO.getAvailabilityType(),
				aExternalRecordEO::setAvailabilityType,
				false);
		isChanged = updateValue(aSource.getFlagMandatory(), aExternalRecordEO.getMandatory(), aExternalRecordEO::setMandatory, isChanged);
		isChanged = updateValue(
				aSource.getOptionalDescription(),
				aExternalRecordEO.getOptionalDescription(),
				aExternalRecordEO::setOptionalDescription,
				isChanged);
		isChanged = updateValue(
				aSource.getOptionalCategoriesCode(),
				aExternalRecordEO.getOptionalCategoriesCode(),
				aExternalRecordEO::setOptionalCategoriesCode,
				isChanged);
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
		/* HPTASK simon.kohout 19.01.2023 13:19 can have value "2" */
		boolean visibilityOnlyForDealer = false;
		if (aSource.getFlagVisibilityOnlyDealer() != null) {
			int integer = Integer.parseInt(aSource.getFlagVisibilityOnlyDealer());
			visibilityOnlyForDealer = integer > 0;
		}

		isChanged = updateValue(
				visibilityOnlyForDealer,
				aExternalRecordEO.getVisibilityOnlyDealer(),
				aExternalRecordEO::setVisibilityOnlyDealer,
				isChanged);
		isChanged = updateValue(
				aSource.getFamAlternativity(),
				aExternalRecordEO.getFamAlternativity(),
				aExternalRecordEO::setFamAlternativity,
				isChanged);
		isChanged = updateValue(aSource.getFgGrids(), aExternalRecordEO.getGrids(), aExternalRecordEO::setGrids, isChanged);
		isChanged = updateValue(aSource.getFgSs(), aExternalRecordEO.getSs(), aExternalRecordEO::setSs, isChanged);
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
		isChanged = updateValue(aSource.getFgSpecificOpt(), aExternalRecordEO.getSpecificOpt(), aExternalRecordEO::setSpecificOpt, isChanged);
		isChanged = updateValue(aSource.getLongDescr(), aExternalRecordEO.getLongDescr(), aExternalRecordEO::setLongDescr, isChanged);
		isChanged = updateValue(
				aSource.getFgOptRelevantCo2Ndec2(),
				aExternalRecordEO.getOptRelevantCo2Ndec2(),
				aExternalRecordEO::setOptRelevantCo2Ndec2,
				isChanged);
		isChanged = updateValue(
				aSource.getFgLocalMandatory(),
				aExternalRecordEO.getLocalMandatory(),
				aExternalRecordEO::setLocalMandatory,
				isChanged);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);

		if (aExternalRecordEO.getFpcVehicleOptId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected void insertExternalRecord(BCcFpcVehicleOptEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcVehicleOpt(aExternalRecord);
	}

	@Override
	protected Class<? extends BCiFpcVehicleOpt> getExportDataClass() {
		return BCcFpcVehicleOpt.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.VEHICLE_OPT;
	}
}
