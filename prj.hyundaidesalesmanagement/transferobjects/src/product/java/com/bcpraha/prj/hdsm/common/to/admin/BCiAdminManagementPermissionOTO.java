package com.bcpraha.prj.hdsm.common.to.admin;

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
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 14.01.2019 16:30
 */
@PlTO
public interface BCiAdminManagementPermissionOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for accessing to the category view
	 */
	BCnPermissionLevel getViewBenutzerBrowsePermissionLevel();

}
