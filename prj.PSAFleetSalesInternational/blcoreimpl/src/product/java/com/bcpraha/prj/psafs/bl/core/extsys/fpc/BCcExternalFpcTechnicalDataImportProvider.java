package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcTechnicalData;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcTechnicalData;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcTechnicalDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcTechnicalDataImportProvider}
 * </p>
 * <p>
 * Description: External fpc car model attribute import provider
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
public class BCcExternalFpcTechnicalDataImportProvider
		extends BCcExternalFpcCommonImportProvider<BCiFpcTechnicalData, BCcFpcTechnicalDataEO>
		implements BCiExternalFpcCommonImportProvider<BCiFpcTechnicalData> {

	private static final Map<String, Function<BCiFpcTechnicalData, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcTechnicalData, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcTechnicalData::getMarketCode);
		map.put(
				BCcgEntityMetadata.FPC_TECHNICAL_DATA_EO.TECHNICAL_DATA_TYPE_CODE,
				BCiFpcTechnicalData::getTechnicalDataTypeCode);
		map.put(
				BCcgEntityMetadata.FPC_TECHNICAL_DATA_EO.TECHNICAL_DATA_CODE,
				BCiFpcTechnicalData::getTechnicalDataCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcTechnicalData, Object>> getMandatoryFieldMap(BCiFpcTechnicalData aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcTechnicalDataEO findExternalRecord(BCcDataId aMarketId, BCiFpcTechnicalData aImportData) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcTechnicalDataEO fpcTechnicalDataEO = fpcDAO.findFpcTechnicalData(
				aMarketId,
				aImportData.getTechnicalDataTypeCode(),
				aImportData.getTechnicalDataCode());
		return fpcTechnicalDataEO;
	}

	@Override
	protected BCcFpcTechnicalDataEO createNewExternalRecord(BCiFpcTechnicalData aImportData, BCcMarketEO aMarketEO) {
		BCcFpcTechnicalDataEO fpcTechnicalDataEO = new BCcFpcTechnicalDataEO();
		fpcTechnicalDataEO.setMarket(aMarketEO);
		fpcTechnicalDataEO.setTechnicalDataTypeCode(aImportData.getTechnicalDataTypeCode());
		fpcTechnicalDataEO.setTechnicalDataCode(aImportData.getTechnicalDataCode());
		return fpcTechnicalDataEO;
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcTechnicalData aSource,
			BCcFpcTechnicalDataEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(
				aSource.getTechnicalDataDescription(),
				aExternalRecordEO.getTechnicalDataDescription(),
				aExternalRecordEO::setTechnicalDataDescription,
				false);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);

		if (aExternalRecordEO.getFpcTechnicalDataId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected void insertExternalRecord(BCcFpcTechnicalDataEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcTechnicalData(aExternalRecord);
	}

	@Override
	public Predicate<BCiFpcTechnicalData> createImportFilter() {
		return aFpcCarModelAttribute -> BCsExternalFpcImportUtils.resolveCarModelAttributeType(aFpcCarModelAttribute.getTechnicalDataTypeCode())
				!= null;
	}

	@Override
	protected Class<? extends BCiFpcTechnicalData> getExportDataClass() {
		return BCcFpcTechnicalData.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.TECHNICAL_DATA;
	}

}
