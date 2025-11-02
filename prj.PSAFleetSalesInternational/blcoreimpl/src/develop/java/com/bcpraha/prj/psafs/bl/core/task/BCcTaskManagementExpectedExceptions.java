package com.bcpraha.prj.psafs.bl.core.task;

/**
 * <p>
 * Title: {@link BCcTaskManagementExpectedExceptions}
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
public class BCcTaskManagementExpectedExceptions implements BCiTaskManagementExpectedExceptions{

	private final Class<?> expectedTaskScheduleException;
	private final Class<?> expectedTaskRecoveryException;
	private final Class<?> expectedTaskExecutionException;

	/**
	 * Constructs {@link BCcTaskManagementExpectedExceptions}
	 *
	 * @param aExpectedTaskScheduleException expected excpetion
	 * @param aExpectedTaskRecoveryException expected excpetion
	 * @param aExpectedTaskExecutionException expected excpetion
	 */
	public BCcTaskManagementExpectedExceptions(
			Class<?> aExpectedTaskScheduleException,
			Class<?> aExpectedTaskRecoveryException,
			Class<?> aExpectedTaskExecutionException) {
		expectedTaskScheduleException = aExpectedTaskScheduleException;
		expectedTaskRecoveryException = aExpectedTaskRecoveryException;
		expectedTaskExecutionException = aExpectedTaskExecutionException;
	}

	@Override
	public Class<?> getExpectedTaskScheduleException() {
		return expectedTaskScheduleException;
	}

	@Override
	public Class<?> getExpectedTaskRecoveryException() {
		return expectedTaskRecoveryException;
	}

	@Override
	public Class<?> getExpectedTaskExecutionException() {
		return expectedTaskExecutionException;
	}
}
