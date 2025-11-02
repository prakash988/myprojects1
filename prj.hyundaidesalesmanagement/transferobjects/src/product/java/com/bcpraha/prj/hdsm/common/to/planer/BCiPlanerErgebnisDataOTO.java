package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;

/**
 * <p>
 * Title: {@link BCiPlanerErgebnisDataOTO}
 * </p>
 * <p>
 * Description: Planer ergebnis data class which help pass data for planer ergebnis calculation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 5/30/2019 1:19 PM
 */
@BlTO
public interface BCiPlanerErgebnisDataOTO extends BCiPortletDataOTO {

	/**
	 * Gets modell set bestellung map
	 *
	 * @return Map where <b>key: </b> ID modell set,  <b>value: </b> ID bestellung
	 */
	Map<Long, List<Long>> getModellSetBestellungMap();

	/**
	 * Gets modell set Ausnahmegenehmigung map. Modell set contains all its own AG and additionally AGs of all its sub-modell sets.
	 *
	 * @return Map where <b>key: </b> ID modell set,  <b>value: </b> {@link BCiPlanerAusnahmegenehmigungOTO}
	 */
	Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> getModellSetAusnahmegenehmigungMap();

	/**
	 * @return list of modell set Ausnahmegenehmigung which were evaluated for today (= calculation date).
	 */
	List<BCiPlanerAusnahmegenehmigungOTO> getModellSetAusnahmegenehmigungListForToday();

	/**
	 * Gets Ausnahmegenehmigung map of Stichtagmessung
	 *
	 * @return Map where <b>key: </b> ID of Planer Stichtag Periode,  <b>value: </b> {@link BCiPlanerAusnahmegenehmigungOTO}
	 */
	Map<Long, BCiPlanerAusnahmegenehmigungOTO> getStichtagAusnahmegenehmigungMap();

	/**
	 * Gets bestellung Wertung map.
	 *
	 * @return Map where <b>key: </b> ID bestellung,  <b>value: </b> Wertung type of calculated bestellung
	 */
	Map<Long, BCnBestellungWertungTyp> getBestellungWertungMap();

	/**
	 * @return get map of aktuelle anzahl pre modell set
	 */
	Map<Long, BCiPlanerAktuelleAnzahlOTO> getAktuelleAnzahlPerModellSet();

}
