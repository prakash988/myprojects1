package com.bcpraha.prj.hdsm.bl.core.planer.cache;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.time.DateUtils;
import org.apache.http.annotation.Obsolete;

import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedGesamtOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;

/**
 * <p>
 * Title: {@link BCcPlanerCache}
 * </p>
 * <p>
 * Description: Class which is responsible for transfer data to calculation methods
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/28/2019 3:59 PM
 */
public class BCcPlanerCache implements BCiPlanerCache {

	private Integer jahr;
	private List<BCiPlanerModellSetCache> modellSetCacheList;
	private Date calculationForDate;
	private Date calculationDateWithoutTime;
	private Integer jvz;
	private BCcHaendlerEO haendlerEO;
	private Map<Long, List<BCiDatePeriod>> haendlerVertragPeriodMap;
	private List<BCcModellSetEO> modellSetsList;
	private List<BCiPlanerBestellungOTO> bestellungenList;
	private Map<Long, BCiPlanerMinAnzahlOTO> modellSetsMinAnzahlMap;
	private List<Long> idHaendlerList;
	private int karenzzeitInTagen;
	private List<BCcPlanerStichtagPeriodeErgebnisEO> stichtagPeriodeErgebnis;
	private Map<Long, BCiPlanerAktuelleAnzahlOTO> aktuelleErgebnisPerModellSet;
	private Map<Long, List<Long>> modellSetBestellungMap;
	private Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> modellSetAusnahmegenehmigungMap;
	private List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungListForToday;
	private Map<Long, BCiPlanerAusnahmegenehmigungOTO> stichtagAusnahmegenehmigungMap;
	private List<BCiPlanerSubTabDataOTO> planerSubTabs;
	private int aktuelleMessungMinAnzahl;
	private int aktuelleMessungAktuelleAnzahl;
	private List<BCiPlanerEventForNotConsolidatedGesamtOTO> notConsolidatedGesamtEventWithDetailsList;
	private List<BCiPlanerEventOTO> consolidatedGesamtEventList;

