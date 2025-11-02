package com.bcpraha.prj.sdbp.bl.facade.planning.volume.common;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;

/**
 * <p>Title: {@link BCcVolumePlanningRoundPlanningSheetDataContext}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.0$
 */

public class BCcVolumePlanningRoundPlanningSheetDataContext extends BCcVolumeCommonPlanningSheetDataContext {

	private final int startYear;

	/**
	 * Constructs {@link BCcVolumePlanningRoundPlanningSheetDataContext}
	 *
	 * @param aValueContextType Value context type
	 * @param aStartYear Start year
	 */
	public BCcVolumePlanningRoundPlanningSheetDataContext(
			BCnValueContextType aValueContextType,
			int aStartYear) {
		super(aValueContextType);
		startYear = aStartYear;
	}

	@Override
	public int getValueArraySize() {
		return BCsCommonConsts.PLANNING_ROUND_YEAR_RANGE;
	}

	@Override
	public boolean isPlannedValue(BCcPlanningSheetVolumeValueEO aPlanningSheetVolumeValueEO) {
		return true;
	}

	@Override
	public boolean isPlannedValue(int aValueArrayIndex) {
		return true;
	}

	@Override
	public boolean isMonthRelatedContext() {
		return false;
	}

	@Override
	public boolean isYearRelatedContext() {
		return true;
	}

	@Override
	protected int getStartYear() {
		return startYear;
	}

}
