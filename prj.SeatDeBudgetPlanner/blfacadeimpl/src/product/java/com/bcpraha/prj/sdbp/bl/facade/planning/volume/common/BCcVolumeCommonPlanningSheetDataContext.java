package com.bcpraha.prj.sdbp.bl.facade.planning.volume.common;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.facade.planning.common.BCcCommonPlanningSheetDataContext;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>Title: {@link BCcVolumeCommonPlanningSheetDataContext}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.1$
 */

public abstract class BCcVolumeCommonPlanningSheetDataContext
		extends BCcCommonPlanningSheetDataContext<BCcVolumePlanningSheetEO, BCcPlanningSheetVolumeValueEO>
		implements
		BCiVolumePlanningSheetDataContext {

	/**
	 * Constructs {@link BCcVolumeCommonPlanningSheetDataContext}
	 *
	 * @param aValueContextType Value context type
	 */
	public BCcVolumeCommonPlanningSheetDataContext(BCnValueContextType aValueContextType) {
		super(aValueContextType);
	}

	@Override
	protected BCcPlanningSheetVolumeValueEO[] createPlanningSheetValueArray(int aSize) {
		return new BCcPlanningSheetVolumeValueEO[aSize];
	}

	@Override
	protected Class<BCcPlanningSheetVolumeValueEO> getPlanningSheetValueClass() {
		return BCcPlanningSheetVolumeValueEO.class;
	}

}
