package com.bcpraha.prj.psafs.bl.core.system;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcApplicationVersionEO;

/**
 * <p>
 * Title: {@link BCcSystemSecurityResolver}
 * </p>
 * <p>
 * Description: System security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 15. 4. 2014 14:34:04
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
		if (BCnSystemSecurityAction.CLEAN_DATABASE.equals(aSecurityAction)) {
			return resolveDatabaseCleaningPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.CLEAN_HISTORY_DATA.equals(aSecurityAction)) {
			return resolveHistoryDataCleaningPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.CHANGE_USER_LANGUAGE.equals(aSecurityAction)) {
			return resolveUserLanguageChangingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.GENERATE_KAM_SALES_AREA_REPORT.equals(aSecurityAction)) {
			return resolveKamSalesAreaReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.VIEW_SECURITY_ACTION_LIST.equals(aSecurityAction)) {
			return resolveSecurityActionListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.EXPORT_SECURITY_ACTION_LIST.equals(aSecurityAction)) {
			return resolveSecurityActionListExportPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.TASK_UPDATE.equals(aSecurityAction)) {
			return resolveTaskUpdatePermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveDatabaseCleaningPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.CLEAN_DATABASE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveHistoryDataCleaningPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.CLEAN_HISTORY_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserLanguageChangingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.CHANGE_USER_LANGUAGE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveKamSalesAreaReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.GENERATE_KAM_SALES_AREA_REPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSecurityActionListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.VIEW_SECURITY_ACTION_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcApplicationVersionEO applicationVersionEO = systemDAO.findLastApplicationVersion();
		if (applicationVersionEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSecurityActionListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.EXPORT_SECURITY_ACTION_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcApplicationVersionEO applicationVersionEO = systemDAO.findLastApplicationVersion();
		if (applicationVersionEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTaskUpdatePermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.TASK_UPDATE);

		return permissionLevel;
	}
}
