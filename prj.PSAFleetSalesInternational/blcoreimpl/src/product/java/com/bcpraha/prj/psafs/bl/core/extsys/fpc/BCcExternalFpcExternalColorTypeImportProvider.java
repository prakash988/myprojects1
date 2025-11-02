package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcExternalColourType;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcExternalColourType;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcExternalColorTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcExternalColorTypeImportProvider}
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
public class BCcExternalFpcExternalColorTypeImportProvider
		extends BCcExternalFpcCommonImportProvider<BCiFpcExternalColourType, BCcFpcExternalColorTypeEO> {

	private static final Map<String, Function<BCiFpcExternalColourType, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcExternalColourType, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcExternalColourType::getMarketCode);
		map.put(
				BCcgEntityMetadata.FPC_EXTERNAL_COLOR_TYPE_EO.CODE_TYPE_EXT_COLOR,
				BCiFpcExternalColourType::getCodeTypeExtColor);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcExternalColourType, Object>> getMandatoryFieldMap(BCiFpcExternalColourType aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcExternalColorTypeEO findExternalRecord(BCcDataId aMarketId, BCiFpcExternalColourType aImportData) {

		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcExternalColorTypeEO fpcExternalColorTypeEO = fpcDAO.findFpcExternalColorType(aMarketId, aImportData.getCodeTypeExtColor());
		return fpcExternalColorTypeEO;
	}

	@Override
	protected BCcFpcExternalColorTypeEO createNewExternalRecord(BCiFpcExternalColourType aImportData, BCcMarketEO aMarketEO) {
		BCcFpcExternalColorTypeEO fpcExternalColorTypeEO = new BCcFpcExternalColorTypeEO();
		fpcExternalColorTypeEO.setMarket(aMarketEO);
		fpcExternalColorTypeEO.setCodeTypeExtColor(aImportData.getCodeTypeExtColor());

		return fpcExternalColorTypeEO;
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcExternalColourType aSource,
			BCcFpcExternalColorTypeEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(
				aSource.getDescriptionTypeExtColor(),
				aExternalRecordEO.getDescriptionTypeExtColor(),
				aExternalRecordEO::setDescriptionTypeExtColor,
				false);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);

		if (aExternalRecordEO.getFpcExternalColorTypeId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected void insertExternalRecord(BCcFpcExternalColorTypeEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcExternalColorType(aExternalRecord);
	}

	@Override
	protected Class<? extends BCiFpcExternalColourType> getExportDataClass() {
		return BCcFpcExternalColourType.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.EXTERNAL_COLOUR_TYPES;
	}
}
