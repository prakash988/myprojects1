
package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2020;

import static java.lang.Math.abs;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.security.auth.login.LoginException;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Core;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.BCcAbstractLwPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerResultOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;

/**
 * <p>
 * Title: {@link BCcAbstractPlanerFacade}
 * </p>
 * <p>
 * Description: Haendler facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 2/1/19 3:36 PM
 */
@Service
public class BCcLwPlaner2020Facade extends BCcAbstractLwPlanerFacade implements BCiLwPlaner2020Facade {

	private static final int SUPPORTED_YEAR = 2020;

	@Autowired
	private BCiHaendlerCore haendlerCore;

	@Autowired
	private BCiLwPlaner2020Core lwPlaner2020Core;

	@Autowired
	private BCcLwPlaner2020ReportService reportService;

	/* LPTASK ladislav.nagy 19.05.2020 22:14  Think about this construct. */
	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return lwPlaner2020Core;
	}

	@Override
	protected BCnModellSetGruppe getModellSetGruppeTyp() { return BCnModellSetGruppe.LW; }

	@Override
	protected int getSupportedYear() {return SUPPORTED_YEAR; }

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiPlanerResultOTO getPlanerData(@Valid @ValidTO BCiPlanerRequestITO aRequest) {

		Integer calculationJahr = aRequest.getJahr();
		if (calculationJahr != 2020) {
			throw new IllegalStateException(String.format("LwPlaner2020Facade method called for a different year (%d)", calculationJahr));
		}
		Long requestIdHaendler = aRequest.getIdHaendler();
		Date calculationDate = planerCommons.resolveCalculationDateWithoutTime(calculationJahr);

		/* HPTASK ladislav.nagy 21.05.2020 10:00 Should we really check it so? What about a new dealer that starts tomorrow or a dealer whose NW contract ended yesterday? */
		// Check if data should be evaluated
		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.LW)) {
			BCiPlanerCache planerCache = lwPlaner2020Core.getPlanerInputData(calculationJahr, calculationDate, requestIdHaendler);
			return resolvePlanerDetailDataFromCache(planerCache, aRequest);
		}
		else {
			return getNoPlanerDataMessage();
		}
	}

