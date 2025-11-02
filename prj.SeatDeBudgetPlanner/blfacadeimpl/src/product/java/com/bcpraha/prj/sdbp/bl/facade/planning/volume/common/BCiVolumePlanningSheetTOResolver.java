package com.bcpraha.prj.sdbp.bl.facade.planning.volume.common;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.facade.planning.common.BCiCommonPlanningSheetTOResolver;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>Title: {@link BCiVolumePlanningSheetTOResolver}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.3$
 */
public interface BCiVolumePlanningSheetTOResolver
		extends BCiCommonPlanningSheetTOResolver<BCcVolumePlanningSheetEO, BCcPlanningSheetVolumeValueEO, BCiVolumePlanningSheetDataContext> {

	/**
	 * Gets the volume value map
	 *
	 * @param aVolumePlanningSheetEO the volume planning sheet EO
	 * @param aValueContextType the value context type
	 * @param aMonthIndexList the list of months (0-11)
	 * @return the volume value map
	 */
	Map<BCcDataId, Integer> getVolumeValueMap(
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCnValueContextType aValueContextType,
			List<Integer> aMonthIndexList);

	/**
	 * Gets the volume value total count
	 *
	 * @param aVolumePlanningSheetEO The volume planning sheet
	 * @return the volume total count
	 */
	Integer getVolumeValueTotalCount(BCcVolumePlanningSheetEO aVolumePlanningSheetEO);

	/**
	 * Gets the volume value "trade" count
	 *
	 * @param aVolumePlanningSheetEO The volume planning sheet
	 * @return the volume "trade" count
	 */
	Integer getVolumeValueTradeCount(BCcVolumePlanningSheetEO aVolumePlanningSheetEO);
}
