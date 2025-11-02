package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosCf1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosCf1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosCf1xProvider}
 * </p>
 * <p>
 * Description: Cronos CF1X provider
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
public class BCcExternalCronosCf1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosCf1x> {

	private static final Map<String, Function<BCiCronosCf1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosCf1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosCf1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosCf1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_CF1X_EO.CCF,
				BCiCronosCf1x::getCcf);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosCf1x, Object>> getMandatoryFieldMap(BCiCronosCf1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosCf1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosCf1xEO cronosCf1xEO = cronosDAO.findCronosCf1x(aMarketMandantId, aImportData.getCcf());
		if (cronosCf1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosCf1xEO = new BCcCronosCf1xEO();
			cronosCf1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosCf1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosCf1xEO, aDataIdent, cronosDAO::insertCronosCf1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosCf1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosCf1xEO, aExternalSystemLogEO);
			validateUpdate(cronosCf1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosCf1x aSource, BCcCronosCf1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getCcf(), aTargetEO.getCcf(), aTargetEO::setCcf, isChanged);
		isChanged = updateValue(aSource.getType(), aTargetEO.getType(), aTargetEO::setType, isChanged);
		isChanged = updateValue(aSource.getCar(), aTargetEO.getCar(), aTargetEO::setCar, isChanged);
		isChanged = updateValue(aSource.getUserCreation(), aTargetEO.getUserCreation(), aTargetEO::setUserCreation, isChanged);
		isChanged = updateValue(aSource.getDateCreation(), aTargetEO.getDateCreation(), aTargetEO::setDateCreation, isChanged);
		isChanged = updateValue(aSource.getUserModif(), aTargetEO.getUserModif(), aTargetEO::setUserModif, isChanged);
		isChanged = updateValue(aSource.getDateModif(), aTargetEO.getDateModif(), aTargetEO::setDateModif, isChanged);
		isChanged = updateValue(aSource.getUserModifServi(), aTargetEO.getUserModifServi(), aTargetEO::setUserModifServi, isChanged);
		isChanged = updateValue(aSource.getDateModifServi(), aTargetEO.getDateModifServi(), aTargetEO::setDateModifServi, isChanged);
		isChanged = updateValue(aSource.getDateAnnul(), aTargetEO.getDateAnnul(), aTargetEO::setDateAnnul, isChanged);
		isChanged = updateValue(aSource.getMotifAnnul(), aTargetEO.getMotifAnnul(), aTargetEO::setMotifAnnul, isChanged);
		isChanged = updateValue(aSource.getBdc(), aTargetEO.getBdc(), aTargetEO::setBdc, isChanged);
		isChanged = updateValue(aSource.getNumDossier(), aTargetEO.getNumDossier(), aTargetEO::setNumDossier, isChanged);
		isChanged = updateValue(aSource.getPsv(), aTargetEO.getPsv(), aTargetEO::setPsv, isChanged);
		isChanged = updateValue(aSource.getApporteurAffaires(), aTargetEO.getApporteurAffaires(), aTargetEO::setApporteurAffaires, isChanged);
		isChanged = updateValue(aSource.getCodeVendeur(), aTargetEO.getCodeVendeur(), aTargetEO::setCodeVendeur, isChanged);
		isChanged = updateValue(aSource.getCanal(), aTargetEO.getCanal(), aTargetEO::setCanal, isChanged);
		isChanged = updateValue(aSource.getSsCanal(), aTargetEO.getSsCanal(), aTargetEO::setSsCanal, isChanged);
		isChanged = updateValue(aSource.getSsSsCanal(), aTargetEO.getSsSsCanal(), aTargetEO::setSsSsCanal, isChanged);
		isChanged = updateValue(aSource.getDateLivAnnoncee(), aTargetEO.getDateLivAnnoncee(), aTargetEO::setDateLivAnnoncee, isChanged);
		isChanged = updateValue(aSource.getIndFlagTot(), aTargetEO.getIndFlagTot(), aTargetEO::setIndFlagTot, isChanged);
		isChanged = updateValue(aSource.getOrigine(), aTargetEO.getOrigine(), aTargetEO::setOrigine, isChanged);
		isChanged = updateValue(aSource.getObservations(), aTargetEO.getObservations(), aTargetEO::setObservations, isChanged);
		isChanged = updateValue(aSource.getTypeClient(), aTargetEO.getTypeClient(), aTargetEO::setTypeClient, isChanged);
		isChanged = updateValue(aSource.getNumAff(), aTargetEO.getNumAff(), aTargetEO::setNumAff, isChanged);
		isChanged = updateValue(aSource.getNumLigneAff(), aTargetEO.getNumLigneAff(), aTargetEO::setNumLigneAff, isChanged);
		isChanged = updateValue(aSource.getInstruction(), aTargetEO.getInstruction(), aTargetEO::setInstruction, isChanged);
		isChanged = updateValue(aSource.getNumContratFin(), aTargetEO.getNumContratFin(), aTargetEO::setNumContratFin, isChanged);
		isChanged = updateValue(aSource.getDateContratFin(), aTargetEO.getDateContratFin(), aTargetEO::setDateContratFin, isChanged);
		isChanged = updateValue(aSource.getModePaiement(), aTargetEO.getModePaiement(), aTargetEO::setModePaiement, isChanged);
		isChanged = updateValue(aSource.getDateCreationBdc(), aTargetEO.getDateCreationBdc(), aTargetEO::setDateCreationBdc, isChanged);
		isChanged = updateValue(aSource.getDateAnnSysRds(), aTargetEO.getDateAnnSysRds(), aTargetEO::setDateAnnSysRds, isChanged);
		isChanged = updateValue(aSource.getDateAnnSaisieBdc(), aTargetEO.getDateAnnSaisieBdc(), aTargetEO::setDateAnnSaisieBdc, isChanged);
		isChanged = updateValue(aSource.getDateAnnSysCcf(), aTargetEO.getDateAnnSysCcf(), aTargetEO::setDateAnnSysCcf, isChanged);
		isChanged = updateValue(aSource.getDateAnnSaisieCcf1(), aTargetEO.getDateAnnSaisieCcf1(), aTargetEO::setDateAnnSaisieCcf1, isChanged);
		isChanged = updateValue(aSource.getDateAnnSaisieCcf(), aTargetEO.getDateAnnSaisieCcf(), aTargetEO::setDateAnnSaisieCcf, isChanged);
		isChanged = updateValue(aSource.getTitre(), aTargetEO.getTitre(), aTargetEO::setTitre, isChanged);
		isChanged = updateValue(aSource.getDateAnnServi3(), aTargetEO.getDateAnnServi3(), aTargetEO::setDateAnnServi3, isChanged);
		isChanged = updateValue(aSource.getPromo1(), aTargetEO.getPromo1(), aTargetEO::setPromo1, isChanged);
		isChanged = updateValue(aSource.getPromo2(), aTargetEO.getPromo2(), aTargetEO::setPromo2, isChanged);
		isChanged = updateValue(aSource.getFlotte(), aTargetEO.getFlotte(), aTargetEO::setFlotte, isChanged);
		isChanged = updateValue(aSource.getRemise(), aTargetEO.getRemise(), aTargetEO::setRemise, isChanged);
		isChanged = updateValue(aSource.getAncienVhl(), aTargetEO.getAncienVhl(), aTargetEO::setAncienVhl, isChanged);
		isChanged = updateValue(aSource.getRepriseAncienVhl(), aTargetEO.getRepriseAncienVhl(), aTargetEO::setRepriseAncienVhl, isChanged);
		isChanged = updateValue(aSource.getVinRepris(), aTargetEO.getVinRepris(), aTargetEO::setVinRepris, isChanged);
		isChanged = updateValue(aSource.getMarqueRepris(), aTargetEO.getMarqueRepris(), aTargetEO::setMarqueRepris, isChanged);
		isChanged = updateValue(aSource.getModele(), aTargetEO.getModele(), aTargetEO::setModele, isChanged);
		isChanged = updateValue(aSource.getAm(), aTargetEO.getAm(), aTargetEO::setAm, isChanged);
		isChanged = updateValue(aSource.getTyputilCcf(), aTargetEO.getTyputilCcf(), aTargetEO::setTyputilCcf, isChanged);
		isChanged = updateValue(aSource.getNumLot(), aTargetEO.getNumLot(), aTargetEO::setNumLot, isChanged);
		isChanged = updateValue(aSource.getCcfVs(), aTargetEO.getCcfVs(), aTargetEO::setCcfVs, isChanged);
		isChanged = updateValue(aSource.getCoVsOcvs(), aTargetEO.getCoVsOcvs(), aTargetEO::setCoVsOcvs, isChanged);
		isChanged = updateValue(aSource.getCoVsPark(), aTargetEO.getCoVsPark(), aTargetEO::setCoVsPark, isChanged);
		isChanged = updateValue(aSource.getCoVsManagerCode(), aTargetEO.getCoVsManagerCode(), aTargetEO::setCoVsManagerCode, isChanged);
		isChanged = updateValue(aSource.getCoVsCentreAnim(), aTargetEO.getCoVsCentreAnim(), aTargetEO::setCoVsCentreAnim, isChanged);
		isChanged = updateValue(aSource.getCoVsUseMode(), aTargetEO.getCoVsUseMode(), aTargetEO::setCoVsUseMode, isChanged);
		isChanged = updateValue(aSource.getIndicateurVcg(), aTargetEO.getIndicateurVcg(), aTargetEO::setIndicateurVcg, isChanged);
		isChanged = updateValue(aSource.getCoFundedBattery(), aTargetEO.getCoFundedBattery(), aTargetEO::setCoFundedBattery, isChanged);
		isChanged = updateValue(aSource.getCoRenterCustType(), aTargetEO.getCoRenterCustType(), aTargetEO::setCoRenterCustType, isChanged);
		isChanged = updateValue(aSource.getCoTrnCodigoOut(), aTargetEO.getCoTrnCodigoOut(), aTargetEO::setCoTrnCodigoOut, isChanged);
		isChanged = updateValue(aSource.getCoCliC1StId(), aTargetEO.getCoCliC1StId(), aTargetEO::setCoCliC1StId, isChanged);
		isChanged = updateValue(aSource.getCoOxcAvantage(), aTargetEO.getCoOxcAvantage(), aTargetEO::setCoOxcAvantage, isChanged);
		isChanged = updateValue(aSource.getCoPaiPrixcataloht(), aTargetEO.getCoPaiPrixcataloht(), aTargetEO::setCoPaiPrixcataloht, isChanged);
		isChanged = updateValue(
				aSource.getCoPaiPrixcatalottc(),
				aTargetEO.getCoPaiPrixcatalottc(),
				aTargetEO::setCoPaiPrixcatalottc,
				isChanged);
		isChanged = updateValue(aSource.getCoPaiPrixnetht(), aTargetEO.getCoPaiPrixnetht(), aTargetEO::setCoPaiPrixnetht, isChanged);
		isChanged = updateValue(aSource.getCoPaiPrixnetttc(), aTargetEO.getCoPaiPrixnetttc(), aTargetEO::setCoPaiPrixnetttc, isChanged);
		isChanged = updateValue(aSource.getCOcRemP0rGlob(), aTargetEO.getCoCdcRemPorGlob(), aTargetEO::setCoCdcRemPorGlob, isChanged);
		isChanged = updateValue(aSource.getCoCdcRemPorB2B(), aTargetEO.getCoCdcRemPorB2B(), aTargetEO::setCoCdcRemPorB2B, isChanged);
		isChanged = updateValue(aSource.getCoCdcMontHtB2B(), aTargetEO.getCoCdcMontHtB2B(), aTargetEO::setCoCdcMontHtB2B, isChanged);
		isChanged = updateValue(aSource.getCoCdcMontTtcB2B(), aTargetEO.getCoCdcMontTtcB2B(), aTargetEO::setCoCdcMontTtcB2B, isChanged);
		isChanged = updateValue(aSource.getCoCdcMontHtGlob(), aTargetEO.getCoCdcMontHtGlob(), aTargetEO::setCoCdcMontHtGlob, isChanged);
		isChanged = updateValue(aSource.getCoCdcMontTtcGlob(), aTargetEO.getCoCdcMontTtcGlob(), aTargetEO::setCoCdcMontTtcGlob, isChanged);
		isChanged = updateValue(aSource.getCoCdcProtoIdPrt(), aTargetEO.getCoCdcProtoIdPrt(), aTargetEO::setCoCdcProtoIdPrt, isChanged);
		isChanged = updateValue(aSource.getCoOxcTypeacquis(), aTargetEO.getCoOxcTypeacquis(), aTargetEO::setCoOxcTypeacquis, isChanged);
		isChanged = updateValue(aSource.getCoSfiCodsocfinan(), aTargetEO.getCoSfiCodsocfinan(), aTargetEO::setCoSfiCodsocfinan, isChanged);
		isChanged = updateValue(aSource.getCoCliNumeroRa(), aTargetEO.getCoCliNumeroRa(), aTargetEO::setCoCliNumeroRa, isChanged);
		isChanged = updateValue(aSource.getCoCdcCommdeLeaser(), aTargetEO.getCoCdcCommdeLeaser(), aTargetEO::setCoCdcCommdeLeaser, isChanged);
		isChanged = updateValue(aSource.getCoCdcContremarque(), aTargetEO.getCoCdcContremarque(), aTargetEO::setCoCdcContremarque, isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.CF1X;
	}

	@Override
	protected Class<? extends BCcCronosCf1x> getExportDataClass() {
		return BCcCronosCf1x.class;
	}
}
