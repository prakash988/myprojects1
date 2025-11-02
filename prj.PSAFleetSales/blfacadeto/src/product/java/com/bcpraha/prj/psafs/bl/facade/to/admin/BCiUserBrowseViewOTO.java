package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;

/**
 * <p>
 * Title: {@link BCiUserBrowseViewOTO}
 * </p>
 * <p>
 * Description: User browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 526 $
 * @date 11.2.2013 14:04:34
 */
@PlTO
public interface BCiUserBrowseViewOTO extends BCiBaseDataListOTO<BCiUserItemOTO> {


	/* Action permissions */

	/**
	 * Indicates whether a new user can be created or not
	 *
	 * @return permission level for the user creation
	 */
	BCnPermissionLevel getUserCreationPermissionLevel();

	/**
	 * Indicates whether a list of users can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getUserListExportPermissionLevel();
}
