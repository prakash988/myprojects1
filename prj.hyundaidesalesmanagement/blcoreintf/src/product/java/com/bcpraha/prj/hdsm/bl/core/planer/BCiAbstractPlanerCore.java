package com.bcpraha.prj.hdsm.bl.core.planer;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;
import com.bcpraha.common.util.common.BCcKeyValuePair;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerRichtlinieEvaluationDeltaTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerModelGrpResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportModellSetDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportStichtagDataOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetMinAnzahlEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;

/**
 * <p>
 * Title: {@link BCiAbstractPlanerCore}
 * </p>
 * <p>
 * Description: Planer core interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/15/2019 11:10 AM
 */
public interface BCiAbstractPlanerCore {

	/**
	 * Gets planer pre-calculated data to be used as cache during calculation in different places in application.
	 *
	 * @param aJahr jahr
	 * @param aCalculationForDate this is usually current time
	 * @param aIdHaendler id haendler
	 * @return planer input data
	 */
	BCiPlanerCache getPlanerInputData(Integer aJahr, Date aCalculationForDate, Long aIdHaendler);

	/**
	 * Calculate planer ergebnis is use for calculation of portlet data and for planer stichtag ergebnis.
	 *
	 * @param aJahr year
	 * @param aDatum calculate planer ergebnis for datum
	 * @param aBestellungList bestellung list
	 * @param aModellSets modell set list
	 * @param aHaendlerEO haendler EO
	 * @param aModellSetsMinAnzahlMap min anzahl map
	 * @param aStichtagPeriodErgebnis stichtag period ergebnis list
	 * @return BCiPortletDataOTO which is filled with data for portlet
	 */
	BCiPortletDataOTO calculatePlanerErgebnis(
			Integer aJahr,
			Date aDatum,
			List<BCiPlanerBestellungOTO> aBestellungList,
			List<BCcModellSetEO> aModellSets,
			BCcHaendlerEO aHaendlerEO,
			Map<Long, BCiPlanerMinAnzahlOTO> aModellSetsMinAnzahlMap,
			List<BCcPlanerStichtagPeriodeErgebnisEO> aStichtagPeriodErgebnis);

	/**
	 * Calculate aktuelle ergebnis for haendler
	 *
	 * @param aCalculationDate calculation date
	 * @param aAktuellesErgebnisEO aktuelle ergebnis EO. To fill or update.
	 * @param aHaendlerEO a haendler EO
	 * @param aModellSetGruppe a modell set gruppe
	 * @param aBestellungList a bestellung list
	 * @param aModellSets a modell sets
	 * @param aModellSetsMinAnzahlMap a model set min anzahl map
	 * @return filled aktuelle ergebnis for haendler EO
	 */
	BCcPlanerAktuellesErgebnisEO calculateAktuelleErgebnisForHaendler(
			Date aCalculationDate,
			BCcPlanerAktuellesErgebnisEO aAktuellesErgebnisEO,
			BCcHaendlerEO aHaendlerEO,
			BCnModellSetGruppe aModellSetGruppe,
			List<BCiPlanerBestellungOTO> aBestellungList,
			List<BCcModellSetEO> aModellSets,
			Map<Long, BCiPlanerMinAnzahlOTO> aModellSetsMinAnzahlMap);

	/**
	 * Gets planer sub tab data
	 *
	 * @param aCalculationForDate for which time is calculation executed (usually current time)
	 * @param aJahr jahr
	 * @param aHaendlerEO haendler EO
	 * @param aModellSetGruppe modell set gruppe type
	 * @param aModellSetLwEO modell set LW eo
	 * @param aSubModellList sub modell list
	 * @param aBestellungEOList list of bestellung
	 * @param aModellSetMinAnzahl modell set min anzahl
	 * @param aAktuelleErgebnisPerModellSet for each Modell set contains actual number of cars calculated for the aCalculationForDate
	 * @param aModellSetAusnahmegenehmigungMap modell set Ausnahmegenehmigung map
	 * @return sub tab data for modell set
	 */
	BCiPlanerSubTabDataOTO getPlanerDataForModellSet(
			Date aCalculationForDate,
			Integer aJahr,
			BCnModellSetGruppe aModellSetGruppe,
			BCcHaendlerEO aHaendlerEO,
			BCcModellSetEO aModellSetLwEO,
			List<BCcModellSetEO> aSubModellList,
			List<BCiPlanerBestellungOTO> aBestellungEOList,
			BCiPlanerMinAnzahlOTO aModellSetMinAnzahl,
			Map<Long, BCiPlanerAktuelleAnzahlOTO> aAktuelleErgebnisPerModellSet,
			Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> aModellSetAusnahmegenehmigungMap);

