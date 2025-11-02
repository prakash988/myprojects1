package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.scheduler.BCiResourceOTO;

/**
 * <p>
 * Title: {@link BCiPlanerUebersichtResourceOTO}
 * </p>
 * <p>
 * Description: Special type of {@link BCiResourceOTO} which is used for planer Uebersicht sub tab.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.02 16:03:35
 */
@PlTO
public interface BCiPlanerUebersichtResourceOTO extends BCiPlanerResourceOTO {

	/**
	 * @return the total of the targets
	 */
	Integer getMindAnzahl();

	/**
	 * @return min anzahl unterschiedlicher modelle
	 */
	Integer getMinAnzahlUnterschiedlicherModelle();

	/**
	 * @return actual count of cars for the time the planer data where computed
	 */
	Integer getAktuelleAnzahl();

	/**
	 * @return actual count of cars for the time the planer data where computed, with unterschiedlicher modelle
	 */
	Integer getAktuelleAnzahlUnterschiedlicherModelle();

	/**
	 * @return level is additional information to be used by frontend to decide how to render resource.
	 */
	Integer getLevel();

	/**
	 * @return ID of Modell Set
	 */
	Long getIdModellSet();

}
