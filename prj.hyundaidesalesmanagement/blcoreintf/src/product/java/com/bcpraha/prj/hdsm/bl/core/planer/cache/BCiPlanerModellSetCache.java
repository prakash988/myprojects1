package com.bcpraha.prj.hdsm.bl.core.planer.cache;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;

/**
 * <p>
 * Title: {@link BCiPlanerModellSetCache}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 09.04.2020 12:19
 */
public interface BCiPlanerModellSetCache {

	/**
	 * In case of LW planer contains objects of {@link com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcModellSetLwEO}
	 * In case of VFW planer contains objects of {@link com.bcpraha.prj.hdsm.dal.eo.planer.vfwplaner.BCcModellSetVfwEO}
	 * @return the modellSetsList
	 */
	/* LPTASK ladislav.nagy 09.04.2020 12:23  Or use generics ??? */
	BCcModellSetEO getModellSetEO();

	/**
	 * @return list of periods that has the ModellSet be fulfilled in
	 */
	/* HPTASK ladislav.nagy 19.04.2020 22:47  Choose a name acco to DB. */
	List<BCiDatePeriod> getModellSetTestPeriods();

	/**
	 * @return MinAnzahl of the given ModellSet according to the defined Stufen (= acc. to the dealer size).
	 */
	BCiPlanerMinAnzahlOTO getMinAnzahlAccToStufen();

	/**
	 * @return A list of Bestellungen or Ausnahmegenehmigungen that are counted for the given ModellSet at least one day within the given year.
	 */
	List<BCiPlanerItemOTO> getPlanerItemList();

	/**
	 * @return list of events (not colors!) as a result for the current ModellSet.
	 * The list ios not consolidated. There may be e.g. 3 GUELTIG events in a row.
	 * Each event contains details how exactly it was calculated. These details can be used for curious clients that want to know more
	 * (e.g. report "Zusätzlich zu ersetzen (Karenzzeit läuft).").
	 */
	List<BCiPlanerEventForNotConsolidatedRichtlinieOTO> getNotConsolidatedRichtlinieEventWithDetailsList();

	/**
	 * @return consolidated list of events (not colors!) as a result for the current ModellSet.
	 * The list does not contain any details why the result is as it is.
	 */
	List<BCiPlanerEventOTO> getConsolidatedRichtlinieEventList();


	/* NPTASK ladislav.nagy 19.05.2020 21:46  Do I keep the "find" methods here or move them into AbstractCore and make a TO from this class? */

	BCiPlanerEventForNotConsolidatedRichtlinieOTO findNotConsolidatedRichtlinieEventWithDetailsForADate(Date aCalculationDate);


//	/**
//	 * @return the aktuelleMessungMinAnzahl used in planer Uebersicht tab to show cumulative counts
//	 */
//	int getAktuelleMessungMinAnzahl();
//
//	/* HPTASK ladislav.nagy 16.04.2020 12:02  Do I need it? I can calculate it from planerItemList. */
//	/**
//	 * @return the aktuelleMessungAktuelleAnzahl used in planer Uebersicht tab to show cumulative counts
//	 */
//	int getAktuelleMessungIstAnzahl();

}