	/**
	 * Get data for gesamt line in uebersicht
	 *
	 * @param aJahr jahr
	 * @param aCalculationDatum calculation date
	 * @param aSubTabDataList sub tab data list
	 * @param aMinAnzahl min anzahl
	 * @return List of events
	 */
	List<BCiEventOTO> getDataForGesamt(Integer aJahr, Date aCalculationDatum, List<BCiPlanerSubTabDataOTO> aSubTabDataList, int aMinAnzahl);

	/**
	 * Process Ausnahmegenehmigung and return resource data
	 *
	 * @param aAusnahmegenehmigung Ausnahmegenehmigung EO
	 * @param aHaendlerEO haendler EO
	 * @return Ausnahmegenehmigung Resource OTO
	 */
	BCiPlanerAusnahmegenehmigungResourceOTO processAusnahmegenehmigung(
			BCiPlanerAusnahmegenehmigungOTO aAusnahmegenehmigung,
			BCcHaendlerEO aHaendlerEO);

	/**
	 * Check if bestellung match match with today
	 *
	 * @param aYearPeriod year period
	 * @param aBestellung bestellung
	 * @param aHaendlerVertragPeriod haendler vertrag period
	 * @param aDatum datum
	 * @return BCnBestellungWertungTyp
	 */
	BCnBestellungWertungTyp isBestellungForToday(
			BCiDatePeriod aYearPeriod,
			BCiPlanerBestellungOTO aBestellung,
			BCiDatePeriod aHaendlerVertragPeriod,
			Date aDatum);

	/**
	 * Process bestellung and return resource data
	 *
	 * @param aModellSetGruppe modell set gruppe
	 * @param aToday today
	 * @param aYearPeriod year period
	 * @param aHaendlerVertragPeriod haendler vertrag period
	 * @param aModellSetLwEO modell set LW eo
	 * @param aBestellungEO list of bestellung
	 * @return planer model grp resource oto
	 */
	BCiPlanerModelGrpResourceOTO processBestellung(
			BCnModellSetGruppe aModellSetGruppe, Date aToday, BCiDatePeriod aYearPeriod,
			BCiDatePeriod aHaendlerVertragPeriod,
			BCcModellSetEO aModellSetLwEO,
			BCiPlanerBestellungOTO aBestellungEO);

	// =======================================================================================================================================

	/**
	 * Gets anzahl values for modell gruppe
	 *
	 * @param aHaendlerEO Haendler is needed to get all his Vertrag
	 * @param aJahr jahr for which data should be returned
	 * @param aCalculationDate calculation date
	 * @param aNutzungType type of modell set
	 * @param aJvz JVZ
	 * @return Map of modell set IDs and min anzahl
	 */
	Map<Long, BCiPlanerMinAnzahlOTO> getAnzahlForModellGruppe(
			BCcHaendlerEO aHaendlerEO,
			int aJahr,
			Date aCalculationDate,
			String aNutzungType,
			int aJvz,
			List<BCiPlusMinAnzahlHhOTO> aPlusMinAnzahlHhOTOList);

	/**
	 * @param aJahr year
	 * @param aNutzungType type of ModellSetGruppe
	 * @param aJvzEinstufungOrJvz JVZ-Einstufung -of JVZ. It means dealer size that is relevant for the identification of the Stufe.
	 * @return Map with min counts for ModellSets according to the Stufen (size of the main dealer).
	 * 		The result is influenced neither by the begin and end of dealer contracts nor by the tiome periods that the ModellSet has to be fulfilled in.
	 */
	Map<Long, BCiPlanerMinAnzahlOTO> getMinAnzahlForModellSetsAccToStufen(
			int aJahr,
			String aNutzungType,
			int aJvzEinstufungOrJvz,
			List<BCiPlusMinAnzahlHhOTO> aPlusMinAnzahlHhOTOList);

	/**
	 * Gets planer input data without modell set
	 *
	 * @param aRequestJahr jahr
	 * @param aCalculationDate calculation date
	 * @param aRequestIdHaendler id of haendler
	 * @param aModellSetGruppe modell gruppe
	 * @return BCiPlanerInputData with filled data
	 */
	BCiPlanerCache getPlanerInputDataWithoutModellSet(
			Integer aRequestJahr,
			Date aCalculationDate,
			Long aRequestIdHaendler,
			BCnModellSetGruppe aModellSetGruppe,
			List<BCiPlusMinAnzahlHhOTO> aPlusMinAnzahlHhOTOList);

//	/**
//	 * Calculate data for portlet from aktuelle ergebnis calculation data
//	 *
//	 * @param aDataWithoutMinAnzahl data from aktuelle ergebnis
//	 * @param aInputData input data
//	 * @param aModellSetGruppe modell set gruppe
//	 * @return Data for portlet
//	 */
//	BCiPortletDataOTO calculatePortletDataWithMinAnzahl(
//			BCiPortletDataOTO aDataWithoutMinAnzahl,
//			BCiPlanerCache aInputData,
//			BCnModellSetGruppe aModellSetGruppe);

