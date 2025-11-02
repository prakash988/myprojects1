package com.bcpraha.prj.hdsm.dal.dao.planer.vfwfillialen;

import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCiVfwFillialenPlanerBrowseViewItemOTO;

/**
 * <p>
 * Title: {@link BCiVfwFillialenPlanerBrowseDAO}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Browse DAO interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 17-02-2022 17:29
 */
public interface BCiVfwFillialenPlanerBrowseDAO {

	/**
	 * Get list of currently filtered Haendler for VFW Fillialen planer.
	 *
	 * @param aDataFilter data filter
	 * @return haendler data list
	 */
	List<BCiVfwFillialenPlanerBrowseViewItemOTO> getVfwFillialenPlanerBrowseItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available Haendler.
	 *
	 * @param aDataFilter data filter
	 * @return haendler data list
	 */
	Long getVfwFillialenPlanerBrowseTotalCountOfHaendler(BCiDataFilterITO<?> aDataFilter);
}
