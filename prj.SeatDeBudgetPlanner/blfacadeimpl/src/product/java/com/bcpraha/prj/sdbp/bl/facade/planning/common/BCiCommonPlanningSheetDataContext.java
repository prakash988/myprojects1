package com.bcpraha.prj.sdbp.bl.facade.planning.common;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCommonValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueContextEO;

/**
 * <p>Title: {@link BCiCommonPlanningSheetDataContext}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.1$
 */
public interface BCiCommonPlanningSheetDataContext<PlanningSheetEO extends BCcPlanningSheetEO, PlanningSheetValueEO extends BCcPlanningSheetCommonValueEO<PlanningSheetEO>> {

	/**
	 * Gets value context type
	 *
	 * @return value context type
	 */
	BCnValueContextType getValueContextType();

	/**
	 * Gets size of value array
	 *
	 * @return size of value array
	 */
	int getValueArraySize();

	/**
	 * Gets figure index
	 *
	 * @param aPlanningSheetValueEO Planning sheet value EO
	 * @return Index of the figure
	 */
	int getValueArrayIndex(PlanningSheetValueEO aPlanningSheetValueEO);

	/**
	 * Gets figure index
	 *
	 * @param aMonth Month
	 * @param aYear Year
	 * @return Index of figure
	 */
	int getValueArrayIndex(BCnPlanningMonth aMonth, Integer aYear);

	/**
	 * Gets month associated with the value array index. Throws an exception is the value context is not related to {@link #isMonthRelatedContext()}
	 *
	 * @param aValueArrayIndex Array index of the value
	 * @return month associated with the value array index
	 */
	BCnPlanningMonth getValueMonth(int aValueArrayIndex);

	/**
	 * Gets year associated with the value array index. Throws an exception is the value context is not related to {@link #isYearRelatedContext()}
	 *
	 * @param aValueArrayIndex Array index of the value
	 * @return year associated with the value array index
	 */
	Integer getValueYear(int aValueArrayIndex);

	/**
	 * Creates planning sheet value array
	 *
	 * @param aIncludeDefaultValues Indicates whether new array contains also the default values or not
	 * @param aValueContextEO Value context EO
	 * @return planning sheet value array
	 */
	PlanningSheetValueEO[] createPlanningSheetValueArray(boolean aIncludeDefaultValues, BCcValueContextEO aValueContextEO);

	/**
	 * Indicates whether the value is planned or not
	 *
	 * @param aPlanningSheetValueEO Planning sheet value EO
	 * @return <code>true</code> if the volume value is planned; otherwise <code>false</code>
	 */
	boolean isPlannedValue(PlanningSheetValueEO aPlanningSheetValueEO);

	/**
	 * Indicates whether the value is planned or not
	 *
	 * @param aValueArrayIndex Array index of the value
	 * @return <code>true</code> if the value is planned; otherwise <code>false</code>
	 */
	boolean isPlannedValue(int aValueArrayIndex);

	/**
	 * Indicates whether the context is related to months or not
	 *
	 * @return <code>true</code> if the context is related to month; otherwise <code>false</code>
	 */
	boolean isMonthRelatedContext();

	/**
	 * Indicates whether the context is related to years or not
	 *
	 * @return <code>true</code> if the context is related to year; otherwise <code>false</code>
	 */
	boolean isYearRelatedContext();

}
