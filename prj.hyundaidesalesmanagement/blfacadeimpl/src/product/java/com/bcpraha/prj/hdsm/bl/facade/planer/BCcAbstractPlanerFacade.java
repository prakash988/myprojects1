package com.bcpraha.prj.hdsm.bl.facade.planer;

import static java.util.Collections.sort;

import java.security.InvalidParameterException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdMessageOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.scheduler.BCcgdEventOTO;
import com.bcpraha.common.common.scheduler.BCcgdGroupDataOTO;
import com.bcpraha.common.common.scheduler.BCcgdResourceOTO;
import com.bcpraha.common.common.scheduler.BCcgdTimeLineOTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;
import com.bcpraha.common.common.scheduler.BCiGroupDataOTO;
import com.bcpraha.common.common.scheduler.BCiResourceOTO;
import com.bcpraha.common.common.scheduler.BCiTimeLineOTO;
import com.bcpraha.common.common.scheduler.BCigdEventOTO;
import com.bcpraha.common.common.scheduler.BCigdGroupDataOTO;
import com.bcpraha.common.common.scheduler.BCigdResourceOTO;
import com.bcpraha.common.common.scheduler.BCigdTimeLineOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventColor;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageCore;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerCommons;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerParentTOHelper;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.core.reportarchiv.BCiReportArchivCore;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCigdHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerRichtlinieEvaluationDeltaTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerAusnahmegenehmigungResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerModelGrpResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerNoDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerStichtagmessungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerUebersichtGroupDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerUebersichtResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerModifyJvzITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerResultOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerUebersichtGroupDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerUebersichtResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerAusnahmegenehmigungResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerModelGrpResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerNoDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerStichtagmessungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerUebersichtGroupDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerUebersichtResourceOTO;
import com.bcpraha.prj.hdsm.dal.dao.anfrage.BCiAnfrageDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;

/**
 * <p>
 * Title: {@link BCcAbstractPlanerFacade}
 * </p>
 * <p>
 * Description: Abstract class for Planer facades
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber, Miroslav Valcicak
 * @date 2/8/2019 6:04 AM
 */
public abstract class BCcAbstractPlanerFacade extends BCcCommonFacade implements BCiAbstractPlanerFacade {

	@Autowired
	private BCiPlanerParentTOHelper planerToHelper;

	@Autowired
	protected BCiPlanerSecurityResolver planerSecurityResolver;

	@Autowired
	protected BCiPlanerCommons planerCommons;

	@Autowired
	protected BCiHaendlerCore haendlerCore;

	@Autowired
	protected BCiDocumentCore documentCore;

	/* NPTASK ladislav.nagy 08.10.2019 22:13  DISCUSS WITH LADA - FACADE SHOULD NEVER DEPEND ON ANY DAO */
	@Autowired
	protected BCiHaendlerDAO haendlerDAO;

	@Autowired
	protected BCiReportArchivCore reportArchivCore;

	@Autowired
	protected BCiAnfrageCore anfrageCore;

	protected boolean getIsMesungInQuartal() {
		return false;
	}

	protected abstract BCiAbstractPlanerCore getAbstractPlanerCore();

	protected abstract BCnModellSetGruppe getModellSetGruppeTyp();

	protected abstract int getSupportedYear();

	protected boolean getIsStichtagmessungSupportedSupported() {
		return false;
	}

	protected boolean getIsStichtagmessungInAusnahmebedingungDisabled() {
		return false;
	}

	/**
	 * Gets planer basic info for detail header
	 *
	 * @param aRequest haendler Id
	 * @return BCiPlanerBasicInfoOTO object
	 */
	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiPlanerBasicInfoOTO getPlanerBasicInfo(BCiPlanerRequestITO aRequest) {
		Integer requestedJahr = aRequest.getJahr();
		Long requestIdHaendler = aRequest.getIdHaendler();
		Date calculationDate = planerCommons.resolveCalculationDateWithoutTime(requestedJahr);

		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		BCnPermissionLevel jvzEinstufungModificationPermissionLevel = planerSecurityResolver.resolvePlanerModifyJvzPermissionLevel(
				sessionBenutzer);

		Boolean istPoolingAktive = this.getDaoManager().getPlanerDAO().getIstPoolingAktive(requestedJahr, this.getModellSetGruppeTyp());

		BCigdHaendlerBasicInfoOTO haendlerBasicInfoOTO = haendlerCore.getHaendlerBasicInfoOTO(
				new BCcgdHaendlerBasicInfoOTO(),
				requestIdHaendler,
				requestedJahr,
				calculationDate,
				this.getModellSetGruppeTyp(),
				istPoolingAktive,
				jvzEinstufungModificationPermissionLevel);
		//haendlerBasicInfoOTO.setJvzEinstufungModificationPermissionLevel(jvzEinstufungModificationPermissionLevel);

		BCigdPlanerBasicInfoOTO planerBasicInfoOTO = new BCcgdPlanerBasicInfoOTO();
		planerBasicInfoOTO.setHaendlerBasicInfo(haendlerBasicInfoOTO);

		var isStichtagSupported = resolveSupportForStichtagmessungInYear(requestedJahr) || getIsStichtagmessungSupportedSupported();
		var isStichtagmessungInAusnahmebedingungSupported = isStichtagSupported;

		if (getIsStichtagmessungInAusnahmebedingungDisabled()) {
			isStichtagmessungInAusnahmebedingungSupported = false;
		}

		planerBasicInfoOTO.setStichtagmessungSupported(isStichtagSupported);
		planerBasicInfoOTO.setStichtagmessungInAusnahmebedingungSupported(isStichtagmessungInAusnahmebedingungSupported);

		return planerBasicInfoOTO;
	}

