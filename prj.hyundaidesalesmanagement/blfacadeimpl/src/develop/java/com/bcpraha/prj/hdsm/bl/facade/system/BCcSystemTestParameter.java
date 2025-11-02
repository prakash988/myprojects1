package com.bcpraha.prj.hdsm.bl.facade.system;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcSystemTestParameter}
 * </p>
 * <p>
 * Description: Task test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: $
 * @date 6.2.2013 23:34:22
 */
public class BCcSystemTestParameter extends BCcCommonTestParameter implements BCiSystemTestParameter {

	private final String searchPattern;
	private final Integer expectedUserCount;
	private final String oldPassword;
	private final String newPassword;
	private final Long systemMessageId;
	private final BCiSystemExpectedExceptions systemExpectedExceptions;

	/**
	 * Constructs {@link BCcSystemTestParameter}
	 *
	 * @param aUser Test user
	 * @param aSearchPattern Search pattern
	 * @param aExpectedUserCount Expected number of found users
	 * @param aOldPassword an old password
	 * @param aNewPassword a new password
	 * @param aSystemMessageId Identifier of the system message
	 * @param aSystemExpectedExceptions expected exceptions
	 */
	public BCcSystemTestParameter(
			BCiBenutzerTestParameter aUser,
			String aSearchPattern,
			Integer aExpectedUserCount,
			String aOldPassword,
			String aNewPassword,
			Long aSystemMessageId,
			BCiSystemExpectedExceptions aSystemExpectedExceptions) {
		super(aUser);
		searchPattern = aSearchPattern;
		expectedUserCount = aExpectedUserCount;
		oldPassword = aOldPassword;
		newPassword = aNewPassword;
		systemMessageId = aSystemMessageId;
		systemExpectedExceptions = aSystemExpectedExceptions;
	}

	@Override
	public String getSearchPattern() {
		return searchPattern;
	}

	@Override
	public Integer getExpectedUserCount() {
		return expectedUserCount;
	}

	@Override
	public String getOldPassword() {
		return this.oldPassword;
	}

	@Override
	public String getNewPassword() {
		return this.newPassword;
	}

	@Override
	public Long getSystemMessageId() {
		return this.systemMessageId;
	}

	@Override
	public BCiSystemExpectedExceptions getExpectedExceptions() {
		return systemExpectedExceptions;
	}
}
