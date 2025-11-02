package com.bcpraha.prj.hdsm.common.to.planer.detail;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanerDataOTO}
 * </p>
 * <p>
 * Description: Transfer object with full data. Used in LW planer to see Haendler detail.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/12/2019 9:34 AM
 */
@PlTO
public interface BCiPlanerDataOTO extends BCiPlanerResultOTO {

	/**
	 * @return list of sub tabs which contain data for model groups
	 */
	List<BCiPlanerSubTabDataOTO> getSubTabData();

	/**
	 * @return data for Uebersicht sub tab
	 */
	BCiPlanerSubTabDataOTO getUebersichtSubTabData();

	/**
	 * @return Message and ??? that has to be shown instead of the planer data.
	 * When it is empty, then show simply the planer data.
	 */
	/* LPTASK ladislav.nagy 09.04.2020 11:47 Asi casem uderlat*/
	//BCiPlanerResultOTO getInsteadOfDataMessage();

}
