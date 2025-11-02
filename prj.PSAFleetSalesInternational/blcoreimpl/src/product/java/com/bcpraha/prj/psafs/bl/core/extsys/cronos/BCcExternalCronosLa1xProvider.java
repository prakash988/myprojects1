package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosLa1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosLa1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosLa1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosLa1xProvider}
 * </p>
 * <p>
 * Description: Cronos LA1X provider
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
public class BCcExternalCronosLa1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosLa1x> {

	private static final Map<String, Function<BCiCronosLa1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosLa1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosLa1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosLa1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_LA1X_EO.NUM_AFF,
				BCiCronosLa1x::getNumAff);
		map.put(
				BCcgEntityMetadata.CRONOS_LA1X_EO.NUM_LIG_AFF,
				BCiCronosLa1x::getNumLigAff);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosLa1x, Object>> getMandatoryFieldMap(BCiCronosLa1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosLa1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosLa1xEO cronosLa1xEO = cronosDAO.findCronosLa1x(aMarketMandantId, aImportData.getNumAff(), aImportData.getNumLigAff());
		if (cronosLa1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosLa1xEO = new BCcCronosLa1xEO();
			cronosLa1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosLa1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosLa1xEO, aDataIdent, cronosDAO::insertCronosLa1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosLa1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosLa1xEO, aExternalSystemLogEO);
			validateUpdate(cronosLa1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosLa1x aSource, BCcCronosLa1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getNumAff(), aTargetEO.getNumAff(), aTargetEO::setNumAff, isChanged);
		isChanged = updateValue(aSource.getNumLigAff(), aTargetEO.getNumLigAff(), aTargetEO::setNumLigAff, isChanged);
		isChanged = updateValue(aSource.getIdTitre(), aTargetEO.getIdTitre(), aTargetEO::setIdTitre, isChanged);
		isChanged = updateValue(aSource.getNbVeh(), aTargetEO.getNbVeh(), aTargetEO::setNbVeh, isChanged);
		isChanged = updateValue(aSource.getCommentaire(), aTargetEO.getCommentaire(), aTargetEO::setCommentaire, isChanged);
		isChanged = updateValue(aSource.getTypeFichePrix(), aTargetEO.getTypeFichePrix(), aTargetEO::setTypeFichePrix, isChanged);
		isChanged = updateValue(aSource.getDelaiPaiement(), aTargetEO.getDelaiPaiement(), aTargetEO::setDelaiPaiement, isChanged);
		isChanged = updateValue(aSource.getMontantRemiseEx(), aTargetEO.getMontantRemiseEx(), aTargetEO::setMontantRemiseEx, isChanged);
		isChanged = updateValue(aSource.getLibelleRemiseEx(), aTargetEO.getLibelleRemiseEx(), aTargetEO::setLibelleRemiseEx, isChanged);
		isChanged = updateValue(aSource.getTexteBasFac(), aTargetEO.getTexteBasFac(), aTargetEO::setTexteBasFac, isChanged);
		isChanged = updateValue(aSource.getMontantValo(), aTargetEO.getMontantValo(), aTargetEO::setMontantValo, isChanged);
		isChanged = updateValue(aSource.getStatutValo(), aTargetEO.getStatutValo(), aTargetEO::setStatutValo, isChanged);
		isChanged = updateValue(aSource.getDateMajValo(), aTargetEO.getDateMajValo(), aTargetEO::setDateMajValo, isChanged);
		isChanged = updateValue(aSource.getUserCreation(), aTargetEO.getUserCreation(), aTargetEO::setUserCreation, isChanged);
		isChanged = updateValue(aSource.getDateCreation(), aTargetEO.getDateCreation(), aTargetEO::setDateCreation, isChanged);
		isChanged = updateValue(aSource.getDateModif(), aTargetEO.getDateModif(), aTargetEO::setDateModif, isChanged);
		isChanged = updateValue(aSource.getUserModif(), aTargetEO.getUserModif(), aTargetEO::setUserModif, isChanged);
		isChanged = updateValue(aSource.getPsvDemandeur(), aTargetEO.getPsvDemandeur(), aTargetEO::setPsvDemandeur, isChanged);
		isChanged = updateValue(aSource.getPsvFacture(), aTargetEO.getPsvFacture(), aTargetEO::setPsvFacture, isChanged);
		isChanged = updateValue(aSource.getPsvBeneVente(), aTargetEO.getPsvBeneVente(), aTargetEO::setPsvBeneVente, isChanged);
		isChanged = updateValue(aSource.getDateAnnulationAff(), aTargetEO.getDateAnnulationAff(), aTargetEO::setDateAnnulationAff, isChanged);
		isChanged = updateValue(aSource.getUserAnnulation(), aTargetEO.getUserAnnulation(), aTargetEO::setUserAnnulation, isChanged);
		isChanged = updateValue(aSource.getOptionsCreation(), aTargetEO.getOptionsCreation(), aTargetEO::setOptionsCreation, isChanged);
		isChanged = updateValue(aSource.getStatut(), aTargetEO.getStatut(), aTargetEO::setStatut, isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.LA1X;
	}

	@Override
	protected Class<? extends BCcCronosLa1x> getExportDataClass() {
		return BCcCronosLa1x.class;
	}
}
