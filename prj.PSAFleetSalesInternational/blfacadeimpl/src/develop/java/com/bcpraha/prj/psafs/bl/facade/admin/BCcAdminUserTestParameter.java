package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleITO;

/**
 * <p>
 * Title: {@link BCcAdminUserTestParameter}
 * </p>
 * <p>
 * Description: Admin user test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @version $Rev$
 * @date 6. 12. 2013 12:49:16
 */
public class BCcAdminUserTestParameter implements BCiAdminUserTestParameter {

	private final BCcDataId userId;
	private final Integer expectedUserCount;
	private final BCcDataId userRoleId;
	private final BCiAdminUserExpectedExceptions expectedException;
	private final List<BCiUserRoleITO> userRoleListForModification;

	/**
	 * Constructs {@link BCcAdminUserTestParameter}
	 *
	 * @param aUserId User Id
	 * @param aExpectedUserCount Expected user count
	 * @param aUserRoleId user role id
	 * @param aUserRoleListForModification user password for modification
	 * @param aExpectedException Expected exception
	 */
	public BCcAdminUserTestParameter(
			BCcDataId aUserId,
			Integer aExpectedUserCount,
			BCcDataId aUserRoleId, List<BCiUserRoleITO> aUserRoleListForModification,
			BCiAdminUserExpectedExceptions aExpectedException) {
		super();
		userRoleId = aUserRoleId;
		expectedException = aExpectedException;
		expectedUserCount = aExpectedUserCount;
		userId = aUserId;
		this.userRoleListForModification = aUserRoleListForModification;
	}

	@Override
	public BCcDataId getUserId() {
		return this.userId;
	}

	@Override
	public Integer getExpectedUserCount() {
		return this.expectedUserCount;
	}

	/**
	 * @return the marketId
	 */
	@Override
	public BCcDataId getUserRoleId() {
		return userRoleId;
	}

	@Override
	public BCiAdminUserExpectedExceptions getExpectedExceptions() {
		return this.expectedException;
	}

	@Override
	public List<BCiUserRoleITO> getUserRoleListForModification() {
		return this.userRoleListForModification;
	}

}
