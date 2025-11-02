package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiPromoteActionExpectedExceptions}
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
public interface BCiPromoteActionExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected view detail for new
	 */
	Class<?> getExpectedViewDetailForNewException();

	/**
	 * @return expected get available volume basis version list exception
	 */
	Class<?> getExpectedGetAvailableVolumeBasisVersionListException();

	/**
	 * @return expected get available planning year list exception
	 */
	Class<?> getExpectedGetAvailablePlanningYearListException();

	/**
	 * @return expected get available data source type list exception
	 */
	Class<?> getExpectedGetAvailableDataSourceTypeListException();

	/**
	 * @return expected get available car model list exception
	 */
	Class<?> getExpectedGetAvailableCarModelListException();

	/**
	 * @return expected get available customer category list exception
	 */
	Class<?> getExpectedGetAvailableCustomerCategoryListException();

	/**
	 * @return expected get available external action list exception
	 */
	Class<?> getExpectedGetAvailableExternalActionListException();

	/**
	 * @return expected view promote action data exception
	 */
	Class<?> getExpectedViewPromoteActionDataException();

	/**
	 * @return expected view promote action data for new promote action exception
	 */
	Class<?> getExpectedViewPromoteActionDataForNewPromoteActionException();

	/**
	 * @return expected view changed promote action data exception
	 */
	Class<?> getExpectedViewChangedPromoteActionDataException();

	/**
	 * @return expected view new promote action version base data for new version exception
	 */
	Class<?> getExpectedViewNewPromoteActionVersionBaseDataForNewVersionException();

	/**
	 * @return expected create promote action version exception
	 */
	Class<?> getExpectedCreatePromoteActionVersionException();

	/**
	 * @return expected copy promote action version exception
	 */
	Class<?> getExpectedCopyPromoteActionVersionException();

	/**
	 * @return expected view promote action version overview exception
	 */
	Class<?> getExpectedViewPromoteActionVersionOverviewException();

	/**
	 * @return expected view published promote action overview exception
	 */
	Class<?> getExpectedViewPublishedPromoteActionOverviewException();

}
