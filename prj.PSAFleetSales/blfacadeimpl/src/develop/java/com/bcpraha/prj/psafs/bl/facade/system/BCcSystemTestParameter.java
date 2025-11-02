package com.bcpraha.prj.psafs.bl.facade.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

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
	private final BCcDataId systemMessageId;
	private final Integer expectedExternalBankProductCount;
	private final Integer temporaryDataMaxAge;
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
	 * @param aExpectedExternalBankProductCount expected external bank product count
	 * @param aTemporaryDataMaxAge temporary data max age
	 * @param aSystemExpectedExceptions expected exceptions
	 */
	public BCcSystemTestParameter(
			BCiUserTestParameter aUser,
			String aSearchPattern,
			Integer aExpectedUserCount,
			String aOldPassword,
			String aNewPassword,
			BCcDataId aSystemMessageId,
			Integer aExpectedExternalBankProductCount,
			Integer aTemporaryDataMaxAge,
			BCiSystemExpectedExceptions aSystemExpectedExceptions) {
		super(aUser);
		searchPattern = aSearchPattern;
		expectedUserCount = aExpectedUserCount;
		oldPassword = aOldPassword;
		newPassword = aNewPassword;
		systemMessageId = aSystemMessageId;
		expectedExternalBankProductCount = aExpectedExternalBankProductCount;
		temporaryDataMaxAge = aTemporaryDataMaxAge;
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
	public BCcDataId getSystemMessageId() {
		return this.systemMessageId;
	}

	@Override
	public Integer getExpectedExternalBankProductCount() {
		return expectedExternalBankProductCount;
	}

	@Override
	public Integer getTemporaryDataMaxAge() {
		return temporaryDataMaxAge;
	}

	@Override
	public BCiSystemExpectedExceptions getExpectedExceptions() {
		return systemExpectedExceptions;
	}
}
