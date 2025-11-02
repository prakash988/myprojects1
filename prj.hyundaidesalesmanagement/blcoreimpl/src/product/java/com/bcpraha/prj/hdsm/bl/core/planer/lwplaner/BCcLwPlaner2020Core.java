package com.bcpraha.prj.hdsm.bl.core.planer.lwplaner;

import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.getMaxDatum;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.getMidNight;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.getMinDatum;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.getStartingTimeOfTheDay;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.incrementDatumByTagen;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.istDatumInInterval;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;
import com.bcpraha.common.common.scheduler.BCiGroupDataOTO;
import com.bcpraha.common.common.scheduler.BCiResourceOTO;
import com.bcpraha.common.common.scheduler.BCigdGroupDataOTO;
import com.bcpraha.common.util.common.BCcKeyValuePair;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.BCcDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventColor;
import com.bcpraha.prj.hdsm.bl.common.planer.lwplaner.BCnLwPlanerModellSetTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;
import com.bcpraha.prj.hdsm.bl.core.planer.BCcAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCcPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCcPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Core;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerModelGrpResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerModelGrpResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerModelGrpResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportModellSetDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportStichtagDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.lwplaner2020.BCiLwPlaner2020DAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcModellSetLwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcVLwBestellung2020EO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;

/**
 * <p>
 * Title: {@link BCcLwPlaner2020Core}
 * </p>
 * <p>
 * Description: Facade core class responsible for calculating of Sub tab data.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/28/2019 7:59 AM
 */
@Service
public class BCcLwPlaner2020Core extends BCcAbstractLwPlanerCore implements BCiLwPlaner2020Core {

	@Autowired
	private BCiLwPlaner2020DAO lwPlaner2020DAO;

	/* NPTASK ladislav.nagy 04.06.2020 1:45  Vfw2020Core does not contain method - public BCiPlanerSubTabDataOTO getPlanerModellSetDataGesamt. Why? */

	@Deprecated
	@Override
	public BCiPlanerSubTabDataOTO getPlanerModellSetDataGesamt(
			Date aCalculationDate,
			Integer aJahr,
			BCcHaendlerEO aHaendlerEO,
			BCcModellSetEO aModellSetEO,
			List<BCiResourceOTO> aResourceOTOS,
			BCiPlanerMinAnzahlOTO aModellSetMinAnzahl,
			Map<Long, BCiPlanerAktuelleAnzahlOTO> aAktuelleErgebnisPerModellSet) {

		BCigdPlanerSubTabDataOTO subTabData = toHelper.fillSubTabDataHeaderInfo(new BCcgdPlanerSubTabDataOTO(), aCalculationDate, aModellSetEO);
		BCiDatePeriod haendlerVertragPeriod = haendlerCore.getHaendlerVertragPeriod(aHaendlerEO, 1l); // NW-Vertrag
		/* LPTASK ladislav.nagy 04.06.2020 1:39  Improve constant 11 */
		BCiPlanerAktuelleAnzahlOTO aktuelleAnzahlOTO = aAktuelleErgebnisPerModellSet.get(aModellSetEO.getId());

		aResourceOTOS.sort(Comparator.comparing(aResourceOTO -> aResourceOTO.getEvents().get(0).getStartDate()));
		// Add basic info to sub tad data
		subTabData.setTimeLines(toHelper.getTimeLines(EMPTY_STRING, aCalculationDate));
		subTabData.setName(aModellSetEO.getName());
		subTabData.setIdModellSet(aModellSetEO.getId());
		subTabData.setMinAnzahl(aModellSetMinAnzahl.getMinAnzahl());
		subTabData.setAktuelleAnzahl(aktuelleAnzahlOTO.getAktuelleAnzahl());
		subTabData.setLevel(0);

		// For gesamt dont fill this values
		subTabData.setMinAnzahlUnterschiedlicherModelle(null);
		subTabData.setAktuelleAnzahlUnterschiedlicherModelle(null);

		// Get group data
		BCigdGroupDataOTO bciResourceGrp = getGroupDataForResources(
				aJahr,
				aCalculationDate,
				aResourceOTOS,
				aModellSetMinAnzahl,
				aktuelleAnzahlOTO,
				aModellSetEO,
				haendlerVertragPeriod,
				null);

		subTabData.setGroups(Arrays.asList(bciResourceGrp));
		return subTabData;
	}

	// Tato metoda počítá barvičky, ta metoda je obecná volaná z VFW i LW podle parametru Planer Core je obecný pro 2019 i 2020
	@Deprecated
	@Override
	public BCiPlanerModelGrpResourceOTO processBestellung(
			BCnModellSetGruppe aModellSetGruppe, Date aToday, BCiDatePeriod aYearPeriod,
			BCiDatePeriod aHaendlerVertragPeriod, BCcModellSetEO aModellSetEO, BCiPlanerBestellungOTO aBestellung) {

		/*
		HPTASK Stefan Felber 14.05 19:06:00  The same calculation logic is used in BCcLwPlanerCore.isBestellungForToday
		    and BCcVfwPlanerCore.isBestellungForToday. And BCcPlanerAktuelleErgebnisCore.calculateDataForBestellung()
		    HAS TO BE REFACTORED !!!
		 */

		// Object to fill
		BCigdPlanerModelGrpResourceOTO modelGrpResourceOTO = new BCcgdPlanerModelGrpResourceOTO();
		List<BCiEventOTO> eventOTOList = new ArrayList<>();

		// Fill resource with bestellung data
		modelGrpResourceOTO.setFgn(aBestellung.getFgn());
		modelGrpResourceOTO.setBestellungNummer(aBestellung.getBestellungNummer());
		modelGrpResourceOTO.setIdBestellung(aBestellung.getIdBestellung());
		modelGrpResourceOTO.setModellBezeichnung(aBestellung.getModellBezeichnung());
		modelGrpResourceOTO.setName(aBestellung.getModellName());
		modelGrpResourceOTO.setHaendlerNummer(aBestellung.getHaendlerNummer());

		// Datum which store last bar end datum
		Date lastBarEndDatum = null;

		////////////////////////////////
		// DARK GREEN
		////////////////////////////////
		Date zulassungErfassungDatum = null;
		Date fakturaDatum = null;

		Date startDatumDarkGreen;
		Date endDatumDarkGreen;


		if (aModellSetGruppe == BCnModellSetGruppe.LW) {

			startDatumDarkGreen = getMaxDatum(
					aBestellung.getBestellungDatum(),
					aHaendlerVertragPeriod.getBegin()
			);

			if (aBestellung.getZulassungErfassungDatum() != null && aBestellung.getFakturaDatum() != null &&
					aBestellung.getZulassungVerkaufsTypCode().equals(BCiLwPlaner2020DAO.ZULASSUNG_VERKAUFS_TYP_CODE_FOR_VALID_CAR) &&
					aBestellung.getZulassungErfassungDatum().compareTo(lwPlaner2020DAO.getMaxZulassungErfassungDatumForVerkaufsTypCodeA2()) <= 0 &&
					aBestellung.getZulassungErfassungDatum().compareTo(incrementDatumByTagen(
							aBestellung.getFakturaDatum(),
							aBestellung.getModellSetMaxAlterInTagen() - 1)) <= 0) {
				zulassungErfassungDatum =
						aBestellung.getZulassungErfassungDatum() != null ?
								incrementDatumByTagen(
										aBestellung.getZulassungErfassungDatum(),
										-1 + lwPlaner2020DAO.ZULASSUNG_ERFASSUNG_DATUM_ADDITIONAL_DAYS) :
								null;

				fakturaDatum = null;
			}
			else {
				zulassungErfassungDatum =
						aBestellung.getZulassungErfassungDatum() != null ? incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), -1) : null;
				fakturaDatum = aBestellung.getFakturaDatum() != null ? incrementDatumByTagen(
						aBestellung.getFakturaDatum(),
						aBestellung.getModellSetMaxAlterInTagen() - 1) : null;
			}

