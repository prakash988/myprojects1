package com.bcpraha.prj.sdbp.bl.facade.planning;

/**
 * <p>
 * Title: {@link BCiPlanningExpectedExceptions}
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
 * @date 06.08.2019 14:04
 */
public interface BCiPlanningExpectedExceptions {

	/**
	 * @return expected get planning data exception
	 */
	Class<?> getExpectedGetPlanningDataException();

	/**
	 * @return expected get planning items exception
	 */
	Class<?> getExpectedGetPlanningItemsException();

	/**
	 * @return expected collapse planning item exception
	 */
	Class<?> getExpectedCollapsePlanningItemException();

	/**
	 * @return expected create next planning year exception
	 */
	Class<?> getExpectedCreateNextPlanningYearException();

	/**
	 * @return expected create monthly planning instrument input exception
	 */
	Class<?> getExpectedCreateMonthlyPlanningInstrumentInputException();

	/**
	 * @return expected modify monthly planning instrument input exception
	 */
	Class<?> getExpectedModifyMonthlyPlanningInstrumentInputException();

	/**
	 * @return expected create forecast planning instrument input exception
	 */
	Class<?> getExpectedCreateForecastPlanningInstrumentInputException();

	/**
	 * @return expected modify forecast planning instrument input exception
	 */
	Class<?> getExpectedModifyForecastPlanningInstrumentInputException();

	/**
	 * @return expected set planing sheet favourite flag exception
	 */
	Class<?> getExpectedSetPlanningSheetFavouriteFlagException();

	/**
	 * @return expected visit planning sheet exception
	 */
	Class<?> getExpectedVisitPlanningSheetException();
}
