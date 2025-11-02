package com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner;

import static java.lang.Math.abs;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner.BCiVfwFillialenPlanerCore;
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
 * Title: {@link BCcVfwFillialenPlanerFacade}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 15:42
 */
@Service
public class BCcVfwFillialenPlanerFacade extends BCcAbstractVfwFillialenPlanerFacade implements BCiVfwFillialenPlanerFacade {
	private static final int SUPPORTED_YEAR = 2022;

	public static boolean DisableFilialenPlanner = true;

	@Autowired
	private BCiVfwFillialenPlanerCore vfwFillialenPlanerCore;

	@Autowired
	public BCcVfwFillialenPlanerReportService reportService;

	/* LPTASK ladislav.nagy 19.05.2020 22:14  Think about this construct. */
	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return vfwFillialenPlanerCore;
	}

	@Override
	protected BCnModellSetGruppe getModellSetGruppeTyp() {
		return BCnModellSetGruppe.VFW_FILLIALEN;
	}

	@Override
	protected int getSupportedYear() {
		return SUPPORTED_YEAR;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiPlanerResultOTO getPlanerData(@Valid @ValidTO BCiPlanerRequestITO aRequest) {

		Integer calculationJahr = aRequest.getJahr();
		if (calculationJahr != SUPPORTED_YEAR) {
			throw new IllegalStateException(String.format("VfwFillialenPlanerFacade method called for a different year (%d)", calculationJahr));
		}
		Long requestIdHaendler = aRequest.getIdHaendler();
		Date calculationDate = planerCommons.resolveCalculationDateWithoutTime(calculationJahr);

		/* HPTASK ladislav.nagy 21.05.2020 10:00 Should we really check it so? What about a new dealer that starts tomorrow or a dealer whose NW contract ended yesterday? */
		// Check if data should be evaluated
		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.VFW)) {
			BCiPlanerCache planerCache = vfwFillialenPlanerCore.getPlanerInputData(calculationJahr, calculationDate, requestIdHaendler);
			return resolvePlanerDetailDataFromCache(planerCache, aRequest);
		}
		else {
			return getNoPlanerDataMessage();
		}

