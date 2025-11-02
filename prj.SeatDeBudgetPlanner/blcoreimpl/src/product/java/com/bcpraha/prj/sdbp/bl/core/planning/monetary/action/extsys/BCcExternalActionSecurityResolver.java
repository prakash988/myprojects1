package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.extsys;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalActionType;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdbp.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeEO;

/**
 * <p>
 * Title: {@link BCcExternalActionSecurityResolver}
 * </p>
 * <p>
 * Description: External system security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 17:06
 */
@Service
public class BCcExternalActionSecurityResolver extends BCcCommonSecurityResolver<BCnExternalActionSecurityAction>
		implements BCiExternalActionSecurityResolver {

	@Override
	public Class<BCnExternalActionSecurityAction> getSecurityActionClass() {
		return BCnExternalActionSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnExternalActionSecurityAction aSecurityAction) {

		if (BCnExternalActionSecurityAction.VIEW_EXTERNAL_INCENTIVE_ACTION_LIST.equals(aSecurityAction)) {
			return resolveExternalIncentiveActionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnExternalActionSecurityAction.EXPORT_EXTERNAL_INCENTIVE_ACTION_LIST.equals(aSecurityAction)) {
			return resolveExternalIncentiveActionListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnExternalActionSecurityAction.VIEW_EXTERNAL_BANK_ACTION_LIST.equals(aSecurityAction)) {
			return resolveExternalBankActionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnExternalActionSecurityAction.EXPORT_EXTERNAL_BANK_ACTION_LIST.equals(aSecurityAction)) {
			return resolveExternalBankActionListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnExternalActionSecurityAction.UPDATE_EXTERNAL_ACTION_DATA.equals(aSecurityAction)) {
			return resolveExternalActionDataUpdatingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnExternalActionSecurityAction aSecurityAction) {

		if (BCnExternalActionSecurityAction.UPDATE_ALL_EXTERNAL_ACTION_DATA.equals(aSecurityAction)) {
			return resolveAllExternalActionDataUpdatingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}


	/* External incentive action */

	@Override
	public BCnPermissionLevel resolveExternalIncentiveActionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId) {

		BCnPermissionLevel permissionLevel = resolveExternalActionPermissionLevel(
				aSessionUser,
				BCnExternalActionSecurityAction.VIEW_EXTERNAL_INCENTIVE_ACTION_LIST,
				aPromoteActionId,
				BCnExternalActionType.INCENTIVE_ACTION,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalIncentiveActionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId) {

		BCnPermissionLevel permissionLevel = resolveExternalActionPermissionLevel(
				aSessionUser,
				BCnExternalActionSecurityAction.EXPORT_EXTERNAL_INCENTIVE_ACTION_LIST,
				aPromoteActionId,
				BCnExternalActionType.INCENTIVE_ACTION,
				false);

		return permissionLevel;
	}

	/* External bank action */

	@Override
	public BCnPermissionLevel resolveExternalBankActionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId) {

		BCnPermissionLevel permissionLevel = resolveExternalActionPermissionLevel(
				aSessionUser,
				BCnExternalActionSecurityAction.VIEW_EXTERNAL_BANK_ACTION_LIST,
				aPromoteActionId,
				BCnExternalActionType.BANK_ACTION,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalBankActionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId) {

		BCnPermissionLevel permissionLevel = resolveExternalActionPermissionLevel(
				aSessionUser,
				BCnExternalActionSecurityAction.EXPORT_EXTERNAL_BANK_ACTION_LIST,
				aPromoteActionId,
				BCnExternalActionType.BANK_ACTION,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalActionDataUpdatingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId) {

		BCnPermissionLevel permissionLevel = resolveExternalActionPermissionLevel(
				aSessionUser,
				BCnExternalActionSecurityAction.UPDATE_EXTERNAL_ACTION_DATA,
				aPromoteActionId,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAllExternalActionDataUpdatingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalActionSecurityAction.UPDATE_ALL_EXTERNAL_ACTION_DATA);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveExternalActionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnExternalActionSecurityAction aExternalSystemSecurityAction,
			BCcDataId aPromoteActionId,
			BCnExternalActionType aExternalActionType,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aExternalSystemSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionEO promoteActionEO = resolvePromoteAction(aPromoteActionId);
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		BCnExternalActionType externalActionType = promoteActionTypeEO.getExternalActionType();

		if (externalActionType == null
				|| (aExternalActionType != null && !BCsObjectUtils.objectsEqual(aExternalActionType, externalActionType))) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validatePromoteActionAccess(aSessionUser, promoteActionEO, aWritableAccess);
		return permissionLevel;
	}

	/**
	 * Resolves promote action according to the promote actions identifier
	 *
	 * @param aPromoteActionId promote action identifier
	 * @return the promote action
	 */
	private BCcPromoteActionEO resolvePromoteAction(BCcDataId aPromoteActionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);

		return promoteActionEO;
	}

	/**
	 * Validates whether the promote action is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionEO Tested promote action
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validatePromoteActionAccess(
			BCiSessionUser aSessionUser,
			BCcPromoteActionEO aPromoteActionEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validatePromoteActionAccess(aSessionUser, aPromoteActionEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}
}
