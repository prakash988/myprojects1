package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

/**
 * <p>
 * Title: {@link BCiFilterDataOTO}
 * </p>
 * <p>
 * Description: BCiVertriebKanalFilterDataOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/19/2020 3:00 PM
 */
public interface BCiFilterDataOTO extends BCiOutputDataObject {
	List<BCiStichtagYearOTO> getYearList();

	/**
	 * @return default year for selection in combo years
	 */
	Integer getYear();

	/**
	 * @return default monat for selection in combo monts
	 */
	BCnMonat getMonat();

	/**
	 * @return default stichtag for selection in combo stichtags
	 */
	Long getIdRFStichtag();
}
