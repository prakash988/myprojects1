package com.bcpraha.prj.hdsm.bl.core.vbmonitor;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseItemOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCigdVbMonitorBrowseOTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorCore}
 * </p>
 * <p>
 * Description: VB monitor core interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/16/2019 6:35 AM
 */
public interface BCiVbMonitorCore {

	/**
	 * Calculate values for VB monitor OTO
	 *
	 * @param aDate date which will be use for calculation
	 * @param aJahr jahr
	 * @param aIdHaendler id haendler
	 * @return filled {@link BCiVbMonitorOTO} with calculated values
	 */
	BCiVbMonitorOTO calculateStufe(Date aDate, Integer aJahr, long aIdHaendler);

	/**
	 * Load data from DAO and prepare OTO.
	 *
	 * @param aDataFilter browse data filter
	 * @return volume monitor browse OTO
	 */
	BCigdVbMonitorBrowseOTO resolveVbMonitorBrowseOTO(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets supported jahre
	 *
	 * @return list of supported Jahre
	 */
	List<Integer> getSupportedJahre();

	/**
	 * Get List of Haendler for VB-Monitor browse
	 *
	 * @param aDataFilter filter
	 * @return List of Haendler data for VB-Monitor
	 */
	List<BCiVbMonitorBrowseItemOTO> getVbMonitorBrowseItemList(BCiDataFilterITO<?> aDataFilter);

}
