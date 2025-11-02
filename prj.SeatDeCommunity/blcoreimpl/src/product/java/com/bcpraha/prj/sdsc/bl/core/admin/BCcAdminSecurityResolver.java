package com.bcpraha.prj.sdsc.bl.core.admin;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnAdministrationConsoleAction;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMailingListType;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdsc.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.sdsc.bl.core.common.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.common.admin.BCnAdminSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupEO;

/**
 * <p>
 * Title: {@link BCcAdminSecurityResolver}
 * </p>
 * <p>
 * Description: Admin security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 13:55
 */
@Service
public class BCcAdminSecurityResolver extends BCcCommonSecurityResolver<BCnAdminSecurityAction> implements BCiAdminSecurityResolver {

	@Override
	public Class<BCnAdminSecurityAction> getSecurityActionClass() {
		return BCnAdminSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnAdminSecurityAction aSecurityAction) {

		if (BCnAdminSecurityAction.DELETE_USER_ACCOUNT_GROUP.equals(aSecurityAction)) {
			return resolveUserAccountGroupDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_MAILING_LIST.equals(aSecurityAction)) {
			return resolveMailingListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.EXPORT_MAILING_LIST.equals(aSecurityAction)) {
			return resolveMailingListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_MAILING_LIST_ITEM.equals(aSecurityAction)) {
			return resolveMailingListItemCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_MAILING_LIST_ITEM.equals(aSecurityAction)) {
			return resolveMailingListItemModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_MAILING_LIST_ITEM.equals(aSecurityAction)) {
			return resolveMailingListItemDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnAdminSecurityAction aSecurityAction) {

		if (BCnAdminSecurityAction.VIEW_USER_ACCOUNT_GROUP_LIST.equals(aSecurityAction)) {
			return resolveUserAccountGroupListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_USER_ACCOUNT_GROUP.equals(aSecurityAction)) {
			return resolveUserAccountGroupCreationPermissionLevel(aSessionUser);
		}
		if (BCnAdminSecurityAction.VIEW_ADMINISTRATION_CONSOLE.equals(aSecurityAction)) {
			return resolveAdministrationConsoleViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.PERFORM_ADMINISTRATION_CONSOLE_ACTION.equals(aSecurityAction)) {
			return resolveAdministrationConsoleActionPerformingPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.GENERATE_FORUM_TOPIC_ARTICLE_REPORT.equals(aSecurityAction)) {
			return resolveForumTopicArticleReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_COMMUNITY_NOTIFICATION_MAILING_LIST.equals(aSecurityAction)) {
			return resolveCommunityNotificationMailingListViewingPermissionLevel(aSessionUser);

		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveUserAccountGroupListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_USER_ACCOUNT_GROUP_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserAccountGroupCreationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_USER_ACCOUNT_GROUP);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserAccountGroupDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserAccountGroupId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_USER_ACCOUNT_GROUP);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcUserAccountGroupEO userAccountGroupEO = systemDAO.getUserAccountGroup(aUserAccountGroupId, LockMode.NONE);

		if (userAccountGroupEO.getParentUserAccountGroup() != null) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveAdministrationConsoleViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_ADMINISTRATION_CONSOLE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAdministrationConsoleActionPerformingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnAdministrationConsoleAction aAdministrationConsoleAction) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.PERFORM_ADMINISTRATION_CONSOLE_ACTION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aAdministrationConsoleAction != null) {

			BCnDepartment department = aSessionUser.getCurrentDepartment();
			if (BCnDepartment.NEW_CARS.equals(department)) {
				if (!BCnAdministrationConsoleAction.UPDATE_DB_INDEXES.equals(aAdministrationConsoleAction)
						&& !BCnAdministrationConsoleAction.CLEAR_CACHES.equals(aAdministrationConsoleAction)
						&& !BCnAdministrationConsoleAction.UPDATE_SALESMAN.equals(aAdministrationConsoleAction)
						&& !BCnAdministrationConsoleAction.UPDATE_DEALERS.equals(aAdministrationConsoleAction)
						&& !BCnAdministrationConsoleAction.UPDATE_SALE_REGISTRATION.equals(aAdministrationConsoleAction)
						&& !BCnAdministrationConsoleAction.UPDATE_INCOMPLETE_SALE_REGISTRATION.equals(aAdministrationConsoleAction)
						&& !BCnAdministrationConsoleAction.UPDATE_PRIZES_TAXATION.equals(aAdministrationConsoleAction)) {
					return BCnPermissionLevel.HIDDEN;
				}
			}
			else if (BCnDepartment.AFTER_SALES.equals(department)) {
				if (!BCnAdministrationConsoleAction.UPDATE_DB_INDEXES.equals(aAdministrationConsoleAction)
						&& !BCnAdministrationConsoleAction.CLEAR_CACHES.equals(aAdministrationConsoleAction)) {
					return BCnPermissionLevel.HIDDEN;
				}
			}
			else {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveForumTopicArticleReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.GENERATE_FORUM_TOPIC_ARTICLE_REPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCommunityNotificationMailingListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_COMMUNITY_NOTIFICATION_MAILING_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMailingListEO mailingListEO = systemDAO.findMailingList(
				aSessionUser.getCurrentDepartmentId(),
				BCnMailingListType.COMMUNITY_NOTIFICATION);

		if(mailingListEO == null){
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMailingListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_MAILING_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMailingListEO mailingListEO = resolveMailingList(aMailingListId);
		permissionLevel = validateMailingListAccess(aSessionUser, mailingListEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMailingListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_MAILING_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMailingListEO mailingListEO = resolveMailingList(aMailingListId);
		permissionLevel = validateMailingListAccess(aSessionUser, mailingListEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMailingListItemCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_MAILING_LIST_ITEM);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMailingListEO mailingListEO = resolveMailingList(aMailingListId);
		permissionLevel = validateMailingListAccess(aSessionUser, mailingListEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMailingListItemModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListItemId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_MAILING_LIST_ITEM);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMailingListItemEO mailingListItemEO = resolveMailingListItem(aMailingListItemId);
		BCcMailingListEO mailingListEO = mailingListItemEO.getMailingList();
		permissionLevel = validateMailingListAccess(aSessionUser, mailingListEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMailingListItemDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMailingListItemId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_MAILING_LIST_ITEM);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMailingListItemEO mailingListItemEO = resolveMailingListItem(aMailingListItemId);
		BCcMailingListEO mailingListEO = mailingListItemEO.getMailingList();
		permissionLevel = validateMailingListAccess(aSessionUser, mailingListEO, true);

		return permissionLevel;
	}

	private BCcMailingListEO resolveMailingList(BCcDataId aMailingListId) {
		BCiSystemDAO daoManager = getDaoManager().getSystemDAO();
		BCcMailingListEO mailingListEO = daoManager.getMailingList(aMailingListId, LockMode.NONE);
		return mailingListEO;
	}

	private BCcMailingListItemEO resolveMailingListItem(BCcDataId aMailingListItemId) {
		BCiSystemDAO daoManager = getDaoManager().getSystemDAO();
		BCcMailingListItemEO mailingListItemEO = daoManager.getMailingListItem(aMailingListItemId, LockMode.NONE);
		return mailingListItemEO;
	}

	private BCnPermissionLevel validateMailingListAccess(
			BCiSessionUser aSessionUser,
			BCcMailingListEO aMailingListEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateDepartmentDependentDataAccess(aSessionUser, aMailingListEO);
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}
}