//// Cely nasledujici kod byl pridan pri refactoringu
////			List<List<BCiPlanerEventOTO>> modellSetRichtlinieList = new ArrayList<>();
////			for (BCiPlanerModellSetCache c : inputData.getModellSetCacheList()) {
////				modellSetRichtlinieList.add(this.lwPlaner2020Core.resolveModellSetRichtlinie(inputData, c));   v resolveModellSetRichtlinie aplikovat vice intervalui a gumovani
////						inputData jako parametr kvuli HDL-Vetraege
////			}
////
////			List<BCiPlanerEventOTO> messungGesamtEventList = this.lwPlaner2020Core.resolveMessungGesamt(modellSetRichtlinieList);
////			List<BCiEventOTO> messungGesamt = calculateColors(); ... metoda docasne zde, casem kod do fillLwFullSchedulerData2019
////
////			// ----------------------------
////			// ----------Stary kod
//
//			// "Messung gesamt" is special line only on Uebersicht tab
//			List<BCiEventOTO> messungGesamt = lwPlaner2020Core.getDataForGesamt(
//					calculationJahr,
//					calculationDate,
//					inputData.getPlanerSubTabData(),
//					inputData.getAktuelleMessungMinAnzahl());
//			BCigdPlanerUebersichtResourceOTO aktuelleGesamtOTO = lwPlanerTOHelper.fillAktuelleMessungGesamt(
//					messungGesamt,
//					BCsLocalizator.getText(BCrgHDSMBundle.MESSUNG_GESAMT),
//					inputData.getAktuelleMessungMinAnzahl(),
//					inputData.getAktuelleMessungAktuelleAnzahl());
//			aktuelleGesamtOTO.setLevel(0);
//
//			// Get session Benutzer
//			BCiSessionBenutzer sessionBenutzer = getSessionBenutzer();
//			BCnPermissionLevel ausnahmegenehmigungCreatePermissionLevel = planerSecurityResolver.resolvePlanerModifyAusnahmegenehmigungPermissionLevel(
//					sessionBenutzer);
//			BCnPermissionLevel ausnahmegenehmigungModificationPermissionLevel = planerSecurityResolver.resolvePlanerModifyAusnahmegenehmigungPermissionLevel(
//					sessionBenutzer);
//			BCnPermissionLevel ausnahmegenehmigungViewPermissionLevel = planerSecurityResolver.resolvePlanerViewAusnahmegenehmigungPermissionLevel(
//					sessionBenutzer);
//
//			// ----------Stary kod
//			// ----------------------------
//
//			// ZDE MAME KOMPLETNI INFOrmaci o NOVYCH events a nyni z nich vypocteme cilove barvicky
//			// DALSI KROK
//			return lwPlanerTOHelper.fillLwFullSchedulerData2019(
//					new BCcgdPlanerDataOTO(),
//					calculationDate,
//					inputData.getPlanerSubTabData(),
//					aktuelleGesamtOTO,
//					inputData.getStichtagPeriodeErgebnis(),
//					inputData.geStichtagAusnahmegenehmigungMap(),
//					ausnahmegenehmigungCreatePermissionLevel,
//					ausnahmegenehmigungModificationPermissionLevel,
//					ausnahmegenehmigungViewPermissionLevel
//			);
//		}
//		else {
//			return getNoPlanerDataMessage();
//		}
//	}

	/* LPTASK ladislav.nagy 04.06.2020 1:21  Check the method later. Similar method also in VFW. */
	@Override
	@Transactional
	//@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.MODIFY_AUSNAHMEGENEHMIGUNG)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiPlanerAusnahmegenehmigungStichtagmessungOTO getAllowedStichtagmessungForAusnahmegenehmigung(
			Long aIdHaendler, Integer aJahr, Long aIdStichtagmessungToInclude) {

		BCnPermissionLevel permissionLevel = getPlanerModifyAusnahmegenehmigungPermissionLevel(aIdHaendler, this.getSupportedYear(), this.getModellSetGruppeTyp());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel))
		{
			//Access denies = Zugriff verweigert
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.ACCESS_DENIES), null);
		}

		BCigdPlanerAusnahmegenehmigungStichtagmessungOTO ausnahmegenehmigungStichtagmessungOTO = new BCcgdPlanerAusnahmegenehmigungStichtagmessungOTO();

		List<BCiPlanerStichtagmessungOTO> allowedStichtagPeriods = computeAllowedStichtagPeriodListForAusnahmegenehmigung(
				BCnModellSetGruppe.LW,
				aJahr,
				aIdHaendler,
				aIdStichtagmessungToInclude);

		ausnahmegenehmigungStichtagmessungOTO.setDefaultIdStichtagmessung(null);
		ausnahmegenehmigungStichtagmessungOTO.setStichtagmessung(allowedStichtagPeriods);

		return ausnahmegenehmigungStichtagmessungOTO;
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public Long createLwPlanerReportSync(Integer aJahr) {
		return createLwReportDocument(aJahr, null);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public String createLwPlanerReportAsync(Integer aJahr) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createLwReportDocument(
				aJahr,
				aProcessTask));
	}

	private Long createLwReportDocument(
			Integer aJahr,
			BCcProcessTask<Long> aProcessTask) {
		long startTime = System.currentTimeMillis();
		Date calculationDate = planerCommons.resolveCalculationDateWithoutTime(aJahr);
		/*
		Long docId = getDataReportExecutor().generateReport(
				lwPlanerReportService,
				aProcessTask,
				() -> lwPlaner2020Core.calculateLwReportData(aJahr, calculationDate));*/

		Long docId = getDataReportExecutor().generateReport(
				reportService,
				aProcessTask,
				() -> getDataForReport(aJahr, calculationDate));

		long dauer = System.currentTimeMillis() - startTime;

		// Datenstand (last import end datum) for Report data
		Date datenstand = lwPlaner2020Core.getLastDatenverarbeitungForImportDwhDatenPrgCode();
		reportArchivCore.createReportArchiv(
				docId,
				BCnReportTyp.LW_REPORT,
				datenstand,
				dauer,
				aJahr,
				documentCore.getTemporalDocHandlingCommand());
		return docId;
	}

	private BCiPlanerReportOTO getDataForReport(Integer aJahr, Date aCalculationDate) {

		BCcgdPlanerReportOTO reportData = new BCcgdPlanerReportOTO();

		// Datenstand for Report data
		Date reportDatenstand = lwPlaner2020Core.getLastDatenverarbeitungForImportDwhDatenPrgCode();

		reportData.setJahr(aJahr);
		reportData.setCalculationDate(aCalculationDate);
		reportData.setDatenstand(reportDatenstand);
		reportData.setReportErstellt(new Date());

		List<BCiPlanerHaendlerBasicInfoOTO> haendlerList = haendlerCore.getPlanerHaendlerBasicInfoList(
				aJahr,
				aCalculationDate,
				BCnJvzType.LW,
				null);
		//.stream().limit(1L).collect(Collectors.toList());

		List<BCiReportHaendlerOTO> reportHaendlerList = new ArrayList<>(haendlerList.size());
		for (BCiPlanerHaendlerBasicInfoOTO haendler : haendlerList) {
			Long idHaendler = haendler.getIdHaendler();
			BCiPlanerCache inputData = lwPlaner2020Core.getPlanerInputData(aJahr, aCalculationDate, idHaendler);

			BCcgdReportHaendlerOTO reportHaendler = new BCcgdReportHaendlerOTO();

			// haendler info
			reportHaendler.setHaendlerName(haendler.getHaendlerName());
			reportHaendler.setHaendlerNummer(haendler.getHaendlerNummer());
			reportHaendler.setDistrikt(haendler.getDistrikt());
			reportHaendler.setOrt(haendler.getOrt());
			reportHaendler.setHaendlerGruppe(haendler.getHaendlerGruppe());
			reportHaendler.setRegion(haendler.getRegion());
			reportHaendler.setJvz(haendler.getJvz());
			reportHaendler.setJvzEinstufung(haendler.getJvzEinstufung());
			reportHaendler.setExistVertragOfTypeBusinessCenter(haendler.getExistVertragOfTypeBusinessCenter());
			reportHaendler.setHauptHaendlerName(null);
			reportHaendler.setHauptHaendlerNummer(null);

			// Mindestbestand LW
			Integer mindestbestand = null;
			List<BCiHaendlerReportStateOTO> lagerwagenAktuelle = new ArrayList<>();
			int aktuellGewerteteLw = 0;
			int anzahlFehlenderFahrzeugeSub = 0;
			int anzahlFehlenderFahrzeugeMain = 0;
			int ausnahmegenehmigungenInsgesamt = 0;

			if (inputData.getModellSetCacheList() != null) {
				mindestbestand = inputData.getModellSetCacheList().stream()
						.filter(m -> m.getModellSetEO().getIdModellSetAlsHaupt() == null)
						.mapToInt(o -> o.getMinAnzahlAccToStufen().getMinAnzahl()).sum();

				for (BCiPlanerModellSetCache modelSet : inputData.getModellSetCacheList()) {
					BCcgdHaendlerReportStateOTO modelSetResult = new BCcgdHaendlerReportStateOTO();

					BCiPlanerEventForNotConsolidatedRichtlinieOTO richtLinie = modelSet.findNotConsolidatedRichtlinieEventWithDetailsForADate(
							aCalculationDate);

					int countOfOverMiss = lwPlaner2020Core.calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
							modelSet, richtLinie, true, true);

					int aAnzahlFehlenderFahrzeuge = countOfOverMiss > -1 ? 0 : abs(countOfOverMiss);

					int countOfOverMissWithoutKarenzzeit = lwPlaner2020Core.calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
							modelSet, richtLinie, false, true);

					int countOfOverMissWithoutKarenzzeitAbs = countOfOverMissWithoutKarenzzeit > -1 ? 0 : abs(countOfOverMissWithoutKarenzzeit);

					int aZusaetzlichZuErsetzen = countOfOverMissWithoutKarenzzeitAbs - aAnzahlFehlenderFahrzeuge;

					//Anzahl fehlender Fahrzeuge
					modelSetResult.setAnzahlFehlenderFahrzeuge(aAnzahlFehlenderFahrzeuge);
					//Zusätzlich zu ersetzen (Karenzzeit läuft)
					modelSetResult.setZusaetzlichZuErsetzen(aZusaetzlichZuErsetzen);

					lagerwagenAktuelle.add(modelSetResult);

					if (modelSet.getModellSetEO().getIdModellSetAlsHaupt() == null) {
						aktuellGewerteteLw = aktuellGewerteteLw + richtLinie.getSummedEvaluationDeltas().getGueltigAnzahl();
						anzahlFehlenderFahrzeugeMain = anzahlFehlenderFahrzeugeMain + aAnzahlFehlenderFahrzeuge;
						ausnahmegenehmigungenInsgesamt =
								ausnahmegenehmigungenInsgesamt + richtLinie.getSummedEvaluationDeltas().getAusnahmegenehmigungAnzahl();
					}
					else {
						anzahlFehlenderFahrzeugeSub = anzahlFehlenderFahrzeugeSub + aAnzahlFehlenderFahrzeuge;
					}
				}
			}

			// Mindestbestand LW
			reportHaendler.setMindestbestand(mindestbestand);

			// Lagerwagen aktuell
			reportHaendler.setLagerwagenAktuelle(lagerwagenAktuelle);

			// Aktuell gültige LW (grün)
			reportHaendler.setAktuellGewerteteLw(aktuellGewerteteLw);

			// Anzahl fehlender Fahrzeuge (rot)
			int anzahlFehlenderFahrzeugeInGesamt = Math.max(anzahlFehlenderFahrzeugeMain, anzahlFehlenderFahrzeugeSub);
			reportHaendler.setAnzahlFehlenderFahrzeugeInGesamt(anzahlFehlenderFahrzeugeInGesamt);

			// Ausnahmegenehmigungen für akt. Messung (orange)
			reportHaendler.setAusnahmegenehmigungenInsgesamt(ausnahmegenehmigungenInsgesamt);

			reportHaendlerList.add(reportHaendler);
		}

		reportData.setReportHaendlerList(reportHaendlerList);

		return reportData;
	}

	@Override
	protected boolean getIsAsfPlanner() {
		return false;
	}
}
