package com.bcpraha.prj.sdsc.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcUserAccountGroupTestParameter}
 * </p>
 * <p>
 * Description: user account group test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/4/2019 6:19 PM
 */
public class BCcUserAccountGroupTestParameter implements BCiUserAccountGroupTestParameter {

	private final BCcDataId userAccountGroupId;
	private final BCcDataId masterUserId;
	private final BCcDataId slaveUserId;
	private final Integer expectedUserAccountGroupCount;
	private final BCiUserAccountGroupExpectedExceptions userAccountGroupExpectedExceptions;

	/**
	 * @param aUserAccountGroupId user account group id
	 * @param aMasterUserId master user id
	 * @param aSlaveUserId slave user id
	 * @param aExpectedUserAccountGroupCount expected user account group count
	 * @param aUserAccountGroupExpectedExceptions expected exceptions
	 */
	public BCcUserAccountGroupTestParameter(
			BCcDataId aUserAccountGroupId,
			BCcDataId aMasterUserId,
			BCcDataId aSlaveUserId,
			Integer aExpectedUserAccountGroupCount,
			BCiUserAccountGroupExpectedExceptions aUserAccountGroupExpectedExceptions) {
		userAccountGroupId = aUserAccountGroupId;
		masterUserId = aMasterUserId;
		slaveUserId = aSlaveUserId;
		expectedUserAccountGroupCount = aExpectedUserAccountGroupCount;
		userAccountGroupExpectedExceptions = aUserAccountGroupExpectedExceptions;
	}

	@Override
	public BCcDataId getUserAccountGroupId() {
		return userAccountGroupId;
	}

	@Override
	public BCcDataId getMasterUserId() {
		return masterUserId;
	}

	@Override
	public BCcDataId getSlaveUserId() {
		return slaveUserId;
	}

	@Override
	public Integer getExpectedUserAccountGroupCount() {
		return expectedUserAccountGroupCount;
	}

	@Override
	public BCiUserAccountGroupExpectedExceptions getExpectedExceptions() {
		return userAccountGroupExpectedExceptions;
	}
}
