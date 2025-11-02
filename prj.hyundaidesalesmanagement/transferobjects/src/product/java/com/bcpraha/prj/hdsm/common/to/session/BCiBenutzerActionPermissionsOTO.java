package com.bcpraha.prj.hdsm.common.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBenutzerActionPermissionsOTO}
 * </p>
 * <p>
 * Description: User action permission OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 3678 $
 * @date 14.3.2013 21:41:32
 */
@PlTO
public interface BCiBenutzerActionPermissionsOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for accessing user list
	 */
	BCnPermissionLevel getViewBenutzerListPermissionLevel();

	/* Login and password */

	/**
	 * @return permission level for changing of the user role
	 */
	BCnPermissionLevel getChangeBenutzerRollePermissionLevel();

}
