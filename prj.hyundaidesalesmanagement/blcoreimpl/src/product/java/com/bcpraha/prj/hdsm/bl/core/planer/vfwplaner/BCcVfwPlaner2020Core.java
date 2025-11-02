package com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner;

import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.getMinDatum;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.incrementDatumByTagen;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.istDatumInInterval;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.util.common.BCcKeyValuePair;
import com.bcpraha.prj.hdsm.bl.common.BCcDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCcPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCcPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2020.BCiVfwPlaner2020Core;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerModelGrpResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportModellSetDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportStichtagDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiVfwPlanerReportOTO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner.vfwplaner2020.BCiVfwPlaner2020DAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcVVfwBestellung2020EO;

/**
 * <p>
 * Title: {@link BCcVfwPlaner2020Core}
 * </p>
 * <p>
 * Description: Facade core class responsible for calculating of VFW Sub tab data.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/26/2019 1:02 PM
 */
@Service
public class BCcVfwPlaner2020Core extends BCcAbstractVfwPlanerCore implements BCiVfwPlaner2020Core {

	@Autowired
	private BCiVfwPlaner2020DAO vfwPlaner2020DAO;

	@Autowired
	private BCiVfwPlanerTOHelper vfwPlanerTOHelper;

	/* NPTASK ladislav.nagy 04.06.2020 1:45  Lw2020Core contains method - public BCiPlanerSubTabDataOTO getPlanerModellSetDataGesamt. Why? */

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

		/* HPTASK Stefan Felber 23.10 07:34:24  This method si duplication of LW planer. Need to by refactored -
		    may be moving this method to BCcPlanerCore and using parameter BCnModellSetGruppe to differentiate.*/

		if (aModellSetsMinAnzahlMap == null) { // JVZ is not defined for haendler
			return null;
		}

		BCcDatePeriod yearPeriod = new BCcDatePeriod(
				BCsCommonUtils.getStartOfYear(aJahr),
				BCsCommonUtils.getEndOfYear(aJahr));

		Map<Long, List<Long>> modellSetBestellungList = new HashMap<>();
		Map<Long, BCnBestellungWertungTyp> bestellungWertungMap = new HashMap<>();
		Map<Long, BCiPlanerAktuelleAnzahlOTO> actualErgebnisPerModellSet = new HashMap<>();
		Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> modellSetAusnahmegenehmigungMapForResult = new HashMap<>();
		List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungListForToday = new ArrayList<>();

		BCiDatePeriod haendlerVertragPeriod = haendlerCore.getHaendlerVertragPeriod(aHaendlerEO, 1l);

		////////////////////////////////////////////////////////////////////////////////////
		// Load all haendler Ausnahmegenehmigungen of Modell Set type for the selected year
		////////////////////////////////////////////////////////////////////////////////////

		List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungList =
				getPlanerAusnahmegenehmigungList(aHaendlerEO.getIdHaendler(), aJahr, BCnModellSetGruppe.VFW, BCnAusnahmegenehmigungType.MODELLSET);
		Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> modellSetAusnahmegenehmigungMap = new HashMap<>();
		// Build map where [key] is modell set ID and [value] is list of AG for that modell set
		for (BCiPlanerAusnahmegenehmigungOTO modellSetAusnahmegenehmigung : modellSetAusnahmegenehmigungList) {
			List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungToProcess = modellSetAusnahmegenehmigungMap.computeIfAbsent(
					modellSetAusnahmegenehmigung.getIdModellSet(),
					k -> new ArrayList<>());
			modellSetAusnahmegenehmigungToProcess.add(modellSetAusnahmegenehmigung);
		}

		////////////////////////////////////////////////////////////////////////////////////
		// Compute stichtagmessung ergebnis
		////////////////////////////////////////////////////////////////////////////////////

		AtomicInteger countPositiveStichtagmessung = new AtomicInteger(0);
		AtomicInteger countNegativeStichtagmessung = new AtomicInteger(0);
		AtomicInteger countStichtagAusnahmegenehmigung = new AtomicInteger(0);

