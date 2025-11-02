package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosCf5x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosCf5x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf5xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosCf5xProvider}
 * </p>
 * <p>
 * Description: cronos cf5x provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/2/2022 9:23 A
 */
@Component
public class BCcExternalCronosCf5xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosCf5x> {

	private static final Map<String, Function<BCiCronosCf5x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosCf5x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosCf5x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosCf5x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_CF5X_EO.CCF,
				BCiCronosCf5x::getCcf);
		map.put(
				BCcgEntityMetadata.CRONOS_CF5X_EO.LCDV_CODE,
				BCiCronosCf5x::getLcdvCode);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosCf5x, Object>> getMandatoryFieldMap(BCiCronosCf5x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosCf5x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosCf5xEO cronosCf5xEO = cronosDAO.findCronosCf5x(aMarketMandantId, aImportData.getCcf(), aImportData.getLcdvCode());
		if (cronosCf5xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosCf5xEO = new BCcCronosCf5xEO();
			cronosCf5xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosCf5xEO, aExternalSystemLogEO);

			validateAndInsert(cronosCf5xEO, aDataIdent, cronosDAO::insertCronosCf5x, aImportResultContext, aImportResult);
		}
		else {
			fillData(aImportData, cronosCf5xEO, aExternalSystemLogEO);
			validateUpdate(cronosCf5xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosCf5x aSource, BCcCronosCf5xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getMode(), aTargetEO.getMode(), aTargetEO::setMode, isChanged);
		isChanged = updateValue(aSource.getAction(), aTargetEO.getAction(), aTargetEO::setAction, isChanged);
		isChanged = updateValue(aSource.getCcf(), aTargetEO.getCcf(), aTargetEO::setCcf, isChanged);
		isChanged = updateValue(aSource.getLcdvCode(), aTargetEO.getLcdvCode(), aTargetEO::setLcdvCode, isChanged);
		isChanged = updateValue(
				aSource.getDiscountPercentage(),
				aTargetEO.getDiscountPercentage(),
				aTargetEO::setDiscountPercentage,
				isChanged);
		isChanged = updateValue(
				aSource.getDiscountAmountWithVat(),
				aTargetEO.getDiscountAmountWithVat(),
				aTargetEO::setDiscountAmountWithVat,
				isChanged);
		isChanged = updateValue(
				aSource.getDiscountAmountWithoutVat(),
				aTargetEO.getDiscountAmountWithoutVat(),
				aTargetEO::setDiscountAmountWithoutVat,
				isChanged);
		isChanged = updateValue(
				aSource.getOriginalPriceWithVat(),
				aTargetEO.getOriginalPriceWithVat(),
				aTargetEO::setOriginalPriceWithVat,
				isChanged);
		isChanged = updateValue(
				aSource.getOriginalPriceWithoutVat(),
				aTargetEO.getOriginalPriceWithoutVat(),
				aTargetEO::setOriginalPriceWithoutVat,
				isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.CF5X;
	}

	@Override
	protected Class<? extends BCiCronosCf5x> getExportDataClass() {
		return BCcCronosCf5x.class;
	}
}