			endDatumDarkGreen = getMinDatum(
					zulassungErfassungDatum,
					fakturaDatum,
					aHaendlerVertragPeriod.getEnd(),
					aToday,
					aBestellung.getEndkundeZulassungErfassungDatum() != null ? incrementDatumByTagen(
							aBestellung.getEndkundeZulassungErfassungDatum(),
							-1) : null,
					aBestellung.getFakturaStornoDatum() != null ? incrementDatumByTagen(aBestellung.getFakturaStornoDatum(), -1) : null,
					aBestellung.getKfzRuecknahmeDatum() != null ? incrementDatumByTagen(aBestellung.getKfzRuecknahmeDatum(), -1) : null,
					aBestellung.getKundenvertragDatum() != null
							? incrementDatumByTagen(aBestellung.getKundenvertragDatum(), -1)
							: null); // only for 2020
		} else if (aModellSetGruppe == BCnModellSetGruppe.VFW || aModellSetGruppe == BCnModellSetGruppe.FBC_VFW) {

			startDatumDarkGreen = aBestellung.getZulassungErfassungDatum();

			endDatumDarkGreen = getMinDatum(
					incrementDatumByTagen(aBestellung.getEndkundeZulassungErfassungDatum(), -1),
					incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), aBestellung.getVfwMaxHaltedauerInTagen() - 1),
					aHaendlerVertragPeriod.getEnd(),
					aToday
			);
		}
		else {
			throw BCsExceptionFactory.illegalArgumentException("Unsupported ModellSetGruppeTyp.", null);
		}

		if (startDatumDarkGreen != null && endDatumDarkGreen != null && endDatumDarkGreen.getTime() > startDatumDarkGreen.getTime()) {
			eventOTOList.add(toHelper.fillEvent(
					EMPTY_STRING,
					getStartingTimeOfTheDay(startDatumDarkGreen),
					getMidNight(endDatumDarkGreen),
					BCnPlanerEventColor.DARK_GREEN));
			lastBarEndDatum = getMidNight(endDatumDarkGreen);
		}

		////////////////////////////////
		// LIGHT GREEN
		////////////////////////////////

		Date endDatumLightGreen = null;
		Date startDatumLightGreen = null;
		if (aModellSetGruppe == BCnModellSetGruppe.LW) {

			// Test pre-condition
			if (endDatumDarkGreen != null && endDatumDarkGreen.compareTo(aToday) == 0  // Dark green bar ends "Today"
					&& aBestellung.getFakturaStornoDatum() == null                // Faktura-Stornodatum is null
					&& aBestellung.getKfzRuecknahmeDatum() == null                // Rücknahmedatum is null
					&& aBestellung.getKundenvertragDatum() == null)              // Kundenvertrag datum is null   [only for 2020]
			{
				startDatumLightGreen = incrementDatumByTagen(aToday, 1);

				endDatumLightGreen = getMinDatum(
						zulassungErfassungDatum,
						fakturaDatum,
						incrementDatumByTagen(aToday, aBestellung.getModellSetMaxAlterInTagen() - 1),
						aHaendlerVertragPeriod.getEnd()
				);

			}
		} else if (aModellSetGruppe == BCnModellSetGruppe.VFW || aModellSetGruppe == BCnModellSetGruppe.FBC_VFW) {

			if (endDatumDarkGreen != null && endDatumDarkGreen.compareTo(aToday) == 0) {

				startDatumLightGreen = incrementDatumByTagen(aToday, 1);

				endDatumLightGreen = getMinDatum(
						incrementDatumByTagen(aBestellung.getEndkundeZulassungErfassungDatum(), -1),
						incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), aBestellung.getVfwMaxHaltedauerInTagen() - 1),
						aHaendlerVertragPeriod.getEnd()
				);
			}
		}
		else {
			throw BCsExceptionFactory.illegalArgumentException("Unsupported ModellSetGruppeTyp.", null);
		}


		if (endDatumLightGreen != null && startDatumLightGreen != null) {
			eventOTOList.add(toHelper.fillEvent(
					EMPTY_STRING,
					getStartingTimeOfTheDay(startDatumLightGreen),
					getMidNight(endDatumLightGreen),
					BCnPlanerEventColor.LIGHT_GREEN));
			lastBarEndDatum = getMidNight(endDatumLightGreen);
		}

		////////////////////////////////
		// GREY
		////////////////////////////////

		BCiDatePeriod karenzzeitPeriod = computeKarenzzeitPeriod(aModellSetGruppe, aBestellung, lastBarEndDatum, aYearPeriod);
		if (karenzzeitPeriod != null) {
			eventOTOList.add(toHelper.fillEvent(
					EMPTY_STRING,
					karenzzeitPeriod.getBegin(),
					karenzzeitPeriod.getEnd(),
					BCnPlanerEventColor.GREY));
			lastBarEndDatum = karenzzeitPeriod.getEnd();
		}

		// HMDSMS-421 Planers 2020 - Bestellungen in Detail that have no bars in the given year
		// Last check if bars are at least one day in intersection with the year.
		if (startDatumDarkGreen != null && lastBarEndDatum != null && aYearPeriod.getEnd().compareTo(startDatumDarkGreen) >= 0
				&& aYearPeriod.getBegin().compareTo(lastBarEndDatum) <= 0) {
			modelGrpResourceOTO.setEvents(eventOTOList);
		}
		else {
			modelGrpResourceOTO.setEvents(new ArrayList<>());
		}

		return modelGrpResourceOTO;
	}

	@Deprecated
	@Override
	public BCiPlanerErgebnisDataOTO calculatePlanerErgebnis(
			Integer aJahr,
			Date aCalculationDatum,
			List<BCiPlanerBestellungOTO> aBestellungList,
			List<BCcModellSetEO> aModellSets,
			BCcHaendlerEO aHaendlerEO,
			Map<Long, BCiPlanerMinAnzahlOTO> aModellSetsMinAnzahlMap,
			List<BCcPlanerStichtagPeriodeErgebnisEO> aStichtagPeriodErgebnis) {

		final String modelTyp = "S";
		final String gesamtTyp = "G";

		Map<Long, List<Long>> modellSetBestellungMap = new HashMap<>();
		Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> modellSetAusnahmegenehmigungMap = new HashMap<>();
		List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungListForToday = new ArrayList<>();
		Map<Long, BCnBestellungWertungTyp> bestellungWertungMap = new HashMap<>();

		if (aModellSetsMinAnzahlMap == null) { // JVZ is not defined for haendler
			return null;
		}

		BCcDatePeriod yearPeriod = new BCcDatePeriod(
				BCsCommonUtils.getStartOfYear(aJahr),
				BCsCommonUtils.getEndOfYear(aJahr));

		AtomicInteger gesamtPositiveCount = new AtomicInteger();

		Map<Long, BCiPlanerAktuelleAnzahlOTO> actualErgebnisPerModellSet = new HashMap<>();

		BCiDatePeriod haendlerVertragPeriod = haendlerCore.getHaendlerVertragPeriod(aHaendlerEO, 1l);

		// Process Simple "S" modell set
		aModellSets.stream().filter(modellSet -> modelTyp.equals(((BCcModellSetLwEO) modellSet).getTyp())).forEach(aModellSetEO -> {
			List<BCiPlanerBestellungOTO> bCcBestellungEOList = aBestellungList.stream().filter(bs -> aModellSetEO.getId().equals(
					bs.getIdModellSet())).collect(
					Collectors.toList());
			AtomicInteger gueltigBestellungen = new AtomicInteger();              // count of Bestellung in Gueltig state
			AtomicInteger ausnahmegenehmigungBestellungen = new AtomicInteger();  // count of Bestellung simulated via Ausnahmegenehmigung
			Set<String> unterschiedlicherModelle = new HashSet<>();    // used to count different models which are green or in karenzzeit

			List<Long> bestellungForModellSet = new ArrayList<>();
			bCcBestellungEOList.forEach(bestellung -> {
				BCnBestellungWertungTyp bestellungWertung = isBestellungForToday(yearPeriod, bestellung, haendlerVertragPeriod, aCalculationDatum);
				bestellungWertungMap.put(bestellung.getIdBestellung(), bestellungWertung);
				if (BCnBestellungWertungTyp.NONE != bestellungWertung) {
					gueltigBestellungen.getAndIncrement();
					gesamtPositiveCount.incrementAndGet();
					bestellungForModellSet.add(bestellung.getIdBestellung());

					// Collect in set model names, later the size of set is used to see how many different models are in modell set
					unterschiedlicherModelle.add(bestellung.getModellName());
				}
			});

			modellSetBestellungMap.put(aModellSetEO.getId(), bestellungForModellSet);

			List<BCcPlanerAusnahmegenehmigungEO> ausnahmegenehmigungEOList = daoManager.getPlanerDAO().getAusnahmegenehmigungEOList(
					aHaendlerEO.getIdHaendler(),
					aModellSetEO.getId());

			List<BCiPlanerAusnahmegenehmigungOTO> ausnahmegenehmigungEOListForCurrentModellSet = new ArrayList<>();
			ausnahmegenehmigungEOList.forEach(as -> {

				Date von = as.getModellSetDatumVon();
				Date bis = as.getModellSetDatumBis();

				BCiPlanerAusnahmegenehmigungOTO ausnahmegenehmigung = toHelper.fillAusnahmegenehmigung(as);

				if (von != null && bis != null
						&& von.getTime() <= aCalculationDatum.getTime() && aCalculationDatum.getTime() <= bis.getTime()) {
					ausnahmegenehmigungBestellungen.addAndGet(as.getModellSetAnzahlFahrzeuge());
					gesamtPositiveCount.addAndGet(as.getModellSetAnzahlFahrzeuge());

					// Collect in set model names, later the size of set is used to see how many different models are in modell set
					// Using artificial modell set name in case of AG (all AG are representing one unterschiedlicher modelle)
					unterschiedlicherModelle.add(String.valueOf("AG:modellSetID=" + ausnahmegenehmigung.getIdModellSet()));

					modellSetAusnahmegenehmigungListForToday.add(ausnahmegenehmigung);
				}
				ausnahmegenehmigungEOListForCurrentModellSet.add(ausnahmegenehmigung);
			});

			modellSetAusnahmegenehmigungMap.put(aModellSetEO.getId(), ausnahmegenehmigungEOListForCurrentModellSet);

			// Create data for portlet chart
			// Collect aktuelle anzahl for each modell set
			actualErgebnisPerModellSet.put(
					aModellSetEO.getId(),
					toHelper.fillAktuelleAnzahl(
							aModellSetEO,
							gueltigBestellungen.get() + ausnahmegenehmigungBestellungen.get(),
							unterschiedlicherModelle.size()));
		});

		// Process Gesamt "G" modell set
		Optional<BCcModellSetEO> gesamtValue = aModellSets.stream().filter(aModellSet -> gesamtTyp.equals(
				((BCcModellSetLwEO) aModellSet).getTyp())).findFirst();
		if (gesamtValue.isPresent()) {
			BCcModellSetEO gesamtModellSetEO = gesamtValue.get();

			actualErgebnisPerModellSet.put(
					gesamtModellSetEO.getId(),
					toHelper.fillAktuelleAnzahl(
							gesamtModellSetEO,
							gesamtPositiveCount.get(),
							0)); // Currently we dont count unterschiedlicher modeller insgesamt
		}

		// Compute stichtagmessung ergebnis
		AtomicInteger countPositiveStichtagmessung = new AtomicInteger(0);
		AtomicInteger countNegativeStichtagmessung = new AtomicInteger(0);
		AtomicInteger countStichtagAusnahmegenehmigung = new AtomicInteger(0);

		////////////////////////////////////////////////////////////////////////////////////
		// Load all haendler Ausnahmegenehmigungen of Stichtag type for the selected year
		////////////////////////////////////////////////////////////////////////////////////

		List<BCiPlanerAusnahmegenehmigungOTO> stichtagAusnahmegenehmigungList =
				getPlanerAusnahmegenehmigungList(
						aHaendlerEO.getIdHaendler(),
						aJahr,
						getModellSetGruppeTyp(),
						BCnAusnahmegenehmigungType.STICHTAGMESSUNG);
		Map<Long, BCiPlanerAusnahmegenehmigungOTO> stichtagAusnahmegenehmigungMap = new HashMap<>();
		for (BCiPlanerAusnahmegenehmigungOTO stichtagAus : stichtagAusnahmegenehmigungList) {
			stichtagAusnahmegenehmigungMap.put(stichtagAus.getStichtagmessungVon().getIdStichtagmessung(), stichtagAus);
		}

		aStichtagPeriodErgebnis.forEach(ergebnis -> {
			if (ergebnis.isSindBasisBedingungenErfuellt()) {
				countPositiveStichtagmessung.incrementAndGet();
			}
			else {
				Long idPlanerStichtagPeriode = ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getId();
				BCiPlanerAusnahmegenehmigungOTO stichtagAusnahmegenehmigung = stichtagAusnahmegenehmigungMap.get(idPlanerStichtagPeriode);
				if (stichtagAusnahmegenehmigung != null) {
					countStichtagAusnahmegenehmigung.incrementAndGet();
				}
				else {
					countNegativeStichtagmessung.incrementAndGet();
				}
			}
		});

		////////////////////////
		// Fill result
		///////////////////////

		return toHelper.fillPlanerErgebnisDataOTO(
				new BCcgdPlanerErgebnisDataOTO(),
				actualErgebnisPerModellSet,
				countPositiveStichtagmessung.get(),
				countNegativeStichtagmessung.get(),
				countStichtagAusnahmegenehmigung.get(),
				modellSetAusnahmegenehmigungMap,
				modellSetAusnahmegenehmigungListForToday,
				stichtagAusnahmegenehmigungMap,
				modellSetBestellungMap,
				bestellungWertungMap);
	}

	@Deprecated
	@Override
	public BCnBestellungWertungTyp isBestellungForToday(
			BCiDatePeriod aYearPeriod,
			BCiPlanerBestellungOTO aBestellung,
			BCiDatePeriod aHaendlerVertragPeriod,
			Date aCalculationDatum) {
		// Datum which store last bar end datum
		Date lastBarStartDatum;
		Date lastBarEndDatum = null;

		////////////////////////////////
		// DARK GREEN
		////////////////////////////////

		Date startDatumDarkGreen = getMaxDatum(
				aBestellung.getBestellungDatum(),
				aHaendlerVertragPeriod.getBegin()
		);

		Date zulassungErfassungDatum = null;
		Date fakturaDatum = null;

		if (aBestellung.getZulassungErfassungDatum() != null && aBestellung.getFakturaDatum() != null &&
				aBestellung.getZulassungVerkaufsTypCode().equals(BCiLwPlaner2020DAO.ZULASSUNG_VERKAUFS_TYP_CODE_FOR_VALID_CAR) &&
				aBestellung.getZulassungErfassungDatum().compareTo(lwPlaner2020DAO.getMaxZulassungErfassungDatumForVerkaufsTypCodeA2()) <= 0 &&
				aBestellung.getZulassungErfassungDatum().compareTo(incrementDatumByTagen(
						aBestellung.getFakturaDatum(),
						aBestellung.getModellSetMaxAlterInTagen() - 1)) <= 0) {
			zulassungErfassungDatum =
					aBestellung.getZulassungErfassungDatum() != null ?
							incrementDatumByTagen(
									aBestellung.getZulassungErfassungDatum(),
									-1 + lwPlaner2020DAO.ZULASSUNG_ERFASSUNG_DATUM_ADDITIONAL_DAYS) :
							null;

			fakturaDatum = null;
		}
		else {
			zulassungErfassungDatum =
					aBestellung.getZulassungErfassungDatum() != null ? incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), -1) : null;
			fakturaDatum = aBestellung.getFakturaDatum() != null ? incrementDatumByTagen(
					aBestellung.getFakturaDatum(),
					aBestellung.getModellSetMaxAlterInTagen() - 1) : null;
		}

		Date endDatumDarkGreen = getMinDatum(
				zulassungErfassungDatum,
				fakturaDatum,
				aHaendlerVertragPeriod.getEnd(),
				aCalculationDatum,
				aBestellung.getEndkundeZulassungErfassungDatum() != null ? incrementDatumByTagen(
						aBestellung.getEndkundeZulassungErfassungDatum(),
						-1) : null,
				aBestellung.getFakturaStornoDatum() != null ? incrementDatumByTagen(aBestellung.getFakturaStornoDatum(), -1) : null,
				aBestellung.getKfzRuecknahmeDatum() != null ? incrementDatumByTagen(aBestellung.getKfzRuecknahmeDatum(), -1) : null,
				aBestellung.getKundenvertragDatum() != null
						? incrementDatumByTagen(aBestellung.getKundenvertragDatum(), -1)
						: null); // only for 2020

		lastBarStartDatum = startDatumDarkGreen;

		if (startDatumDarkGreen != null && endDatumDarkGreen != null && endDatumDarkGreen.getTime() > startDatumDarkGreen.getTime()) {
			lastBarEndDatum = endDatumDarkGreen;
		}

		////////////////////////////////
		// LIGHT GREEN
		////////////////////////////////

		// Test pre-condition
		if (endDatumDarkGreen != null && endDatumDarkGreen.compareTo(aCalculationDatum) == 0  // Dark green bar ends "Today"
				&& aBestellung.getFakturaStornoDatum() == null                      // Faktura-Stornodatum is null
				&& aBestellung.getKfzRuecknahmeDatum() == null                      // Rücknahmedatum is null
				&& aBestellung.getKundenvertragDatum() == null)                    // Kundenvertrag datum is null   [only for 2020]
		{

			Date startDatumLightGreen = incrementDatumByTagen(aCalculationDatum, 1);

			// What if every datum is null
			Date endDatumLightGreen = getMinDatum(
					zulassungErfassungDatum,
					fakturaDatum,
					incrementDatumByTagen(aCalculationDatum, aBestellung.getModellSetMaxAlterInTagen() - 1),
					aHaendlerVertragPeriod.getEnd());

			if (lastBarStartDatum == null) {
				lastBarStartDatum = startDatumLightGreen;
			}

			if (endDatumLightGreen != null && startDatumLightGreen != null && lastBarEndDatum != null
					&& lastBarEndDatum.getTime() < endDatumLightGreen.getTime()) {
				lastBarEndDatum = endDatumLightGreen;
			}
		}
		lastBarEndDatum = BCsCommonUtils.getMidNight(lastBarEndDatum);
		boolean istBestellungForToday = lastBarEndDatum != null && istDatumInInterval(lastBarStartDatum, lastBarEndDatum, aCalculationDatum);

		if (istBestellungForToday) {
			return BCnBestellungWertungTyp.GUELTIG;
		}

		////////////////////////////////
		// GREY
		////////////////////////////////

		BCiDatePeriod karenzzeitPeriod = computeKarenzzeitPeriod(getModellSetGruppeTyp(), aBestellung, lastBarEndDatum, aYearPeriod);
		if (karenzzeitPeriod != null && istDatumInInterval(karenzzeitPeriod.getBegin(), karenzzeitPeriod.getEnd(), aCalculationDatum)) {
			return BCnBestellungWertungTyp.IN_KARENZZEIT;
		}

		return BCnBestellungWertungTyp.NONE;
	}

	// Method specific for LW2020
	@Override
	protected List<BCiPlanerItemBestellungOTO> getBestellungListForAllModellSets(int aJahr, Long aIdHauptHaendler) {

		List<BCcVLwBestellung2020EO> eoList = this.lwPlaner2020DAO.getBestellungListForAllModellSets(
				aIdHauptHaendler);
		List<BCiPlanerItemBestellungOTO> result = new ArrayList<>(eoList.size());
		for (BCcVLwBestellung2020EO eo : eoList) {
			result.add(createPlanerItemBestellungOtoAccAbstractPlanerBestellungEO(eo));
		}
		return result;
	}

	/* LPTASK ladislav.nagy 14.04.2020 11:48  Rename to getPlanerCache */
	/* NPTASK ladislav.nagy 02.05.2020 15:13  Whyt to send Jahr as well as CalculationDate ?? CalculationDate should be enough, should not be? */
	@Override
	public BCiPlanerCache getPlanerInputData(Integer aJahr, Date aCalculationForDate, Long aIdHaendler) {

		//////////////////////////////////////////////////////////////////////////////////////////////
		// Read information about dealer (group)
		//////////////////////////////////////////////////////////////////////////////////////////////

		BCnModellSetGruppe modellSetGruppeTyp = getModellSetGruppeTyp();
		Long idHauptHaendler = haendlerCore.getHauptIdHaendler(aJahr, aIdHaendler);
		BCcHaendlerEO hauptHaendlerEO = daoManager.getHaendlerDAO().getHaendler(idHauptHaendler);
		List<Long> idHaendlerList = haendlerCore.getHaendlerListOfHaendlerInTheSameHaendlerGrp(aJahr, aIdHaendler);
		BCnJvzType jvzType = BCnModellSetGruppe.getJVZType(modellSetGruppeTyp);
		Integer jvzEinstufungOrJvz = haendlerCore.getHaendlerJvzEinstufungOrJvz(idHauptHaendler, aJahr, jvzType);
		Map<Long, List<BCiDatePeriod>> haendlerVertragPeriodsMap = buildHaendlerVertragPeriodsMapForCalculationYear(aJahr, hauptHaendlerEO);
		List<BCcModellSetEO> modellSetEOList = new ArrayList<>(lwPlaner2020DAO.getPlanerModellSetListForYear(aJahr));

		//////////////////////////////////////////////////////////////////////////////////////////////
		// Read all Bestellungen
		//////////////////////////////////////////////////////////////////////////////////////////////

		List<BCiPlanerBestellungOTO> bestellungList = lwPlaner2020DAO.getBestellungList(aJahr, idHaendlerList);

		final Map<Long, BCiPlanerMinAnzahlOTO> modellSetsMinAnzahlMap;
		if (jvzEinstufungOrJvz != null) {
			modellSetsMinAnzahlMap = getAnzahlForModellGruppe(
					hauptHaendlerEO,
					aJahr,
					aCalculationForDate,
					modellSetGruppeTyp.getItemCode(),
					jvzEinstufungOrJvz, null);
		}
		else {
			modellSetsMinAnzahlMap = new HashMap<>();
		}

		BCcModellSetGruppeEO modellSetGruppeEO = planerDAO.getModellSetGruppeEO(modellSetGruppeTyp, aJahr);
		List<BCcPlanerStichtagPeriodeErgebnisEO> stichtagPeriodeErgebnis = planerDAO.getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(
				idHauptHaendler,
				modellSetGruppeEO);

		//////////////////////////////////////////////////////////////////////////////////////////////
		// Make some calculation
		//////////////////////////////////////////////////////////////////////////////////////////////

		BCiPlanerErgebnisDataOTO calculationPlanerErgebnis = calculatePlanerErgebnis(
				aJahr,   // pouziva istBestellungToday ... = jak klasifikovat Bestellung v dany den
				aCalculationForDate,
				bestellungList,
				modellSetEOList,
				hauptHaendlerEO,
				modellSetsMinAnzahlMap,
				stichtagPeriodeErgebnis);

		Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> modellSetAusnahmegenehmigungMap =
				calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getModellSetAusnahmegenehmigungMap() : null;
		List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungListForToday =
				calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getModellSetAusnahmegenehmigungListForToday() : null;
		Map<Long, BCiPlanerAusnahmegenehmigungOTO> stichtagAusnahmegenehmigungMap =
				calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getStichtagAusnahmegenehmigungMap() : null;
		Map<Long, List<Long>> modellSetBestellungMap =
				calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getModellSetBestellungMap() : null;
		Map<Long, BCiPlanerAktuelleAnzahlOTO> aktuelleAnzahlPerModellSet = calculationPlanerErgebnis.getAktuelleAnzahlPerModellSet();

		// aktuelleAnzahlPerModellSet tu nemusí vůbec být, to je věc volajícího pro který den bude chtít výsledek.
		// getPlanerInputData bude vracet celý rok, tzn. z těch dat v něm je jasné, od kdy do kdy co testovat a které Bestellung od kdy do kdy platí, včetně informace od kdy do kdy jsou jaké barvy
		// (Barvičky se zjišťují na závěr té metody getPlanerInputData)
		// Nad strukturou interpret dat, který strukturu projde a odpoví na otázky k jednomu konkrétnímu dni (např. kolik zelených, kolik v Karenzzeit, ...)
		//   V případě reportu pro každý den v roce se může pracovat s barvičkami GESAMTU, není třeba procházet den po dni a počítat počet zelených v daný den.

		// Mame spocitane vse krome subtab data

		//////////////////////////////////////////////////////////////////////////////////////////////
		// Resolve planer sub-tabs
		//////////////////////////////////////////////////////////////////////////////////////////////

		AtomicInteger minAnzahlGesamt = new AtomicInteger();
		AtomicInteger aktuelleAnzahlGesamt = new AtomicInteger();
		List<BCiPlanerSubTabDataOTO> subTabs = new ArrayList<>();

		// Special functionality - Gesamt incl. frei wählbar - only for LW Planer. We can delete it after refactoring.
		List<BCiResourceOTO> resourceOTOSGesamt = new ArrayList<>();

		// Calculate sub tab data
		modellSetEOList.forEach(modellSetEO -> {

			BCcModellSetLwEO modellSetLwEO = (BCcModellSetLwEO) modellSetEO;
			BCiPlanerMinAnzahlOTO modellSetMinAnzahlOTO = modellSetsMinAnzahlMap.get(modellSetEO.getId());
			if (modellSetLwEO.getTyp().equalsIgnoreCase(BCnLwPlanerModellSetTyp.MODELL_SET.getItemCode())) {

				BCiPlanerSubTabDataOTO subTabDataOTO = getPlanerDataForModellSet(   // pouziva processBestellung ... = vykresluje obdelniky
						aCalculationForDate,
						aJahr,
						modellSetGruppeTyp,
						hauptHaendlerEO,
						modellSetEO,
						Collections.emptyList(),
						bestellungList,
						modellSetMinAnzahlOTO,
						aktuelleAnzahlPerModellSet,
						modellSetAusnahmegenehmigungMap);

				// Vypočte subtab, ale bez Richtlinie (=SummaryLine)

				List<BCiGroupDataOTO> groups = subTabDataOTO.getGroups();
				if (!groups.isEmpty() && !groups.get(0).getResources().isEmpty()) {
					// Kumulativně sbíráme Bestellungen z jednotlivých MOdellSets do GesamtModellSetu
					resourceOTOSGesamt.addAll(new ArrayList<>(subTabDataOTO.getGroups().get(0).getResources()));
				}

				// Generate data for sub tabs
				subTabs.add(subTabDataOTO);

			}

			// Gesamt (inkl. frei wählbar) je jeden ModellSet v mape ModellSetů
			else if (modellSetLwEO.getTyp().equalsIgnoreCase(BCnLwPlanerModellSetTyp.GESAMT.getItemCode())) {
				minAnzahlGesamt.set(modellSetMinAnzahlOTO.getMinAnzahl());
				aktuelleAnzahlGesamt.set(aktuelleAnzahlPerModellSet.get(modellSetEO.getId()).getAktuelleAnzahl());
				// Generate data for gesamt sub tab
				BCiPlanerSubTabDataOTO subTabDataOTO = getPlanerModellSetDataGesamt(  // něco je tam odlišné od výpočtu pro normální ModellSet
						aCalculationForDate,
						aJahr,
						hauptHaendlerEO,
						modellSetEO,
						// We have to ignore Richtlinie resource
						resourceOTOSGesamt.stream().filter(resource -> !StringUtils.isEmpty(resource.getName())).collect(Collectors.toList()),
						modellSetMinAnzahlOTO,
						aktuelleAnzahlPerModellSet);

				subTabs.add(subTabDataOTO);
			}
		});

		//////////////////////////////////////////////////////////////////////////////////////////////
		// Read information about ModellSets
		//////////////////////////////////////////////////////////////////////////////////////////////

		Map<Long, BCiPlanerMinAnzahlOTO> modellSetsMinAnzahlAccToStufenMap = getMinAnzahlForModellSetsAccToStufen(
				aJahr,
				modellSetGruppeTyp.getItemCode(),
				jvzEinstufungOrJvz, null);

		List<BCiPlanerModellSetCache> msCacheList = new ArrayList<>(modellSetEOList.size());
		for (BCcModellSetEO e : modellSetEOList) {

			BCcPlanerModellSetCache msCache = new BCcPlanerModellSetCache();
			msCache.setModellSetEO(e);
			msCache.setModellSetTestPeriods(buildModellSetTestPeriods(e));

			BCiPlanerMinAnzahlOTO minAnzahlOTO = modellSetsMinAnzahlAccToStufenMap.get(e.getId());
			if (minAnzahlOTO == null) {
				// It should never happen
				throw new IllegalStateException("Unbekannte minimale Anzahl der Bestellungen.", null);
			}
			msCache.setMinAnzahlAccToStufen(minAnzahlOTO);
			msCache.setPlanerItemList(new ArrayList<>());
			msCache.setNotConsolidatedRichtlinieEventWithDetailsList(new ArrayList<>());
			msCache.setConsolidatedRichtlinieEventList(new ArrayList<>());
			msCacheList.add(msCache);
		}

		// ModellSetCaches are initiated. Now we have to fill them.
		getBestellungListAndSpreadThemToIndividualModellSetCaches(aJahr,idHauptHaendler, msCacheList);
		getAusnahmegenhmigungListAndSpreadThemToIndividualModellSetCaches(idHauptHaendler, msCacheList);

		/* LPTASK ladislav.nagy 25.04.2020 14:55  Create a link from ModellSet to PlanerCache ?? (redukce parametru v metodach ??) */

// aktuelleAnzahlPerModellSet tu nemusí vůbec být, to je věc volajícího pro který den bude chtít výsledek.
		// getPlanerInputData bude vracet celý rok, tzn. z těch dat v něm je jasné, od kdy do kdy co testovat a které Bestellung od kdy do kdy platí, včetně informace od kdy do kdy jsou jaké barvy
		// (Barvičky se zjišťují na závěr té metody getPlanerInputData)
		// Nad strukturou interpret dat, který strukturu projde a odpoví na otázky k jednomu konkrétnímu dni (např. kolik zelených, kolik v Karenzzeit, ...)
		//   V případě reportu pro každý den v roce se může pracovat s barvičkami GESAMTU, není třeba procházet den po dni a počítat počet zelených v daný den.

		BCcPlanerCache result = new BCcPlanerCache(
				aJahr,
				aCalculationForDate,
				hauptHaendlerEO,
				idHaendlerList,
				modellSetGruppeEO.getKarenzzeitInTagen(),
				modellSetEOList,
				bestellungList,
				modellSetsMinAnzahlMap,
				jvzEinstufungOrJvz,
				stichtagPeriodeErgebnis,
				aktuelleAnzahlPerModellSet,
				modellSetAusnahmegenehmigungMap,
				modellSetAusnahmegenehmigungListForToday,
				stichtagAusnahmegenehmigungMap,
				modellSetBestellungMap,
				subTabs,
				minAnzahlGesamt.get(),
				aktuelleAnzahlGesamt.get(),
				haendlerVertragPeriodsMap,
				msCacheList);

		// Calculate for each ModellSet not consolidated Richtlinie events as well as consolidated Richlinie events.
		calculateModellSetRichtlinienEvents(result);

		// Calculate the total result on the bases of the consolidated ModellSet result calculated in the previous step.
		calculateGesamtEvents(result);

		return result;
	}

