package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosDt1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosDt1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosDt1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosDt1xProvider}
 * </p>
 * <p>
 * Description: Cronos DT1X provider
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
public class BCcExternalCronosDt1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosDt1x> {

	private static final Map<String, Function<BCiCronosDt1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosDt1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosDt1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosDt1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_DT1X_EO.DT_ID,
				BCiCronosDt1x::getDtId);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosDt1x, Object>> getMandatoryFieldMap(BCiCronosDt1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosDt1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosDt1xEO cronosDt1xEO = cronosDAO.findCronosDt1x(aMarketMandantId, aImportData.getDtId());
		if (cronosDt1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosDt1xEO = new BCcCronosDt1xEO();
			cronosDt1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosDt1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosDt1xEO, aDataIdent, cronosDAO::insertCronosDt1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosDt1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosDt1xEO, aExternalSystemLogEO);
			validateUpdate(cronosDt1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosDt1x aSource, BCcCronosDt1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, isChanged);
		isChanged = updateValue(aSource.getDtId(), aTargetEO.getDtId(), aTargetEO::setDtId, isChanged);
		isChanged = updateValue(aSource.getDtCode(), aTargetEO.getDtCode(), aTargetEO::setDtCode, isChanged);
		isChanged = updateValue(aSource.getDtLabel(), aTargetEO.getDtLabel(), aTargetEO::setDtLabel, isChanged);
		isChanged = updateValue(aSource.getDtPrice(), aTargetEO.getDtPrice(), aTargetEO::setDtPrice, isChanged);
		isChanged = updateValue(aSource.getDtDiscount(), aTargetEO.getDtDiscount(), aTargetEO::setDtDiscount, isChanged);
		isChanged = updateValue(aSource.getDtOdNumber(), aTargetEO.getDtOdNumber(), aTargetEO::setDtOdNumber, isChanged);
		isChanged = updateValue(aSource.getDtDlNumber(), aTargetEO.getDtDlNumber(), aTargetEO::setDtDlNumber, isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.DT1X;
	}

	@Override
	protected Class<? extends BCiCronosDt1x> getExportDataClass() {
		return BCcCronosDt1x.class;
	}
}
