package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCustomerUserManagementDataOTO}
 * </p>
 * <p>
 * Description: Customer user management data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.10.2018 12:34
 */
@PlTO
public interface BCiCustomerUserManagementDataOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for accessing customer user list
	 */
	BCnPermissionLevel getViewCustomerUserListPermissionLevel();

	/**
	 * @return permission level for accessing customer user data
	 */
	BCnPermissionLevel getViewCustomerUserDataPermissionLevel();

}
