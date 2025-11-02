package com.bcpraha.prj.sdsc.bl.core.common.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnAdministrationConsoleAction;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiAdminSecurityResolver}
 * </p>
 * <p>
 * Description: Admin security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 13:51
 */
public interface BCiAdminSecurityResolver extends BCiCommonSecurityResolver<BCnAdminSecurityAction> {

	/**
	 * Resolves permission level for the user account group list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user account group list viewing
	 */
	BCnPermissionLevel resolveUserAccountGroupListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user account group creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user account group creation
	 */
	BCnPermissionLevel resolveUserAccountGroupCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user account group deletion
	 *
	 * @param aSessionUser Session user
	 * @param aUserAccountGroupId user account group id
	 * @return permission level for the user account group deletion
	 */
	BCnPermissionLevel resolveUserAccountGroupDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserAccountGroupId);

	/**
	 * Resolves permission level for the administration console viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the administration console viewing
	 */
	BCnPermissionLevel resolveAdministrationConsoleViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the administration console action performing
	 *
	 * @param aSessionUser Session user
	 * @param aAdministrationConsoleAction admin console action
	 * @return permission level for the administration console action performing
	 */
	BCnPermissionLevel resolveAdministrationConsoleActionPerformingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnAdministrationConsoleAction aAdministrationConsoleAction);

	/**
	 * Resolves permission level for the forum topic article report generation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the forum topic article report generation
	 */
	BCnPermissionLevel resolveForumTopicArticleReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @return permission level for community notification mailing list
	 */
	BCnPermissionLevel resolveCommunityNotificationMailingListViewingPermissionLevel(BCiSessionUser aSessionUser);
	/**
	 * Resolves permission level for the mailing list
	 *
	 * @param aSessionUser Session user
	 * @param aMailingListId mailing list id
	 * @return permission level for the mailing list
	 */
	BCnPermissionLevel resolveMailingListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListId);

	/**
	 * Resolves permission level for the mailing list
	 *
	 * @param aSessionUser Session user
	 * @param aMailingListId mailing list id
	 * @return permission level for the mailing list
	 */
	BCnPermissionLevel resolveMailingListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListId);

	/**
	 * Resolves permission level for the mailing list
	 *
	 * @param aSessionUser Session user
	 * @param aMailingListId mailing list id
	 * @return permission level for the mailing list
	 */
	BCnPermissionLevel resolveMailingListItemCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListId);

	/**
	 * Resolves permission level for the mailing list item
	 *
	 * @param aSessionUser Session user
	 * @param aMailingListItemId mailing list item id
	 * @return permission level for the mailing list item
	 */
	BCnPermissionLevel resolveMailingListItemModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListItemId);

	/**
	 * Resolves permission level for the mailing list item
	 *
	 * @param aSessionUser Session user
	 * @param aMailingListItemId mailing list item id
	 * @return permission level for the mailing list item
	 */
	BCnPermissionLevel resolveMailingListItemDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListItemId);
}
