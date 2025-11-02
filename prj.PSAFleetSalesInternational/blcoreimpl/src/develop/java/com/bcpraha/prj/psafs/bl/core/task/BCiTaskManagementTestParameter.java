package com.bcpraha.prj.psafs.bl.core.task;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiTaskManagementTestParameter}
 * </p>
 * <p>
 * Description: Task Management Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 06.03.2024 12:23
 */
public interface BCiTaskManagementTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets user session identifier
	 *
	 * @return user session identifier
	 */
	BCcDataId getUserSessionId();

	/**
	 * Gets outdated task executor identifier
	 *
	 * @return outdated task executor identifier
	 */
	BCcDataId getOutdatedTaskExecutorId();

	/**
	 * Gets expected in process task count
	 *
	 * @return expected in process task count
	 */
	Integer getExpectedInProcessTaskCount();

	/**
	 * Gets amount of tasks to be created
	 *
	 * @return amount of tasks to be created
	 */
	Integer getAmountOfTasksToBeCreated();

	/**
	 * Gets data to encode
	 *
	 * @return data to encode
	 */
	String getDataToEncode();

	/**
	 * Gets expected exceptions
	 *
	 * @return expected exceptions
	 */
	BCiTaskManagementExpectedExceptions getExpectedExceptions();

}
