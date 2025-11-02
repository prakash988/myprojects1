package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCcFpcVehicleOptPrice;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiFpcVehicleOptPrice;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleOptPriceEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFpcVehicleOptPriceImportProvider}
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
public class BCcExternalFpcVehicleOptPriceImportProvider
		extends BCcExternalFpcMarketMandantDependantDataImportProvider<BCiFpcVehicleOptPrice, BCcFpcVehicleOptPriceEO> {

	private static final Map<String, Function<BCiFpcVehicleOptPrice, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiFpcVehicleOptPrice, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiFpcVehicleOptPrice::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiFpcVehicleOptPrice::getMarketCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_OPT_PRICE_EO.BMVS_CODE,
				BCiFpcVehicleOptPrice::getBmvssCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_OPT_PRICE_EO.OPTIONAL_CODE,
				BCiFpcVehicleOptPrice::getOptionalCode);
		map.put(
				BCcgEntityMetadata.FPC_VEHICLE_OPT_PRICE_EO.PRICE_LISTS_CATEGORIES_CODE,
				BCiFpcVehicleOptPrice::getOptionalCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiFpcVehicleOptPrice, Object>> getMandatoryFieldMap(BCiFpcVehicleOptPrice aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected BCcFpcVehicleOptPriceEO findExternalRecord(
			BCcDataId aMarketMandantId,
			BCiFpcVehicleOptPrice aImportData) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCcFpcVehicleOptPriceEO fpcVehicleOptPriceEO = fpcDAO.findFpcVehicleOptPrice(
				aMarketMandantId,
				aImportData.getBmvssCode(),
				aImportData.getOptionalCode(),
				aImportData.getPriceListsCategoriesCode());
		return fpcVehicleOptPriceEO;
	}

	@Override
	protected BCcFpcVehicleOptPriceEO createNewExternalRecord(
			BCiFpcVehicleOptPrice aImportData, BCcMarketMandantEO aMarketMandantEO) {
		BCcFpcVehicleOptPriceEO fpcVehicleOptPriceEO = new BCcFpcVehicleOptPriceEO();
		fpcVehicleOptPriceEO.setMarketMandant(aMarketMandantEO);
		fpcVehicleOptPriceEO.setBmvsCode(aImportData.getBmvssCode());
		fpcVehicleOptPriceEO.setOptionalCode(aImportData.getOptionalCode());
		fpcVehicleOptPriceEO.setPriceListsCategoriesCode(aImportData.getPriceListsCategoriesCode());
		return fpcVehicleOptPriceEO;
	}

	@Override
	protected boolean fillExternalRecord(
			BCiFpcVehicleOptPrice aSource,
			BCcFpcVehicleOptPriceEO aExternalRecordEO,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getBasePrice(), aExternalRecordEO.getBasePrice(), aExternalRecordEO::setBasePrice, false);
		isChanged = updateValue(aSource.getPriceTurnkey(), aExternalRecordEO.getPriceTurnkey(), aExternalRecordEO::setPriceTurnkey, isChanged);

		isChanged = updateValue(aSource.getDefine1(), aExternalRecordEO.getDefine1(), aExternalRecordEO::setDefine1, isChanged);
		isChanged = updateValue(aSource.getDefine2(), aExternalRecordEO.getDefine2(), aExternalRecordEO::setDefine2, isChanged);
		isChanged = updateValue(aSource.getDefine3(), aExternalRecordEO.getDefine3(), aExternalRecordEO::setDefine3, isChanged);
		isChanged = updateValue(aSource.getDefine4(), aExternalRecordEO.getDefine4(), aExternalRecordEO::setDefine4, isChanged);
		isChanged = updateValue(aSource.getDefine5(), aExternalRecordEO.getDefine5(), aExternalRecordEO::setDefine5, isChanged);
		isChanged = updateValue(aSource.getDefine6(), aExternalRecordEO.getDefine6(), aExternalRecordEO::setDefine6, isChanged);
		isChanged = updateValue(aSource.getDefine7(), aExternalRecordEO.getDefine7(), aExternalRecordEO::setDefine7, isChanged);
		isChanged = updateValue(aSource.getDefine8(), aExternalRecordEO.getDefine8(), aExternalRecordEO::setDefine8, isChanged);
		isChanged = updateValue(
				aSource.getDealerContributionMargin(),
				aExternalRecordEO.getDealerContributionMargin(),
				aExternalRecordEO::setDealerContributionMargin,
				isChanged);
		isChanged = updateValue(false, aExternalRecordEO.isDeleted(), aExternalRecordEO::setDeleted, isChanged);

		if (aExternalRecordEO.getDataId() == null || isChanged) {
			aExternalRecordEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected void insertExternalRecord(BCcFpcVehicleOptPriceEO aExternalRecord) {
		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		fpcDAO.insertFpcVehicleOptPrice(aExternalRecord);
	}

	@Override
	protected Class<? extends BCiFpcVehicleOptPrice> getExportDataClass() {
		return BCcFpcVehicleOptPrice.class;
	}

	@Override
	public BCnExternalFpcDataType getDataType() {
		return BCnExternalFpcDataType.VEHICLE_OPT_PRICE;
	}
}