//	@Override
//	public BCiPlanerCache getPlanerCache(Integer aJahr, Date aCalculationForDate, Long aIdHaendler) {
//
//		//////////////////////////////////////////////////////////////////////////////////////////////
//		// Read information about dealer (group)
//		//////////////////////////////////////////////////////////////////////////////////////////////
//
//		BCnModellSetGruppe modellSetGruppeTyp = BCnModellSetGruppe.LW;
//		Long hauptHaendlerID = haendlerCore.getHauptIdHaendler(aJahr, aIdHaendler);
//		BCcHaendlerEO hauptHaendlerEO = daoManager.getHaendlerDAO().getHaendler(hauptHaendlerID);
//		List<Long> idHaendlerList = haendlerCore.getHaendlerListOfHaendlerInTheSameHaendlerGrp(aJahr, aIdHaendler);
//		BCnJvzType jvzType = BCnModellSetGruppe.getJVZType(modellSetGruppeTyp);
//		Integer jvzEinstufungOrJvz = haendlerCore.getHaendlerJvzEinstufungOrJvz(hauptHaendlerID, aJahr, jvzType);
//
//		List<BCcModellSetEO> modellSetEOList = new ArrayList<>(lwPlaner2020DAO.getPlanerModellSetListForYear(aJahr));
//
//		//////////////////////////////////////////////////////////////////////////////////////////////
//		// Read all Bestellungen
//		//////////////////////////////////////////////////////////////////////////////////////////////
//
//		List<BCiPlanerBestellungOTO> bestellungList = lwPlaner2020DAO.getBestellungList(aJahr, idHaendlerList);
//
//		final Map<Long, BCiPlanerMinAnzahlOTO> modellSetsMinAnzahlMap;
//		if (jvzEinstufungOrJvz != null) {
//			modellSetsMinAnzahlMap = getAnzahlForModellGruppe(
//					hauptHaendlerEO,
//					aJahr,
//					aCalculationForDate,
//					modellSetGruppeTyp.getItemCode(),
//					jvzEinstufungOrJvz);
//		}
//		else {
//			modellSetsMinAnzahlMap = new HashMap<>();
//		}
//
//		BCcModellSetGruppeEO modellSetGruppeEO = planerDAO.getPlanerModellSetGruppe(modellSetGruppeTyp, aJahr);
//		List<BCcPlanerStichtagPeriodeErgebnisEO> stichtagPeriodeErgebnis = planerDAO.getStichtagPeriodeErgebnisListOfHaendlerModellSetGruppe(
//				hauptHaendlerID,
//				modellSetGruppeEO);
//
//		//////////////////////////////////////////////////////////////////////////////////////////////
//		// Make some calculation
//		//////////////////////////////////////////////////////////////////////////////////////////////
//
//		BCiPlanerErgebnisDataOTO calculationPlanerErgebnis = calculatePlanerErgebnis(
//				aJahr,   // pouziva istBestellungToday ... = jak klasifikovat Bestellung v dany den
//				aCalculationForDate,
//				bestellungList,
//				modellSetEOList,
//				hauptHaendlerEO,
//				modellSetsMinAnzahlMap,
//				stichtagPeriodeErgebnis);
//
//		Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> modellSetAusnahmegenehmigungMap =
//				calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getModellSetAusnahmegenehmigungMap() : null;
//		List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungListForToday =
//				calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getModellSetAusnahmegenehmigungListForToday() : null;
//		Map<Long, BCiPlanerAusnahmegenehmigungOTO> stichtagAusnahmegenehmigungMap =
//				calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getStichtagAusnahmegenehmigungMap() : null;
//		Map<Long, List<Long>> modellSetBestellungMap =
//				calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getModellSetBestellungMap() : null;
//		Map<Long, BCiPlanerAktuelleAnzahlOTO> aktuelleAnzahlPerModellSet = calculationPlanerErgebnis.getAktuelleAnzahlPerModellSet();
//
//		// aktuelleAnzahlPerModellSet tu nemusí vůbec být, to je věc volajícího pro který den bude chtít výsledek.
//		// getPlanerInputData bude vracet celý rok, tzn. z těch dat v něm je jasné, od kdy do kdy co testovat a které Bestellung od kdy do kdy platí, včetně informace od kdy do kdy jsou jaké barvy
//		// (Barvičky se zjišťují na závěr té metody getPlanerInputData)
//		// Nad strukturou interpret dat, který strukturu projde a odpoví na otázky k jednomu konkrétnímu dni (např. kolik zelených, kolik v Karenzzeit, ...)
//		//   V případě reportu pro každý den v roce se může pracovat s barvičkami GESAMTU, není třeba procházet den po dni a počítat počet zelených v daný den.
//
//		// Mame spocitane vse krome subtab data
//
//		//////////////////////////////////////////////////////////////////////////////////////////////
//		// Resolve planer sub-tabs
//		//////////////////////////////////////////////////////////////////////////////////////////////
//
//		AtomicInteger minAnzahlGesamt = new AtomicInteger();
//		AtomicInteger aktuelleAnzahlGesamt = new AtomicInteger();
//		List<BCiPlanerSubTabDataOTO> subTabs = new ArrayList<>();
//		List<BCiResourceOTO> resourceOTOSGesamt = new ArrayList<>();
//
//		// Calculate sub tab data
//		modellSetEOList.forEach(modellSetEO -> {
//
//			BCcModellSetLwEO modellSetLwEO = (BCcModellSetLwEO) modellSetEO;
//			BCiPlanerMinAnzahlOTO modellSetMinAnzahlOTO = modellSetsMinAnzahlMap.get(modellSetEO.getId());
//			if (modellSetLwEO.getTyp().equalsIgnoreCase(BCnLwPlanerModellSetTyp.MODELL_SET.getItemCode())) {
//
//				BCiPlanerSubTabDataOTO subTabDataOTO = getPlanerDataForModellSet(   // pouziva processBestellung ... = vykresluje obdelniky
//						aCalculationForDate,
//						aJahr,
//						modellSetGruppeTyp,
//						hauptHaendlerEO,
//						modellSetEO,
//						Collections.emptyList(),
//						bestellungList,
//						modellSetMinAnzahlOTO,
//						aktuelleAnzahlPerModellSet,
//						modellSetAusnahmegenehmigungMap);
//
//				// Vypočte subtab, ale bez Richtlinie (=SummaryLine)
//
//				List<BCiGroupDataOTO> groups = subTabDataOTO.getGroups();
//				if (!groups.isEmpty() && !groups.get(0).getResources().isEmpty()) {
//					// Kumulativně sbíráme Bestellungen z jednotlivých MOdellSets do GesamtModellSetu
//					resourceOTOSGesamt.addAll(new ArrayList<>(subTabDataOTO.getGroups().get(0).getResources()));
//				}
//
//				// Generate data for sub tabs
//				subTabs.add(subTabDataOTO);
//
//			}
//
//			// Gesamt je jeden ModellSet v mape ModellSetů
//			else if (modellSetLwEO.getTyp().equalsIgnoreCase(BCnLwPlanerModellSetTyp.GESAMT.getItemCode())) {
//				minAnzahlGesamt.set(modellSetMinAnzahlOTO.getMinAnzahl());
//				aktuelleAnzahlGesamt.set(aktuelleAnzahlPerModellSet.get(modellSetEO.getId()).getAktuelleAnzahl());
//				// Generate data for gesamt sub tab
//				BCiPlanerSubTabDataOTO subTabDataOTO = getPlanerModellSetDataGesamt(  // něco je tam odlišné od výpočtu pro normální ModellSet
//						aCalculationForDate,
//						aJahr,
//						hauptHaendlerEO,
//						modellSetEO,
//						// We have to ignore Richtlinie resource
//						resourceOTOSGesamt.stream().filter(resource -> !StringUtils.isEmpty(resource.getName())).collect(Collectors.toList()),
//						modellSetMinAnzahlOTO,
//						aktuelleAnzahlPerModellSet);
//
//				subTabs.add(subTabDataOTO);
//			}
//		});
//
//		//////////////////////////////////////////////////////////////////////////////////////////////
//		// Read information about ModellSets
//		//////////////////////////////////////////////////////////////////////////////////////////////
//
//		List<BCiPlanerModellSetCache> msCacheList = new ArrayList<>(modellSetEOList.size());
//		for (BCcModellSetEO e : modellSetEOList) {
//
//			BCcPlanerModellSetCache msCache = new BCcPlanerModellSetCache();
//			msCache.setModellSetEO(e);
//			/* HPTASK ladislav.nagy 16.04.2020 11:51  Is it correct the following line? */
//			msCache.setMinAnzahl(modellSetsMinAnzahlMap.get(e.getId()));
//			if (hasHaendlerToFulfillModellSetOnCalculationDate(hauptHaendlerEO, e, aCalculationForDate)) {
//				msCache.setAktuelleMessungMinAnzahl(msCache.getMinAnzahlAccToStufen().getMinAnzahl());
//			}
//			else {
//				msCache.setAktuelleMessungMinAnzahl(0);
//			}
//
//			/**
//			 * @return A list of Bestellungen or Ausnahmegenehmigungen that are counted for the given ModellSet at least one day within the given year.
//			 */
//			List<BCiPlanerItemOTO> getPlanerItemList ();
//
//			/**
//			 * @return already calculated data for planer sub-tabs with colored bars.
//			 */
//			List<BCiPlanerSubTabDataOTO> getPlanerSubTabData ();
//
//
//			/**
//			 * @return the aktuelleMessungAktuelleAnzahl used in planer Uebersicht tab to show cumulative counts
//			 */
//			int getAktuelleMessungAktuelleAnzahl ();
//
//		}

