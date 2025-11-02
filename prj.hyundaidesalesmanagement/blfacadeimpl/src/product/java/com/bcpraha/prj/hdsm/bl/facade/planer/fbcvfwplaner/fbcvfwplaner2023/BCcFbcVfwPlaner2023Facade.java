package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.fbcvfwplaner2023;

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
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2023.BCiFbcVfwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCcAbstractFbcVfwPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerResultOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerHaendlerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;

/**
 * <p>
 * Title: {@link BCcFbcVfwPlaner2023Facade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 06.01.2022 11:10
 */

@Service
public class BCcFbcVfwPlaner2023Facade extends BCcAbstractFbcVfwPlanerFacade implements BCiFbcVfwPlaner2023Facade {

	private static final int SUPPORTED_YEAR = 2023;

	@Override
	protected String getStichtagsmessungBonusrelevantTitle()
	{
		return "Messung im Quartal (bonusrelevant)";
	}

	@Override
	protected boolean getIsStichtagmessungSupportedSupported()
	{
		return true;
	}

	@Override
	protected boolean getIsStichtagmessungInAusnahmebedingungDisabled()
	{
		return true;
	}

	@Override
	protected boolean getIsMesungInQuartal()
	{
		return true;
	}

	@Autowired
	private BCiFbcVfwPlaner2023Core fbcVfwPlaner2023Core;

	@Autowired
	private BCcFbcVfwPlaner2023ReportService reportService;

	@Autowired
	private BCiHaendlerCore haendlerCore;

	/* LPTASK ladislav.nagy 19.05.2020 22:14  Think about this construct. */
	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return fbcVfwPlaner2023Core;
	}

	/* LPTASK ladislav.nagy 19.10.2022 10:51  Reduce usage of BCnModellSetGruppe.FBC_VFW. Centralize it in a method and use always the method. */
	@Override
	protected BCnModellSetGruppe getModellSetGruppeTyp() {
		return BCnModellSetGruppe.FBC_VFW;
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
			throw new IllegalStateException(String.format("FbcVfwPlaner2023Facade method called for a different year (%d)", calculationJahr));
		}
		Long requestIdHaendler = aRequest.getIdHaendler();
		Date calculationDate = planerCommons.resolveCalculationDateWithoutTime(calculationJahr);

		/* HPTASK ladislav.nagy 21.05.2020 10:00 Should we really check it so? What about a new dealer that starts tomorrow or a dealer whose NW contract ended yesterday? */
		// Check if data should be evaluated

		//if (haendlerCore.isNeuwagenBussinesCenterVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.VFW))
		var fbc = fbcVfwPlaner2023Core.getVBdFbcVfwPlanerEO(requestIdHaendler);
		if (fbc!=null && fbc.getIstVfwMessung())
		{
			BCiPlanerCache planerCache = fbcVfwPlaner2023Core.getPlanerInputData(calculationJahr, calculationDate, requestIdHaendler);
			return resolvePlanerDetailDataFromCache(planerCache, aRequest);
		}
		else {
			return getNoPlanerDataMessage();
		}
	}

	/* LPTASK ladislav.nagy 04.06.2020 1:21  Check the method later. Similar method also in LW and VFW. */
	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiPlanerAusnahmegenehmigungStichtagmessungOTO getAllowedStichtagmessungForAusnahmegenehmigung(
			Long aIdHaendler, Integer aJahr, Long aIdStichtagmessungToInclude) {

		// No Stichtagmessgung is supported for FBC-VFW-Planer
		throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.ACCESS_DENIES), null);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public Long createFbcVfwPlanerReportSync(Integer aJahr) {
		return createFbcVfwReportDocument(aJahr, null);
	}

	@Override
	@Transactional
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.PLANER_REPORT_GENERATION)
	public String createFbcVfwPlanerReportAsync(Integer aJahr) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((
				BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createFbcVfwReportDocument(
				aJahr,
				aProcessTask));
	}

	/**
	 * Create FBC-VFW planer report document
	 *
	 * @param aJahr jahr for which report should be calculated
	 * @param aProcessTask process task
	 * @return document ID
	 */
	private Long createFbcVfwReportDocument(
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
		Date datenstand = fbcVfwPlaner2023Core.getLastDatenverarbeitungForImportDwhDatenPrgCode();
		reportArchivCore.createReportArchiv(
				docId,
				BCnReportTyp.FBC_VFW_REPORT,
				datenstand,
				dauer,
				aJahr,
				documentCore.getTemporalDocHandlingCommand());
		return docId;
	}

	private BCiPlanerReportOTO getDataForReport(Integer aJahr, Date aCalculationDate) {

		BCcgdPlanerReportOTO reportData = new BCcgdPlanerReportOTO();

		// Datenstand for Report data
		Date reportDatenstand = fbcVfwPlaner2023Core.getLastDatenverarbeitungForImportDwhDatenPrgCode();

		reportData.setJahr(aJahr);
		reportData.setCalculationDate(aCalculationDate);
		reportData.setDatenstand(reportDatenstand);
		reportData.setReportErstellt(new Date());

		List<BCiPlanerHaendlerBasicInfoOTO> haendlerList = haendlerCore.getPlanerHaendlerBasicInfoList(
				aJahr,
				aCalculationDate,
				BCnJvzType.VFW,
				null);
		//.stream().limit(20L).collect(Collectors.toList());

		List<BCiReportHaendlerOTO> reportHaendlerList = new ArrayList<>(haendlerList.size());
		for (BCiPlanerHaendlerBasicInfoOTO haendler : haendlerList) {
			// if not exist BusinessCenter vetrag for haendler not add to report
			if (!haendler.getExistVertragOfTypeBusinessCenter()) {
				continue;
			}

			Long idHaendler = haendler.getIdHaendler();
			BCiPlanerCache inputData = fbcVfwPlaner2023Core.getPlanerInputData(aJahr, aCalculationDate, idHaendler);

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
			// Mindestbestand VFW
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

					int countOfOverMiss = fbcVfwPlaner2023Core.calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
							modelSet, richtLinie, true, true);

					int aAnzahlFehlenderFahrzeuge = countOfOverMiss > -1 ? 0 : abs(countOfOverMiss);

					int countOfOverMissWithoutKarenzzeit = fbcVfwPlaner2023Core.calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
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

			// Mindestbestand VFW
			reportHaendler.setMindestbestand(mindestbestand);

			// Lagerwagen aktuell
			reportHaendler.setLagerwagenAktuelle(vorfuehrwagenAktuelle);

			/* LPTASK ladislav.nagy 22.06.2020 20:21  Do not name the method "*Lw"*/
			// Aktuell gültige VFW (grün)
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

