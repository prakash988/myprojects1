package com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCiLwPlanerBrowseViewItemOTO;

/**
 * <p>
 * Title: {@link BCiLwPlanerBrowseDAO}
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
 * @date 01.05.2020 23:20
 */
public interface BCiLwPlanerBrowseDAO {

	/**
	 * Get list of currently filtered Haendler for LW planer.
	 *
	 * @param aDataFilter data filter
	 * @return haendler data list
	 */
	List<BCiLwPlanerBrowseViewItemOTO> getLwPlanerBrowseItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available Haendler.
	 *
	 * @param aDataFilter data filter
	 * @return haendler data list
	 */
	Long getLwPlanerBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter);

}
