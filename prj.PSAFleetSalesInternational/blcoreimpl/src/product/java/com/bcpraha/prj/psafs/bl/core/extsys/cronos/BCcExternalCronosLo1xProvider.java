package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosLo1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosLo1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosLo1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosLo1xProvider}
 * </p>
 * <p>
 * Description: Cronos LO1X provider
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
public class BCcExternalCronosLo1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosLo1x> {

	private static final Map<String, Function<BCiCronosLo1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosLo1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosLo1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosLo1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_LO1X_EO.NUM_AFF,
				BCiCronosLo1x::getNumAff);
		map.put(
				BCcgEntityMetadata.CRONOS_LO1X_EO.NUM_LOT_AFF,
				BCiCronosLo1x::getNumLotAff);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosLo1x, Object>> getMandatoryFieldMap(BCiCronosLo1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosLo1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosLo1xEO cronosLo1xEO = cronosDAO.findCronosLo1x(aMarketMandantId, aImportData.getNumAff(), aImportData.getNumLotAff());
		if (cronosLo1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosLo1xEO = new BCcCronosLo1xEO();
			cronosLo1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosLo1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosLo1xEO, aDataIdent, cronosDAO::insertCronosLo1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosLo1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosLo1xEO, aExternalSystemLogEO);
			validateUpdate(cronosLo1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosLo1x aSource, BCcCronosLo1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, isChanged);
		isChanged = updateValue(aSource.getNumAff(), aTargetEO.getNumAff(), aTargetEO::setNumAff, isChanged);
		isChanged = updateValue(aSource.getNumLotAff(), aTargetEO.getNumLotAff(), aTargetEO::setNumLotAff, isChanged);
		isChanged = updateValue(aSource.getDateLivLot(), aTargetEO.getDateLivLot(), aTargetEO::setDateLivLot, isChanged);
		isChanged = updateValue(aSource.getModifTva(), aTargetEO.getModifTva(), aTargetEO::setModifTva, isChanged);
		isChanged = updateValue(aSource.getAdlivPsv(), aTargetEO.getAdlivPsv(), aTargetEO::setAdlivPsv, isChanged);
		isChanged = updateValue(aSource.getAdlivOccu(), aTargetEO.getAdlivOccu(), aTargetEO::setAdlivOccu, isChanged);
		isChanged = updateValue(aSource.getAdlivType(), aTargetEO.getAdlivType(), aTargetEO::setAdlivType, isChanged);
		isChanged = updateValue(aSource.getLotBloque(), aTargetEO.getLotBloque(), aTargetEO::setLotBloque, isChanged);
		isChanged = updateValue(aSource.getDatePrevDeblc(), aTargetEO.getDatePrevDeblc(), aTargetEO::setDatePrevDeblc, isChanged);
		isChanged = updateValue(aSource.getAdPays(), aTargetEO.getAdPays(), aTargetEO::setAdPays, isChanged);
		isChanged = updateValue(aSource.getAdRue(), aTargetEO.getAdRue(), aTargetEO::setAdRue, isChanged);
		isChanged = updateValue(aSource.getAdLieu(), aTargetEO.getAdLieu(), aTargetEO::setAdLieu, isChanged);
		isChanged = updateValue(aSource.getAdCp(), aTargetEO.getAdCp(), aTargetEO::setAdCp, isChanged);
		isChanged = updateValue(aSource.getAdVille(), aTargetEO.getAdVille(), aTargetEO::setAdVille, isChanged);
		isChanged = updateValue(aSource.getUserCreation(), aTargetEO.getUserCreation(), aTargetEO::setUserCreation, isChanged);
		isChanged = updateValue(aSource.getDateCreation(), aTargetEO.getDateCreation(), aTargetEO::setDateCreation, isChanged);
		isChanged = updateValue(aSource.getDateModif(), aTargetEO.getDateModif(), aTargetEO::setDateModif, isChanged);
		isChanged = updateValue(aSource.getUserModif(), aTargetEO.getUserModif(), aTargetEO::setUserModif, isChanged);
		isChanged = updateValue(aSource.getAd(), aTargetEO.getAd(), aTargetEO::setAd, isChanged);
		isChanged = updateValue(aSource.getAdLibelle(), aTargetEO.getAdLibelle(), aTargetEO::setAdLibelle, isChanged);
		isChanged = updateValue(aSource.getQuantite(), aTargetEO.getQuantite(), aTargetEO::setQuantite, isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.LO1X;
	}

	@Override
	protected Class<? extends BCcCronosLo1x> getExportDataClass() {
		return BCcCronosLo1x.class;
	}
}
