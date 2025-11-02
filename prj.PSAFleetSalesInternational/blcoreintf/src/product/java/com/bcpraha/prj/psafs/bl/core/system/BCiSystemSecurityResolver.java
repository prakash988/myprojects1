package com.bcpraha.prj.psafs.bl.core.system;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSystemSecurityResolver}
 * </p>
 * <p>
 * Description: System security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 939 $
 * @date 9.2.2013 18:55:13
 */
public interface BCiSystemSecurityResolver extends BCiCommonSecurityResolver<BCnSystemSecurityAction> {

	/**
	 * Resolves permission level for database cleaning
	 *
	 * @param aSessionUser Session user
	 * @return permission level for database cleaning
	 */
	BCnPermissionLevel resolveDatabaseCleaningPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external system logs cleaning
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external system logs cleaning
	 */
	BCnPermissionLevel resolveHistoryDataCleaningPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for changing of the user language
	 *
	 * @param aSessionUser Session user
	 * @return permission level for changing of the user language
	 */
	BCnPermissionLevel resolveUserLanguageChangingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for report generation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for generating of the sales area report
	 */
	BCnPermissionLevel resolveKamSalesAreaReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Permission level for Security Action Viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for Viewing security action
	 */
	BCnPermissionLevel resolveSecurityActionListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolve permission level for Security action Export
	 *
	 * @param aSessionUser Session user
	 * @return permission level for exporting security action
	 */
	BCnPermissionLevel resolveSecurityActionListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolve permission level for task execution update
	 *
	 * @param aSessionUser session user
	 * @return permission level for task execution update
	 */
	BCnPermissionLevel resolveTaskUpdatePermissionLevel(BCiSessionUser aSessionUser);

}
