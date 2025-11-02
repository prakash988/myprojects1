package com.bcpraha.prj.hdsm.bl.core.admin;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiAdminSecurityResolver}
 * </p>
 * <p>
 * Description: Security resolver for administration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.10.2013 13:29:00
 */
public interface BCiAdminSecurityResolver extends BCiCommonSecurityResolver<BCnAdminSecurityAction> {

	/* User management */

	/**
	 * Resolves permission level for the user list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user viewing
	 */
	BCnPermissionLevel resolveBenutzerListViewingPermissionLevel(BCiSessionBenutzer aSessionUser);

	/**
	 * Resolves permission level for the user creation action
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user creation action
	 */
	BCnPermissionLevel resolveBenutzerCreationPermissionLevel(BCiSessionBenutzer aSessionUser);

	/**
	 * Resolves permission level for the user list export action
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user list export action
	 */
	BCnPermissionLevel resolveBenutzerListExportPermissionLevel(BCiSessionBenutzer aSessionUser);

	/**
	 * Resolves user modification permission level
	 *
	 * @param aSessionUser Session user
	 * @param aUserId user id
	 * @return permission user modification permission level
	 */
	BCnPermissionLevel resolveBenutzerModificationPermissionLevel(BCiSessionBenutzer aSessionUser, Long aUserId);

}