	/**
	 * Stichtagmessung is supported only for specific years.
	 *
	 * @param aJahr year
	 * @return {@code true} if for the given year is Stichtagmessung supported, otherwise {@code false}
	 */
	private boolean resolveSupportForStichtagmessungInYear(int aJahr) {
		switch (aJahr) {
		case 2019:
			return true;
		case 2020:
		default:
			return false;
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_LIST)
	public List<BCiKeyValueOTO<Long, String>> getHaendlerArtList() {
		return haendlerCore.getHaendlerArtList();
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public Integer getDefaultJahr() {
		List<Integer> supportedJahre = getSupportedJahre();
		Integer currentJahr = planerCommons.getCurrentJahr();
		if (supportedJahre.contains(currentJahr)) {
			return currentJahr;
		}
		sort(supportedJahre);
		return supportedJahre.get(supportedJahre.size() - 1);
	}

	/**
	 * Modify JVZ einstufung data
	 *
	 * @param aPlanerModifyJvzITO new JVZ einstufung data
	 */
	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.MODIFY_JVZ)
	public void modifyPlanerJvzEinstufung(BCiPlanerModifyJvzITO aPlanerModifyJvzITO) {
		haendlerCore.modifyJvzEinstufung(aPlanerModifyJvzITO);
	}

	/**
	 * Gets JVZ einstufung history
	 *
	 * @param aIdHaendler ID of the haendler
	 * @param aJahr a year for which history should be shown
	 * @return List of JVZ einstufung history
	 */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiPlanerJvzEinstufungHistorieOTO> getPlanerJvzEinstufungHistorie(
			Long aIdHaendler, Integer aJahr) {
		return (List<BCiPlanerJvzEinstufungHistorieOTO>) (List<?>) haendlerCore.getJvzEinstufungHistorie(aIdHaendler, aJahr);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.CREATE_AUSNAHMEGENEHMIGUNG)
	public List<Long> createPlanerAusnahmegenehmigung(BCiPlanerAusnahmegenehmigungITO aPlanerAusnahmegenehmigungITO) {
		if (!isCreatePlanerAusnahmegenehmigungRequestValid(aPlanerAusnahmegenehmigungITO)) {
			throw new InvalidParameterException(BCsLocalizator.getText(BCrgHDSMBundle.PROVIDED_INPUT_PARAMETERS_ARE_NOT_VALID_));
		}

		BCcHaendlerEO haendler = getDaoManager().getHaendlerDAO().getHaendler(aPlanerAusnahmegenehmigungITO.getIdHaendler());

		if (BCnAusnahmegenehmigungType.STICHTAGMESSUNG.equals(aPlanerAusnahmegenehmigungITO.getType())) {

			return createStichtagAusnahmegenehmigung(aPlanerAusnahmegenehmigungITO, false);

		}
		else {

			BCcModellSetEO modellSet = getDaoManager().getPlanerDAO().getModellSetEO(
					aPlanerAusnahmegenehmigungITO.getIdModellSet());
			BCcPlanerAusnahmegenehmigungEO ausnahmegenehmigung = new BCcPlanerAusnahmegenehmigungEO();

			BCcKulanzEO kulanz = null;
			if(aPlanerAusnahmegenehmigungITO.getIdAnfrage() != null)
			kulanz = anfrageCore.getAnfrageEntity(aPlanerAusnahmegenehmigungITO.getIdAnfrage());

			ausnahmegenehmigung.setId(null);
			ausnahmegenehmigung.setHaendler(haendler);
			ausnahmegenehmigung.setPlanerStichtagPeriode(null);
			ausnahmegenehmigung.setModellSet(modellSet);
			ausnahmegenehmigung.setKulanz(kulanz);
			ausnahmegenehmigung.setModellSetDatumVon(aPlanerAusnahmegenehmigungITO.getModellSetVon());
			ausnahmegenehmigung.setModellSetDatumBis(aPlanerAusnahmegenehmigungITO.getModellSetBis());
			ausnahmegenehmigung.setModellSetAnzahlFahrzeuge(aPlanerAusnahmegenehmigungITO.getModellSetAnzahlFzg());
			ausnahmegenehmigung.setBegruendung(aPlanerAusnahmegenehmigungITO.getBegruendung());

			ausnahmegenehmigung = getDaoManager().getPlanerDAO().insertAusnahmegenehmigung(ausnahmegenehmigung);

			return Arrays.asList(ausnahmegenehmigung.getId());

		}
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_AUSNAHMEGENEHMIGUNG)
	public BCiPlanerAusnahmegenehmigungOTO viewPlanerAusnahmegenehmigung(Long aIdAusnahmegenehmigung) {

		BCcPlanerAusnahmegenehmigungEO ausnahmegenehmigung = getDaoManager().getPlanerDAO().getAusnahmegenehmigungEO(aIdAusnahmegenehmigung);

		//	BCcPlanerStichtagPeriodeEO stichtagPeriode = ausnahmegenehmigung.getPlanerStichtagPeriode() == null
		//			? null
		//			: getDaoManager().getPlanerDAO().getPlanerStichtagPeriode(ausnahmegenehmigung.getPlanerStichtagPeriode().getId());

		return planerToHelper.fillAusnahmegenehmigung(ausnahmegenehmigung);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public List<Long> modifyPlanerAusnahmegenehmigung(BCiPlanerAusnahmegenehmigungITO aPlanerModifyAusnahmegenehmigungITO) {
		BCnPermissionLevel permissionLevel = this.getPlanerModifyAusnahmegenehmigungPermissionLevel(
				aPlanerModifyAusnahmegenehmigungITO.getIdHaendler(),
				getSupportedYear(),
				getModellSetGruppeTyp());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.ACCESS_DENIES), null);
		}

		if (!isModifyPlanerAusnahmegenehmigungRequestValid(aPlanerModifyAusnahmegenehmigungITO)) {
			throw new InvalidParameterException(BCsLocalizator.getText(BCrgHDSMBundle.PROVIDED_INPUT_PARAMETERS_ARE_NOT_VALID_));
		}

		BCcPlanerAusnahmegenehmigungEO ausnahmegenehmigung = getDaoManager().getPlanerDAO().getAusnahmegenehmigungEO(
				aPlanerModifyAusnahmegenehmigungITO.getIdAusnahmegenehmigung());

