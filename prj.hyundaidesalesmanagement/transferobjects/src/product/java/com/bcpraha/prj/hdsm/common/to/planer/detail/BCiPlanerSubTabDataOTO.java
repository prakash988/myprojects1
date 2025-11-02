package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.scheduler.BCiSchedulerDataOTO;

/**
 * <p>
 * Title: {@link BCiPlanerSubTabDataOTO}
 * </p>
 * <p>
 * Description: Transfer object representing one sub tab in LW planer detail.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/12/2019 9:35 AM
 */
@PlTO
public interface BCiPlanerSubTabDataOTO extends BCiSchedulerDataOTO {

	/**
	 * @return name of sub tab to display
	 */
	String getName();

	/**
	 * @return Modell set
	 */
	Long getIdModellSet();

	/**
	 * @return min anzahl
	 */
	Integer getMinAnzahl();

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
	 * @return level
	 */
	Integer getLevel();
}