	/**
	 * Constructor
	 *
	 * @param aJahr jahr
	 * @param aCalculationForDate datum for which data will be calculated
	 * @param aHaendlerEO haendler EO
	 * @param aIdHaendlerList list of haendler ids
	 * @param aModellSetsList modell sets list
	 * @param aModellSetsMinAnzahlMap a modell set min anzahl map
	 * @param aBestellungenList Bestellungen
	 * @param aJvz jvz
	 * @param aStichtagPeriodeErgebnis stichtag period ergebnis list
	 * @param aModellSetBestellungMap modell set bestellung map
	 * @param aModellSetAusnahmegenehmigungMap modell set ausnahmegenehmigung map
	 * @param aModellSetAusnahmegenehmigungListForToday list of modell set ausnahmegenehmigungen for calculated day
	 * @param aStichtagAusnahmegenehmigungMap stichtag ausnahmegenehmigung map
	 * @param aAktuelleErgebnisPerModellSet aktuelle ergebnis map
	 * @param aPlanerSubTabs
	 */
	public BCcPlanerCache(
			Integer aJahr,
			Date aCalculationForDate,
			BCcHaendlerEO aHaendlerEO,
			List<Long> aIdHaendlerList,
			final int aKarenzzeitInTagen,
			List<BCcModellSetEO> aModellSetsList,
			List<BCiPlanerBestellungOTO> aBestellungenList,
			Map<Long, BCiPlanerMinAnzahlOTO> aModellSetsMinAnzahlMap, Integer aJvz,
			List<BCcPlanerStichtagPeriodeErgebnisEO> aStichtagPeriodeErgebnis,
			Map<Long, BCiPlanerAktuelleAnzahlOTO> aAktuelleErgebnisPerModellSet,
			Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> aModellSetAusnahmegenehmigungMap,
			List<BCiPlanerAusnahmegenehmigungOTO> aModellSetAusnahmegenehmigungListForToday,
			Map<Long, BCiPlanerAusnahmegenehmigungOTO> aStichtagAusnahmegenehmigungMap,
			Map<Long, List<Long>> aModellSetBestellungMap,
			List<BCiPlanerSubTabDataOTO> aPlanerSubTabs,
			final int aAktuelleMessungMinAnzahl,
			final int aAktuelleMessungAktuelleAnzahl,

			Map<Long, List<BCiDatePeriod>> aHaendlerVertragPeriodMap,
			List<BCiPlanerModellSetCache> aModellSetCacheList) {

		this.jahr = aJahr;
		this.calculationForDate = aCalculationForDate;
		this.calculationDateWithoutTime = DateUtils.truncate(aCalculationForDate, Calendar.DATE);
		this.haendlerEO = aHaendlerEO;
		this.idHaendlerList = aIdHaendlerList;
		this.karenzzeitInTagen = aKarenzzeitInTagen;
		this.modellSetsList = aModellSetsList;
		this.bestellungenList = aBestellungenList;
		this.modellSetsMinAnzahlMap = aModellSetsMinAnzahlMap;
		this.jvz = aJvz;
		this.stichtagPeriodeErgebnis = aStichtagPeriodeErgebnis;
		this.aktuelleErgebnisPerModellSet = aAktuelleErgebnisPerModellSet;

		// Initialize aktuelle ergebnis if it is null
		if (aktuelleErgebnisPerModellSet == null) {
			aktuelleErgebnisPerModellSet = new HashMap<>();
		}

		/* HPTASK Stefan Felber 06.11 17:49:58 Analyze if this code here is really needed. */
		// Fill aktuelle ergebnis per modell set if data is missing add 0 values for modell set
		aModellSetsList.forEach(modellSet -> {
			if (!aktuelleErgebnisPerModellSet.values().stream().filter(aktuelleAnzahlErgebnis -> aktuelleAnzahlErgebnis.getIdModellSet().equals(
					modellSet.getId())).findAny().isPresent()) {
				BCigdPlanerAktuelleAnzahlOTO aktuelleAnzahlOTO = new BCcgdPlanerAktuelleAnzahlOTO();
				aktuelleAnzahlOTO.setIdModellSet(modellSet.getId());
				aktuelleAnzahlOTO.setModellSetName(modellSet.getName());
				aktuelleAnzahlOTO.setAktuelleAnzahl(0);
				aktuelleAnzahlOTO.setAktuelleAnzahlUnterschiedlicherModelle(0);
				aktuelleErgebnisPerModellSet.put(modellSet.getId(), aktuelleAnzahlOTO);
			}
		});

		this.modellSetAusnahmegenehmigungMap = aModellSetAusnahmegenehmigungMap;
		this.modellSetAusnahmegenehmigungListForToday = aModellSetAusnahmegenehmigungListForToday;
		this.stichtagAusnahmegenehmigungMap = aStichtagAusnahmegenehmigungMap;
		this.modellSetBestellungMap = aModellSetBestellungMap;
		this.planerSubTabs = aPlanerSubTabs;
		this.aktuelleMessungMinAnzahl = aAktuelleMessungMinAnzahl;
		this.aktuelleMessungAktuelleAnzahl = aAktuelleMessungAktuelleAnzahl;

		this.haendlerVertragPeriodMap = aHaendlerVertragPeriodMap;
		this.modellSetCacheList = aModellSetCacheList;
		this.notConsolidatedGesamtEventWithDetailsList = new ArrayList<>();
		this.consolidatedGesamtEventList = new ArrayList<>();
	}

	/**
	 * Constructor
	 *
	 * @param aJahr jahr
	 * @param aHaendlerEO haendler EO
	 * @param aIdHaendlerList list of haendler ids
	 * @param aModellSetsMinAnzahlMap a modell set min anzahl map
	 * @param aJvz jvz
	 * @param aStichtagPeriodeErgebnis stichtag period ergebnis list
	 */
	public BCcPlanerCache(
			Integer aJahr,
			BCcHaendlerEO aHaendlerEO, List<Long> aIdHaendlerList, Map<Long, BCiPlanerMinAnzahlOTO> aModellSetsMinAnzahlMap, Integer aJvz,
			List<BCcPlanerStichtagPeriodeErgebnisEO> aStichtagPeriodeErgebnis) {
		this.jahr = aJahr;
		this.haendlerEO = aHaendlerEO;
		this.idHaendlerList = aIdHaendlerList;
		this.modellSetsMinAnzahlMap = aModellSetsMinAnzahlMap;
		this.jvz = aJvz;
		this.bestellungenList = null;
		this.modellSetsList = null;
		this.stichtagPeriodeErgebnis = aStichtagPeriodeErgebnis;
	}