		// ------------------------------------------------------------------------------------
		// Load all haendler Ausnahmegenehmigungen of Stichtag type for the selected year
		// ------------------------------------------------------------------------------------

		List<BCiPlanerAusnahmegenehmigungOTO> stichtagAusnahmegenehmigungList =
				getPlanerAusnahmegenehmigungList(
						aHaendlerEO.getIdHaendler(),
						aJahr,
						BCnModellSetGruppe.VFW,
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

		///////////////////////////////////////////////////////////////////////////////
		// Calculate actual ergebnis per modell set
		// The result from this computation is later used in different places
		///////////////////////////////////////////////////////////////////////////////

		aModellSets.forEach(modellSet -> {

			List<BCiPlanerBestellungOTO> bestellungList = new ArrayList<>();

			/* HPTASK Stefan Felber 23.10 07:23:54 Over the all computation process is sorting of bestellungen into modell sets done several times.
			 *   Refactor this code to make sorting once by creating a map - and later using this map during computation process in different places. */
			bestellungList.addAll(
					aBestellungList.stream().filter(bestellung -> modellSet.getId().equals(bestellung.getIdModellSet()))
							.collect(Collectors.toList())
			);

			AtomicInteger gueltigBestellungen = new AtomicInteger();              // count of Bestellung in Gueltig state
			AtomicInteger ausnahmegenehmigungBestellungen = new AtomicInteger();  // count of Bestellung simulated via Ausnahmegenehmigung
			Set<String> unterschiedlicherModelle = new HashSet<>();  // used to count different models which are green or in karenzzeit

			// -----------------------------------------------------------------------
			// Calculate bestellung for current day
			// -----------------------------------------------------------------------

			List<Long> bestellungForModellSet = new ArrayList<>();
			bestellungList.forEach(bestellung -> {

				BCnBestellungWertungTyp bestellungWertung = isBestellungForToday(yearPeriod, bestellung, haendlerVertragPeriod, aCalculationDatum);
				bestellungWertungMap.put(bestellung.getIdBestellung(), bestellungWertung);
				if (BCnBestellungWertungTyp.NONE != bestellungWertung) {
					gueltigBestellungen.getAndIncrement();
					bestellungForModellSet.add(bestellung.getIdBestellung());

					// Collect in set model names, later the size of set is used to see how many different models are in modell set
					unterschiedlicherModelle.add(bestellung.getModellName());
				}
			});
			modellSetBestellungList.put(modellSet.getId(), bestellungForModellSet);

			// -----------------------------------------------------------------------
			// Calculate Ausnahmegenehmigung of modell set and its sub-modell sets
			// -----------------------------------------------------------------------

			// Prepare for result - store only used AG
			List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungListForResult = new ArrayList<>();
			modellSetAusnahmegenehmigungMapForResult.put(modellSet.getId(), modellSetAusnahmegenehmigungListForResult);

			// Get AG from modell set
			Set<BCiPlanerAusnahmegenehmigungOTO> ausnahmegenehmigungenToProcess = new HashSet<>();
			List<BCiPlanerAusnahmegenehmigungOTO> ausnahmegenehmigungListOfModellSet = modellSetAusnahmegenehmigungMap.get(modellSet.getId());
			if (ausnahmegenehmigungListOfModellSet != null) {
				ausnahmegenehmigungenToProcess.addAll(ausnahmegenehmigungListOfModellSet);
				modellSetAusnahmegenehmigungListForResult.addAll(ausnahmegenehmigungListOfModellSet);
			}

			// Get AG from sub-modell
			List<BCcModellSetEO> listOfSubModellSets = aModellSets.stream().filter(ms -> modellSet.getId().equals(ms.getIdModellSetAlsHaupt())).collect(
					Collectors.toList());
			// Sub modell set AG
			listOfSubModellSets.forEach(aSubModellSet -> {
				List<BCiPlanerAusnahmegenehmigungOTO> subModellSetAusnahmegenehmigungList = modellSetAusnahmegenehmigungMap.get(aSubModellSet.getId());
				if (subModellSetAusnahmegenehmigungList != null) {
					modellSetAusnahmegenehmigungListForResult.addAll(subModellSetAusnahmegenehmigungList);
				}
			});

			// Calculate for today
			ausnahmegenehmigungenToProcess.forEach(ausnahmegenehmigung -> {
				Date von = ausnahmegenehmigung.getModellSetVon();
				Date bis = ausnahmegenehmigung.getModellSetBis();

				if (von != null && bis != null
						&& von.getTime() <= aCalculationDatum.getTime() && aCalculationDatum.getTime() <= bis.getTime()) {
					ausnahmegenehmigungBestellungen.addAndGet(ausnahmegenehmigung.getModellSetAnzahlFzg());

					// Collect in set model names, later the size of set is used to see how many different models are in modell set
					// Using artificial modell set name in case of AG (all AG are representing one unterschiedlicher modelle)
					unterschiedlicherModelle.add(String.valueOf("AG:modellSetID=" + ausnahmegenehmigung.getIdModellSet()));

					modellSetAusnahmegenehmigungListForToday.add(ausnahmegenehmigung);
				}

			});

			// Collect aktuelle anzahl for each modell set
			actualErgebnisPerModellSet.put(
					modellSet.getId(),
					toHelper.fillAktuelleAnzahl(
							modellSet,
							gueltigBestellungen.get() + ausnahmegenehmigungBestellungen.get(),
							unterschiedlicherModelle.size()));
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
				modellSetAusnahmegenehmigungMapForResult,
				modellSetAusnahmegenehmigungListForToday,
				stichtagAusnahmegenehmigungMap,
				modellSetBestellungList,
				bestellungWertungMap); // Bestellung Wertung map is not calculated yet for VFW
	}

	// metoda počítá, jak započítávat Bestellung v daný den. Je to důležitá metoda, protože jsou zde podmínky.
	@Deprecated
	@Override
	public BCnBestellungWertungTyp isBestellungForToday(
			BCiDatePeriod aYearPeriod,
			BCiPlanerBestellungOTO aBestellung,
			BCiDatePeriod aHaendlerVertragPeriod,
			Date aCalculationDatum) {

		// Datum which store last bar end datum
		Date firstStartDatum;
		Date lastBarEndDatum = null;

		//////////////////
		// DARK GREEN
		//////////////////

		Date startDatumDarkGreen = aBestellung.getZulassungErfassungDatum();

		Date endDatumDarkGreen = getMinDatum(
				incrementDatumByTagen(aBestellung.getEndkundeZulassungErfassungDatum(), -1),
				incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), aBestellung.getVfwMaxHaltedauerInTagen() - 1),
				aHaendlerVertragPeriod.getEnd()
		);

