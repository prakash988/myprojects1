package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserSalesAreaITO;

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
 * @date 6. 12. 2013 12:49:16
 * @version $Rev$
 */
public class BCcAdminUserTestParameter implements BCiAdminUserTestParameter {

	private final BCcDataId userId;
	private final BCcDataId mergeUserId;
	private final Integer expectedUserCount;
	private final String userPasswordForModification;
	private final BCiAdminUserExpectedExceptions expectedException;

	// // private final BCiNewUserITO newUser;
	// // private final String loginNameForModification;

	private final List<BCiUserRoleITO> userRoleForModification;
	private final List<BCiUserSalesAreaITO> salesAreaListForModification;
	private final Map<BCnMandant, List<BCnUserRole>> externalUserRoles;
	private final List<BCnUserRole> internalUserRoles;
	private final List<BCnMandant> mandants;
	private final Map<BCnMandant, Boolean> isExternalUserForMandant;

	/**
	 * Constructs {@link BCcAdminUserTestParameter}
	 * 
	 * @param aUserId User Id
	 * @param aMergeUserId merge user Id
	 * @param aExpectedUserCount Expected user count
	 * @param aUserPasswordForModification Password for modification
	 * @param aUserRoleListForModification user password for modification
	 * @param aSalesAreaListForModification list contains sales area identifiers for modification
	 * @param aExpectedException Expected exception
	 * @param aIsExternalUserForMandant Flag for external user
	 * @param aExternalUserRoles User roles for external users
	 * @param aInternalUserRoles User roles for internal users
	 * @param aMandants List of mandants
	 */
	public BCcAdminUserTestParameter(
			BCcDataId aUserId,
			BCcDataId aMergeUserId,
			Integer aExpectedUserCount,
			String aUserPasswordForModification,
			List<BCiUserRoleITO> aUserRoleListForModification,
			List<BCiUserSalesAreaITO> aSalesAreaListForModification,
			Map<BCnMandant, Boolean> aIsExternalUserForMandant,
			Map<BCnMandant, List<BCnUserRole>> aExternalUserRoles,
			List<BCnUserRole> aInternalUserRoles,
			List<BCnMandant> aMandants,
			BCiAdminUserExpectedExceptions aExpectedException) {
		super();
		expectedException = aExpectedException;
		expectedUserCount = aExpectedUserCount;
		userId = aUserId;
		mergeUserId = aMergeUserId;
		userPasswordForModification = aUserPasswordForModification;
		this.salesAreaListForModification = aSalesAreaListForModification;
		this.userRoleForModification = aUserRoleListForModification;
		this.isExternalUserForMandant = aIsExternalUserForMandant;
		this.externalUserRoles = aExternalUserRoles;
		this.internalUserRoles = aInternalUserRoles;
		this.mandants = aMandants;
	}

	@Override
	public BCcDataId getUserId() {
		return this.userId;
	}

	@Override
	public BCcDataId getMergeUserId() {
		return this.mergeUserId;
	}

	@Override
	public Integer getExpectedUserCount() {
		return this.expectedUserCount;
	}

	@Override
	public String getUserPasswordForModification() {
		return this.userPasswordForModification;
	}

	@Override
	public BCiAdminUserExpectedExceptions getExpectedExceptions() {
		return this.expectedException;
	}

	@Override
	public List<BCiUserRoleITO> getUserRoleForModification() {
		return this.userRoleForModification;
	}

	@Override
	public List<BCiUserSalesAreaITO> getSalesAreaListForModification() {
		return this.salesAreaListForModification;
	}

	@Override
	public Boolean isUserExternal(BCnMandant aMandant) {
		if (isExternalUserForMandant.get(aMandant) != null) {
			return isExternalUserForMandant.get(aMandant);
		}
		return false;
	}

	@Override
	public List<BCnUserRole> getExternalUserRoles(BCnMandant aMandant) {
		return externalUserRoles.get(aMandant);
	}

	@Override
	public List<BCnUserRole> getInternalUserRoles() {
		return internalUserRoles;
	}

	@Override
	public List<BCnMandant> getMandants() {
		return mandants;
	}

}
