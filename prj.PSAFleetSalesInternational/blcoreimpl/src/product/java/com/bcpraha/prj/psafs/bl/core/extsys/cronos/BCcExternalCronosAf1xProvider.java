package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosAf1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosAf1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosAf1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosAf1xProvider}
 * </p>
 * <p>
 * Description: Cronos AF1X provider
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
public class BCcExternalCronosAf1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosAf1x> {

	private static final Map<String, Function<BCiCronosAf1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosAf1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosAf1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosAf1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_AF1X_EO.NUM_AFF,
				BCiCronosAf1x::getNumAff);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosAf1x, Object>> getMandatoryFieldMap(BCiCronosAf1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosAf1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosAf1xEO cronosAf1xEO = cronosDAO.findCronosAf1x(aMarketMandantId, aImportData.getNumAff());
		if (cronosAf1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosAf1xEO = new BCcCronosAf1xEO();
			cronosAf1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosAf1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosAf1xEO, aDataIdent, cronosDAO::insertCronosAf1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosAf1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosAf1xEO, aExternalSystemLogEO);
			validateUpdate(cronosAf1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosAf1x aSource, BCcCronosAf1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getNumAff(), aTargetEO.getNumAff(), aTargetEO::setNumAff, isChanged);
		isChanged = updateValue(aSource.getDateBdc(), aTargetEO.getDateBdc(), aTargetEO::setDateBdc, isChanged);
		isChanged = updateValue(aSource.getRefCli(), aTargetEO.getRefCli(), aTargetEO::setRefCli, isChanged);
		isChanged = updateValue(aSource.getRefInt(), aTargetEO.getRefInt(), aTargetEO::setRefInt, isChanged);
		isChanged = updateValue(aSource.getVipTaxiAmb(), aTargetEO.getVipTaxiAmb(), aTargetEO::setVipTaxiAmb, isChanged);
		isChanged = updateValue(aSource.getClient(), aTargetEO.getClient(), aTargetEO::setClient, isChanged);
		isChanged = updateValue(aSource.getCodeProto(), aTargetEO.getCodeProto(), aTargetEO::setCodeProto, isChanged);
		isChanged = updateValue(aSource.getUrlProto(), aTargetEO.getUrlProto(), aTargetEO::setUrlProto, isChanged);
		isChanged = updateValue(aSource.getCanal(), aTargetEO.getCanal(), aTargetEO::setCanal, isChanged);
		isChanged = updateValue(aSource.getSsCanal(), aTargetEO.getSsCanal(), aTargetEO::setSsCanal, isChanged);
		isChanged = updateValue(aSource.getSsSsCanal(), aTargetEO.getSsSsCanal(), aTargetEO::setSsSsCanal, isChanged);
		isChanged = updateValue(aSource.getUserCreation(), aTargetEO.getUserCreation(), aTargetEO::setUserCreation, isChanged);
		isChanged = updateValue(aSource.getDateCreation(), aTargetEO.getDateCreation(), aTargetEO::setDateCreation, isChanged);
		isChanged = updateValue(aSource.getDateModif(), aTargetEO.getDateModif(), aTargetEO::setDateModif, isChanged);
		isChanged = updateValue(aSource.getUserModif(), aTargetEO.getUserModif(), aTargetEO::setUserModif, isChanged);
		isChanged = updateValue(aSource.getDateAnnulation(), aTargetEO.getDateAnnulation(), aTargetEO::setDateAnnulation, isChanged);
		isChanged = updateValue(aSource.getUserAnnulation(), aTargetEO.getUserAnnulation(), aTargetEO::setUserAnnulation, isChanged);
		isChanged = updateValue(aSource.getDateLivSouh(), aTargetEO.getDateLivSouh(), aTargetEO::setDateLivSouh, isChanged);
		isChanged = updateValue(aSource.getContact(), aTargetEO.getContact(), aTargetEO::setContact, isChanged);
		isChanged = updateValue(aSource.getModeAcq(), aTargetEO.getModeAcq(), aTargetEO::setModeAcq, isChanged);
		isChanged = updateValue(aSource.getTypeServi(), aTargetEO.getTypeServi(), aTargetEO::setTypeServi, isChanged);
		isChanged = updateValue(aSource.getDateLivAnn(), aTargetEO.getDateLivAnn(), aTargetEO::setDateLivAnn, isChanged);
		isChanged = updateValue(aSource.getAffFac(), aTargetEO.getAffFac(), aTargetEO::setAffFac, isChanged);
		isChanged = updateValue(aSource.getEotpRemisePrinc(), aTargetEO.getEotpRemisePrinc(), aTargetEO::setEotpRemisePrinc, isChanged);
		isChanged = updateValue(aSource.getEotpRemiseExcep(), aTargetEO.getEotpRemiseExcep(), aTargetEO::setEotpRemiseExcep, isChanged);
		isChanged = updateValue(aSource.getOpePromo1(), aTargetEO.getOpePromo1(), aTargetEO::setOpePromo1, isChanged);
		isChanged = updateValue(aSource.getOpePromo2(), aTargetEO.getOpePromo2(), aTargetEO::setOpePromo2, isChanged);
		isChanged = updateValue(aSource.getCommentairePf(), aTargetEO.getCommentairePf(), aTargetEO::setCommentairePf, isChanged);
		isChanged = updateValue(aSource.getCommentaireClient(), aTargetEO.getCommentaireClient(), aTargetEO::setCommentaireClient, isChanged);
		isChanged = updateValue(aSource.getCommentaireDistri(), aTargetEO.getCommentaireDistri(), aTargetEO::setCommentaireDistri, isChanged);
		isChanged = updateValue(aSource.getNbVhl(), aTargetEO.getNbVhl(), aTargetEO::setNbVhl, isChanged);
		isChanged = updateValue(aSource.getCodeFlotte(), aTargetEO.getCodeFlotte(), aTargetEO::setCodeFlotte, isChanged);
		isChanged = updateValue(aSource.getStatut(), aTargetEO.getStatut(), aTargetEO::setStatut, isChanged);
		isChanged = updateValue(aSource.getPsvSoucripProto(), aTargetEO.getPsvSouscripProto(), aTargetEO::setPsvSouscripProto, isChanged);
		isChanged = updateValue(aSource.getRdLabel(), aTargetEO.getRdLabel(), aTargetEO::setRdLabel, isChanged);
		isChanged = updateValue(aSource.getOdAdmProjectCode(), aTargetEO.getOdAdmProjectCode(), aTargetEO::setOdAdmProjectCode, isChanged);
		isChanged = updateValue(aSource.getOdAdmOfferIdent(), aTargetEO.getOdAdmOfferIdent(), aTargetEO::setOdAdmOfferIdent, isChanged);
		isChanged = updateValue(aSource.getOdLeaserEnCode(), aTargetEO.getOdLeaserEnCode(), aTargetEO::setOdLeaserEnCode, isChanged);
		isChanged = updateValue(aSource.getPtBuybackType(), aTargetEO.getPtBuybackType(), aTargetEO::setPtBuybackType, isChanged);
		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.AF1X;
	}

	@Override
	protected Class<? extends BCcCronosAf1x> getExportDataClass() {
		return BCcCronosAf1x.class;
	}
}
