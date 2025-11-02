package com.bcpraha.prj.hdsm.bl.core.vbmonitor;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiVbMonitorSecurityResolver}
 * </p>
 * <p>
 * Description: VB-Monitor security resolver interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/16/2019 8:48 AM
 */
public interface BCiVbMonitorSecurityResolver extends BCiCommonSecurityResolver<BCnVbMonitorSecurityAction> {

	/**
	 * Resolves permission level for the VB list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the VB-haendler viewing
	 */
	BCnPermissionLevel resolveVbMonitorListViewingPermissionLevel(BCiSessionBenutzer aSessionUser);

	/**
	 * Resolves permission level for the VB list exporting
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for the VB-haendler exporting
	 */
	BCnPermissionLevel resolveVbMonitorBrowseListExportPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolve VB monitor view ihre einstufung
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for VB view ihre einstufung
	 */
	BCnPermissionLevel resolveVbMonitorViewIhreEinstufungPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolve VB monitor modify JVZ permission Level
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for modify JVZ permission level
	 */
	BCnPermissionLevel resolveVbMonitorModifyJvzPermissionLevel(BCiSessionBenutzer aSessionBenutzer);
}
