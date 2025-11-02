package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiAdminManagementPermissionOTO}
 * </p>
 * <p>
 * Description: OTO with permission levels for the admin's views
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 12.6.2013 13:35:10
 * @version $Rev$
 */

@PlTO
public interface BCiAdminManagementPermissionOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for accessing to the category view
	 */
	BCnPermissionLevel getViewUserBrowsePermissionLevel();

	/**
	 * @return permission level for accessing to the category view
	 */
	BCnPermissionLevel getViewCustomerInterestBrowsePermissionLevel();
}
