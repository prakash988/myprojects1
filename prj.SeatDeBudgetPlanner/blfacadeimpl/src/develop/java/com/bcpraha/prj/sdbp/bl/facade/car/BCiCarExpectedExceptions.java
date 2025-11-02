package com.bcpraha.prj.sdbp.bl.facade.car;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarExpectedExceptions}
 * </p>
 * <p>
 * Description: Car expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 10:49
 */
public interface BCiCarExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected start car transaction exception
	 */
	Class<?> getExpectedStartCarTransactionException();

	/**
	 * @return expected close car selection transaction exception
	 */
	Class<?> getExpectedCloseCarTransactionException();

	/**
	 * @return expected car selection exception
	 */
	Class<?> getExpectedCarSelectionException();

	/**
	 * @return expected car deselection exception
	 */
	Class<?> getExpectedCarDeselectionException();

	/**
	 * @return expected all cars selection exception
	 */
	Class<?> getExpectedAllCarsSelectionException();

	/**
	 * @return expected all selection exception
	 */
	Class<?> getExpectedCarsSelectionException();

	/**
	 * @return expected all selection exception
	 */
	Class<?> getExpectedCarsSelectionByPlanningParameterException();

	/**
	 * @return expected car selection deletion exception
	 */
	Class<?> getExpectedCarSelectionDeletionException();

	/**
	 * @return expected car planning modification exception
	 */
	Class<?> getExpectedCarPlanningDataModificationException();

	/**
	 * @return expected get car bulk modification exception
	 */
	Class<?> getExpectedGetCarBulkModificationException();

	/**
	 * @return expected car bulk modification exception
	 */
	Class<?> getExpectedCarBulkModificationException();
}
