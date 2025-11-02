package com.bcpraha.prj.sdbp.bl.facade.planning;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningItemType;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcPlanningTestParameter}
 * </p>
 * <p>
 * Description: promote action test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/5/2019 10:30 AM
 */
public class BCcPlanningTestParameter extends BCcCommonTestParameter implements BCiPlanningTestParameter {

	private final BCcDataId monthlyPlanningInstrumentId;
	private final BCcDataId monthlyPlanningInstrumentInputId;
	private final BCcDataId forecastPlanningInstrumentId;
	private final BCcDataId forecastPlanningInstrumentInputId;
	private final BCcDataId planningSheetId;
	private final BCnPlanningItemType planningItemType;
	private final BCcDataId planningItemId;
	private final int expectedPlanningYearCount;
	private final int expectedPlanningItemCount;
	private final BCiPlanningExpectedExceptions planningExpectedExceptions;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aMonthlyPlanningInstrumentId monthly planning instrument id
	 * @param aMonthlyPlanningInstrumentInputId monthly planning instrument input id
	 * @param aForecastPlanningInstrumentId forecast planning instrument id
	 * @param aForecastPlanningInstrumentInputId forecast planning instrument input id
	 * @param aPlanningSheetId planning sheet id
	 * @param aPlanningItemType planning item type
	 * @param aPlanningItemId planning item id
	 * @param aExpectedPlanningYearCount expected planning year count
	 * @param aExpectedPlanningItemCount expected planning item count
	 * @param aPlanningExpectedExceptions planning expected exceptions
	 */
	public BCcPlanningTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aMonthlyPlanningInstrumentId,
			BCcDataId aMonthlyPlanningInstrumentInputId,
			BCcDataId aForecastPlanningInstrumentId,
			BCcDataId aForecastPlanningInstrumentInputId,
			BCcDataId aPlanningSheetId,
			BCnPlanningItemType aPlanningItemType,
			BCcDataId aPlanningItemId,
			int aExpectedPlanningYearCount,
			int aExpectedPlanningItemCount,
			BCiPlanningExpectedExceptions aPlanningExpectedExceptions) {
		super(aUserTestParameter);

		monthlyPlanningInstrumentId = aMonthlyPlanningInstrumentId;
		monthlyPlanningInstrumentInputId = aMonthlyPlanningInstrumentInputId;
		forecastPlanningInstrumentId = aForecastPlanningInstrumentId;
		forecastPlanningInstrumentInputId = aForecastPlanningInstrumentInputId;
		planningSheetId = aPlanningSheetId;
		planningItemType = aPlanningItemType;
		planningItemId = aPlanningItemId;
		expectedPlanningYearCount = aExpectedPlanningYearCount;
		expectedPlanningItemCount = aExpectedPlanningItemCount;
		planningExpectedExceptions = aPlanningExpectedExceptions;
	}

	@Override
	public BCcDataId getMonthlyPlanningInstrumentId() {
		return monthlyPlanningInstrumentId;
	}

	@Override
	public BCcDataId getMonthlyPlanningInstrumentInputId() {
		return monthlyPlanningInstrumentInputId;
	}

	@Override
	public BCcDataId getForecastPlanningInstrumentId() {
		return forecastPlanningInstrumentId;
	}

	@Override
	public BCcDataId getForecastPlanningInstrumentInputId() {
		return forecastPlanningInstrumentInputId;
	}

	@Override
	public BCcDataId getPlanningSheetId() {
		return planningSheetId;
	}

	@Override
	public BCnPlanningItemType getPlanningItemType() {
		return planningItemType;
	}

	@Override
	public BCcDataId getPlanningItemId() {
		return planningItemId;
	}

	@Override
	public int getExpectedPlanningYearCount() {
		return expectedPlanningYearCount;
	}

	@Override
	public int getExpectedPlanningItemCount() {
		return expectedPlanningItemCount;
	}

	@Override
	public BCiPlanningExpectedExceptions getExpectedExceptions() {
		return planningExpectedExceptions;
	}
}
