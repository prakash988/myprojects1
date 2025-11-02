package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosEn1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosEn1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosEn1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosEn1xProvider}
 * </p>
 * <p>
 * Description: Cronos EN1X provider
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
@Service
public class BCcExternalCronosEn1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosEn1x> {

	private static final Map<String, Function<BCiCronosEn1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosEn1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosEn1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosEn1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_EN1X_EO.CODE_ENTI,
				BCiCronosEn1x::getCodeEnti);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosEn1x, Object>> getMandatoryFieldMap(BCiCronosEn1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosEn1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosEn1xEO cronosEn1xEO = cronosDAO.findCronosEn1x(aMarketMandantId, aImportData.getCodeEnti());
		if (cronosEn1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosEn1xEO = new BCcCronosEn1xEO();
			cronosEn1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosEn1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosEn1xEO, aDataIdent, cronosDAO::insertCronosEn1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosEn1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosEn1xEO, aExternalSystemLogEO);
			validateUpdate(cronosEn1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosEn1x aSource, BCcCronosEn1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, isChanged);
		isChanged = updateValue(aSource.getCodeEnti(), aTargetEO.getCodeEnti(), aTargetEO::setCodeEnti, isChanged);
		isChanged = updateValue(aSource.getRaisonSociale(), aTargetEO.getRaisonSociale(), aTargetEO::setRaisonSociale, isChanged);
		isChanged = updateValue(aSource.getIdFiscal(), aTargetEO.getIdFiscal(), aTargetEO::setIdFiscal, isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.EN1X;
	}

	@Override
	protected Class<? extends BCcCronosEn1x> getExportDataClass() {
		return BCcCronosEn1x.class;
	}
}
