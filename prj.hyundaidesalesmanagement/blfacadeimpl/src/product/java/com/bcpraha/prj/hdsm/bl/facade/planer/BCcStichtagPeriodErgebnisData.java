package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.List;
import java.util.Map;

import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;

/**
 * <p>
 * Title: {@link BCcStichtagPeriodErgebnisData}
 * </p>
 * <p>
 * Description: Stichtag period ergebnis is helping class which help hold values, for protocol details
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 5/30/2019 10:38 PM
 */
public class BCcStichtagPeriodErgebnisData implements BCiStichtagPeriodErgebnisData {

	private Map<Long, List<Long>> modellSetBestellungMap;
	private Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> modellSetAusnahmegenehmigungMap;
	private Map<Long, BCiPlanerMinAnzahlOTO> modellSetMinAnzahl;
	private Map<Long, Integer> modellSetIstAnzahl;
	private Map<Long, Boolean> modellSetAnzahlFahrzeuge;
	private boolean anzahlFahrzeuge;

	/**
	 * Default constructor
	 *
	 * @param aModellSetBestellungMap modell set bestellung map
	 * @param aModellSetAusnahmegenehmigungMap modell set ausnahmegenehmigung map
	 * @param aModellSetMinAnzahl modell set min anzahl
	 * @param aModellSetIstAnzahl model set ist anzahl
	 * @param aModellSetAnzahlFahrzeuge model set anzahl fahrzeuge
	 * @param aAnzahlFahrzeuge anzahl fahrzeuge
	 */
	public BCcStichtagPeriodErgebnisData(
			Map<Long, List<Long>> aModellSetBestellungMap,
			Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> aModellSetAusnahmegenehmigungMap,
			Map<Long, BCiPlanerMinAnzahlOTO> aModellSetMinAnzahl,
			Map<Long, Integer> aModellSetIstAnzahl,
			Map<Long, Boolean> aModellSetAnzahlFahrzeuge,
			boolean aAnzahlFahrzeuge) {
		modellSetBestellungMap = aModellSetBestellungMap;
		modellSetAusnahmegenehmigungMap = aModellSetAusnahmegenehmigungMap;
		modellSetMinAnzahl = aModellSetMinAnzahl;
		modellSetAnzahlFahrzeuge = aModellSetAnzahlFahrzeuge;
		anzahlFahrzeuge = aAnzahlFahrzeuge;
		modellSetIstAnzahl = aModellSetIstAnzahl;
	}

	@Override
	public Map<Long, List<Long>> getModellSetBestellungMap() {
		return modellSetBestellungMap;
	}

	@Override
	public Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> getModellSetAusnahmegenehmigungMap() {
		return modellSetAusnahmegenehmigungMap;
	}

	@Override
	public Map<Long, BCiPlanerMinAnzahlOTO> getModellSetMinAnzahl() {
		return modellSetMinAnzahl;
	}

	@Override
	public Map<Long, Integer> getModellSetIstAnzahl() {
		return modellSetIstAnzahl;
	}

	@Override
	public Map<Long, Boolean> getBasisBedingungenErfuelltPerModellSet() {
		return modellSetAnzahlFahrzeuge;
	}

	@Override
	public boolean sindBasisBedingungenErfuellt() {
		return anzahlFahrzeuge;
	}
}
