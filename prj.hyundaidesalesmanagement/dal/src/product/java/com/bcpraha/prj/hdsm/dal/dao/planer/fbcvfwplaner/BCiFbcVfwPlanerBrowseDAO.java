package com.bcpraha.prj.hdsm.dal.dao.planer.fbcvfwplaner;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse.BCiFbcVfwPlanerBrowseViewItemOTO;

/**
 * <p>
 * Title: {@link BCiFbcVfwPlanerBrowseDAO}
 * </p>
 * <p>
 * Description: BCiFbcPlanerBrowseDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 14.10.2021 11:20
 */
public interface BCiFbcVfwPlanerBrowseDAO {

	/**
	 * Get list of currently filtered Haendler for LW planer.
	 *
	 * @param aDataFilter data filter
	 * @return haendler data list
	 */
	List<BCiFbcVfwPlanerBrowseViewItemOTO> getFbcPlanerBrowseItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available Haendler.
	 *
	 * @param aDataFilter data filter
	 * @return haendler data list
	 */
	Long getFbcPlanerBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter);

}