	/**
	 * Check if modell set should be displayed on presentation layer (Portlet or Planer).
	 *
	 * @param aHaendlerEO a tested dealer (main dealer)
	 * @param aModellSet a tested ModellSet
	 * @param aCalculationDate a calculation date
	 * @return <b>True</b> the dealer (its group) has to fulfill the ModellSet on the calculation date
	 */
	boolean hasHaendlerToFulfillModellSetOnCalculationDate(BCcHaendlerEO aHaendlerEO, BCcModellSetEO aModellSet, Date aCalculationDate);

	/**
	 * Get modell set map:
	 * - key: model set name
	 * - value: model set id
	 *
	 * @param aInputData model set list
	 * @return modells set map with name and it ID
	 */
	Map<String, Integer> getModelSetList(BCiPlanerCache aInputData);

	/**
	 * Get last datenverarbeitung for import
	 *
	 * @return Date
	 */
	Date getLastDatenverarbeitungForImportDwhDatenPrgCode();

	/**
	 * Calculate aktuelle report data for modell set
	 *
	 * @param aInputData input data
	 * @param aDataWithoutMinAnzahl data without min anzahl
	 * @param aModellSetGruppe modell set gruppe
	 * @return BCiAktuelleReportModellSetDataOTO
	 */
	BCiAktuelleReportModellSetDataOTO calculateAktuelleReportDataForModellSet(
			BCiPlanerCache aInputData,
			BCiPlanerErgebnisDataOTO aDataWithoutMinAnzahl,
			BCnModellSetGruppe aModellSetGruppe);

	/**
	 * Calculate aktuelle report data for stichtags
	 *
	 * @param aInputData input data
	 * @param aIdHaendler id haendler
	 * @param aPlanerModellSetGruppe planer modell set gruppe
	 * @return BCiAktuelleReportStichtagDataOTO
	 */
	BCiAktuelleReportStichtagDataOTO calculateAktuelleReportDataForStichtags(
			BCiPlanerCache aInputData,
			Long aIdHaendler,
			BCcModellSetGruppeEO aPlanerModellSetGruppe);

	/**
	 * Compute period for Karenzzeit of the given Bestellung.
	 *
	 * @param aModellSetGruppe {@link BCnModellSetGruppe#LW} and {@link BCnModellSetGruppe#VFW} have different pre-conditions
	 * @param aBestellung the Bestellung for which to compute Karenzzeit period
	 * @param aDesiredStartOfKarenzzeitPeriod the date from which is desired to start Karenzzeit in case all pre-conditions are full filled.
	 * @param aYearPeriod Karenzzeit period has to be at least partially part of the year defined by this year period
	 * @return computed Karenzzeit period if all pre-conditions are full filled or return {@code null}.
	 */
	BCiDatePeriod computeKarenzzeitPeriod(
			BCnModellSetGruppe aModellSetGruppe,
			BCiPlanerBestellungOTO aBestellung,
			Date aDesiredStartOfKarenzzeitPeriod,
			BCiDatePeriod aYearPeriod);

	/**
	 * Routine to load all planer Ausnahmegenehmigungen of the given Haendler for the selected year and modell set group.
	 * Method can be used to load either list of all Stichtagmessung Ausnahmegenehmigungen or list of modell set Ausnahmegenehmigungen.
	 *
	 * @param aIdHaendler the haendler
	 * @param aJahr for the selected year
	 * @param aModellSetGruppe for which modell set
	 * @param aAusnahmegenehmigungType list contains only Ausnahmegenehmigungen of the given type
	 * @return the list of haendler Ausnahmegenehmigungen of the defined type, created during the selected year. Can be {@code empty}.
	 */
	List<BCiPlanerAusnahmegenehmigungOTO> getPlanerAusnahmegenehmigungList(
			Long aIdHaendler,
			Integer aJahr,
			BCnModellSetGruppe aModellSetGruppe,
			BCnAusnahmegenehmigungType aAusnahmegenehmigungType);

	/**
	 * Method to build map with master modell sets and theirs list of sub modell sets.
	 *
	 * @param aModellSetList modell set list from which to build map of master modell sets
	 * @return map where [key] are only master modell sets and [value] is key/pair where key is modell set and  list is list of sub modell sets
	 * 		of the corresponding master modell set.
	 */
	Map<Long, BCiKeyValueOTO<BCcModellSetEO, List<BCcModellSetEO>>> buildModellSetTree(List<? extends BCcModellSetEO> aModellSetList);

