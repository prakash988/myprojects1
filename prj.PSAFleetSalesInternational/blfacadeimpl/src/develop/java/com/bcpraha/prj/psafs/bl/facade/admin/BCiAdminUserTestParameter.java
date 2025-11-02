package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleITO;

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
 * @version $Rev$
 * @date 6. 12. 2013 11:45:10
 */
public interface BCiAdminUserTestParameter extends BCiExpectedExceptionsProvider<BCiAdminUserExpectedExceptions> {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	BCcDataId getUserId();

	/**
	 * @return Expected user count
	 */
	Integer getExpectedUserCount();

	/**
	 * @return market id
	 */
	BCcDataId getUserRoleId();

	/**
	 * Gets user role list for modification
	 *
	 * @return user role list for modification
	 */
	List<BCiUserRoleITO> getUserRoleListForModification();

}
