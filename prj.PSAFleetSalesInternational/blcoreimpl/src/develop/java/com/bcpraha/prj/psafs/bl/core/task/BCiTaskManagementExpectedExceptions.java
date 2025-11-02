package com.bcpraha.prj.psafs.bl.core.task;

/**
 * <p>
 * Title: {@link BCiTaskManagementExpectedExceptions}
 * </p>
 * <p>
 * Description: Task Management Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 06.03.2024 12:29
 */
public interface BCiTaskManagementExpectedExceptions {

	/**
	 * @return expected task schedule exception
	 */
	Class<?> getExpectedTaskScheduleException();

	/**
	 * @return expected task recovery exception
	 */
	Class<?> getExpectedTaskRecoveryException();

	/**
	 * @return expected task execution exception
	 */
	Class<?> getExpectedTaskExecutionException();

}
