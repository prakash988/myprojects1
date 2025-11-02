package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnBenachrichtigungEmailModelInfoMessageType;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiEmailBenachrichtigungEmailCore;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerCommons;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2022.BCiFbcVfwPlaner2022Core;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2023.BCiFbcVfwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2023.BCiLwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner.BCiVfwFillialenPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2023.BCiVfwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCcVfwFillialenPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdBenachrichtigungEmailDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdBenachrichtigungEmailHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdBenachrichtigungEmailInfoMessage;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdBenachrichtigungEmailModelSetOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdBenachrichtigungEmailOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdBenachrichtigungEmailRegionOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailModelSetOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailRegionOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerPortletModellSetDetailCarsToBeReplacedItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCcBenachrichtigungEmailService}
 * </p>
 * <p>
 * Description: BCcBenachrichtigungEmailNonTransactionalFacade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.08.2020 13:47
 */
@Service
public class BCcBenachrichtigungEmailService extends BCcCommonFacade implements BCiBenachrichtigungEmailService
		//extends BCcNoTransactionalFacade
{

	@Autowired
	private BCiHaendlerDAO haendlerDAO;

	@Autowired
	private BCiBenutzerDAO benutzerDAO;

	@Autowired
	private BCiHaendlerCore haendlerCore;

	/* NPTASK ladislav.nagy 10.01.2021 13:28  Do not use hard coded year here, but get it dynamically? */
	@Autowired
	private BCiLwPlaner2023Core lwPlaner2023Core;

	@Autowired
	private BCiVfwPlaner2023Core vfwPlaner2023Core;

	@Autowired
	private BCiFbcVfwPlaner2023Core fbcVfwPlaner2023Core;

	@Autowired
	private BCiVfwFillialenPlanerCore vfwFillialenPlanerCore;

	@Autowired
	protected BCiPlanerCommons planerCommons;

	@Autowired
	private BCiEmailBenachrichtigungEmailCore benachrichtigungEmailCore;

	/*
	@Override
	protected BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration) {

		BCigdDatenverarbeitungProgressInfoOTO progressInfo = new BCcgdDatenverarbeitungProgressInfoOTO();
		BCsDatenverarbeitungFacadeHelper.reinitDatenverarbeitungProgressInfoOto(progressInfo);

		aProcessTask.setData(progressInfo);
		aProcessTask.setPhase("Benachrichtigung Email initialized");
		aProcessTask.setProgress(0);

		//progressInfo.setCountOfAllWaitingToProcess(allRecordsToProcess);
		//progressInfo.setIdDatenverarbeitung(sourceDataImporterTransactionalService.createAndSaveDatenverarbeitung(BCnDatenverarbeitungTyp.IMPORT_DWH_DATEN));

		int index = 0;
		int jahr = Calendar.getInstance().get(Calendar.YEAR);

		BCiBenachrichtigungEmailOTO data = getDataForJob();

		try {
			benachrichtigungEmailCore.sendEmails(data);
		}
		catch (Exception ex) {
			throw BCsExceptionFactory.illegalArgumentException("Benachrichtigung email job exception.", ex);
		}

		aProcessTask.setProgress(BCsProcessUtils.PROCESS_COMPLETE_CONST);

		return progressInfo;
	}

	@Override
	protected void checkPermissionToStartDatenverarbeitung() {
	}

	@Override
	protected String getAsyncProcessName() {
		return "Benachrichtigung Email sending";
	}*/

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public void executeJob() {
		try {
			BCiBenachrichtigungEmailOTO data = getDataForJob();

			benachrichtigungEmailCore.sendEmails(data);
		}
		catch (Exception ex) {
			/* HPTASK tomas.vinkler 19.08.2020 12:58   */
			throw BCsExceptionFactory.illegalArgumentException("Benachrichtigung email job exception.", ex);
		}
	}

	private BCiBenachrichtigungEmailOTO getDataForJob() {
		BCcgdBenachrichtigungEmailOTO data = new BCcgdBenachrichtigungEmailOTO();
		data.setRegionList(null);

		// lw
		if (BCsCommonConsts.LW_PLANNER_ENABLED) {
			this.fillDataForHaendler(data, lwPlaner2023Core, BCnJvzType.LW, BCnModellSetGruppe.LW);
		}
		// vfw
		this.fillDataForHaendler(data, vfwPlaner2023Core, BCnJvzType.VFW, BCnModellSetGruppe.VFW);

		if (!BCcVfwFillialenPlanerFacade.DisableFilialenPlanner) {
			//vfw filialen
			this.fillDataForHaendler(data, vfwFillialenPlanerCore, BCnJvzType.VFW, BCnModellSetGruppe.VFW_FILLIALEN);
		}

		// fbcvfw
		/* HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: COMMENT/UNCOMMENT THIS CODE for installing fbcVfw planer to prod enviroment */
		this.fillDataForHaendler(data, fbcVfwPlaner2023Core, BCnJvzType.VFW, BCnModellSetGruppe.FBC_VFW);

		return data;
	}

	private void fillDataForHaendler(
			BCcgdBenachrichtigungEmailOTO data,
			BCiAbstractPlanerCore aPlanerCore,
			BCnJvzType aJvzType,
			BCnModellSetGruppe aModellSetGruppe) {
		//Date calculationDate = BCsHMDDateUtils.getCurrentDateWithoutTime();
		BCnModellSetGruppe modellSetGruppe = aModellSetGruppe;

		Boolean aIsFbcVfw = (modellSetGruppe == BCnModellSetGruppe.FBC_VFW);
		Boolean aIsVfwFilialen = (modellSetGruppe == BCnModellSetGruppe.VFW_FILLIALEN);

		Date calculationDate = planerCommons.getDefaultCalculationDate(modellSetGruppe);
		int jahr = BCsHMDDateUtils.getDatePart(calculationDate, Calendar.YEAR);

		List<Long> haendlerList = null;

		if (aIsFbcVfw) {
			haendlerList = haendlerDAO.getNeuwagenBussinesCenterAktivAndJvzDefinedIdHaendlerList(calculationDate, aJvzType, null);
		}
		else if (aIsVfwFilialen) {
			haendlerList = haendlerDAO.getVfwFilialenIdHaendlerList(null);
		}
		else {
			haendlerList = haendlerDAO.getNeuwagenAktivAndJvzDefinedIdHaendlerList(calculationDate, aJvzType, null);
		}

		for (Long idHaendler : haendlerList) {
			this.processHaendlers(data, aPlanerCore, aJvzType, aIsFbcVfw, calculationDate, idHaendler, jahr, modellSetGruppe, false, null);

			if (aIsVfwFilialen) {
				var fillialenHaendlerList = haendlerDAO.getVfwFilialenIdHaendlerFilialenList(idHaendler);
				if (fillialenHaendlerList != null && fillialenHaendlerList.stream().count() > 0) {
					for (Long idHaendlerFilliale : fillialenHaendlerList) {
						this.processHaendlers(
								data,
								aPlanerCore,
								aJvzType,
								aIsFbcVfw,
								calculationDate,
								idHaendlerFilliale,
								jahr,
								modellSetGruppe,
								true,
								idHaendler);
					}
				}
			}
		}
	}

	private void processHaendlers(
			BCcgdBenachrichtigungEmailOTO data,
			BCiAbstractPlanerCore aPlanerCore,
			BCnJvzType aJvzType,
			boolean aIsFbcVfw,
			Date calculationDate,
			Long idHaendler,
			int jahr,
			BCnModellSetGruppe modellSetGruppe,
			boolean aIsFiliale,
			Long aIdHauptHaendler) {

		var isVertrag = (BCnJvzType.VFW.equals(aJvzType) && aIsFbcVfw)
				? haendlerCore.isNeuwagenBussinesCenterVertragOfMainHaendlerAktivAndJvzDefined(idHaendler, calculationDate, BCnJvzType.VFW)
				: haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(idHaendler, calculationDate, BCnJvzType.LW);

		// Check if data should be evaluated
		if (isVertrag) {
			BCiPlanerCache planerCache = aPlanerCore.getPlanerInputData(jahr, calculationDate, idHaendler);
			BCiPortletDataOTO portletDataOTO = planerCommons.resolvePortletDataFromCache(planerCache, aPlanerCore);

			for (BCiPlanerPortletModellSetDetailOTO modelSet : portletDataOTO.getResources()) {
//					// fahrzeug fehlt
//					if (modelSet.getCount() != null &&  modelSet.getCount() < 0) {
//						BCcgdBenachrichtigungEmailInfoMessage message = new BCcgdBenachrichtigungEmailInfoMessage();
//						message.setCount(Math.abs(modelSet.getCount()));
//						message.setBenachrichtigungEmailModelInfoMessageType(BCnBenachrichtigungEmailModelInfoMessageType.FAHRZEUGE_FEHLEN);
//						message.setTagenZumEndeKarenzzeit(0);
//						data = this.addHaendlerInfoMessageIntoResult(data, idHaendler, modelSet, message, aJvzType, jahr);
//					}
//					// fahrzeug ersetzen
				if (!modelSet.getCarsToBeReplacedList().isEmpty()) {
					for (BCiPlanerPortletModellSetDetailCarsToBeReplacedItemOTO detailCarsToBeReplacedItemOTO : modelSet.getCarsToBeReplacedList()) {
						BCcgdBenachrichtigungEmailInfoMessage message = new BCcgdBenachrichtigungEmailInfoMessage();
						message.setBenachrichtigungEmailModelInfoMessageType(detailCarsToBeReplacedItemOTO.getAreCarsMissingAlreadyNow()
								? BCnBenachrichtigungEmailModelInfoMessageType.FAHRZEUGE_FEHLEN
								: BCnBenachrichtigungEmailModelInfoMessageType.FAHRZEUGE_ERSETZEN);
						message.setCount(detailCarsToBeReplacedItemOTO.getCountOfCars());
						message.setTagenZumEndeKarenzzeit(detailCarsToBeReplacedItemOTO.getCountOfDays());
						message.setWarningMessage(detailCarsToBeReplacedItemOTO.getWarningMessage());
						this.addHaendlerInfoMessageIntoResult(
								data,
								idHaendler,
								modelSet,
								message,
								aJvzType,
								jahr,
								modellSetGruppe,
								aIsFiliale,
								aIdHauptHaendler);
					}
				}
			}
		}
	}

	private void addHaendlerInfoMessageIntoResult(
			BCcgdBenachrichtigungEmailOTO data,
			Long aIdHaendler,
			BCiPlanerPortletModellSetDetailOTO aModelSet,
			BCcgdBenachrichtigungEmailInfoMessage message,
			BCnJvzType aJvzType,
			int aJahr,
			BCnModellSetGruppe aModellSetGruppe,
			boolean aIsFiliale,
			Long aIdHauptHaendler) {

		BCcHaendlerEO haendlerEO = haendlerDAO.getHaendler(aIdHaendler);
		BCcDistriktEO distriktEO = haendlerEO.getDistrikt();

		if (distriktEO == null) {
			return;
		}

		BCcRegionEO regionEO = distriktEO.getRegion();

		if (regionEO == null) {
			return;
		}

		if (data.getRegionList() == null) {
			data.setRegionList(new ArrayList<>());
		}

		// REGION //
		Optional<BCiBenachrichtigungEmailRegionOTO> oRegion = data.getRegionList().stream().filter(r -> r.getIdRegion().equals(regionEO.getIdRegion())).findFirst();

		BCcgdBenachrichtigungEmailRegionOTO region = oRegion.isPresent()
				? (BCcgdBenachrichtigungEmailRegionOTO) oRegion.get()
				: new BCcgdBenachrichtigungEmailRegionOTO();

		// add region
		if (!oRegion.isPresent()) {
			region.setIdRegion(regionEO.getIdRegion());
			region.setRegion(regionEO.getName());
			region.setDistriktList(new ArrayList<>());
			region.setRegionEmails(benutzerDAO.getRegionalleiterEmailList(regionEO.getIdRegion()));
			data.getRegionList().add(region);
		}

		// DISTRIKT //
		Optional<BCiBenachrichtigungEmailDistriktOTO> oDistrikt = region.getDistriktList().stream().filter(d -> d.getIdDistrikt().equals(
				distriktEO.getIdDistrikt())).findFirst();
		BCcgdBenachrichtigungEmailDistriktOTO distrikt = oDistrikt.isPresent()
				? (BCcgdBenachrichtigungEmailDistriktOTO) oDistrikt.get()
				: new BCcgdBenachrichtigungEmailDistriktOTO();

		// add distrikt
		if (!oDistrikt.isPresent()) {
			distrikt.setIdDistrikt(distriktEO.getIdDistrikt());
			distrikt.setDistriktCode(distriktEO.getItemCode());
			distrikt.setHaendlerList(new ArrayList<>());
			distrikt.setDistriktEmails(benutzerDAO.getDistriktleiterEmailList(distriktEO.getIdDistrikt()));
			region.getDistriktList().add(distrikt);
		}

		BCcgdBenachrichtigungEmailHaendlerOTO filialeHaendler = null;
		Optional<BCiBenachrichtigungEmailHaendlerOTO> oHaendler = null;
		BCcgdBenachrichtigungEmailHaendlerOTO haendler;

		// HAENDLER //
		if (aIsFiliale) {
			oHaendler = distrikt.getHaendlerList().stream().filter(h -> h.getIdHaendler().equals(
					aIdHauptHaendler)).findFirst();

			filialeHaendler = (BCcgdBenachrichtigungEmailHaendlerOTO) oHaendler.get();

			if (filialeHaendler.getFilialenHaendlerList() == null) {
				filialeHaendler.setFilialenHaendlerList(new ArrayList<>());
			}

			oHaendler = filialeHaendler.getFilialenHaendlerList().stream().filter(h -> h.getIdHaendler().equals(
					aIdHaendler)).findFirst();

			haendler = oHaendler.isPresent()
					? (BCcgdBenachrichtigungEmailHaendlerOTO) oHaendler.get()
					: new BCcgdBenachrichtigungEmailHaendlerOTO();
		}
		else {
			oHaendler = distrikt.getHaendlerList().stream().filter(h -> h.getIdHaendler().equals(
					haendlerEO.getIdHaendler())).findFirst();

			haendler = oHaendler.isPresent()
					? (BCcgdBenachrichtigungEmailHaendlerOTO) oHaendler.get()
					: new BCcgdBenachrichtigungEmailHaendlerOTO();
		}

		// create haendler and add to distrikt
		if (!oHaendler.isPresent()) {
			haendler.setIdHaendler(haendlerEO.getIdHaendler());
			haendler.setHaendlerName(haendlerEO.getName1());
			haendler.setHaendlerNummer(haendlerEO.getNummer());
			haendler.setHaendlerEmails(haendlerCore.getHaendlerEmailRegistrationGruppeEmail(haendlerEO.getIdHaendler(), aJahr));
			haendler.setLwModelSetList(new ArrayList<>());
			haendler.setVfwWModelSetList(new ArrayList<>());
			haendler.setVfwFilialenModelSetList(new ArrayList<>());
			haendler.setFbcVfwModelSetList(new ArrayList<>());
			haendler.setFilialenHaendlerList(null);

			if (aIsFiliale) {
				filialeHaendler.getFilialenHaendlerList().add(haendler);
			}
			else
				distrikt.getHaendlerList().add(haendler);
		}

		// MODEL SET //
		List<BCiBenachrichtigungEmailModelSetOTO> modelSetList = null;

		if (aModellSetGruppe == BCnModellSetGruppe.LW)
			modelSetList = haendler.getLwModelSetList();
		else if (aModellSetGruppe == BCnModellSetGruppe.VFW)
			modelSetList = haendler.getVfwWModelSetList();
		else if (aModellSetGruppe == BCnModellSetGruppe.VFW_FILLIALEN)
			modelSetList = haendler.getVfwFilialenModelSetList();
		else if (aModellSetGruppe == BCnModellSetGruppe.FBC_VFW)
			modelSetList = haendler.getFbcVfwModelSetList();

		Optional<BCiBenachrichtigungEmailModelSetOTO> oModelSet = modelSetList.stream().filter(m -> m.getIdModellSet().equals(aModelSet.getModellSetId())).findFirst();

		BCcgdBenachrichtigungEmailModelSetOTO modelSet = oModelSet.isPresent()
				? (BCcgdBenachrichtigungEmailModelSetOTO) oModelSet.get()
				: new BCcgdBenachrichtigungEmailModelSetOTO();

		// create modelSet and add to modelSetList
		if (!oModelSet.isPresent()) {
			modelSet.setIdModellSet(aModelSet.getModellSetId());
			modelSet.setModellSetName(aModelSet.getModellSetName());
			modelSet.setIdModellSetAlsHaupt(aModelSet.getIdModellSetAlsHaupt());
			modelSet.setInfoMessageList(new ArrayList<>());
			modelSetList.add(modelSet);
		}
		// add message
		modelSet.getInfoMessageList().add(message);
	}
}