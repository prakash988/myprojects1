package com.bcpraha.prj.hdsm.bl.core.planer.cache;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedGesamtOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;

/**
 * <p>
 * Title: {@link BCiPlanerCache}
 * </p>
 * <p>
 * Description: Helping class which is use to send data to planer calculation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/28/2019 4:00 PM
 */
/* LPTASK ladislav.nagy 09.04.2020 12:12  Change it to TO ??? */
public interface BCiPlanerCache {

	/**
	 * @return the jahr
	 */
	Integer getJahr();

	/**
	 * @return Eo of the main dealer
	 */
	BCcHaendlerEO getHauptHaendlerEO();

	/**
	 * @return a map with information about contracts of the HauptHaendler (it is enough to have there only contracts with VertragsArtID used in ModellSet definitions)
	 * 		[key] = VertragArtId
	 * 		[value] = Period in that the contract was valid
	 */
	Map<Long, List<BCiDatePeriod>> getHaendlerVertragPeriodMap();

	/**
	 * @return List of cache objects for individual ModellSets
	 */
	List<BCiPlanerModellSetCache> getModellSetCacheList();






	/**
	 * In case of LW planer contains objects of {@link com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcModellSetLwEO}
	 * In case of VFW planer contains objects of {@link com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcModellSetVfwEO}
	 * @return the modellSetsList
	 */
	List<BCcModellSetEO> getObsoleteModellSetsList();

	/**
	 * @return the Bestellungen list
	 */
	List<BCiPlanerBestellungOTO> getObsoleteBestellungenList();

	/**
	 * @return the modellSetsMinAnzahlMap
	 */
	Map<Long, BCiPlanerMinAnzahlOTO> getObsoleteModellSetsMinAnzahlMap();

	/**
	 * @return the jvz
	 */
	Integer getJvz();

	/**
	 * @return the idHaendlerList
	 */
	List<Long> getIdHaendlerList();

	/**
	 * @return count of days that can be counted as Karenzzeit (MOdellSetGruppe specific information)
	 */
	int getKarenzzeitInTagen();

	/**
	 * @return list of Stichtag Periode Ergebnis
	 */
	List<BCcPlanerStichtagPeriodeErgebnisEO> getStichtagPeriodeErgebnis();

	/**
	 * @return actual count for each Modell set - key is ID of ModellSet
	 */
	Map<Long, BCiPlanerAktuelleAnzahlOTO> getObsoleteAktuelleAnzahlPerModellSet();

	/**
	 * @return time for which is calculation created. Usually is used current time.
	 */
	Date getObsoleteCalculationForDateWithTime();

	/**
	 * @return date (without time) that is the calculation created for.
	 */
	Date getCalculationDateWithoutTime();

	/**
	 * @return the modellSetBestellungMap
	 */
	Map<Long, List<Long>> getObsoleteModellSetBestellungMap();

	/**
	 * This is only list of AG which were evaluated for today (= calculation date). Different modules needs  to know how many AG are
	 * "active" (=isBestellungForToday). In general dealer can have for the selected year and given modell set 10 AG but only 3 are
	 * active for day when calculation is executed.
	 *
	 * @return list of modell set Ausnahmegenehmigung which were evaluated for today (= calculation date).
	 */
	List<BCiPlanerAusnahmegenehmigungOTO> getObsoleteModellSetAusnahmegenehmigungListForCalculationDate();

	/**
	 * All modell set Ausnahmegenehmigung organized in map, where key is modell set ID and value is list of all Ausnahmegenehmigung
	 * (included with sub-modell set AGs).
	 *
	 * @return the modellSetAusnahmegenehmigungMap
	 */
	Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> getObsoleteModellSetAusnahmegenehmigungMap();

	/**
	 * @return the stichtagAusnahmegenehmigungMap where
	 * 		[key] = ID Stichtag Periode
	 * 		[value] = Ausnahmegenehmigung of Stichtag type
	 */
	Map<Long, BCiPlanerAusnahmegenehmigungOTO> geStichtagAusnahmegenehmigungMap();

	/**
	 * @return already calculated data for planer sub-tabs with colored bars.
	 */
	List<BCiPlanerSubTabDataOTO> getObsoletePlanerSubTabData();

	/**
	 * @return the aktuelleMessungMinAnzahl used in planer Uebersicht tab to show cumulative counts
	 */
	int getObsoleteAktuelleMessungMinAnzahl();

	/**
	 * @return the aktuelleMessungAktuelleAnzahl used in planer Uebersicht tab to show cumulative counts
	 */
	int getObsoleteAktuelleMessungAktuelleAnzahl();

	/**
	 * @return list of events (not colors!) as a result for the Gesamt evaluation.
	 * The list is not consolidated. There may be e.g. 3 GUELTIG events in a row.
	 * Each event contains details how exactly it was calculated. These details can be used for curious clients that want to know more
	 * (e.g. count of not fulfilled ModellSets.").
	 */
	List<BCiPlanerEventForNotConsolidatedGesamtOTO> getNotConsolidatedGesamtEventWithDetailsList();

	/**
	 * @return consolidated list of events (not colors!) as a result for the Gesamt evaluation.
	 * The list does not contain any details why the result is as it is.
	 */
	List<BCiPlanerEventOTO> getConsolidatedGesamtEventList();

}
