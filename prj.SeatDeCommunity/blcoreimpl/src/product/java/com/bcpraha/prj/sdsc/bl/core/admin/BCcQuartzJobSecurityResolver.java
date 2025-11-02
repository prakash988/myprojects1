package com.bcpraha.prj.sdsc.bl.core.admin;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.lib.quartz.bl.common.job.BCnQuartzSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.common.admin.BCiQuartzJobSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcQuartzJobSecurityResolver}
 * </p>
 * <p>
 * Description: Quartz job security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.01.2018 11:30
 */
@Service
public class BCcQuartzJobSecurityResolver extends BCcCommonSecurityResolver<BCnQuartzSecurityAction>
		implements BCiQuartzJobSecurityResolver {

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnQuartzSecurityAction aSecurityAction) {

		if (BCnQuartzSecurityAction.VIEW_QUARTZ_JOB_LIST.equals(aSecurityAction)) {
			return resolveQuartzJobListViewingPermissionLevel(aSessionUser);
		}

		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");

	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnQuartzSecurityAction aSecurityAction) {

		if (aDataId == null) {
			return resolvePermissionLevel(aSessionUser, aSecurityAction);
		}

		if (BCnQuartzSecurityAction.VIEW_QUARTZ_JOB.equals(aSecurityAction)) {
			return resolveQuartzJobViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnQuartzSecurityAction.MODIFY_QUARTZ_JOB.equals(aSecurityAction)) {
			return resolveQuartzJobModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnQuartzSecurityAction.EXECUTE_QUARTZ_JOB.equals(aSecurityAction)) {
			return resolveQuartzJobExecutionPermissionLevel(aSessionUser, aDataId);
		}

		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public Class<BCnQuartzSecurityAction> getSecurityActionClass() {
		return BCnQuartzSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolveQuartzJobListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnQuartzSecurityAction.VIEW_QUARTZ_JOB_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveQuartzJobViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aQuartzJobId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnQuartzSecurityAction.VIEW_QUARTZ_JOB);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveQuartzJobModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aQuartzJobId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnQuartzSecurityAction.MODIFY_QUARTZ_JOB);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveQuartzJobExecutionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aQuartzJobId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnQuartzSecurityAction.EXECUTE_QUARTZ_JOB);
		return permissionLevel;
	}
}
