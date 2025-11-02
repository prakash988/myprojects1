package com.bcpraha.prj.sdbp.bl.facade.planning;

/**
 * <p>
 * Title: {@link BCcPlanningExpectedExceptions}
 * </p>
 * <p>
 * Description: Promote action expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 06.08.2019 14:05
 */
public class BCcPlanningExpectedExceptions implements BCiPlanningExpectedExceptions {

	private final Class<?> expectedGetPlanningDataException;
	private final Class<?> expectedGetPlanningItemsException;
	private final Class<?> expectedCollapsePlanningItemException;
	private final Class<?> expectedCreateNextPlanningYearException;
	private final Class<?> expectedCreateMonthlyPlanningInstrumentInputException;
	private final Class<?> expectedModifyMonthlyPlanningInstrumentInputException;
	private final Class<?> expectedCreateForecastPlanningInstrumentInputException;
	private final Class<?> expectedModifyForecastPlanningInstrumentInputException;
	private final Class<?> expectedSetPlanningSheetFavouriteFlagException;
	private final Class<?> expectedVisitPlanningSheetException;

	/**
	 * @param aExpectedGetPlanningDataException e
	 * @param aExpectedGetPlanningItemsException e
	 * @param aExpectedCollapsePlanningItemException e
	 * @param aExpectedCreateNextPlanningYearException e
	 * @param aExpectedCreateMonthlyPlanningInstrumentInputException e
	 * @param aExpectedModifyMonthlyPlanningInstrumentInputException e
	 * @param aExpectedCreateForecastPlanningInstrumentInputException e
	 * @param aExpectedModifyForecastPlanningInstrumentInputException e
	 * @param aExpectedSetPlanningSheetFavouriteFlagException e
	 * @param aExpectedVisitPlanningSheetException e
	 */
	public BCcPlanningExpectedExceptions(
			Class<?> aExpectedGetPlanningDataException,
			Class<?> aExpectedGetPlanningItemsException,
			Class<?> aExpectedCollapsePlanningItemException,
			Class<?> aExpectedCreateNextPlanningYearException,
			Class<?> aExpectedCreateMonthlyPlanningInstrumentInputException,
			Class<?> aExpectedModifyMonthlyPlanningInstrumentInputException,
			Class<?> aExpectedCreateForecastPlanningInstrumentInputException,
			Class<?> aExpectedModifyForecastPlanningInstrumentInputException,
			Class<?> aExpectedSetPlanningSheetFavouriteFlagException,
			Class<?> aExpectedVisitPlanningSheetException) {

		expectedGetPlanningDataException = aExpectedGetPlanningDataException;
		expectedGetPlanningItemsException = aExpectedGetPlanningItemsException;
		expectedCollapsePlanningItemException = aExpectedCollapsePlanningItemException;
		expectedCreateNextPlanningYearException = aExpectedCreateNextPlanningYearException;
		expectedCreateMonthlyPlanningInstrumentInputException = aExpectedCreateMonthlyPlanningInstrumentInputException;
		expectedModifyMonthlyPlanningInstrumentInputException = aExpectedModifyMonthlyPlanningInstrumentInputException;
		expectedCreateForecastPlanningInstrumentInputException = aExpectedCreateForecastPlanningInstrumentInputException;
		expectedModifyForecastPlanningInstrumentInputException = aExpectedModifyForecastPlanningInstrumentInputException;
		expectedSetPlanningSheetFavouriteFlagException = aExpectedSetPlanningSheetFavouriteFlagException;
		expectedVisitPlanningSheetException = aExpectedVisitPlanningSheetException;
	}

	/**
	 * @param aExpectedExceptions e
	 */
	public BCcPlanningExpectedExceptions(Class<?> aExpectedExceptions) {

		expectedGetPlanningDataException = aExpectedExceptions;
		expectedGetPlanningItemsException = aExpectedExceptions;
		expectedCollapsePlanningItemException = aExpectedExceptions;
		expectedCreateNextPlanningYearException = aExpectedExceptions;
		expectedCreateMonthlyPlanningInstrumentInputException = aExpectedExceptions;
		expectedModifyMonthlyPlanningInstrumentInputException = aExpectedExceptions;
		expectedSetPlanningSheetFavouriteFlagException = aExpectedExceptions;
		expectedVisitPlanningSheetException = aExpectedExceptions;
		expectedCreateForecastPlanningInstrumentInputException = aExpectedExceptions;
		expectedModifyForecastPlanningInstrumentInputException = aExpectedExceptions;
	}

	@Override
	public Class<?> getExpectedGetPlanningDataException() {
		return expectedGetPlanningDataException;
	}

	@Override
	public Class<?> getExpectedGetPlanningItemsException() {
		return expectedGetPlanningItemsException;
	}

	@Override
	public Class<?> getExpectedCollapsePlanningItemException() {
		return expectedCollapsePlanningItemException;
	}

	@Override
	public Class<?> getExpectedCreateNextPlanningYearException() {
		return expectedCreateNextPlanningYearException;
	}

	@Override
	public Class<?> getExpectedCreateMonthlyPlanningInstrumentInputException() {
		return expectedCreateMonthlyPlanningInstrumentInputException;
	}

	@Override
	public Class<?> getExpectedModifyMonthlyPlanningInstrumentInputException() {
		return expectedModifyMonthlyPlanningInstrumentInputException;
	}

	@Override
	public Class<?> getExpectedCreateForecastPlanningInstrumentInputException() {
		return expectedCreateForecastPlanningInstrumentInputException;
	}

	@Override
	public Class<?> getExpectedModifyForecastPlanningInstrumentInputException() {
		return expectedModifyForecastPlanningInstrumentInputException;
	}

	@Override
	public Class<?> getExpectedSetPlanningSheetFavouriteFlagException() {
		return expectedSetPlanningSheetFavouriteFlagException;
	}

	@Override
	public Class<?> getExpectedVisitPlanningSheetException() {
		return expectedVisitPlanningSheetException;
	}

}