//   OLD CODE BEFORE REFACTORING - TO BE DELETED
//
//		Integer requestJahr = aRequest.getJahr();
//		Long requestIdHaendler = aRequest.getIdHaendler();
//
//		// Check if data should be evaluated
//		Date calculationDate = planerCommons.resolveCalculationDateWithTime(requestJahr);
//		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.VFW)) {
//			BCiPlanerCache inputData = vfwPlaner2020Core.getPlanerInputData(requestJahr, calculationDate, requestIdHaendler);
//
//			// "Aktuelle messung gesamt" is special line only on Uebersicht tab
//			/* HPTASK ladislav.nagy 02.04.2020 11:06  je v predkovy, lze pouzit vfwPlaner2020Core misto lwPlaner2020Core. */
//			List<BCiEventOTO> aktuelleGesamt = vfwPlaner2020Core.getDataForGesamt(
//					requestJahr,
//					calculationDate,
//					inputData.getObsoletePlanerSubTabData(),
//					inputData.getObsoleteAktuelleMessungMinAnzahl());
//			BCigdPlanerUebersichtResourceOTO aktuelleGesamtOTO = lwPlanerTOHelper.fillAktuelleMessungGesamt(
//					aktuelleGesamt,
//					BCsLocalizator.getText(BCrgHDSMBundle.MESSUNG_GESAMT),
//					inputData.getObsoleteAktuelleMessungMinAnzahl(),
//					inputData.getObsoleteAktuelleMessungAktuelleAnzahl());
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
//
//			/* NPTASK ladislav.nagy 02.04.2020 1:34 Calling of LW-Planer 2019 ? */
//			return lwPlanerTOHelper.fillLwFullSchedulerData2019(
//					new BCcgdPlanerDataOTO(),
//					calculationDate,
//					inputData.getObsoletePlanerSubTabData(),
//					aktuelleGesamtOTO,
//					inputData.getStichtagPeriodeErgebnis(),
//					inputData.geStichtagAusnahmegenehmigungMap(),
//					ausnahmegenehmigungCreatePermissionLevel,
//					ausnahmegenehmigungModificationPermissionLevel,
//					ausnahmegenehmigungViewPermissionLevel);
//		}
//		else {
//			return getNoPlanerDataMessage();
//		}
	}

	/* LPTASK ladislav.nagy 04.06.2020 1:21  Check the method later. Similar method also in LW. */
	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiPlanerAusnahmegenehmigungStichtagmessungOTO getAllowedStichtagmessungForAusnahmegenehmigung(
			Long aIdHaendler, Integer aJahr, Long aIdStichtagmessungToInclude) {

		BCnPermissionLevel permissionLevel = getPlanerModifyAusnahmegenehmigungPermissionLevel(
				aIdHaendler,
				this.getSupportedYear(),
				this.getModellSetGruppeTyp());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			//Access denies = Zugriff verweigert
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.ACCESS_DENIES), null);
		}

		BCigdPlanerAusnahmegenehmigungStichtagmessungOTO ausnahmegenehmigungStichtagmessungOTO = new BCcgdPlanerAusnahmegenehmigungStichtagmessungOTO();

		List<BCiPlanerStichtagmessungOTO> allowedStichtagPeriods = computeAllowedStichtagPeriodListForAusnahmegenehmigung(
				BCnModellSetGruppe.VFW_FILLIALEN,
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
	public Long createVfwFillialenPlanerReportSync(Integer aJahr) {
		return createVfwFillialenReportDocument(aJahr, null);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public String createVfwFillialenPlanerReportAsync(Integer aJahr) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createVfwFillialenReportDocument(
				aJahr,
				aProcessTask));
	}

	/**
	 * Create VFW_FILLIALEN planer report document
	 *
	 * @param aJahr jahr for which report should be calculated
	 * @param aProcessTask process task
	 * @return document ID
	 */
	private Long createVfwFillialenReportDocument(
			Integer aJahr,
			BCcProcessTask<Long> aProcessTask) {
		long startTime = System.currentTimeMillis();
		Date calculationDate = planerCommons.resolveCalculationDateWithoutTime(aJahr);
		/*
		Long docId = getDataReportExecutor().generateReport(
				vfwPlanerReportService,
				aProcessTask,
				() -> vfwPlaner2020Core.calculateVfwReportData(aJahr, calculationDate));*/

		Long docId = getDataReportExecutor().generateReport(
				reportService,
				aProcessTask,
				() -> getDataForReport(aJahr, calculationDate));

		long dauer = System.currentTimeMillis() - startTime;

		// Datenstand (last import end datum) for Report data
		Date datenstand = vfwFillialenPlanerCore.getLastDatenverarbeitungForImportDwhDatenPrgCode();
		reportArchivCore.createReportArchiv(
				docId,
				BCnReportTyp.VFW_FILLIALEN_REPORT,
				datenstand,
				dauer,
				aJahr,
				documentCore.getTemporalDocHandlingCommand());
		return docId;
	}

	private BCiPlanerReportOTO getDataForReport(Integer aJahr, Date aCalculationDate) {

		BCcgdPlanerReportOTO reportData = new BCcgdPlanerReportOTO();

		// Datenstand for Report data
		Date reportDatenstand = vfwFillialenPlanerCore.getLastDatenverarbeitungForImportDwhDatenPrgCode();

		reportData.setJahr(aJahr);
		reportData.setCalculationDate(aCalculationDate);
		reportData.setDatenstand(reportDatenstand);
		reportData.setReportErstellt(new Date());

		List<BCiPlanerHaendlerBasicInfoOTO> haendlerList = haendlerCore.getPlanerHaendlerBasicInfoList(
				aJahr,
				aCalculationDate,
				BCnJvzType.VFW,
				null);
		//.stream().limit(1L).collect(Collectors.toList());

		List<BCiReportHaendlerOTO> reportHaendlerList = new ArrayList<>(haendlerList.size());
		for (BCiPlanerHaendlerBasicInfoOTO haendler : haendlerList) {
			Long idHaendler = haendler.getIdHaendler();
			BCiPlanerCache inputData = vfwFillialenPlanerCore.getPlanerInputData(aJahr, aCalculationDate, idHaendler);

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

			//haupt Haendler
			var hauptHaendler = inputData.getHauptHaendlerEO();
			reportHaendler.setHauptHaendlerNummer(hauptHaendler != null ? hauptHaendler.getNummer() : "");
			reportHaendler.setHauptHaendlerName(
					hauptHaendler != null ? (hauptHaendler.getName1() + " " + hauptHaendler.getName2() + " " + hauptHaendler.getName3()).trim() : "");

			// Mindestbestand VFW_FILLIALEN
			Integer mindestbestand = null;
			List<BCiHaendlerReportStateOTO> vorfuehrwagenAktuelle = new ArrayList<>();
			int aktuellGewerteteVfw = 0;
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

					int countOfOverMiss = vfwFillialenPlanerCore.calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
							modelSet, richtLinie, true, true);

					int aAnzahlFehlenderFahrzeuge = countOfOverMiss > -1 ? 0 : abs(countOfOverMiss);

					int countOfOverMissWithoutKarenzzeit = vfwFillialenPlanerCore.calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
							modelSet, richtLinie, false, true);

					int countOfOverMissWithoutKarenzzeitAbs = countOfOverMissWithoutKarenzzeit > -1 ? 0 : abs(countOfOverMissWithoutKarenzzeit);

					int aZusaetzlichZuErsetzen = countOfOverMissWithoutKarenzzeitAbs - aAnzahlFehlenderFahrzeuge;

					//Anzahl fehlender Fahrzeuge
					modelSetResult.setAnzahlFehlenderFahrzeuge(aAnzahlFehlenderFahrzeuge);
					//Zusätzlich zu ersetzen (Karenzzeit läuft)
					modelSetResult.setZusaetzlichZuErsetzen(aZusaetzlichZuErsetzen);

					vorfuehrwagenAktuelle.add(modelSetResult);

					if (modelSet.getModellSetEO().getIdModellSetAlsHaupt() == null) {
						aktuellGewerteteVfw = aktuellGewerteteVfw + richtLinie.getSummedEvaluationDeltas().getGueltigAnzahl();
						anzahlFehlenderFahrzeugeMain = anzahlFehlenderFahrzeugeMain + aAnzahlFehlenderFahrzeuge;
						ausnahmegenehmigungenInsgesamt =
								ausnahmegenehmigungenInsgesamt + richtLinie.getSummedEvaluationDeltas().getAusnahmegenehmigungAnzahl();
					}
					else {
						anzahlFehlenderFahrzeugeSub = anzahlFehlenderFahrzeugeSub + aAnzahlFehlenderFahrzeuge;
					}
				}
			}

			// Mindestbestand VFW_FILLIALEN
			reportHaendler.setMindestbestand(mindestbestand);

			// Lagerwagen aktuell
			reportHaendler.setLagerwagenAktuelle(vorfuehrwagenAktuelle);

			/* LPTASK ladislav.nagy 22.06.2020 20:21  Do not name the method "*Lw"*/
			// Aktuell gültige VFW_FILLIALEN (grün)
			reportHaendler.setAktuellGewerteteLw(aktuellGewerteteVfw);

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

}
