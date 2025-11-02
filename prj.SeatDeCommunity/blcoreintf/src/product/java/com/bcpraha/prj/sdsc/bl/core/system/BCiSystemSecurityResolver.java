package com.bcpraha.prj.sdsc.bl.core.system;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSystemSecurityResolver}
 * </p>
 * <p>
 * Description: System security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.12.2018 14:25
 */
public interface BCiSystemSecurityResolver extends BCiCommonSecurityResolver<BCnSystemSecurityAction> {

	/**
	 * Resolves permission level for the salesman context selection viewing permission level
	 *
	 * @param aSessionUser session user
	 * @return permission level for the salesman context selection viewing permission level
	 */
	BCnPermissionLevel resolveSalesmanContextSelectionViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user state update
	 *
	 * @param aSessionUser session user
	 * @return permission level for the user state update
	 */
	BCnPermissionLevel resolveUserStateUpdatingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the inactive user withdrawing
	 *
	 * @param aSessionUser session user
	 * @return permission level for the inactive user withdrawing
	 */
	BCnPermissionLevel resolveInactiveUserWithdrawingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for salesman updating data
	 *
	 * @param aSessionUser session user
	 * @return permission level for salesman updating data
	 */
	BCnPermissionLevel resolveSalesmanUpdatingDataPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for importing dealer data
	 *
	 * @param aSessionUser session user
	 * @return permission level for importing dealer data
	 */
	BCnPermissionLevel resolveDealerDataImportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level user account group existence notification viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for user account group existence notification viewing
	 */
	BCnPermissionLevel resolveUserAccountGroupExistenceNotificationViewingPermissionLevel(BCiSessionUser aSessionUser);

}