	@Override
	public Integer getJahr() {
		return jahr;
	}

	@Override
	public BCcHaendlerEO getHauptHaendlerEO() {
		return haendlerEO;
	}

	/**
	 * @return the haendlerVertragPeriodMap
	 */
	@Override
	public Map<Long, List<BCiDatePeriod>> getHaendlerVertragPeriodMap() {
		return haendlerVertragPeriodMap;
	}

	@Override
	public List<BCiPlanerModellSetCache> getModellSetCacheList() {
		return modellSetCacheList;
	}

	@Override
	public List<BCcModellSetEO> getObsoleteModellSetsList() {
		return modellSetsList;
	}

	@Override
	public List<BCiPlanerBestellungOTO> getObsoleteBestellungenList() {
		return bestellungenList;
	}

	@Override
	public Map<Long, BCiPlanerMinAnzahlOTO> getObsoleteModellSetsMinAnzahlMap() {
		return modellSetsMinAnzahlMap;
	}

	@Override
	public Integer getJvz() {
		return jvz;
	}

	@Override
	public List<Long> getIdHaendlerList() {
		return idHaendlerList;
	}

	@Override
	public int getKarenzzeitInTagen() {
		return karenzzeitInTagen;
	}

	@Override
	public List<BCcPlanerStichtagPeriodeErgebnisEO> getStichtagPeriodeErgebnis() {
		return stichtagPeriodeErgebnis;
	}

	/* LPTASK ladislav.nagy 19.05.2020 23:48  Remove this method when refactoring will have finished. */
	@Override
	@Obsolete
	public Date getObsoleteCalculationForDateWithTime() {
		return calculationForDate;
	}

	@Override
	public Date getCalculationDateWithoutTime() {
		return calculationDateWithoutTime;
	}

	@Override
	public Map<Long, BCiPlanerAktuelleAnzahlOTO> getObsoleteAktuelleAnzahlPerModellSet() {
		return aktuelleErgebnisPerModellSet;
	}

	@Override
	public Map<Long, List<Long>> getObsoleteModellSetBestellungMap() {
		return modellSetBestellungMap;
	}

	@Override
	public Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> getObsoleteModellSetAusnahmegenehmigungMap() {
		return modellSetAusnahmegenehmigungMap;
	}

	@Override
	public Map<Long, BCiPlanerAusnahmegenehmigungOTO> geStichtagAusnahmegenehmigungMap() {
		return stichtagAusnahmegenehmigungMap;
	}

	@Override
	public List<BCiPlanerAusnahmegenehmigungOTO> getObsoleteModellSetAusnahmegenehmigungListForCalculationDate() {
		return modellSetAusnahmegenehmigungListForToday;
	}

	@Override
	public List<BCiPlanerSubTabDataOTO> getObsoletePlanerSubTabData() {
		return new ArrayList<>(planerSubTabs);
	}

	@Override
	public int getObsoleteAktuelleMessungMinAnzahl() {
		return aktuelleMessungMinAnzahl;
	}

	@Override
	public int getObsoleteAktuelleMessungAktuelleAnzahl() {
		return aktuelleMessungAktuelleAnzahl;
	}

	@Override
	public List<BCiPlanerEventForNotConsolidatedGesamtOTO> getNotConsolidatedGesamtEventWithDetailsList() {
		return notConsolidatedGesamtEventWithDetailsList;
	}

	;

	@Override
	public List<BCiPlanerEventOTO> getConsolidatedGesamtEventList() {
		return consolidatedGesamtEventList;
	}

	;
}