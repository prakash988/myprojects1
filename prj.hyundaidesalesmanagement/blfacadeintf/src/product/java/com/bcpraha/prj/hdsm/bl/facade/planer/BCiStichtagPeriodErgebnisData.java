package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.List;
import java.util.Map;

import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;

/**
 * <p>
 * Title: {@link BCiStichtagPeriodErgebnisData}
 * </p>
 * <p>
 * Description:  Stichtag period ergebnis interface for protocol details helping class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 5/30/2019 2:05 PM
 */
public interface BCiStichtagPeriodErgebnisData {

	/**
	 * @return the modellSetBestellungMap
	 */
	 Map<Long, List<Long>> getModellSetBestellungMap();

	/**
	 * @return the modellSetAusnahmegenehmigungMap
	 */
	 Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> getModellSetAusnahmegenehmigungMap();

	/**
	 * @return the modellSetMinAnzahl
	 */
	 Map<Long, BCiPlanerMinAnzahlOTO> getModellSetMinAnzahl();
	/**
	 * @return the modellSetIstAnzahl
	 */
	 Map<Long, Integer> getModellSetIstAnzahl();

	/**
	 * @return Basis Bedingungen Erfuellt per Modell Set
	 */
	 Map<Long, Boolean> getBasisBedingungenErfuelltPerModellSet();

	/**
	 * @return sind Basis Bedingungen Erfuellt
	 */
	 boolean sindBasisBedingungenErfuellt();
}