// aktuelleAnzahlPerModellSet tu nemusí vůbec být, to je věc volajícího pro který den bude chtít výsledek.
	// getPlanerInputData bude vracet celý rok, tzn. z těch dat v něm je jasné, od kdy do kdy co testovat a které Bestellung od kdy do kdy platí, včetně informace od kdy do kdy jsou jaké barvy
	// (Barvičky se zjišťují na závěr té metody getPlanerInputData)
	// Nad strukturou interpret dat, který strukturu projde a odpoví na otázky k jednomu konkrétnímu dni (např. kolik zelených, kolik v Karenzzeit, ...)
	//   V případě reportu pro každý den v roce se může pracovat s barvičkami GESAMTU, není třeba procházet den po dni a počítat počet zelených v daný den.

//		return new BCcPlanerCache(
//				aJahr,
//				aCalculationForDate,
//				hauptHaendlerEO,
//				idHaendlerList,
//				modellSetEOList,
//				bestellungList,
//				modellSetsMinAnzahlMap,
//				jvzEinstufungOrJvz,
//				stichtagPeriodeErgebnis,
//				aktuelleAnzahlPerModellSet,
//				modellSetAusnahmegenehmigungMap,
//				modellSetAusnahmegenehmigungListForToday,
//				stichtagAusnahmegenehmigungMap,
//				modellSetBestellungMap,
//				subTabs,
//				minAnzahlGesamt.get(),
//				aktuelleAnzahlGesamt.get());
//	}

	/////////////////////////////////////////////////////////////////////////////
	// LW report calculation
	////////////////////////////////////////////////////////////////////////////

