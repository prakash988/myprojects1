package com.bcpraha.prj.sdbp.bl.facade.planning.common;

import com.bcpraha.prj.sdbp.bl.common.BCxFatalException;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCommonValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueContextEO;

/**
 * <p>Title: {@link BCcCommonPlanningSheetDataContext}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.1$
 */

public abstract class BCcCommonPlanningSheetDataContext<PlanningSheetEO extends BCcPlanningSheetEO, PlanningSheetValueEO extends BCcPlanningSheetCommonValueEO<PlanningSheetEO>>
		implements
		BCiCommonPlanningSheetDataContext<PlanningSheetEO, PlanningSheetValueEO> {

	private final BCnValueContextType valueContextType;

	/**
	 * Constructs {@link BCcCommonPlanningSheetDataContext}
	 *
	 * @param aValueContextType Value context type
	 */
	public BCcCommonPlanningSheetDataContext(BCnValueContextType aValueContextType) {
		super();
		if (aValueContextType == null) {
			throw new IllegalArgumentException("Value context type is not specified!");
		}

		valueContextType = aValueContextType;
	}

	@Override
	public final BCnValueContextType getValueContextType() {
		return valueContextType;
	}

	@Override
	public final int getValueArrayIndex(PlanningSheetValueEO aPlanningSheetValueEO) {
		if (aPlanningSheetValueEO == null) {
			throw new IllegalArgumentException("Planning sheet value is not specified [null]!");
		}

		int locVolumeValueArrayIndex = getValueArrayIndex(
				aPlanningSheetValueEO.getMonth(),
				aPlanningSheetValueEO.getYear());
		return locVolumeValueArrayIndex;
	}

	@Override
	public final int getValueArrayIndex(BCnPlanningMonth aMonth, Integer aYear) {
		if (isMonthRelatedContext()) {
			if (aMonth == null) {
				throw new IllegalArgumentException("Invalid planning sheet value context. The month is not specified!");
			}
			return aMonth.getArrayIndex();
		}
		else if (isYearRelatedContext()) {
			if (aYear == null) {
				throw new IllegalArgumentException("Invalid planning sheet value context. The year is not specified!");
			}

			int startYear = getStartYear();
			return aYear - startYear;
		}
		else {
			throw new IllegalStateException("Invalid context!");
		}
	}

	@Override
	public final BCnPlanningMonth getValueMonth(int aValueArrayIndex) {
		if (!isMonthRelatedContext()) {
			throw new IllegalArgumentException("Invalid planning sheet value context. The month is not supported!");
		}
		if ((aValueArrayIndex < 0) || (aValueArrayIndex >= getValueArraySize())) {
			throw new IllegalArgumentException("The index [" + aValueArrayIndex + "] is out of bounds!");
		}

		BCnPlanningMonth month = BCnPlanningMonth.findMonth(aValueArrayIndex);
		return month;
	}

	@Override
	public final Integer getValueYear(int aValueArrayIndex) {
		if (!isYearRelatedContext()) {
			throw new IllegalArgumentException("Invalid planning sheet value context. The year is not supported!");
		}
		if ((aValueArrayIndex < 0) || (aValueArrayIndex >= getValueArraySize())) {
			throw new IllegalArgumentException("The index [" + aValueArrayIndex + "] is out of bounds!");
		}

		int startYear = getStartYear();
		return startYear + aValueArrayIndex;
	}

	@Override
	public final PlanningSheetValueEO[] createPlanningSheetValueArray(boolean aIncludeDefaultValues, BCcValueContextEO aValueContextEO) {
		int size = getValueArraySize();
		PlanningSheetValueEO[] planningSheetValues = createPlanningSheetValueArray(size);
		if (aIncludeDefaultValues) {
			generatePlanningSheetValueArray(planningSheetValues, getPlanningSheetValueClass(), aValueContextEO);
		}

		return planningSheetValues;
	}

	/**
	 * Generates planning sheet values with default values (month, year, value context)
	 *
	 * @param <T> Planning sheet value type
	 * @param aPlanningSheetValues Array of planning sheet values
	 * @param aPlanningSheetValueClass Planning sheet value class
	 * @param aValueContextEO Value context EO
	 * @return Array of filled planning sheet values
	 */
	protected final <T extends BCcPlanningSheetCommonValueEO<? extends BCcPlanningSheetEO>> T[] generatePlanningSheetValueArray(
			T[] aPlanningSheetValues,
			Class<T> aPlanningSheetValueClass,
			BCcValueContextEO aValueContextEO) {

		for (int i = 0; i < aPlanningSheetValues.length; i++) {
			T planningSheetValueEO;
			try {
				planningSheetValueEO = aPlanningSheetValueClass.getConstructor().newInstance();
			}
			catch (Exception ex) {
				throw new BCxFatalException("Creation of the planning sheet value EO has failed!", ex);
			}
			if (isMonthRelatedContext()) {
				BCnPlanningMonth month = getValueMonth(i);
				planningSheetValueEO.setMonth(month);
			}
			else if (isYearRelatedContext()) {
				Integer year = getValueYear(i);
				planningSheetValueEO.setYear(year);
			}
			else {
				throw new IllegalStateException("Invalid context!");
			}
			if (aValueContextEO != null) {
				planningSheetValueEO.setValueContext(aValueContextEO);
			}

			aPlanningSheetValues[i] = planningSheetValueEO;
		}

		return aPlanningSheetValues;
	}

	/**
	 * Creates array of planning sheet values
	 *
	 * @param aSize Size of the new array
	 * @return empty array of planning sheet values
	 */
	protected abstract PlanningSheetValueEO[] createPlanningSheetValueArray(int aSize);

	/**
	 * Gets class of the planning sheet value
	 *
	 * @return class of the planning sheet value
	 */
	protected abstract Class<PlanningSheetValueEO> getPlanningSheetValueClass();

	/**
	 * Resolves planning sheet year
	 *
	 * @param aPlanningSheetEO Planning sheet EO
	 * @return planning sheet year
	 */
	protected Integer resolvePlanningSheetYear(PlanningSheetEO aPlanningSheetEO) {
		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = aPlanningSheetEO
				.getPlanningInstrumentVersion();
		BCcPlanningInstrumentInputEO planningInstrumentInputEO = planningInstrumentVersionEO
				.getPlanningInstrumentInput();
		BCcPlanningInstrumentEO planningInstrumentEO = planningInstrumentInputEO.getPlanningInstrument();
		BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();

		Integer year = planningYearEO.getYear();
		return year;
	}

	/**
	 * Gets the start year (index = 0)
	 *
	 * @return the start year
	 */
	protected abstract int getStartYear();

}
