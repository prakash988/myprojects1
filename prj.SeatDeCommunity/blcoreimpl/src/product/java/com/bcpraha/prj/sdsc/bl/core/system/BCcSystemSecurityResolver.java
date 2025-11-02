package com.bcpraha.prj.sdsc.bl.core.system;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupEO;

/**
 * <p>
 * Title: {@link BCcSystemSecurityResolver}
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
 * @date 13.12.2018 14:26
 */
@Service
public class BCcSystemSecurityResolver extends BCcCommonSecurityResolver<BCnSystemSecurityAction> implements BCiSystemSecurityResolver {

	@Override
	public Class<BCnSystemSecurityAction> getSecurityActionClass() {
		return BCnSystemSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnSystemSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnSystemSecurityAction aSecurityAction) {
		if (BCnSystemSecurityAction.VIEW_SALESMAN_CONTEXT_SELECTION.equals(aSecurityAction)) {
			return resolveSalesmanContextSelectionViewingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.UPDATE_USER_STATE.equals(aSecurityAction)) {
			return resolveUserStateUpdatingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.WITHDRAW_INACTIVE_USER.equals(aSecurityAction)) {
			return resolveInactiveUserWithdrawingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.UPDATE_SALESMAN_DATA.equals(aSecurityAction)) {
			return resolveSalesmanUpdatingDataPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.IMPORT_DEALER_DATA.equals(aSecurityAction)) {
			return resolveDealerDataImportPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveSalesmanContextSelectionViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnSystemSecurityAction.VIEW_SALESMAN_CONTEXT_SELECTION);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserStateUpdatingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.UPDATE_USER_STATE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveInactiveUserWithdrawingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.WITHDRAW_INACTIVE_USER);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesmanUpdatingDataPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.UPDATE_USER_STATE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerDataImportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.IMPORT_DEALER_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserAccountGroupExistenceNotificationViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnSystemSecurityAction.VIEW_USER_ACCOUNT_GROUP_EXISTENCE_NOTIFICATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
		if (salesmanEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCcUserAccountGroupEO> userAccountGroupList = systemDAO.getUserAccountGroupList(
				aSessionUser.getCurrentDepartmentId(),
				salesmanEO.getUser().getUserId(),
				null,
				null,
				null, null);

		if (userAccountGroupList == null || userAccountGroupList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}
}