	/**
	 * Common method to calculate Anzahl Fehlender Fahrzeuge - this is currently used in two cases. One on live data for LW, VFW planers and
	 * second time on archived data stored during Stichtagmessung.
	 *
	 * @param aHaendlerEO tested dealer
	 * @param aCalculationDate calculation date
	 * @param aModellSetTree key is master modell set ID, value is list of sub modell sets
	 * @param aModellSetMindAnzahlWithCurrentState key is modell set ID, value is object containing data about Mind. Anzahl and Ist Anzahl of modell set
	 * @return anzahl fehlender fahrzeuge based on input data
	 */
	int calculateAnzahlFehlenderFahrzeuge(
			BCcHaendlerEO aHaendlerEO,
			Date aCalculationDate,
			Map<Long, BCiKeyValueOTO<BCcModellSetEO, List<BCcModellSetEO>>> aModellSetTree,
			Map<Long, BCcKeyValuePair<Integer, Integer>> aModellSetMindAnzahlWithCurrentState);

//	/**
//	 * Common method to computed a number which represents minimal count of cars to fulfill modell set. If modell set has defined a Vertrag then
//	 * it test if Vertrag is valid at least one day in the year. In case it is not valid during whole year it returns 0.
//	 *
//	 * @param aJahr year for which is modell set min anzahl evaluated
//	 * @param aCalculationDate calculation date
//	 * @param aModellSetEO modell set that is evaluated
//	 * @param aModellSetMinAnzahlEO contains modell set min anzahl
//	 * @param aModellSetVertragPeriod can be {@code null}, if modell set is limited by Vertrag then has to be {@code not null}.
//	 * @return modell set min anzahl
//	 */
//	int calculateModellSetMinAnzahl(
//			int aJahr,
//			Date aCalculationDate,
//			BCcModellSetEO aModellSetEO,
//			BCcModellSetMinAnzahlEO aModellSetMinAnzahlEO,
//			BCiDatePeriod aModellSetVertragPeriod);

	/**
	 * @param aSummedDelta summed delta object that has to be analysed
	 * @param aUseAlsoKarenzzeit says whether also Bestellungen in the Karenzzeit has be taken into consideration
	 * @param aUseAlsoAusnahmegenehmigungen says whether the count of Ausnahmegenehmigungen should be added to the result
	 * @return count of Unterschiedliche Modelle according to the summed delta object.
	 */
	int calculateCountOfUnterschiedlicheModelleFromSummedEvaluationDelta(
			BCiPlanerRichtlinieEvaluationDeltaTO aSummedDelta,
			boolean aUseAlsoKarenzzeit,
			boolean aUseAlsoAusnahmegenehmigungen);

	/**
	 * @param aModellSetCache ModellSetCache that is beeing evaluated (it is used to get count of the requested Bestellungen)
	 * @param aPlanerEventForNotConsolidatedRichtlinie objects contains information about EventTyp (e.g. TEST_STOP) and also information about summed delta
	 * @param aUseAlsoKarenzzeit says whether also Bestellungen in the Karenzzeit has be taken into consideration
	 * @param aUseAlsoAusnahmegenehmigungen says whether the count of Ausnahmegenehmigungen should be added to the result
	 * @return count of Bestellungen (according to summed delta object) that are above the minimal limit.
	 * 		Negative result means not fulfilled (e.g. -2 means two Bestellungen are missing).
	 * 		A positive result means fulfilled (e.g. +2 means two Bestellungen above the limit).
	 * 		Result zero means that the required amount was exactly fulfilled (it means no Bestellung could be removed without breaking of the rules).
	 * 		It calculates count of Bestellungen above limit and count of AnzahlUnterschiedlicherModelle above limit.
	 * 		If MinAnzahlUnterschiedlicherModelle is not fulfilled then it returns the worse result from fulfilling of total count and fulfilling of MinAnzahlUnterschiedlicherModelle,
	 * 		otherwise it returns fulfilling of total count of requested Bestellungen.
	 */
	int calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
			BCiPlanerModellSetCache aModellSetCache,
			BCiPlanerEventForNotConsolidatedRichtlinieOTO aPlanerEventForNotConsolidatedRichtlinie,
			boolean aUseAlsoKarenzzeit,
			boolean aUseAlsoAusnahmegenehmigungen);

	/**
	 * It throws an exception when the requested ModellSet is not found.
	 *
	 * @param aIdModellSet
	 * @param aModellSetCacheList
	 * @return ModellSetCache of ModellSet given by the first parameter. The method searches for the ModellSetCache in the list given by the second parameter.
	 */
	BCiPlanerModellSetCache findModellSetCacheWithIdModellSet(
			final Long aIdModellSet,
			final List<BCiPlanerModellSetCache> aModellSetCacheList);
}