		firstStartDatum = startDatumDarkGreen;

		if (startDatumDarkGreen != null && endDatumDarkGreen != null && endDatumDarkGreen.getTime() > startDatumDarkGreen.getTime()) {
			lastBarEndDatum = endDatumDarkGreen;
		}

		//////////////////
		// LIGHT GREEN
		//////////////////

		if (endDatumDarkGreen != null && endDatumDarkGreen.compareTo(aCalculationDatum) == 0) {

			Date startDatumLightGreen = incrementDatumByTagen(aCalculationDatum, 1);

			Date endDatumLightGreen = getMinDatum(
					incrementDatumByTagen(aBestellung.getEndkundeZulassungErfassungDatum(), -1),
					incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), aBestellung.getVfwMaxHaltedauerInTagen() - 1),
					aHaendlerVertragPeriod.getEnd()
			);

			if (firstStartDatum == null) {
				firstStartDatum = startDatumLightGreen;
			}

			lastBarEndDatum = endDatumLightGreen;
			if (endDatumLightGreen != null && startDatumLightGreen != null && lastBarEndDatum != null
					&& lastBarEndDatum.getTime() < endDatumLightGreen.getTime()) {
			}

		}

		lastBarEndDatum = BCsCommonUtils.getMidNight(lastBarEndDatum);
		boolean istBestellungForToday = lastBarEndDatum != null && istDatumInInterval(firstStartDatum, lastBarEndDatum, aCalculationDatum);

		if (istBestellungForToday) {
			return BCnBestellungWertungTyp.GUELTIG;
		}

		//////////////////
		// GREY
		//////////////////

		BCiDatePeriod karenzzeitPeriod = computeKarenzzeitPeriod(BCnModellSetGruppe.VFW, aBestellung, lastBarEndDatum, aYearPeriod);
		if (karenzzeitPeriod != null && istDatumInInterval(karenzzeitPeriod.getBegin(), karenzzeitPeriod.getEnd(), aCalculationDatum)) {
			return BCnBestellungWertungTyp.IN_KARENZZEIT;
		}

		return BCnBestellungWertungTyp.NONE;
	}

	// Method specific for VFW-2020
	@Override
	protected List<BCiPlanerItemBestellungOTO> getBestellungListForAllModellSets(int aJahr, Long aIdHauptHaendler) {

		List<BCcVVfwBestellung2020EO> eoList = this.vfwPlaner2020DAO.getBestellungListForAllModellSets(
				aIdHauptHaendler);
		List<BCiPlanerItemBestellungOTO> result = new ArrayList<>(eoList.size());
		for (BCcVVfwBestellung2020EO eo : eoList) {
			result.add(createPlanerItemBestellungOtoAccAbstractPlanerBestellungEO(eo));
		}
		return result;
	}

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
		List<BCcModellSetEO> modellSetEOList = new ArrayList<>(vfwPlaner2020DAO.getPlanerModellSetListForYear(aJahr));

		//////////////////////////////////////////////////////////////////////////////////////////////
		// Read all Bestellungen
		//////////////////////////////////////////////////////////////////////////////////////////////

		List<BCiPlanerBestellungOTO> bestellungList = vfwPlaner2020DAO.getBestellungList(aJahr, idHaendlerList);

		final Map<Long, BCiPlanerMinAnzahlOTO> modellSetsMinAnzahlMap;
		if (jvzEinstufungOrJvz != null) {
			modellSetsMinAnzahlMap = getAnzahlForModellGruppe(
					hauptHaendlerEO,
					aJahr,
					aCalculationForDate,
					modellSetGruppeTyp.getItemCode(),
					jvzEinstufungOrJvz,
					null);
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

		// Calculate sub tab data
		modellSetEOList.forEach(modellSetEO -> {

			// Get SubModellSets - zde počítáme čísla (special functionality for VFW-Planer only)
			List<BCcModellSetEO> listOfSubModellSets = modellSetEOList.stream()
					.filter(modellSet -> modellSetEO.getId().equals(modellSet.getIdModellSetAlsHaupt()))
					.collect(Collectors.toList());
			BCiPlanerMinAnzahlOTO modellSetMinAnzahlOTO = modellSetsMinAnzahlMap.get(modellSetEO.getId());
			// Add min and actual counts only at Haupt-ModellSets
			if (modellSetEO.getIdModellSetAlsHaupt() == null) {
				minAnzahlGesamt.addAndGet(modellSetMinAnzahlOTO.getMinAnzahl());
				aktuelleAnzahlGesamt.addAndGet(aktuelleAnzahlPerModellSet.get(modellSetEO.getId()).getAktuelleAnzahl());
			}

			// Nyní budeme řešit, kde jaké barvy
			BCiPlanerSubTabDataOTO subTabDataOTO = getPlanerDataForModellSet(
					aCalculationForDate,
					aJahr,
					modellSetGruppeTyp,
					hauptHaendlerEO,
					modellSetEO,
					listOfSubModellSets,
					bestellungList,
					modellSetMinAnzahlOTO,
					aktuelleAnzahlPerModellSet,
					modellSetAusnahmegenehmigungMap);
			subTabs.add(subTabDataOTO);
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
		getBestellungListAndSpreadThemToIndividualModellSetCaches(aJahr, idHauptHaendler, msCacheList);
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
//	public BCiPlanerCache getPlanerInputData(Integer aJahr, Date aCalculationForDate, Long aIdHaendler) {
//
//		//////////////////////////////////////////////////////////////////////////////////////////////
//		// Read information about dealer (group)
//		//////////////////////////////////////////////////////////////////////////////////////////////
//
//		BCnModellSetGruppe modellSetGruppeTyp = getModellSetGruppeTyp();
//		Long idHauptHaendler = haendlerCore.getHauptIdHaendler(aJahr, aIdHaendler);
//		BCcHaendlerEO hauptHaendlerEO = daoManager.getHaendlerDAO().getHaendler(idHauptHaendler);
//		List<Long> idHaendlerList = haendlerCore.getHaendlerListOfHaendlerInTheSameHaendlerGrp(aJahr, aIdHaendler);
//		BCnJvzType jvzType = BCnModellSetGruppe.getJVZType(modellSetGruppeTyp);
//		Integer jvzEinstufungOrJvz = haendlerCore.getHaendlerJvzEinstufungOrJvz(idHauptHaendler, aJahr, jvzType);
//		Map<Long, List<BCiDatePeriod>> haendlerVertragPeriodsMap = buildHaendlerVertragPeriodsMapForCalculationYear(aJahr, hauptHaendlerEO);
//		List<BCcModellSetEO> modellSetEOList = new ArrayList<>(vfwPlaner2020DAO.getPlanerModellSetListForYear(aJahr));
//
//		BCcHaendlerEO haendlerEO = daoManager.getHaendlerDAO().getHaendler(idHauptHaendler);
//		Integer jvz = haendlerCore.getHaendlerJvzEinstufungOrJvz(idHauptHaendler, aJahr, jvzType);
//
//		final Map<Long, BCiPlanerMinAnzahlOTO> modellSetsMinAnzahlMap;
//		if (jvz != null) {
//			modellSetsMinAnzahlMap = getAnzahlForModellGruppe(haendlerEO, aJahr, aCalculationForDate, modellSetGruppeTyp.getItemCode(), jvz);
//		} else {
//			modellSetsMinAnzahlMap = new HashMap<>();
//		}
//
//		BCcModellSetGruppeEO planerModellSetGruppe = planerDAO.getModellSetGruppeEO(modellSetGruppeTyp, aJahr);
//		List<BCcPlanerStichtagPeriodeErgebnisEO> stichtagPeriodeErgebnis = planerDAO.getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(
//				idHauptHaendler,
//				planerModellSetGruppe);
//
//		List<BCiPlanerBestellungOTO> bestellungList = vfwPlaner2020DAO.getBestellungList(aJahr, idHaendlerList);
//		List<BCcModellSetEO> modellSets = new ArrayList<>(vfwPlaner2020DAO.getPlanerModellSetListForYear(aJahr));
//
//		//////////////////////////////////////////////////////////////////////////////////////////////
//		// Make some calculation
//		//////////////////////////////////////////////////////////////////////////////////////////////
//
//		BCiPlanerErgebnisDataOTO calculationPlanerErgebnis = calculatePlanerErgebnis(
//				aJahr,
//				aCalculationForDate,
//				bestellungList,
//				modellSets,
//				haendlerEO,
//				modellSetsMinAnzahlMap,
//				stichtagPeriodeErgebnis);
//
//		Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> modellSetAusnahmegenehmigungMap = calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getModellSetAusnahmegenehmigungMap() : null;
//		List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungListForToday = calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getModellSetAusnahmegenehmigungListForToday() : null;
//		Map<Long, BCiPlanerAusnahmegenehmigungOTO> stichtagAusnahmegenehmigungMap = calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getStichtagAusnahmegenehmigungMap() : null;
//		Map<Long, List<Long>> modellSetBestellungMap = calculationPlanerErgebnis != null ? calculationPlanerErgebnis.getModellSetBestellungMap() : null;
//		Map<Long, BCiPlanerAktuelleAnzahlOTO> aktuelleAnzahlPerModellSet = calculationPlanerErgebnis.getAktuelleAnzahlPerModellSet();
//
//		//////////////////////////////////////////////////////////////////////////////////////////////
//		// Resolve planer sub-tabs
//		//////////////////////////////////////////////////////////////////////////////////////////////
//
//		AtomicInteger minAnzahlGesamt = new AtomicInteger();
//		AtomicInteger aktuelleAnzahlGesamt = new AtomicInteger();
//		List<BCiPlanerSubTabDataOTO> subTabs = new ArrayList<>();
//
//		// Calculate sub tab data
//		modellSets.forEach(modellSetEO -> {
//
//			// Get sub Modell - zde počítáme čísla
//			List<BCcModellSetEO> listOfSubModellSets = modellSets.stream()
//					.filter(modellSet -> modellSetEO.getId().equals(modellSet.getIdModellSetAlsHaupt()))
//					.collect(Collectors.toList());
//			BCiPlanerMinAnzahlOTO modellSetMinAnzahl = modellSetsMinAnzahlMap.get(modellSetEO.getId());
//			// Add min and actual counts only at Haupt-ModellSets
//			if (modellSetEO.getIdModellSetAlsHaupt() == null) {
//				minAnzahlGesamt.addAndGet(modellSetMinAnzahl.getMinAnzahl());
//				aktuelleAnzahlGesamt.addAndGet(aktuelleAnzahlPerModellSet.get(modellSetEO.getId()).getAktuelleAnzahl());
//			}
//
//			// Nyní budeme řešit, kde jaké barvy
//			BCiPlanerSubTabDataOTO subTabDataOTO = getPlanerDataForModellSet(
//					aCalculationForDate,
//					aJahr,
//					modellSetGruppeTyp,
//					haendlerEO,
//					modellSetEO,
//					listOfSubModellSets,
//					bestellungList,
//					modellSetMinAnzahl,
//					aktuelleAnzahlPerModellSet,
//					modellSetAusnahmegenehmigungMap);
//			subTabs.add(subTabDataOTO);
//		});
//
//
//		return new BCcPlanerCache(
//				aJahr,
//				aCalculationForDate,
//				haendlerEO,
//				idHaendlerList,
//				planerModellSetGruppe.getKarenzzeitInTagen(),
//				modellSets,
//				bestellungList,
//				modellSetsMinAnzahlMap,
//				jvz,
//				stichtagPeriodeErgebnis,
//				aktuelleAnzahlPerModellSet,
//				modellSetAusnahmegenehmigungMap,
//				modellSetAusnahmegenehmigungListForToday,
//				stichtagAusnahmegenehmigungMap,
//				modellSetBestellungMap,
//				subTabs,
//				minAnzahlGesamt.get(),
//				aktuelleAnzahlGesamt.get(),
//				null, /* HPTASK ladislav.nagy 23.04.2020 10:38  TODO BCREFACTORING*/
//				null /* HPTASK ladislav.nagy 23.04.2020 10:38  TODO BCREFACTORING*/);
//	}


	/////////////////////////////////////////////////////////////////////////////
	// LW report calculation
	////////////////////////////////////////////////////////////////////////////

//	@Override
//	public BCiVfwPlanerReportOTO calculateVfwReportData(int aJahr, Date aCalculationDate) {
//		BCiCommonPlanerDAO planerDAO = daoManager.getPlanerDAO();
//		BCiHaendlerDAO haendlerDAO = daoManager.getHaendlerDAO();
//
//		BCcModellSetGruppeEO planerModellSetGruppe = planerDAO.getModellSetGruppeEO(getModellSetGruppeTyp(), aJahr);
//
//		List<BCiReportHaendlerOTO> reportHaendlerOTOList = new ArrayList<>();
//		List<BCcHaendlerEO> haendlerList = haendlerDAO.getAktivHaendlerEOList(aCalculationDate, BCnJvzType.VFW, null);
//
//		for (BCcHaendlerEO haendlerEO : haendlerList) {
//			Long idHaendler = haendlerEO.getIdHaendler();
//
//			Integer jvz = haendlerCore.getJvz(idHaendler, aJahr);
//			Integer jvzEinstufung = haendlerCore.getJvzEinstufung(idHaendler, aJahr, BCnJvzType.VFW);
//
//			if (haendlerDAO.isHaendlerNeuwagenVertragAktivAndJvzDefined(idHaendler, aCalculationDate, BCnJvzType.VFW)) {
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
//				// Vorführwagen aktuelle
//				////////////////////////////////////////////////////////////////////////////
//
//				BCiPlanerCache inputData = getPlanerInputData(aJahr, aCalculationDate, idHaendler);
//
//				BCiPlanerErgebnisDataOTO dataWithoutMinAnzahl = calculatePlanerErgebnis(
//						aJahr,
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
//						BCnModellSetGruppe.VFW);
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
//				}
//
//				int anzahlFehlenderFahrzeuge = calculateAnzahlFehlenderFahrzeuge(
//						haendlerEO,
//						aCalculationDate,
//						modellSetTree,
//						modellSetMindAnzahlWithCurrentState);
//
//				/////////////////////////////////////////////////////////////////////////////
//				// Vorführwagen per Stichtag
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
//						BCnModellSetGruppe.VFW,
//						inputData.getObsoleteBestellungenList(),
//						inputData.getObsoleteModellSetsList(),
//						inputData.getObsoleteModellSetsMinAnzahlMap());
//
//				boolean isPartOfHaendlerGruppe = haendlerCore.getIsPartOfHaendlerGruppe(aJahr, haendlerEO.getIdHaendler());
//
//				int aktuelleGueltig = (int) inputData.getObsoleteBestellungenList().stream().filter(bestellung ->
//						dataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung()) != null
//								&& dataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung())
//								== BCnBestellungWertungTyp.GUELTIG).count();
//
//				AtomicInteger ausnahmegenehmigungenInsgesamt = new AtomicInteger(0);
//				dataWithoutMinAnzahl.getModellSetAusnahmegenehmigungListForToday()
//						.forEach(as -> ausnahmegenehmigungenInsgesamt.addAndGet(as.getModellSetAnzahlFzg())
//						);
//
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
//						aktuelleGueltig,
//						aktuelleErgebnisForHaendler.getAnzahlGrau(),
//						aktuelleErgebnisForHaendler.getAnzahlRot(),
//						aktuelleReportStichtagData.getMindestbestand(),
//						aktuelleReportStichtagData.getAnzahlMonatErfuellt() == aktuelleReportStichtagData.getLagerwagenPerStichtag().size(),
//						ausnahmegenehmigungenInsgesamt.get()));
//			}
//
//		}
//
//		// It means end of Report data preparing
//		Date reportDataErstellt = new Date();
//		// Datenstand for Report data
//		Date reportDatenstand = getLastDatenverarbeitungForImportDwhDatenPrgCode();
//
//		return vfwPlanerTOHelper.fillVfwPlanerReportOTO(
//				new BCcgdVfwPlanerReportOTO(),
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

		// Counters which calculate bars for today
		AtomicInteger greenCount = new AtomicInteger(0);
		AtomicInteger greyCount = new AtomicInteger(0);
		AtomicInteger orangeCount = new AtomicInteger(0);

		AtomicInteger modellSetGreenBar = new AtomicInteger(0);
		AtomicInteger modellSetOrangeBar = new AtomicInteger(0);
		AtomicInteger modellSetGreyBar = new AtomicInteger(0);

		// Colors for EO object for values GRAU and ROT
		AtomicInteger anzahlGrey = new AtomicInteger(0);
		AtomicInteger anzahlRot = new AtomicInteger(0);

		/* NPTASK ladislav.nagy 08.10.2019 22:25 Do not use 11 directly, but create one shared constant for it. */
		BCiDatePeriod haendlerVertragPeriod = haendlerCore.getHaendlerVertragPeriod(aHaendlerEO, 1L);
		Long idHaendler = aHaendlerEO.getIdHaendler();

		aModellSets.forEach(aModellSetEO -> {

			// Clear modell set
			modellSetGreenBar.set(0);
			modellSetOrangeBar.set(0);
			modellSetGreyBar.set(0);

			// Find sub modell set
			List<BCcModellSetEO> listOfSubModellSets = aModellSets.stream().filter(modellSet -> aModellSetEO.getId().equals(modellSet.getIdModellSetAlsHaupt())).collect(
					Collectors.toList());
			listOfSubModellSets.forEach(aSubModellSet -> {

				BCcCounterHelper calculatorHelperForSubModellSet = calculateErgebnisForOneModelSet(
						aCalculationDate,
						aSubModellSet,
						aModellSetGruppe,
						aBestellungList,
						aModellSetsMinAnzahlMap,
						idHaendler,
						haendlerVertragPeriod);

				//greenCount.addAndGet(calculatorHelperForSubModellSet.getGreenCount());
				//greyCount.addAndGet(calculatorHelperForSubModellSet.getGreyCount());
				orangeCount.addAndGet(calculatorHelperForSubModellSet.getOrangeCount());

				modellSetGreenBar.addAndGet(calculatorHelperForSubModellSet.getGreenCount());
				modellSetOrangeBar.addAndGet(calculatorHelperForSubModellSet.getOrangeCount());
				modellSetGreyBar.addAndGet(calculatorHelperForSubModellSet.getGreyCount());

			});

			BCcCounterHelper calculatorHelperForModellSet = calculateErgebnisForOneModelSet(
					aCalculationDate,
					aModellSetEO,
					aModellSetGruppe,
					aBestellungList,
					aModellSetsMinAnzahlMap,
					idHaendler,
					haendlerVertragPeriod);

			greenCount.addAndGet(calculatorHelperForModellSet.getGreenCount());
			greyCount.addAndGet(calculatorHelperForModellSet.getGreyCount());
			orangeCount.addAndGet(calculatorHelperForModellSet.getOrangeCount());

			modellSetGreenBar.addAndGet(calculatorHelperForModellSet.getGreenCount());
			modellSetOrangeBar.addAndGet(calculatorHelperForModellSet.getOrangeCount());
			modellSetGreyBar.addAndGet(calculatorHelperForModellSet.getGreyCount());

			Integer minAnzahl = aModellSetsMinAnzahlMap.get(aModellSetEO.getId()).getMinAnzahl();
			calculateAnzahl(
					aCalculationDate,
					aModellSetEO,
					minAnzahl,
					modellSetGreenBar,
					modellSetOrangeBar,
					modellSetGreyBar,
					anzahlGrey,
					anzahlRot);

		});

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

	////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//
	/* LPTASK Stefan Felber 12.03 09:16:57 Very BAD HACK. But refactoring wa too big, so this is like temporal stop, to get code running.
	    THIS NEEDS IMPROVEMENTS
	 */
	////////////////////////////////////////////////////////////////////////////////////////////////////////////

	@Deprecated
	@Autowired
	private BCiLwPlaner2020Core lwPlaner2020Core;

	@Deprecated
	@Override
	public BCiPlanerModelGrpResourceOTO processBestellung(
			BCnModellSetGruppe aModellSetGruppe,
			Date aToday,
			BCiDatePeriod aYearPeriod,
			BCiDatePeriod aHaendlerVertragPeriod,
			BCcModellSetEO aModellSetLwEO,
			BCiPlanerBestellungOTO aBestellungEO) {
		return lwPlaner2020Core.processBestellung(aModellSetGruppe, aToday, aYearPeriod, aHaendlerVertragPeriod, aModellSetLwEO, aBestellungEO);
	}
}
