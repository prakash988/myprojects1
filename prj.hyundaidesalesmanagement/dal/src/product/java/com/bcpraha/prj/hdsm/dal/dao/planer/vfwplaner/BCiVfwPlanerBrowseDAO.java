package com.bcpraha.prj.hdsm.dal.dao.planer.vfwplaner;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewItemOTO;

/**
 * <p>
 * Title: {@link BCiVfwPlanerBrowseDAO}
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
 * @date 02.05.2020 1:01
 */
public interface BCiVfwPlanerBrowseDAO {
	/**
	 * Get list of currently filtered Haendler for VFW planer.
	 *
	 * @param aDataFilter data filter
	 * @return haendler data list
	 */
	List<BCiVfwPlanerBrowseViewItemOTO> getVfwPlanerBrowseItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available Haendler.
	 *
	 * @param aDataFilter data filter
	 * @return haendler data list
	 */
	Long getVfwPlanerBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter);

}
