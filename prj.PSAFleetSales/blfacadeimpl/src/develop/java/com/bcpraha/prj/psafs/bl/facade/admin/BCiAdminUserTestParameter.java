package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserSalesAreaITO;

/**
 * <p>
 * Title: {@link BCiAdminUserTestParameter}
 * </p>
 * <p>
 * Description: Admin facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Simon Kohout
 * @date 6. 12. 2013 11:45:10
 * @version $Rev$
 */
public interface BCiAdminUserTestParameter extends BCiExpectedExceptionsProvider<BCiAdminUserExpectedExceptions> {

	/**
	 * Gets identifier of the user
	 * 
	 * @return identifier of the user
	 */
	BCcDataId getUserId();

	/**
	 * Gets identifier of the user to merge with
	 * 
	 * @return identifier of the user
	 */
	BCcDataId getMergeUserId();

	/**
	 * @return Expected user count
	 */
	Integer getExpectedUserCount();

	// /**
	// * Gets inputs data for a new user
	// * @return inputs data for a new user
	// */
	// BCiNewUserITO getNewUser();

	// /**
	// * Gets login name for modification
	// * @return login name for modification
	// */
	// String getLoginNameForModification();

	/**
	 * Gets user password for modification
	 * 
	 * @return user password for modification
	 */
	String getUserPasswordForModification();

	/**
	 * Gets user role list for modification
	 * 
	 * @return user role for modification
	 */
	List<BCiUserRoleITO> getUserRoleForModification();

	/**
	 * Gets sales area list for modification
	 * 
	 * @return sales area for modification
	 */
	List<BCiUserSalesAreaITO> getSalesAreaListForModification();

	/**
	 * Flag for external user of mandat
	 * 
	 * @param aMandant Mandant
	 * @return true if is user external
	 */
	Boolean isUserExternal(BCnMandant aMandant);

	/**
	 * Gets list of user role for external users
	 * 
	 * @param aMandant Mandant
	 * @return List of external user roles
	 */
	List<BCnUserRole> getExternalUserRoles(BCnMandant aMandant);

	/**
	 * Gets list of user role for internal users
	 * 
	 * @return List of internal user roles
	 */
	List<BCnUserRole> getInternalUserRoles();

	/**
	 * Gets list of mandants
	 * 
	 * @return List of mandants
	 */
	List<BCnMandant> getMandants();

}
