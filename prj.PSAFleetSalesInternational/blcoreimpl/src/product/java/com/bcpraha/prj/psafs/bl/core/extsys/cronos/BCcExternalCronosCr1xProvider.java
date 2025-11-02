package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosCr1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosCr1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCr1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosCr1xProvider}
 * </p>
 * <p>
 * Description: Cronos CR1X provider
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
public class BCcExternalCronosCr1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosCr1x> {

	private static final Map<String, Function<BCiCronosCr1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosCr1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosCr1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosCr1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_CR1X_EO.NUMCAR,
				BCiCronosCr1x::getNumcar);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosCr1x, Object>> getMandatoryFieldMap(BCiCronosCr1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosCr1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosCr1xEO cronosCr1xEO = cronosDAO.findCronosCr1x(aMarketMandantId, aImportData.getNumcar());
		if (cronosCr1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosCr1xEO = new BCcCronosCr1xEO();
			cronosCr1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosCr1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosCr1xEO, aDataIdent, cronosDAO::insertCronosCr1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosCr1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosCr1xEO, aExternalSystemLogEO);
			validateUpdate(cronosCr1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosCr1x aSource, BCcCronosCr1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);

		isChanged = updateValue(aSource.getNumcar(), aTargetEO.getNumcar(), aTargetEO::setNumcar, isChanged);
		isChanged = updateValue(aSource.getPsvDemandeur(), aTargetEO.getPsvDemandeur(), aTargetEO::setPsvDemandeur, isChanged);
		isChanged = updateValue(aSource.getPsvLivreur(), aTargetEO.getPsvLivreur(), aTargetEO::setPsvLivreur, isChanged);
		isChanged = updateValue(aSource.getPsvBeneVene(), aTargetEO.getPsvBeneVene(), aTargetEO::setPsvBeneVene, isChanged);
		isChanged = updateValue(aSource.getAdlivPsv(), aTargetEO.getAdlivPsv(), aTargetEO::setAdlivPsv, isChanged);
		isChanged = updateValue(aSource.getAdlivOccu(), aTargetEO.getAdlivOccu(), aTargetEO::setAdlivOccu, isChanged);
		isChanged = updateValue(aSource.getDateLivAcceptee(), aTargetEO.getDateLivAcceptee(), aTargetEO::setDateLivAcceptee, isChanged);
		isChanged = updateValue(aSource.getDateLivPrevue(), aTargetEO.getDateLivPrevue(), aTargetEO::setDateLivPrevue, isChanged);
		isChanged = updateValue(aSource.getDateLivAnnoncee(), aTargetEO.getDateLivAnnoncee(), aTargetEO::setDateLivAnnoncee, isChanged);
		isChanged = updateValue(aSource.getUserCreation(), aTargetEO.getUserCreation(), aTargetEO::setUserCreation, isChanged);
		isChanged = updateValue(aSource.getDateCreation(), aTargetEO.getDateCreation(), aTargetEO::setDateCreation, isChanged);
		isChanged = updateValue(aSource.getUserModif(), aTargetEO.getUserModif(), aTargetEO::setUserModif, isChanged);
		isChanged = updateValue(aSource.getDateModif(), aTargetEO.getDateModif(), aTargetEO::setDateModif, isChanged);
		isChanged = updateValue(aSource.getUserModifTitre(), aTargetEO.getUserModifTitre(), aTargetEO::setUserModifTitre, isChanged);
		isChanged = updateValue(aSource.getDateModifTitre(), aTargetEO.getDateModifTitre(), aTargetEO::setDateModifTitre, isChanged);
		isChanged = updateValue(aSource.getUserAnnulation(), aTargetEO.getUserAnnulation(), aTargetEO::setUserAnnulation, isChanged);
		isChanged = updateValue(aSource.getDateAnnulation(), aTargetEO.getDateAnnulation(), aTargetEO::setDateAnnulation, isChanged);
		isChanged = updateValue(aSource.getMotifAnnulation(), aTargetEO.getMotifAnnulation(), aTargetEO::setMotifAnnulation, isChanged);
		isChanged = updateValue(aSource.getObservations(), aTargetEO.getObservations(), aTargetEO::setObservations, isChanged);
		isChanged = updateValue(aSource.getIndVe(), aTargetEO.getIndVe(), aTargetEO::setIndVe, isChanged);
		isChanged = updateValue(aSource.getIndExcluHisto(), aTargetEO.getIndExcluHisto(), aTargetEO::setIndExcluHisto, isChanged);
		isChanged = updateValue(aSource.getNumccf(), aTargetEO.getNumccf(), aTargetEO::setNumccf, isChanged);
		isChanged = updateValue(aSource.getDateLivAnnServi(), aTargetEO.getDateLivAnnServi(), aTargetEO::setDateLivAnnServi, isChanged);
		isChanged = updateValue(aSource.getDateServiCarCcf(), aTargetEO.getDateServiCarCcf(), aTargetEO::setDateServiCarCcf, isChanged);
		isChanged = updateValue(aSource.getIndCarReservee(), aTargetEO.getIndCarReservee(), aTargetEO::setIndCarReservee, isChanged);
		isChanged = updateValue(aSource.getTitreCommande(), aTargetEO.getTitreCommande(), aTargetEO::setTitreCommande, isChanged);
		isChanged = updateValue(aSource.getTitreServi(), aTargetEO.getTitreServi(), aTargetEO::setTitreServi, isChanged);
		isChanged = updateValue(aSource.getGvCreation(), aTargetEO.getGvCreation(), aTargetEO::setGvCreation, isChanged);
		isChanged = updateValue(aSource.getAlerteNongvProd(), aTargetEO.getAlerteNongvProd(), aTargetEO::setAlerteNongvProd, isChanged);
		isChanged = updateValue(aSource.getTitreEcModif(), aTargetEO.getTitreEcModif(), aTargetEO::setTitreEcModif, isChanged);
		isChanged = updateValue(aSource.getDateServiCarVeh(), aTargetEO.getDateServiCarVeh(), aTargetEO::setDateServiCarVeh, isChanged);
		isChanged = updateValue(aSource.getCafServie(), aTargetEO.getCafServie(), aTargetEO::setCafServie, isChanged);
		isChanged = updateValue(aSource.getUserModifServi(), aTargetEO.getUserModifServi(), aTargetEO::setUserModifServi, isChanged);
		isChanged = updateValue(aSource.getDateModifServi(), aTargetEO.getDateModifServi(), aTargetEO::setDateModifServi, isChanged);
		isChanged = updateValue(aSource.getModeServi(), aTargetEO.getModeServi(), aTargetEO::setModeServi, isChanged);
		isChanged = updateValue(aSource.getStockSoluServi(), aTargetEO.getStockSoluServi(), aTargetEO::setStockSoluServi, isChanged);
		isChanged = updateValue(aSource.getServiEqSecrete(), aTargetEO.getServiEqSecrete(), aTargetEO::setServiEqSecrete, isChanged);
		isChanged = updateValue(aSource.getIndImposerTitre(), aTargetEO.getIndImposerTitre(), aTargetEO::setIndImposerTitre, isChanged);
		isChanged = updateValue(aSource.getIndDeriveServi(), aTargetEO.getIndDeriveServi(), aTargetEO::setIndDeriveServi, isChanged);
		isChanged = updateValue(aSource.getIndEnBourse(), aTargetEO.getIndEnBourse(), aTargetEO::setIndEnBourse, isChanged);
		isChanged = updateValue(aSource.getIndBourseAuto(), aTargetEO.getIndBourseAuto(), aTargetEO::setIndBourseAuto, isChanged);
		isChanged = updateValue(aSource.getUserMiseBourse(), aTargetEO.getUserMiseBourse(), aTargetEO::setUserMiseBourse, isChanged);
		isChanged = updateValue(aSource.getUserSortieBourse(), aTargetEO.getUserSortieBourse(), aTargetEO::setUserSortieBourse, isChanged);
		isChanged = updateValue(aSource.getDateEntreeBourse(), aTargetEO.getDateEntreeBourse(), aTargetEO::setDateEntreeBourse, isChanged);
		isChanged = updateValue(aSource.getDateSortieBourse(), aTargetEO.getDateSortieBourse(), aTargetEO::setDateSortieBourse, isChanged);
		isChanged = updateValue(aSource.getCedant(), aTargetEO.getCedant(), aTargetEO::setCedant, isChanged);
		isChanged = updateValue(aSource.getPreneur(), aTargetEO.getPreneur(), aTargetEO::setPreneur, isChanged);
		isChanged = updateValue(aSource.getCommentCedant(), aTargetEO.getCommentCedant(), aTargetEO::setCommentCedant, isChanged);
		isChanged = updateValue(aSource.getNbDemandes(), aTargetEO.getNbDemandes(), aTargetEO::setNbDemandes, isChanged);
		isChanged = updateValue(aSource.getStatutBlcFin(), aTargetEO.getStatutBlcFin(), aTargetEO::setStatutBlcFin, isChanged);
		isChanged = updateValue(aSource.getDateBlcFin(), aTargetEO.getDateBlcFin(), aTargetEO::setDateBlcFin, isChanged);
		isChanged = updateValue(aSource.getDateDeblcFin(), aTargetEO.getDateDeblcFin(), aTargetEO::setDateDeblcFin, isChanged);
		isChanged = updateValue(aSource.getUserDeblcFin(), aTargetEO.getUserDeblcFin(), aTargetEO::setUserDeblcFin, isChanged);
		isChanged = updateValue(aSource.getMotifDeblcFin(), aTargetEO.getMotifDeblcFin(), aTargetEO::setMotifDeblcFin, isChanged);
		isChanged = updateValue(aSource.getCommentDeblcFin(), aTargetEO.getCommentDeblcFin(), aTargetEO::setCommentDeblcFin, isChanged);
		isChanged = updateValue(aSource.getValo(), aTargetEO.getValo(), aTargetEO::setValo, isChanged);
		isChanged = updateValue(aSource.getDateValo(), aTargetEO.getDateValo(), aTargetEO::setDateValo, isChanged);
		isChanged = updateValue(aSource.getStatutValo(), aTargetEO.getStatutValo(), aTargetEO::setStatutValo, isChanged);
		isChanged = updateValue(aSource.getLigneFin(), aTargetEO.getLigneFin(), aTargetEO::setLigneFin, isChanged);
		isChanged = updateValue(aSource.getCodeAgios(), aTargetEO.getCodeAgios(), aTargetEO::setCodeAgios, isChanged);
		isChanged = updateValue(aSource.getNbjAgiosServi(), aTargetEO.getNbjAgiosServi(), aTargetEO::setNbjAgiosServi, isChanged);
		isChanged = updateValue(aSource.getNbjAgiosFacture(), aTargetEO.getNbjAgiosFacture(), aTargetEO::setNbjAgiosFacture, isChanged);
		isChanged = updateValue(aSource.getBlcComm(), aTargetEO.getBlcComm(), aTargetEO::setBlcComm, isChanged);
		isChanged = updateValue(aSource.getDateBlcComm(), aTargetEO.getDateBlcComm(), aTargetEO::setDateBlcComm, isChanged);
		isChanged = updateValue(aSource.getUserBlcComm(), aTargetEO.getUserBlcComm(), aTargetEO::setUserBlcComm, isChanged);
		isChanged = updateValue(aSource.getMotifBlcComm(), aTargetEO.getMotifBlcComm(), aTargetEO::setMotifBlcComm, isChanged);
		isChanged = updateValue(aSource.getCommentBlcComm(), aTargetEO.getCommentBlcComm(), aTargetEO::setCommentBlcComm, isChanged);
		isChanged = updateValue(aSource.getDatePrevDeblcComm(), aTargetEO.getDatePrevDeblcComm(), aTargetEO::setDatePrevDeblcComm, isChanged);
		isChanged = updateValue(aSource.getDateDeblcComm(), aTargetEO.getDateDeblcComm(), aTargetEO::setDateDeblcComm, isChanged);
		isChanged = updateValue(aSource.getUserDeblcComm(), aTargetEO.getUserDeblcComm(), aTargetEO::setUserDeblcComm, isChanged);
		isChanged = updateValue(aSource.getDureeDeblcComm(), aTargetEO.getDureeDeblcComm(), aTargetEO::setDureeDeblcComm, isChanged);
		isChanged = updateValue(aSource.getBlcLa(), aTargetEO.getBlcLa(), aTargetEO::setBlcLa, isChanged);
		isChanged = updateValue(aSource.getDateBlcLa(), aTargetEO.getDateBlcLa(), aTargetEO::setDateBlcLa, isChanged);
		isChanged = updateValue(aSource.getDateDeblcLa(), aTargetEO.getDateDeblcLa(), aTargetEO::setDateDeblcLa, isChanged);
		isChanged = updateValue(aSource.getUserDeblcLa(), aTargetEO.getUserDeblcLa(), aTargetEO::setUserDeblcLa, isChanged);
		isChanged = updateValue(aSource.getBlcEq(), aTargetEO.getBlcEq(), aTargetEO::setBlcEq, isChanged);
		isChanged = updateValue(aSource.getDateBlcEq(), aTargetEO.getDateBlcEq(), aTargetEO::setDateBlcEq, isChanged);
		isChanged = updateValue(aSource.getTyputilCar(), aTargetEO.getTyputilCar(), aTargetEO::setTyputilCar, isChanged);
		isChanged = updateValue(aSource.getSemlacc(), aTargetEO.getSemlacc(), aTargetEO::setSemlacc, isChanged);
		isChanged = updateValue(aSource.getSemlann(), aTargetEO.getSemlann(), aTargetEO::setSemlann, isChanged);
		isChanged = updateValue(aSource.getSemlpre(), aTargetEO.getSemlpre(), aTargetEO::setSemlpre, isChanged);
		isChanged = updateValue(aSource.getMoisImput(), aTargetEO.getMoisImput(), aTargetEO::setMoisImput, isChanged);
		isChanged = updateValue(aSource.getDateFacture(), aTargetEO.getDateFacture(), aTargetEO::setDateFacture, isChanged);
		isChanged = updateValue(aSource.getNumFacture(), aTargetEO.getNumFacture(), aTargetEO::setNumFacture, isChanged);
		isChanged = updateValue(aSource.getMontantFacture(), aTargetEO.getMontantFacture(), aTargetEO::setMontantFacture, isChanged);
		isChanged = updateValue(aSource.getDateReglement(), aTargetEO.getDateReglement(), aTargetEO::setDateReglement, isChanged);
		isChanged = updateValue(
				aSource.getClientSouscripteur(),
				aTargetEO.getClientSouscripteur(),
				aTargetEO::setClientSouscripteur,
				isChanged);
		isChanged = updateValue(aSource.getDateFixeAgios(), aTargetEO.getDateFixeAgios(), aTargetEO::setDateFixeAgios, isChanged);
		isChanged = updateValue(aSource.getOrCustIntRef(), aTargetEO.getOrCustIntRef(), aTargetEO::setOrCustIntRef, isChanged);
		isChanged = updateValue(aSource.getBkLabel(), aTargetEO.getBkLabel(), aTargetEO::setBkLabel, isChanged);
		isChanged = updateValue(aSource.getBkIban(), aTargetEO.getBkIban(), aTargetEO::setBkIban, isChanged);
		isChanged = updateValue(aSource.getOrTbv(), aTargetEO.getOrTbv(), aTargetEO::setOrTbv, isChanged);
		isChanged = updateValue(aSource.getOrInProg(), aTargetEO.getOrInProg(), aTargetEO::setOrInProg, isChanged);
		isChanged = updateValue(aSource.getOrTbvStatus(), aTargetEO.getOrTbvStatus(), aTargetEO::setOrTbvStatus, isChanged);
		isChanged = updateValue(aSource.getOrTbvTypQuota(), aTargetEO.getOrTbvTypQuota(), aTargetEO::setOrTbvTypQuota, isChanged);
		isChanged = updateValue(aSource.getOrTbvTypGamAnt(), aTargetEO.getOrTbvTypGamAnt(), aTargetEO::setOrTbvTypGamAnt, isChanged);
		isChanged = updateValue(aSource.getOrTbvTypHorsPdp(), aTargetEO.getOrTbvTypHorsPdp(), aTargetEO::setOrTbvTypHorsPdp, isChanged);
		isChanged = updateValue(aSource.getOrCafQuota(), aTargetEO.getOrCafQuota(), aTargetEO::setOrCafQuota, isChanged);
		isChanged = updateValue(aSource.getOrToDate(), aTargetEO.getOrToDate(), aTargetEO::setOrToDate, isChanged);
		isChanged = updateValue(aSource.getOrToDateMinDate(), aTargetEO.getOrToDateMinDate(), aTargetEO::setOrToDateMinDate, isChanged);
		isChanged = updateValue(aSource.getOrToDateMinSem(), aTargetEO.getOrToDateMinSem(), aTargetEO::setOrToDateMinSem, isChanged);
		isChanged = updateValue(aSource.getOrToDateMaxSem(), aTargetEO.getOrToDateMaxSem(), aTargetEO::setOrToDateMaxSem, isChanged);
		isChanged = updateValue(aSource.getQcQdId(), aTargetEO.getQcQdId(), aTargetEO::setQcQdId, isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.CR1X;
	}

	@Override
	protected Class<? extends BCcCronosCr1x> getExportDataClass() {
		return BCcCronosCr1x.class;
	}
}