//	@Override
//	public BCiLwPlanerReportOTO calculateLwReportData(Integer aJahr, Date aCalculationDate) {
//		BCiCommonPlanerDAO planerDAO = daoManager.getPlanerDAO();
//		BCiHaendlerDAO haendlerDAO = daoManager.getHaendlerDAO();
//
//		BCcModellSetGruppeEO planerModellSetGruppe = planerDAO.getModellSetGruppeEO(getModellSetGruppeTyp(), aJahr);
//
//		List<BCiReportHaendlerOTO> reportHaendlerOTOList = new ArrayList<>();
//		List<BCcHaendlerEO> haendlerList = haendlerDAO.getAktivHaendlerEOList(aCalculationDate, BCnJvzType.LW, null);
//
//		for (BCcHaendlerEO haendlerEO : haendlerList) {
//			Long idHaendler = haendlerEO.getIdHaendler();
//			if (haendlerDAO.isHaendlerNeuwagenVertragAktivAndJvzDefined(idHaendler, aCalculationDate, BCnJvzType.LW)) {
//
//				Integer jvz = haendlerCore.getJvz(idHaendler, aJahr);
//				Integer jvzEinstufung = haendlerCore.getJvzEinstufung(idHaendler, aJahr, BCnJvzType.LW);
//
//				// Find region
//				BCcDistriktEO haendlerDistrikt = haendlerEO.getDistrikt();
//				String region = null;
//				if (haendlerDistrikt != null) {
//					BCcRegionEO regionEO = haendlerDAO.findRegion(haendlerDistrikt.getIdRegion());
//					if (regionEO != null) {
//						region = regionEO.getName();
//					}
//				}
//
//				/////////////////////////////////////////////////////////////////////////////
//				// Lagerwagen aktuelle
//				////////////////////////////////////////////////////////////////////////////
//
//				BCiPlanerCache inputData = getPlanerInputData(aJahr, aCalculationDate, idHaendler);
//
//				BCiPlanerErgebnisDataOTO dataWithoutMinAnzahl = calculatePlanerErgebnis(
//						inputData.getJahr(),
//						inputData.getObsoleteCalculationForDateWithTime(),
//						inputData.getObsoleteBestellungenList(),
//						inputData.getObsoleteModellSetsList(),
//						inputData.getHauptHaendlerEO(),
//						inputData.getObsoleteModellSetsMinAnzahlMap(),
//						inputData.getStichtagPeriodeErgebnis());
//
//				BCiAktuelleReportModellSetDataOTO aktuelleReportData = calculateAktuelleReportDataForModellSet(
//						inputData,
//						dataWithoutMinAnzahl,
//						getModellSetGruppeTyp());
//
//				// Anzahl Fehlender Fahrzeuge
//				/* HPTASK Stefan Felber 25.10 09:00:01 This will be part of calculation refactoring - this data can be computed much early in calculatePlanerErgebnis() method and the distributed by
//				 *   inputData object to places where needed. This complicated building of data for method calculateAnzahlFehlenderFahrzeuge() will be then removed */
//				List<BCcModellSetEO> modellSetsList = inputData.getObsoleteModellSetsList();
//				Map<Long, BCiKeyValueOTO<BCcModellSetEO, List<BCcModellSetEO>>> modellSetTree = buildModellSetTree(modellSetsList);
//
//				Map<Long, BCiPlanerMinAnzahlOTO> modellSetsMinAnzahlMap = inputData.getObsoleteModellSetsMinAnzahlMap();
//				Map<Long, BCcKeyValuePair<Integer, Integer>> modellSetMindAnzahlWithCurrentState = new HashMap<>();
//				for (Map.Entry<Long, BCiPlanerAktuelleAnzahlOTO> aktuelleAnzahlKeyValue : inputData.getObsoleteAktuelleAnzahlPerModellSet().entrySet()) {
//					BCiPlanerAktuelleAnzahlOTO aktuelleAnzahlOTO = aktuelleAnzahlKeyValue.getValue();
//					Long modellSetId = aktuelleAnzahlOTO.getIdModellSet();
//
//					// If modell set validity is not during the calculation date then minAnzahl set to 0 -> this should case not to count Fehlender Fahrzeuge
//					int minAnzahlForCalculation = modellSetsMinAnzahlMap.get(modellSetId).getMinAnzahl();
//					BCcModellSetEO modellSetEO = modellSetsList.stream().filter(modellSet -> modellSet.getId().equals(modellSetId)).findAny().orElse(
//							null);
//					BCcDatePeriod modellSetPeriod = new BCcDatePeriod(modellSetEO.getDatumVon(), modellSetEO.getDatumBis());
//					if (!modellSetPeriod.isInOpenPeriod(aCalculationDate)) {
//						minAnzahlForCalculation = 0;
//					}
//
//					modellSetMindAnzahlWithCurrentState.put(
//							modellSetId,
//							new BCcKeyValuePair<Integer, Integer>(minAnzahlForCalculation, aktuelleAnzahlOTO.getAktuelleAnzahl()));
//
//				}
//
//				int anzahlFehlenderFahrzeuge = calculateAnzahlFehlenderFahrzeuge(
//						haendlerEO,
//						aCalculationDate,
//						modellSetTree,
//						modellSetMindAnzahlWithCurrentState);
//
//				/////////////////////////////////////////////////////////////////////////////
//				// Lagerwagen per Stichtag
//				////////////////////////////////////////////////////////////////////////////
//
//				BCiAktuelleReportStichtagDataOTO aktuelleReportStichtagData = calculateAktuelleReportDataForStichtags(
//						inputData,
//						idHaendler,
//						planerModellSetGruppe);
//
//				BCcPlanerAktuellesErgebnisEO aktuelleErgebnisForHaendler = calculateAktuelleErgebnisForHaendler(
//						aCalculationDate,
//						new BCcPlanerAktuellesErgebnisEO(),
//						haendlerEO,
//						getModellSetGruppeTyp(),
//						inputData.getObsoleteBestellungenList(),
//						inputData.getObsoleteModellSetsList(),
//						inputData.getObsoleteModellSetsMinAnzahlMap());
//
//				boolean isPartOfHaendlerGruppe = haendlerCore.getIsPartOfHaendlerGruppe(aJahr, haendlerEO.getIdHaendler());
//
//				int aktuellGueltig = (int) inputData.getObsoleteBestellungenList().stream().filter(bestellung ->
//						dataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung()) != null
//								&& dataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung())
//								== BCnBestellungWertungTyp.GUELTIG).count();
//
//				AtomicInteger ausnahmegenehmigungenInsgesamt = new AtomicInteger(0);
//				dataWithoutMinAnzahl.getModellSetAusnahmegenehmigungListForToday()
//						.forEach(as -> ausnahmegenehmigungenInsgesamt.addAndGet(as.getModellSetAnzahlFzg())
//						);
//				reportHaendlerOTOList.add(toHelper.fillReportHaendlerOTO(
//						new BCcgdReportHaendlerOTO(),
//						haendlerEO,
//						isPartOfHaendlerGruppe,
//						region,
//						jvz,
//						jvzEinstufung,
//						aktuelleReportStichtagData.getLagerwagenPerStichtag(),
//						aktuelleReportStichtagData.getAnzahlMonatErfuellt(),
//						aktuelleReportStichtagData.getAnzahlMonatNichtErfuellt(),
//						aktuelleReportData.getAktuelleList(),
//						anzahlFehlenderFahrzeuge,
//						aktuelleReportData.getZusaetzlichZuErsetzenForAllModellSet(),
//						aktuellGueltig,
//						aktuelleErgebnisForHaendler.getAnzahlGrau(),
//						aktuelleErgebnisForHaendler.getAnzahlRot(),
//						aktuelleReportStichtagData.getMindestbestand(),
//						aktuelleReportStichtagData.getAnzahlMonatNichtErfuellt() <= 3,
//						ausnahmegenehmigungenInsgesamt.get()));
//
//			}
//		}
//
//		// It means end of Report data preparing
//		Date reportDataErstellt = new Date();
//		// Datenstand for Report data
//		Date reportDatenstand = getLastDatenverarbeitungForImportDwhDatenPrgCode();
//
//		return toHelper.fillLwPlanerReportOTO(
//				new BCcgdLwPlanerReportOTO(),
//				aJahr,
//				aCalculationDate,
//				reportHaendlerOTOList,
//				reportDataErstellt,
//				reportDatenstand);
//	}

	@Deprecated
	@Override
	public BCcPlanerAktuellesErgebnisEO calculateAktuelleErgebnisForHaendler(
			Date aCalculationDate,
			BCcPlanerAktuellesErgebnisEO aAktuelleErgebnisEO,
			BCcHaendlerEO aHaendlerEO,
			BCnModellSetGruppe aModellSetGruppe,
			List<BCiPlanerBestellungOTO> aBestellungList,
			List<BCcModellSetEO> aModellSets,
			Map<Long, BCiPlanerMinAnzahlOTO> aModellSetsMinAnzahlMap) {

		// Counters which calculate bars for today cars
		AtomicInteger greenCount = new AtomicInteger(0);
		AtomicInteger greyCount = new AtomicInteger(0);
		AtomicInteger orangeCount = new AtomicInteger(0);

		// Count of values for current modell set
		AtomicInteger modellSetGreenBar = new AtomicInteger(0);
		AtomicInteger modellSetOrangeBar = new AtomicInteger(0);
		AtomicInteger modellSetGreyBar = new AtomicInteger(0);

		// Colors of anzahl values
		AtomicInteger anzahlGrey = new AtomicInteger(0);
		AtomicInteger anzahlRot = new AtomicInteger(0);

		/* NPTASK ladislav.nagy 08.10.2019 22:25 Do not use 11 directly, but create one shared constant for it. */
		BCiDatePeriod haendlerVertragePeriod = haendlerCore.getHaendlerVertragPeriod(aHaendlerEO, 1L);
		aModellSets.stream().filter(modellSet -> BCnLwPlanerModellSetTyp.MODELL_SET.getItemCode().equals(((BCcModellSetLwEO) modellSet).getTyp())).forEach(
				aModellSetLwEO -> {

					modellSetGreenBar.set(0);
					modellSetOrangeBar.set(0);
					modellSetGreyBar.set(0);

					BCcCounterHelper calculatorHelper = calculateErgebnisForOneModelSet(
							aCalculationDate,
							aModellSetLwEO,
							aModellSetGruppe,
							aBestellungList,
							aModellSetsMinAnzahlMap,
							aHaendlerEO.getIdHaendler(),
							haendlerVertragePeriod);

					modellSetGreenBar.addAndGet(calculatorHelper.getGreenCount());
					modellSetOrangeBar.addAndGet(calculatorHelper.getOrangeCount());
					modellSetGreyBar.addAndGet(calculatorHelper.getGreyCount());

					greenCount.addAndGet(calculatorHelper.getGreenCount());
					greyCount.addAndGet(calculatorHelper.getGreyCount());
					orangeCount.addAndGet(calculatorHelper.getOrangeCount());

					Integer minAnzahl = aModellSetsMinAnzahlMap.get(aModellSetLwEO.getId()).getMinAnzahl();
					calculateAnzahl(
							aCalculationDate,
							aModellSetLwEO,
							minAnzahl,
							modellSetGreenBar,
							modellSetOrangeBar,
							modellSetGreyBar,
							anzahlGrey,
							anzahlRot);

				});

		// Calculate GESAMT
		Optional<BCcModellSetEO> gesamtValue = aModellSets.stream().filter(aModellSet -> BCnLwPlanerModellSetTyp.GESAMT.getItemCode().equals(
				((BCcModellSetLwEO) aModellSet).getTyp())).findFirst();
		if (gesamtValue.isPresent()) {
			BCcModellSetEO gesamtModellSet = gesamtValue.get();
			Integer minAnzahl = aModellSetsMinAnzahlMap.get(gesamtModellSet.getId()).getMinAnzahl();
			calculateAnzahl(aCalculationDate, gesamtModellSet, minAnzahl, greenCount, greyCount, orangeCount, anzahlGrey, anzahlRot);
		}

		// Fill EO with new data
		return fillPlanerAktuelleErgebnisEO(
				aCalculationDate,
				aAktuelleErgebnisEO,
				aModellSetGruppe,
				aHaendlerEO,
				greenCount.get(),
				orangeCount.get(),
				greyCount.get(),
				anzahlGrey.get(),
				anzahlRot.get());
	}

}
