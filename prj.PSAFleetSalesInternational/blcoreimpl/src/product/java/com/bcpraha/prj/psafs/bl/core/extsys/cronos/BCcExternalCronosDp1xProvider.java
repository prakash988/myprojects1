package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosDp1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosDp1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosDp1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosDp1xProvider}
 * </p>
 * <p>
 * Description: Cronos DP1X provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2021 15:48
 */
@Component
public class BCcExternalCronosDp1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosDp1x> {

	private static final Map<String, Function<BCiCronosDp1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosDp1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosDp1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosDp1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_DP1X_EO.DP_ID,
				BCiCronosDp1x::getDpId);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosDp1x, Object>> getMandatoryFieldMap(BCiCronosDp1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosDp1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosDp1xEO cronosDp1xEO = cronosDAO.findCronosDp1x(aMarketMandantId, aImportData.getDpId());
		if (cronosDp1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosDp1xEO = new BCcCronosDp1xEO();
			cronosDp1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosDp1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosDp1xEO, aDataIdent, cronosDAO::insertCronosDp1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosDp1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosDp1xEO, aExternalSystemLogEO);
			validateUpdate(cronosDp1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosDp1x aSource, BCcCronosDp1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getDpId(), aTargetEO.getDpId(), aTargetEO::setDpId, isChanged);
		isChanged = updateValue(aSource.getDpRdCode(), aTargetEO.getDpRdCode(), aTargetEO::setDpRdCode, isChanged);
		isChanged = updateValue(aSource.getDpLdValue(), aTargetEO.getDpLdValue(), aTargetEO::setDpLdValue, isChanged);
		isChanged = updateValue(aSource.getDpPurchasingPrice(), aTargetEO.getDpPurchasingPrice(), aTargetEO::setDpPurchasingPrice, isChanged);
		isChanged = updateValue(aSource.getDpSellingPrice(), aTargetEO.getDpSellingPrice(), aTargetEO::setDpSellingPrice, isChanged);
		isChanged = updateValue(aSource.getDpOutgoings(), aTargetEO.getDpOutgoings(), aTargetEO::setDpOutgoings, isChanged);
		isChanged = updateValue(aSource.getDpEotp(), aTargetEO.getDpEotp(), aTargetEO::setDpEotp, isChanged);
		isChanged = updateValue(aSource.getDpOdNumber(), aTargetEO.getDpOdNumber(), aTargetEO::setDpOdNumber, isChanged);
		isChanged = updateValue(aSource.getDpDlNumber(), aTargetEO.getDpDlNumber(), aTargetEO::setDpDlNumber, isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.DP1X;
	}

	@Override
	protected Class<? extends BCcCronosDp1x> getExportDataClass() {
		return BCcCronosDp1x.class;
	}
}
