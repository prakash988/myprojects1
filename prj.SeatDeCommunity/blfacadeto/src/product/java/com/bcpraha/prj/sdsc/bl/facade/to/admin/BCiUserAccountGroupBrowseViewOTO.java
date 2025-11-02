package com.bcpraha.prj.sdsc.bl.facade.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiUserAccountGroupBrowseViewOTO}
 * </p>
 * <p>
 * Description: Account group browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2019 10:25
 */
@PlTO
public interface BCiUserAccountGroupBrowseViewOTO extends BCiBaseDataListOTO<BCiUserAccountGroupItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a new account group can be created or not
	 *
	 * @return permission level for the user account group creation
	 */
	BCnPermissionLevel getUserAccountGroupCreationPermissionLevel();

	/**
	 * Indicates whether a user account group list can be exported
	 *
	 * @return permission level for the user account group list export
	 */
	BCnPermissionLevel getUserAccountGroupListExportPermissionLevel();

}
