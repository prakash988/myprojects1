package com.bcpraha.prj.psafs.bl.core.task;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcTaskManagementTestParameter}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 06.03.2024 12:26
 */
public class BCcTaskManagementTestParameter extends BCcCommonTestParameter implements BCiTaskManagementTestParameter {

	private final BCcDataId userSessionId;
	private final BCcDataId outdatedTaskExecutorId;
	private final Integer expectedInProcessTaskCount;
	private final Integer amountOfTasksToCreate;
	private final String dataToEncode;
	private final BCiTaskManagementExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcTaskManagementTestParameter}
	 *
	 * @param aUserSessionId test parameter
	 * @param aUserTestParameter test parameter
	 * @param aOutdatedTaskExecutorId test parameter
	 * @param aExpectedInProcessTaskCount test parameter
	 * @param aAmountOfTasksToCreate test parameter
	 * @param aDataToEncode test parameter
	 * @param aExpectedExceptions test parameter
	 */
	public BCcTaskManagementTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aUserSessionId,
			BCcDataId aOutdatedTaskExecutorId,
			Integer aExpectedInProcessTaskCount,
			Integer aAmountOfTasksToCreate,
			String aDataToEncode,
			BCiTaskManagementExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		userSessionId = aUserSessionId;
		outdatedTaskExecutorId = aOutdatedTaskExecutorId;
		expectedInProcessTaskCount = aExpectedInProcessTaskCount;
		amountOfTasksToCreate = aAmountOfTasksToCreate;
		dataToEncode = aDataToEncode;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getUserSessionId() {
		return userSessionId;
	}

	@Override
	public BCcDataId getOutdatedTaskExecutorId() {
		return outdatedTaskExecutorId;
	}

	@Override
	public Integer getExpectedInProcessTaskCount() {
		return expectedInProcessTaskCount;
	}

	@Override
	public Integer getAmountOfTasksToBeCreated() {
		return amountOfTasksToCreate;
	}

	@Override
	public String getDataToEncode() {
		return dataToEncode;
	}

	@Override
	public BCiTaskManagementExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
