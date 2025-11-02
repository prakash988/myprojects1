package com.bcpraha.prj.sdbp.bl.facade.planning.volume.common;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;

/**
 * <p>Title: {@link BCcVolumeBudgetPlanningSheetDataContext}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p> 
 * @author Roman Kunovsky
 * @version $Revision:1.2$
 */

public class BCcVolumeBudgetPlanningSheetDataContext extends BCcVolumeCommonPlanningSheetDataContext {

	private final int startYear;
	
	/**
	 * Constructs {@link BCcVolumeBudgetPlanningSheetDataContext}
	 * @param aValueContextType Value context type
	 * @param aStartYear Start year
	 */
	public BCcVolumeBudgetPlanningSheetDataContext(BCnValueContextType aValueContextType,
			int aStartYear) {
		super(aValueContextType);
		startYear = aStartYear;
	}

	@Override
	public int getValueArraySize() {
		BCnValueContextType locValueContextType = getValueContextType();
		if (BCnValueContextType.TOTAL_YEAR_PLANNED_DATA.equals(locValueContextType) || BCnValueContextType.TOTAL_YEAR_DEFAULT_DATA.equals(locValueContextType)) {
			return 1;
		}
		else {
			return BCnPlanningMonth.values().length;
		}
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
		return !isYearRelatedContext();
	}


	@Override
	public boolean isYearRelatedContext() {
		BCnValueContextType locValueContextType = getValueContextType();
		return BCnValueContextType.TOTAL_YEAR_PLANNED_DATA.equals(locValueContextType) || BCnValueContextType.TOTAL_YEAR_DEFAULT_DATA.equals(locValueContextType);
	}

	@Override
	protected int getStartYear() {
		if (!isYearRelatedContext()) {
			throw new UnsupportedOperationException("Start year is not supported in this context!");
		}
		
		return startYear;
	}

}