		if (BCnAusnahmegenehmigungType.MODELLSET.equals(aPlanerModifyAusnahmegenehmigungITO.getType())) {

			BCcModellSetEO modellSet = getDaoManager().getPlanerDAO().getModellSetEO(
					aPlanerModifyAusnahmegenehmigungITO.getIdModellSet());

			ausnahmegenehmigung.setModellSet(modellSet);
			ausnahmegenehmigung.setModellSetDatumVon(aPlanerModifyAusnahmegenehmigungITO.getModellSetVon());
			ausnahmegenehmigung.setModellSetDatumBis(aPlanerModifyAusnahmegenehmigungITO.getModellSetBis());
			ausnahmegenehmigung.setModellSetAnzahlFahrzeuge(aPlanerModifyAusnahmegenehmigungITO.getModellSetAnzahlFzg());
			ausnahmegenehmigung.setBegruendung(aPlanerModifyAusnahmegenehmigungITO.getBegruendung());
			ausnahmegenehmigung.setKulanz(anfrageCore.getAnfrageEntity(aPlanerModifyAusnahmegenehmigungITO.getIdAnfrage()));
			return Arrays.asList(ausnahmegenehmigung.getId());

		}
		else {

			BCcPlanerStichtagPeriodeEO stichtagPeriode = getDaoManager().getPlanerDAO().getPlanerStichtagPeriodeEO(
					aPlanerModifyAusnahmegenehmigungITO.getIdStichtagmessungVon());
			ausnahmegenehmigung.setPlanerStichtagPeriode(stichtagPeriode);

			ausnahmegenehmigung.setBegruendung(aPlanerModifyAusnahmegenehmigungITO.getBegruendung());

			List<Long> modifiedAusnahmegenehmigungs = new ArrayList<>();
			modifiedAusnahmegenehmigungs.add(ausnahmegenehmigung.getId());

			if (!aPlanerModifyAusnahmegenehmigungITO.getIdStichtagmessungVon().equals(aPlanerModifyAusnahmegenehmigungITO.getIdStichtagmessungBis())) {
				modifiedAusnahmegenehmigungs.addAll(createStichtagAusnahmegenehmigung(aPlanerModifyAusnahmegenehmigungITO, true));
			}

			return modifiedAusnahmegenehmigungs;
		}
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiPlanerAusnahmegenehmigungStichtagmessungOTO getAllowedStichtagmessungForAusnahmegenehmigung(
			Long aIdHaendler, Integer aJahr) {
		BCnPermissionLevel permissionLevel = getPlanerModifyAusnahmegenehmigungPermissionLevel(
				aIdHaendler,
				getSupportedYear(),
				getModellSetGruppeTyp());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			//Access denies = Zugriff verweigert
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.ACCESS_DENIES), null);
		}

		return getAllowedStichtagmessungForAusnahmegenehmigung(aIdHaendler, aJahr, null);
	}

	/**
	 * Get Stichtagmessung periods allowed to be used in Ausnahmegenehmigung
	 *
	 * @return Planer Stichtagmessung period list.
	 */
	protected List<BCiPlanerStichtagmessungOTO> computeAllowedStichtagPeriodListForAusnahmegenehmigung(
			BCnModellSetGruppe aModellSetGruppe, Integer aJahr, Long aIdHaendler, Long aIdStichtagmessungPeriodToInclude) {

		List<BCcPlanerStichtagPeriodeEO> planerStichtagPeriodList =
				getDaoManager().getPlanerDAO().getStichtagPeriodeEOListOfNotErfuelltBasisBedingungenAndNotCreatedAusnahmegenehmigung(
						aModellSetGruppe,
						aJahr,
						aIdHaendler,
						aIdStichtagmessungPeriodToInclude);
		return planerToHelper.fillPlanerStichtagMessungList(planerStichtagPeriodList);
	}

	private boolean isCreatePlanerAusnahmegenehmigungRequestValid(BCiPlanerAusnahmegenehmigungITO aPlanerAusnahmegenehmigungITO) {

		if (BCnAusnahmegenehmigungType.STICHTAGMESSUNG.equals(aPlanerAusnahmegenehmigungITO.getType())) {
			if (aPlanerAusnahmegenehmigungITO.getIdStichtagmessungVon() == null)
				return false;
			if (aPlanerAusnahmegenehmigungITO.getIdStichtagmessungBis() == null)
				return false;
		}

		if (BCnAusnahmegenehmigungType.MODELLSET.equals(aPlanerAusnahmegenehmigungITO.getType())) {
			if (aPlanerAusnahmegenehmigungITO.getModellSetAnzahlFzg() == null || aPlanerAusnahmegenehmigungITO.getModellSetAnzahlFzg() < 1L)
				return false;
			if (aPlanerAusnahmegenehmigungITO.getIdModellSet() == null)
				return false;
			if (aPlanerAusnahmegenehmigungITO.getModellSetVon() == null)
				return false;
			if (aPlanerAusnahmegenehmigungITO.getModellSetBis() == null)
				return false;
			if (aPlanerAusnahmegenehmigungITO.getModellSetVon().after(aPlanerAusnahmegenehmigungITO.getModellSetBis()))
				return false;
		}

		return true;
	}

	private boolean isModifyPlanerAusnahmegenehmigungRequestValid(BCiPlanerAusnahmegenehmigungITO aPlanerAusnahmegenehmigungITO) {
		if (aPlanerAusnahmegenehmigungITO.getIdAusnahmegenehmigung() == null)
			return false;

		BCcPlanerAusnahmegenehmigungEO ausnahmegenehmigungEO = getDaoManager().getPlanerDAO().getAusnahmegenehmigungEO(
				aPlanerAusnahmegenehmigungITO.getIdAusnahmegenehmigung());

		if (ausnahmegenehmigungEO == null)
			return false;
		if (BCnAusnahmegenehmigungType.STICHTAGMESSUNG.equals(aPlanerAusnahmegenehmigungITO.getType())
				&& ausnahmegenehmigungEO.getPlanerStichtagPeriode() == null)
			return false;

		return isCreatePlanerAusnahmegenehmigungRequestValid(aPlanerAusnahmegenehmigungITO);
	}

	/**
	 * Create Ausnahmegenehmigung of Stichtag type
	 *
	 * @param aPlanerAusnahmegenehmigungITO input information
	 * @param aSkipFirstStichtag if <code>true</code> no Ausnahmegenehmigung is created for the first allowed stichtag (e.g. when modification is executed)
	 * @return list of IDs of created Ausnahmegenehmigungs
	 */
	private List<Long> createStichtagAusnahmegenehmigung(
			BCiPlanerAusnahmegenehmigungITO aPlanerAusnahmegenehmigungITO,
			boolean aSkipFirstStichtag) {

		BCiCommonPlanerDAO planerDAO = getDaoManager().getPlanerDAO();

		BCcPlanerStichtagPeriodeEO planerStichtagPeriodeBis = planerDAO.getPlanerStichtagPeriodeEO(
				aPlanerAusnahmegenehmigungITO.getIdStichtagmessungBis());

		List<BCcPlanerStichtagPeriodeEO> allowedPlanerStichtagPeriodeEO =
				planerDAO.getStichtagPeriodeEOListOfNotErfuelltBasisBedingungenAndNotCreatedAusnahmegenehmigung(
						BCnModellSetGruppe.findItem(planerStichtagPeriodeBis.getModellSetGruppe().getNutzungType()),
						planerStichtagPeriodeBis.getModellSetGruppe().getJahr(),
						aPlanerAusnahmegenehmigungITO.getIdHaendler(),
						aPlanerAusnahmegenehmigungITO.getIdStichtagmessungVon());

		if (aSkipFirstStichtag) {
			allowedPlanerStichtagPeriodeEO.remove(0);
		}

		// Copy only StichtagPeriode which belongs to interval (Von - Bis)
		boolean interval = false;
		List<BCcPlanerStichtagPeriodeEO> stichtagPeriodeInterval = new ArrayList<>();
		for (BCcPlanerStichtagPeriodeEO stichtag : allowedPlanerStichtagPeriodeEO) {

			if (stichtag.getId().equals(aPlanerAusnahmegenehmigungITO.getIdStichtagmessungVon())) {
				interval = true;
			}

			if (interval) {
				stichtagPeriodeInterval.add(stichtag);
				if (stichtag.getId().equals(planerStichtagPeriodeBis.getId())) {
					break;
				}
			}
		}

		if (!isStichtagPeriodeIntervalValid(stichtagPeriodeInterval)) {
			throw new InvalidParameterException(
					BCsLocalizator.getText(BCrgHDSMBundle.IN_DEM_VON_IHNEN_GEWAHLTEN_ZEITRAUM_IST_DIE_LAGERWAGEN_RICH));
		}

		List<Long> createdAusnahmegenehmigungs = new ArrayList<>();
		BCcHaendlerEO haendler = getDaoManager().getHaendlerDAO().getHaendler(aPlanerAusnahmegenehmigungITO.getIdHaendler());

		for (BCcPlanerStichtagPeriodeEO stichtag : stichtagPeriodeInterval) {
			BCcPlanerAusnahmegenehmigungEO ausnahmegenehmigung = new BCcPlanerAusnahmegenehmigungEO();

			ausnahmegenehmigung.setHaendler(haendler);
			ausnahmegenehmigung.setPlanerStichtagPeriode(stichtag);
			ausnahmegenehmigung.setModellSet(null);
			ausnahmegenehmigung.setKulanz(null);
			ausnahmegenehmigung.setModellSetDatumVon(null);
			ausnahmegenehmigung.setModellSetDatumBis(null);
			ausnahmegenehmigung.setBegruendung(aPlanerAusnahmegenehmigungITO.getBegruendung());

			ausnahmegenehmigung = getDaoManager().getPlanerDAO().insertAusnahmegenehmigung(ausnahmegenehmigung);
			createdAusnahmegenehmigungs.add(ausnahmegenehmigung.getId());
		}

		return createdAusnahmegenehmigungs;
	}

	/**
	 * Only continues interval of StichtagPeriod is valid.
	 *
	 * For example:
	 * January										=	is valid.
	 * January, February, March 	= is valid.
	 * January, March 						= is not valid.
	 *
	 * @return <b>True</b> if stichtag interval is valid, otherwise false
	 */
	private boolean isStichtagPeriodeIntervalValid(List<BCcPlanerStichtagPeriodeEO> aStichtagPeriodeToValidate) {

		if (aStichtagPeriodeToValidate == null || aStichtagPeriodeToValidate.isEmpty()) {
			return false;
		}

		Iterator<BCcPlanerStichtagPeriodeEO> iterator = aStichtagPeriodeToValidate.iterator();
		BCcPlanerStichtagPeriodeEO previous = iterator.next();
		while (iterator.hasNext()) {

			BCcPlanerStichtagPeriodeEO stichtag = iterator.next();

			Calendar calendar = Calendar.getInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
			calendar.setTime(previous.getDatumBis());
			calendar.add(Calendar.DATE, 1);

			if (calendar.getTime().compareTo(stichtag.getDatumVon()) != 0) {
				return false;
			}

			previous = stichtag;
		}

		return true;
	}

	/**
	 * Get text for message if stichtag periode interval is invalid.
	 *
	 * @return message
	 */
	protected abstract String getStichtagPeriodeIntervalInvalidText();

	/**
	 * Show this message if no data for planer is available for current haendler and jahr.
	 *
	 * @return message
	 */
	protected BCiPlanerResultOTO getNoPlanerDataMessage() {

		// Resolve permissions

		BCnPermissionLevel ausnahmegenehmigungCreatePermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel ausnahmegenehmigungModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel ausnahmegenehmigungViewPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCigdPlanerNoDataOTO result = new BCcgdPlanerNoDataOTO();
		fillAndGetNoPlanerDataMessage(result);   // Here fill just data for message

		result.setAusnahmegenehmigungCreatePermissionLevel(ausnahmegenehmigungCreatePermissionLevel);
		result.setAusnahmegenehmigungModificationPermissionLevel(ausnahmegenehmigungModificationPermissionLevel);
		result.setAusnahmegenehmigungViewPermissionLevel(ausnahmegenehmigungViewPermissionLevel);

		return result;
	}

	protected BCigdMessageOTO fillAndGetNoPlanerDataMessage(BCigdMessageOTO aMessageOTO) {
		aMessageOTO.setMessageType(BCnMessageType.INFO);
		aMessageOTO.setText(getNoPlanerDataMessageText());
		return aMessageOTO;
	}

	/**
	 * Get text for message if no data for planer is available for current haendler and jahr.
	 *
	 * @return message
	 */
	protected abstract String getNoPlanerDataMessageText();

	/*Helper classes*/

	/**
	 * Helper class which help return all data from calculating of sub tabs
	 */
	protected class BCcSubTabData {

		private int aktuelleMessungMinAnzahl;
		private int aktuelleMessungAktuelleAnzahl;
		private Integer minAnzahlUnterschiedlicherModelle;
		private Integer aktuelleUnterschiedlicherModelle;
		private List<BCiPlanerSubTabDataOTO> subTabDataOTOS;

		public BCcSubTabData(
				int aAktuelleMessungMinAnzahl,
				Integer aMinAnzahlUnterschiedlicherModelle,
				int aAktuelleMessungAktuelleAnzahl,
				Integer aAktuelleUnterschiedlicherModelle,
				List<BCiPlanerSubTabDataOTO> aSubTabDataOTOS) {
			aktuelleMessungMinAnzahl = aAktuelleMessungMinAnzahl;
			aktuelleMessungAktuelleAnzahl = aAktuelleMessungAktuelleAnzahl;
			minAnzahlUnterschiedlicherModelle = aMinAnzahlUnterschiedlicherModelle;
			aktuelleUnterschiedlicherModelle = aAktuelleUnterschiedlicherModelle;
			subTabDataOTOS = aSubTabDataOTOS;
		}

		/**
		 * @return the aktuelleMessungMinAnzahl
		 */
		public int getAktuelleMessungMinAnzahl() {
			return aktuelleMessungMinAnzahl;
		}

		/**
		 * @return the aktuelleMessungAktuelleAnzahl
		 */
		public int getAktuelleMessungAktuelleAnzahl() {
			return aktuelleMessungAktuelleAnzahl;
		}

		/**
		 * @return the subTabDataOTOS
		 */
		public List<BCiPlanerSubTabDataOTO> getSubTabDataOTOS() {
			return subTabDataOTOS;
		}

		/**
		 * @return the minAnzahlUnterschiedlicherModelle
		 */
		public Integer getMinAnzahlUnterschiedlicherModelle() {
			return minAnzahlUnterschiedlicherModelle;
		}

		/**
		 * @return the aktuelleUnterschiedlicherModelle
		 */
		public Integer getAktuelleUnterschiedlicherModelle() {
			return aktuelleUnterschiedlicherModelle;
		}
	}

	/*
	protected BCcReportArchivEO createReportArchiv(
			Long aDocId,
			BCnReportTyp aReportTyp,
			Date aDatenstand,
			long aDauer,
			Integer aJahr,
			BCiConfirmTemporalDocumentCommand aTemporalDocHandlingCommand) {

		final String JAHR_PREFIX = "Jahr:";
		BCnBenutzerRolle rolle = getSessionBenutzer().getCurrentBenutzerRole();

		BCiReportArchivDAO reportArchivDAO = getDaoManager().getReportArchivDAO();
		BCiBenutzerDAO benutzerDao = getDaoManager().getBenutzerDAO();

		BCcRolleEO rolleEO = benutzerDao.getBenutzerRolle(rolle);
		BCcReportTypEO reportArchivTypEO = reportArchivDAO.getReportTyp(aReportTyp);

		BCcReportArchivEO reportArchivEO = new BCcReportArchivEO();
		reportArchivEO.setDokument(aTemporalDocHandlingCommand.getConfirmedTemporalDocument(aDocId, true));
		reportArchivEO.setReportTyp(reportArchivTypEO);
		reportArchivEO.setBenutzerRolle(rolleEO);
		reportArchivEO.setBemerkung(null);
		reportArchivEO.setDauer(BigInteger.valueOf(aDauer));
		reportArchivEO.setDatenstandDatum(aDatenstand);
		reportArchivEO.setParameter(String.valueOf(aJahr));
		reportArchivEO.setParameterBeschreibung(JAHR_PREFIX + aJahr);
		return reportArchivDAO.insertReportArchiv(reportArchivEO);
	}
	*/

	private List<BCiTimeLineOTO> createTimeLineOTOList(final Date aCalculationDate) {
		BCigdTimeLineOTO timeLineOTO = new BCcgdTimeLineOTO();
		timeLineOTO.setDate(BCsHMDDateUtils.getDateEndOfDay(aCalculationDate));
		/* NPTASK ladislav.nagy 21.05.2020 17:23  Is it used anywhere? It seems PL builds TimeLine label by itself.
		 *   There was used here "Time line"  before refactoring. */
		timeLineOTO.setText((new SimpleDateFormat("dd.MM.yyyy")).format(aCalculationDate));
		return Arrays.asList(timeLineOTO);
	}

	// NEW REFACTOING METHODS RESOLVING DATA FOR PLANER DEATIL (View UC)
	private BCiGroupDataOTO createEmptySchedulerPlanerGroup(String aName, int aInitialResourceCapacity) {
		BCigdGroupDataOTO result = new BCcgdGroupDataOTO();
		result.setName(aName);
		result.setResources(new ArrayList<BCiResourceOTO>(aInitialResourceCapacity));
		return result;
	}

	private BCiEventOTO createEventWithEmptyTitle(BCnPlanerEventColor aPlanerEventColor, Date aStartDate, Date aEndDate) {
		BCigdEventOTO result = new BCcgdEventOTO();
		/* NPTASK ladislav.nagy 24.05.2020 0:44  Discuss with Martin why we have in library ColorText instead of enum here. */
		result.setColor(aPlanerEventColor.getColorText());
		result.setStartDate(aStartDate);
		result.setEndDate(aEndDate);
		result.setTitle("");
		return result;
	}

	/* LPTASK ladislav.nagy 25.05.2020 22:46  Think about changing of the method - addIntoExisting list instead of returning of a new list.
	 *   The reason is because all callers anyway call addAll. */
	private List<BCiEventOTO> createEventListWithEmptyTitlesAccordingToTheLastDarkDay(
			BCnPlanerEventTyp aPlanerEventTyp,
			Date aStartDate,
			Date aEndDate,
			Date aLastPossibleDarkDay) {

		List<BCiEventOTO> result = new ArrayList<>(1);

		switch (aPlanerEventTyp) {
		case GUELTIG:
		case UNGUELTIG:
			// Gueltig and Ungueltig can be split in dark and light parts
			BCnPlanerEventColor darkColor = (aPlanerEventTyp == BCnPlanerEventTyp.GUELTIG)
					? BCnPlanerEventColor.DARK_GREEN
					: BCnPlanerEventColor.DARK_RED;
			BCnPlanerEventColor lightColor = (aPlanerEventTyp == BCnPlanerEventTyp.GUELTIG)
					? BCnPlanerEventColor.LIGHT_GREEN
					: BCnPlanerEventColor.LIGHT_RED;

			if (aLastPossibleDarkDay.compareTo(aEndDate) >= 0) {
				result.add(createEventWithEmptyTitle(darkColor, aStartDate, BCsHMDDateUtils.getDateEndOfDay(aEndDate)));
			}
			else if (aLastPossibleDarkDay.compareTo(aStartDate) < 0) {
				result.add(createEventWithEmptyTitle(lightColor, aStartDate, BCsHMDDateUtils.getDateEndOfDay(aEndDate)));
			}
			else {
				result.add(createEventWithEmptyTitle(darkColor, aStartDate, BCsHMDDateUtils.getDateEndOfDay(aLastPossibleDarkDay)));
				result.add(createEventWithEmptyTitle(
						lightColor,
						BCsHMDDateUtils.addDays(aLastPossibleDarkDay, 1),
						BCsHMDDateUtils.getDateEndOfDay(aEndDate)));
			}
			break;
		case KARENZZEIT:
			result.add(createEventWithEmptyTitle(BCnPlanerEventColor.GREY, aStartDate, BCsHMDDateUtils.getDateEndOfDay(aEndDate)));
			break;
		case AUSNAHMEGENEHMIGUNG:
			result.add(createEventWithEmptyTitle(BCnPlanerEventColor.ORANGE, aStartDate, BCsHMDDateUtils.getDateEndOfDay(aEndDate)));
			break;
		case TEST_STOP:
			result.add(createEventWithEmptyTitle(BCnPlanerEventColor.WHITE, aStartDate, BCsHMDDateUtils.getDateEndOfDay(aEndDate)));
			break;
		default:
			throw new IllegalStateException("Unsupported BCnPlanerEventTyp at calculation of visible events for PL.");
		}
		return result;
	}

	private List<BCiEventOTO> createEventListWithEmptyTitlesAccordingToTheLastDarkDay(
			BCiPlanerEventOTO aSourceEvent,
			Date aLastPossibleDarkDay) {
		return createEventListWithEmptyTitlesAccordingToTheLastDarkDay(
				aSourceEvent.getPlanerEventTyp(),
				aSourceEvent.getDatumVon(),
				aSourceEvent.getDatumBis(),
				aLastPossibleDarkDay);
	}

	/* HPTASK ladislav.nagy 25.05.2020 21:13  Check the following method, it was just copied from BCcPlanerToHelper here to be able to compile a test version. */

	/**
	 * Fill Stichtag gmessung event
	 *
	 * @param aStichtag stichtag date
	 * @param aName name
	 * @param aDateFrom date from
	 * @param aDateTill date till
	 * @param aColor color
	 * @return BciEventOTO
	 */
	private BCiEventOTO fillStichtagmessungEvent(Date aStichtag, String aName, Date aDateFrom, Date aDateTill, String aColor) {
		BCigdPlanerStichtagmessungEventOTO event = new BCcgdPlanerStichtagmessungEventOTO();
		event.setStichtag(aStichtag);
		event.setColor(aColor);
		event.setStartDate(aDateFrom);
		event.setEndDate(aDateTill);
		event.setTitle(aName);
		return event;
	}

	/* HPTASK ladislav.nagy 25.05.2020 21:17 Check the following method, it was just copied from BCcPlanerToHelper here to be able to compile a test version. */

	/**
	 * Fill stichtag messung with ausnahmegenehmigung Event
	 *
	 * @param aStichtag date
	 * @param aIdAusnahmegenehmigung id Ausnahmegenehmigung
	 * @param aName name
	 * @param aDateFrom date from
	 * @param aDateTill date till
	 * @param aColor color
	 * @return BCiEventOTO
	 */
	private BCiEventOTO fillStichtagmessungWithAusnahmegenehmigungEvent(
			Date aStichtag,
			Long aIdAusnahmegenehmigung,
			String aName,
			Date aDateFrom,
			Date aDateTill,
			String aColor) {
		BCigdPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO event = new BCcgdPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO();
		event.setStichtag(aStichtag);
		event.setIdAusnahmegenehmigung(aIdAusnahmegenehmigung);
		event.setColor(aColor);
		event.setStartDate(aDateFrom);
		event.setEndDate(aDateTill);
		event.setTitle(aName);
		return event;
	}

	protected String getStichtagsmessungBonusrelevantTitle() {
		return BCsLocalizator.getText(BCrgHDSMBundle.STICHTAGSMESSUNG__BONUSRELEVANT_);
	}

	/* HPTASK ladislav.nagy 25.05.2020 21:17 Check the following method, the code was just copied here without checking of the content. There are no Stichtage in 2020.
	 *   That is why checking of Stichtage code comes later in the second step. */
	private BCiResourceOTO resolvePlanerUebersichtStichtagmessung(BCiPlanerCache aPlanerCache) {

		List<BCcPlanerStichtagPeriodeErgebnisEO> stichtagPeriodeErgebnis = aPlanerCache.getStichtagPeriodeErgebnis();
		Map<Long, BCiPlanerAusnahmegenehmigungOTO> planerStichtagAusnahmegenehmigungMap = aPlanerCache.geStichtagAusnahmegenehmigungMap();

// Compute bars for Stichtagmessung line
		BCigdResourceOTO resourceOTOStichtagsmessung = new BCcgdResourceOTO();
		resourceOTOStichtagsmessung.setName(getStichtagsmessungBonusrelevantTitle());
		List<BCiEventOTO> eventsStichtagmessung = new ArrayList<>();

		stichtagPeriodeErgebnis.forEach(ergebnis -> {

			if (ergebnis.isSindBasisBedingungenErfuellt()) {
				eventsStichtagmessung.add(fillStichtagmessungEvent(
						ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getStichtagDatum(),
						"",
						BCsCommonUtils.getStartingTimeOfTheDay(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumVon()),
						BCsCommonUtils.getMidNight(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumBis()),
						BCnPlanerEventColor.DARK_GREEN.getColorText()));
			}
			else {

				Long idStichtagPeriode = ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getId();
				BCiPlanerAusnahmegenehmigungOTO planerAusnahmegenehmigung = planerStichtagAusnahmegenehmigungMap.get(idStichtagPeriode);

				if (planerAusnahmegenehmigung == null) {
					eventsStichtagmessung.add(fillStichtagmessungEvent(
							ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getStichtagDatum(),
							"",
							BCsCommonUtils.getStartingTimeOfTheDay(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumVon()),
							BCsCommonUtils.getMidNight(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumBis()),
							BCnPlanerEventColor.DARK_RED.getColorText()));
				}
				else {
					eventsStichtagmessung.add(fillStichtagmessungWithAusnahmegenehmigungEvent(
							ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getStichtagDatum(),
							planerAusnahmegenehmigung.getIdAusnahmegenehmigung(),
							"",
							BCsCommonUtils.getStartingTimeOfTheDay(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumVon()),
							BCsCommonUtils.getMidNight(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumBis()),
							BCnPlanerEventColor.ORANGE.getColorText()));
				}

			}

		});
		resourceOTOStichtagsmessung.setEvents(eventsStichtagmessung);
		return resourceOTOStichtagsmessung;
	}

	private Date getDateWithoutTimeUsingCalendar(Date aDate) {
		Date truncatedDate = DateUtils.truncate(aDate, Calendar.DATE);
		return truncatedDate;
	}

	private BCiResourceOTO resolvePlanerUebersichtMessungInQuartal(
			BCiPlanerCache aPlanerCache,
			BCiPlanerUebersichtResourceOTO aAktuelleMessungGesamt) {

		List<BCcPlanerStichtagPeriodeErgebnisEO> stichtagPeriodeErgebnis = aPlanerCache.getStichtagPeriodeErgebnis();
		Map<Long, BCiPlanerAusnahmegenehmigungOTO> planerStichtagAusnahmegenehmigungMap = aPlanerCache.geStichtagAusnahmegenehmigungMap();

// Compute bars for Stichtagmessung line
		BCigdResourceOTO resourceOTOStichtagsmessung = new BCcgdResourceOTO();
		resourceOTOStichtagsmessung.setName(getStichtagsmessungBonusrelevantTitle());
		List<BCiEventOTO> eventsStichtagmessung = new ArrayList<>();

		Date now = new Date();

		var events = aAktuelleMessungGesamt.getEvents();

		for (BCcPlanerStichtagPeriodeErgebnisEO ergebnis : stichtagPeriodeErgebnis) {
			var von = getDateWithoutTimeUsingCalendar(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumVon());
			var bis = getDateWithoutTimeUsingCalendar(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumBis());

			var darkColors = false;
			if (now.compareTo(bis) > 0) {
				darkColors = true;
			}

			List<BCiEventOTO> eventList = new ArrayList<>();

			var isRed = false;
			for (BCiEventOTO event : events) {

				var evetVon = getDateWithoutTimeUsingCalendar(event.getStartDate());
				var evetBis = getDateWithoutTimeUsingCalendar(event.getEndDate());

				if ((evetVon.compareTo(von) >= 0 && evetVon.compareTo(bis) <= 0)
						|| (evetBis.compareTo(von) >= 0 && evetBis.compareTo(bis) <= 0)
						|| (von.compareTo(evetVon) >= 0 && bis.compareTo(evetBis) <= 0)
				) {
					eventList.add(event);
					if (event.getColor().equals(BCnPlanerEventColor.LIGHT_RED.getName())
					|| event.getColor().equals(BCnPlanerEventColor.DARK_RED.getName())) {
						isRed = true;
						break;
					}
				}
			}

			BCnPlanerEventColor targetColor = null;

			if (darkColors) {

				targetColor = (isRed ? BCnPlanerEventColor.DARK_RED : BCnPlanerEventColor.DARK_GREEN);

			}
			else {

				targetColor = (isRed ? BCnPlanerEventColor.LIGHT_RED : BCnPlanerEventColor.LIGHT_GREEN);

			}

			eventsStichtagmessung.add(fillStichtagmessungEvent(
					ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getStichtagDatum(),
					"",
					BCsCommonUtils.getStartingTimeOfTheDay(von),
					BCsCommonUtils.getMidNight(bis),
					targetColor.getColorText()));

		}
		resourceOTOStichtagsmessung.setEvents(eventsStichtagmessung);
		return resourceOTOStichtagsmessung;
	}

	private BCiPlanerUebersichtResourceOTO resolvePlanerUebersichtAktuelleMessungGesamtResource(
			BCiPlanerCache aPlanerCache,
			Date aLastPossibleDarkDay) {

		BCigdPlanerUebersichtResourceOTO result = new BCcgdPlanerUebersichtResourceOTO();

		/* HPTASK ladislav.nagy 25.05.2020 21:35 Think whether I need a reuse ??? */
		int mindAnzahl = 0;
		int aktAnzahl = 0;
		for (BCiPlanerModellSetCache ms : aPlanerCache.getModellSetCacheList()) {
			if (ms.getModellSetEO().getModelSetAlsHaupt() == null) {
				mindAnzahl += ms.getMinAnzahlAccToStufen().getMinAnzahl();

				BCiPlanerRichtlinieEvaluationDeltaTO summed = ms.findNotConsolidatedRichtlinieEventWithDetailsForADate(aPlanerCache.getCalculationDateWithoutTime()).getSummedEvaluationDeltas();
				aktAnzahl += (summed.getGueltigAnzahl() + summed.getKarenzzeitAnzahl() + summed.getAusnahmegenehmigungAnzahl());
			}
		}
		result.setMindAnzahl(mindAnzahl);
		result.setAktuelleAnzahl(aktAnzahl);

		// There is no MinAnzahlUnterschiedlicherModelle requested on MessungGesamt level. That is why BL does not send any value to PL here.
		result.setMinAnzahlUnterschiedlicherModelle(null);

		// There is no MinAnzahlUnterschiedlicherModelle requested on MessungGesamt level. That is why BL does not send any value to PL here.
		result.setAktuelleAnzahlUnterschiedlicherModelle(null);

		result.setLevel(0);
		result.setIdModellSet(null);
		result.setName("Messung gesamt");

		List<BCiPlanerEventOTO> sourceEventList = aPlanerCache.getConsolidatedGesamtEventList();
		List<BCiEventOTO> targetEventList = new ArrayList<>(sourceEventList.size());
		for (BCiPlanerEventOTO sourceEvent : sourceEventList) {
			targetEventList.addAll(createEventListWithEmptyTitlesAccordingToTheLastDarkDay(sourceEvent, aLastPossibleDarkDay));
		}
		result.setEvents(targetEventList);

		return result;
	}

	private List<BCiResourceOTO> resolvePlanerUebersichtModellSetResourceList(
			BCiPlanerCache aPlanerCache,
			List<BCiPlanerSubTabDataOTO> aModellSetSubTabDataList,
			Date aLastPossibleDarkDay) {

		List<BCiResourceOTO> result = new ArrayList<>(aPlanerCache.getModellSetCacheList().size());
		BCigdPlanerUebersichtResourceOTO modellSetResource = null;

		// Prepare resources for Uebersicht

		for (BCiPlanerSubTabDataOTO msDataForPL : aModellSetSubTabDataList) {

			// All necessary pieces of information (except Events) have already been calculated for the corresponding ModellSet subtab. We do not calculated them again, but reuse the values.
			BCigdPlanerUebersichtResourceOTO resourceOTO = new BCcgdPlanerUebersichtResourceOTO();
			resourceOTO.setLevel(msDataForPL.getLevel());
			resourceOTO.setName(msDataForPL.getName());
			resourceOTO.setMindAnzahl(msDataForPL.getMinAnzahl());
			resourceOTO.setMinAnzahlUnterschiedlicherModelle(msDataForPL.getMinAnzahlUnterschiedlicherModelle());
			resourceOTO.setAktuelleAnzahl(msDataForPL.getAktuelleAnzahl());
			resourceOTO.setAktuelleAnzahlUnterschiedlicherModelle(msDataForPL.getAktuelleAnzahlUnterschiedlicherModelle());
			resourceOTO.setIdModellSet(msDataForPL.getIdModellSet());

			// resolve Events
			BCiPlanerModellSetCache msCache = this.getAbstractPlanerCore().findModellSetCacheWithIdModellSet(
					resourceOTO.getIdModellSet(),
					aPlanerCache.getModellSetCacheList());
			List<BCiPlanerEventOTO> sourceEventList = msCache.getConsolidatedRichtlinieEventList();
			List<BCiEventOTO> targetEventList = new ArrayList<>(sourceEventList.size());

			for (BCiPlanerEventOTO sourceEvent : sourceEventList) {
				targetEventList.addAll(createEventListWithEmptyTitlesAccordingToTheLastDarkDay(sourceEvent, aLastPossibleDarkDay));
			}
			resourceOTO.setEvents(targetEventList);

			result.add(resourceOTO);
		}

		return result;
	}

	private BCiPlanerUebersichtGroupDataOTO resolvePlanerUebersichtGroupData(
			BCiPlanerCache aPlanerCache,
			List<BCiPlanerSubTabDataOTO> aModellSetSubTabDataList,
			Date aLastPossibleDarkDay) {
		BCigdPlanerUebersichtGroupDataOTO result = new BCcgdPlanerUebersichtGroupDataOTO();

		BCiPlanerUebersichtResourceOTO aktuelleMessungGesamt = resolvePlanerUebersichtAktuelleMessungGesamtResource(
				aPlanerCache,
				aLastPossibleDarkDay);

		result.setStichtagsmessung(this.getIsMesungInQuartal() ? resolvePlanerUebersichtMessungInQuartal(aPlanerCache, aktuelleMessungGesamt) :
				resolvePlanerUebersichtStichtagmessung(aPlanerCache));

		result.setAktuelleMessungGesamt(aktuelleMessungGesamt);
		result.setName(BCsLocalizator.getText(BCrgHDSMBundle.UBERSICHT));
		result.setResources(resolvePlanerUebersichtModellSetResourceList(aPlanerCache, aModellSetSubTabDataList, aLastPossibleDarkDay));
		return result;
	}

	private BCiPlanerSubTabDataOTO resolvePlanerUebersichtSubTabData(
			BCiPlanerCache aPlanerCache,
			List<BCiTimeLineOTO> aSharedTimeLineListWithOneTimeLine,
			List<BCiPlanerSubTabDataOTO> aModellSetSubTabDataList,
			Date aLastPossibleDarkDay) {
		BCigdPlanerSubTabDataOTO result = new BCcgdPlanerSubTabDataOTO();
		result.setName(BCsLocalizator.getText(BCrgHDSMBundle.UBERSICHT));
		result.setIdModellSet(null);
		result.setLevel(0);
		/* HPTASK ladislav.nagy 24.05.2020 15:24  IMPLEMENT*/
		result.setMinAnzahl(999); // /* HPTASK Richard Lipka 3/22/2019 2:11 PM  */
		result.setMinAnzahlUnterschiedlicherModelle(null);
		/* HPTASK ladislav.nagy 24.05.2020 15:24  IMPLEMENT*/
		result.setAktuelleAnzahl(888);
		result.setAktuelleAnzahlUnterschiedlicherModelle(null);
		result.setTimeLines(aSharedTimeLineListWithOneTimeLine);

		// There is only one group for Uebersicht (btw. it is the same situation as at ModellSet-Subtabs)
		result.setGroups(Arrays.asList(resolvePlanerUebersichtGroupData(aPlanerCache, aModellSetSubTabDataList, aLastPossibleDarkDay)));

		return result;
	}

	int resolveModellSetLevel(BCiPlanerModellSetCache aPlanerModellSetCache) {
		return aPlanerModellSetCache.getModellSetEO().getIdModellSetAlsHaupt() != null ? 1 : 0;
	}

	private List<BCiPlanerSubTabDataOTO> resolveModellSetsSubTabDataList(
			BCiPlanerCache aPlanerCache,
			List<BCiTimeLineOTO> aSharedTimeLineListWithOneTimeLine,
			Date aLastPossibleDarkDay) {

		List<BCiPlanerSubTabDataOTO> result = new ArrayList<>(aPlanerCache.getModellSetCacheList().size());

		// Variable reused in the loop
		BCiPlanerEventForNotConsolidatedRichtlinieOTO notConsolidatedRichtlinieEvent = null;

		for (BCiPlanerModellSetCache ms : aPlanerCache.getModellSetCacheList()) {

			BCigdPlanerSubTabDataOTO subTabData = new BCcgdPlanerSubTabDataOTO();
			subTabData.setName(ms.getModellSetEO().getName());
			subTabData.setIdModellSet(ms.getModellSetEO().getId());
			subTabData.setMinAnzahl(ms.getMinAnzahlAccToStufen().getMinAnzahl());

			Integer minAnzahlUnterschiedlicherModelle = ms.getMinAnzahlAccToStufen().getMinAnzahlUnterschiedlicherModelle();
			// Decide whether to send to PL minAnzahlUnterschiedlicherModelle and aktuelleAnzahlUnterschiedlicherModelle
			boolean sendAnzahlUnterschiedlicheMocdelleToPl =
					(minAnzahlUnterschiedlicherModelle != null) && (minAnzahlUnterschiedlicherModelle.intValue() > 0);
			subTabData.setMinAnzahlUnterschiedlicherModelle(sendAnzahlUnterschiedlicheMocdelleToPl ? minAnzahlUnterschiedlicherModelle : null);

			notConsolidatedRichtlinieEvent = ms.findNotConsolidatedRichtlinieEventWithDetailsForADate(aPlanerCache.getCalculationDateWithoutTime());
			subTabData.setAktuelleAnzahl(notConsolidatedRichtlinieEvent.getSummedEvaluationDeltas().getGueltigAnzahl()
					+ notConsolidatedRichtlinieEvent.getSummedEvaluationDeltas().getKarenzzeitAnzahl()
					+ notConsolidatedRichtlinieEvent.getSummedEvaluationDeltas().getAusnahmegenehmigungAnzahl());

			Integer aktuelleAnzahlUnterschiedlicherModelle = null;
			if (sendAnzahlUnterschiedlicheMocdelleToPl) {
				aktuelleAnzahlUnterschiedlicherModelle = getAbstractPlanerCore().calculateCountOfUnterschiedlicheModelleFromSummedEvaluationDelta(
						notConsolidatedRichtlinieEvent.getSummedEvaluationDeltas(), true, true);
			}

			subTabData.setAktuelleAnzahlUnterschiedlicherModelle(aktuelleAnzahlUnterschiedlicherModelle);
			subTabData.setLevel(resolveModellSetLevel(ms));

			/* LPTASK ladislav.nagy 23.05.2020 23:15  There was used a structure ModellSet-Groups-Resources where always exactly 1 group is used at this moment.
			 *  Has it sence to support groups? Can we see any case when it could have sence to have more groups under on ModellSet?
			 *  If not we could delete that level that makes the structure more complicated. */
			BCiGroupDataOTO groupData = createEmptySchedulerPlanerGroup(subTabData.getName(), ms.getPlanerItemList().size());
			subTabData.setGroups(Arrays.asList(groupData)); // It is not shown anywhere.
			List<BCiResourceOTO> resourceList = groupData.getResources();

			/* HPTASK ladislav.nagy 23.05.2020 23:27  Do I need to sort it? */
			for (BCiPlanerItemOTO item : ms.getPlanerItemList()) {
				switch (item.getPlanerItemTyp()) {
				case BESTELLUNG:
					BCiPlanerItemBestellungOTO bestItem = (BCiPlanerItemBestellungOTO) item;

					BCigdPlanerModelGrpResourceOTO bestResource = new BCcgdPlanerModelGrpResourceOTO();
					bestResource.setName(bestItem.getModellName());
					bestResource.setIdBestellung(bestItem.getIdBestellung());
					bestResource.setBestellungNummer(bestItem.getBestellungNummer());
					bestResource.setHaendlerNummer(bestItem.getHaendlerNummer());
					bestResource.setFgn(bestItem.getFgn());
					bestResource.setModellBezeichnung(bestItem.getModellBezeichnung());

					// Create up to 1 or 2 green events + 1 grey event
					List<BCiEventOTO> bestEventList = new ArrayList<BCiEventOTO>(1);

					if (bestItem.getDatumVon().compareTo(aLastPossibleDarkDay) > 0) {
						/* LPTASK ladislav.nagy 25.05.2020 22:43  Localise Exception */
						// It should never happen.
						throw new BCxLocalizableException("Unerwarteter Anfang der Bestellungsgültigkeit erst nach dem ausgewerteten Tag.", null);
					}
					bestEventList.addAll(createEventListWithEmptyTitlesAccordingToTheLastDarkDay(
							BCnPlanerEventTyp.GUELTIG,
							bestItem.getDatumVon(),
							bestItem.getDatumBis(),
							aLastPossibleDarkDay));
					bestEventList.addAll(createEventListWithEmptyTitlesAccordingToTheLastDarkDay(BCnPlanerEventTyp.KARENZZEIT,
							BCsHMDDateUtils.addDays(bestItem.getDatumBis(), 1),
							BCsHMDDateUtils.addDays(bestItem.getDatumBis(), aPlanerCache.getKarenzzeitInTagen()),
							aLastPossibleDarkDay));

					bestResource.setEvents(bestEventList);
					resourceList.add(bestResource);

					break;
				case AUSNAHMEGENEHMIGUNG:
					BCiPlanerItemAusnahmegenehmigungOTO agItem = (BCiPlanerItemAusnahmegenehmigungOTO) item;

					BCigdPlanerAusnahmegenehmigungResourceOTO agResource = new BCcgdPlanerAusnahmegenehmigungResourceOTO();
					/* HPTASK ladislav.nagy 24.05.2020 0:04  Why do we send name when it is not shown anywhere? */
					agResource.setName("");
					agResource.setIdAusnahmegenehmigung(agItem.getIdPlanerAusnahmegenehmigung());
					agResource.setBenutzerName(agItem.getBenutzerNameCreatedBy());
					agResource.setDate(agItem.getDateCreatedOn());

					// Create always exactly one Event for Ausnahmegenehmigung
					BCigdPlanerAusnahmegenehmigungEventOTO agEvent = new BCcgdPlanerAusnahmegenehmigungEventOTO();
					agEvent.setIdAusnahmegenehmigung(agItem.getIdPlanerAusnahmegenehmigung());
					/* NPTASK ladislav.nagy 24.05.2020 0:17  Whty BL sends ColorText to PL instead of ENUM ? */
					agEvent.setColor(BCnPlanerEventColor.ORANGE.getColorText());
					agEvent.setStartDate(agItem.getDatumVon());
					agEvent.setEndDate(BCsHMDDateUtils.getDateEndOfDay(agItem.getDatumBis()));
					/* NPTASK ladislav.nagy 24.05.2020 0:20  Why BL sends Title to PL when it is not shown anywhere? */
					agEvent.setTitle("");

					agResource.setEvents(Arrays.asList(agEvent));
					resourceList.add(agResource);
					break;
				default:
					throw new IllegalStateException("Unsupported BCiPlanerItemOTO.getPlanerItemList value."); // it should never happen
				}
			}
			subTabData.setTimeLines(aSharedTimeLineListWithOneTimeLine);

			result.add(subTabData);
		}

		return result;
	}

	protected BCiPlanerDataOTO resolvePlanerDetailDataFromCache(BCiPlanerCache aPlanerCache, BCiPlanerRequestITO aRequest) {

		// We decide about dark or light green/red according to the current date and not according to the CalculationDate
		// If user evaluates a previous year, then dark green/red should end on 31.12. of that year (it is ensured by the way how Calculation day is set)
		// If user evaluates the current year, the dark green/red should end on the tested day (it is ensured by the way how Calculation day is set)
		// If user evaluates the next year (= in the future), the dark green/red should end today
		Date lastPossibleDarkDay = BCsHMDDateUtils.resolveMinDate(
				aPlanerCache.getCalculationDateWithoutTime(),
				BCsHMDDateUtils.getCurrentDateWithoutTime());

		BCigdPlanerDataOTO result = new BCcgdPlanerDataOTO();

		// The time line list instance is share on more places
		List<BCiTimeLineOTO> sharedTimeLineListWithOneTimeLine = createTimeLineOTOList(aPlanerCache.getCalculationDateWithoutTime());

		BCnPermissionLevel permissionLevel = this.getPlanerModifyAusnahmegenehmigungPermissionLevel(
				aRequest.getIdHaendler(),
				aRequest.getJahr(),
				getModellSetGruppeTyp());

		// Set Permissions for Ausnahmegenehmigung action
		BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
		result.setAusnahmegenehmigungCreatePermissionLevel(permissionLevel);
		result.setAusnahmegenehmigungModificationPermissionLevel(permissionLevel);
		result.setAusnahmegenehmigungViewPermissionLevel(planerSecurityResolver.resolvePlanerViewAusnahmegenehmigungPermissionLevel(
				sessionBenutzer));

		// Resolve data for all individual ModellSet-Subtabs
		List<BCiPlanerSubTabDataOTO> modellSetSubTabDataList = resolveModellSetsSubTabDataList(
				aPlanerCache,
				sharedTimeLineListWithOneTimeLine,
				lastPossibleDarkDay);
		result.setSubTabData(modellSetSubTabDataList);

		// Resolve data for Übersicht subtab, Min. Anzahl and Akt. Anzahl are reused from ModellSetSubTabData calculated in the previous step.
		result.setUebersichtSubTabData(resolvePlanerUebersichtSubTabData(
				aPlanerCache,
				sharedTimeLineListWithOneTimeLine,
				modellSetSubTabDataList,
				lastPossibleDarkDay));

		return result;
	}

	protected BCnPermissionLevel getPlanerModifyAusnahmegenehmigungPermissionLevel(
			Long aIdHaendler,
			Integer aJahr,
			BCnModellSetGruppe aModellSetGruppe) {
		Boolean istPoolingAktive = this.getDaoManager().getPlanerDAO().getIstPoolingAktive(getSupportedYear(), this.getModellSetGruppeTyp());

		/* HPTASK ladislav.nagy 15.04.2021 2:46  REMOVE THE FOLLOWING LINE WHEN TYHE POOLING WILL IMPLEMENTED IN PLANNERS */
		istPoolingAktive = false;

		Boolean istIsHauptPoolingOrHauptDealerGroupOrSingleDealer = this.haendlerCore.getIsHauptPoolingOrNotInPoolButHauptDealerGroupOrSingleDealer(
				aIdHaendler,
				getSupportedYear(),
				istPoolingAktive);
		BCnPermissionLevel permissionLevel = planerSecurityResolver.resolvePlanerModifyAusnahmegenehmigungPermissionLevel(
				this.getSessionBenutzer(),
				istIsHauptPoolingOrHauptDealerGroupOrSingleDealer);

		return permissionLevel;
	}
}
