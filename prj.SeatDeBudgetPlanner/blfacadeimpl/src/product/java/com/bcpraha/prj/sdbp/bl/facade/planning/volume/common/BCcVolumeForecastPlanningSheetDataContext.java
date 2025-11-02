package com.bcpraha.prj.sdbp.bl.facade.planning.volume.common;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;

/**
 * <p>Title: {@link BCcVolumeForecastPlanningSheetDataContext}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.0$
 */

public class BCcVolumeForecastPlanningSheetDataContext extends BCcVolumeCommonPlanningSheetDataContext {

	private final BCnPlanningMonth startPlannedMonth;
	private final BCnPlanningMonth endPlannedMonth;

	/**
	 * Constructs {@link BCcVolumeForecastPlanningSheetDataContext}
	 *
	 * @param aValueContextType Value context type
	 * @param aVariablePeriod Indicates variable period
	 */
	public BCcVolumeForecastPlanningSheetDataContext(
			BCnValueContextType aValueContextType,
			int aVariablePeriod) {
		super(aValueContextType);

		if (aVariablePeriod == 0) {
			startPlannedMonth = null;
			endPlannedMonth = null;
		}
		else {
			startPlannedMonth = BCnPlanningMonth.findMonth(12 - aVariablePeriod);
			endPlannedMonth = BCnPlanningMonth.DECEMBER;
		}
	}

	@Override
	public int getValueArraySize() {
		return BCnPlanningMonth.values().length;
	}

	@Override
	public boolean isPlannedValue(BCcPlanningSheetVolumeValueEO aPlanningSheetVolumeValueEO) {
		int arrayIndex = getValueArrayIndex(aPlanningSheetVolumeValueEO);
		boolean plannedVolumeValue = isPlannedValue(arrayIndex);

		return plannedVolumeValue;
	}

	@Override
	public boolean isPlannedValue(int aValueArrayIndex) {
		if (startPlannedMonth == null) {
			return false;
		}
		if (endPlannedMonth == null) {
			return false;
		}

		return ((aValueArrayIndex >= startPlannedMonth.getArrayIndex()) && (aValueArrayIndex <= endPlannedMonth.getArrayIndex()));
	}

	@Override
	public boolean isMonthRelatedContext() {
		return true;
	}

	@Override
	public boolean isYearRelatedContext() {
		return false;
	}

	@Override
	protected int getStartYear() {
		throw new UnsupportedOperationException("Start year is not supported in this context!");
	}

}
