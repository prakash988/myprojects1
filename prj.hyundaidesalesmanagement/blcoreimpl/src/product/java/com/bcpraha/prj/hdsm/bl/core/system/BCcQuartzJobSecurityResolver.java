package com.bcpraha.prj.hdsm.bl.core.system;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.lib.customers.common.quartz.bl.common.job.BCnQuartzSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcQuartzJobSecurityResolver}
 * </p>
 * <p>
 * Description: BCcQuartzJobSecurityResolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/3/2020 12:49 PM
 */
@Service
public class BCcQuartzJobSecurityResolver  implements BCiQuartzJobSecurityResolver {

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aSessionUser, BCnQuartzSecurityAction aSecurityAction) {

		if (BCnQuartzSecurityAction.VIEW_QUARTZ_JOB_LIST.equals(aSecurityAction)) {
			return resolveQuartzJobListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnQuartzSecurityAction.VIEW_QUARTZ_JOB.equals(aSecurityAction)) {
			return resolveQuartzJobViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnQuartzSecurityAction.MODIFY_QUARTZ_JOB.equals(aSecurityAction)) {
			return resolveQuartzJobModificationPermissionLevel(aSessionUser, null);
		}
		else if (BCnQuartzSecurityAction.EXECUTE_QUARTZ_JOB.equals(aSecurityAction)) {
			return resolveQuartzJobExecutionPermissionLevel(aSessionUser, null);
		}

		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");

	}

	/**
	 * Resolves the basic permission level for the security action
	 *
	 * @param aSessionUser the session user
	 * @param aSecurityAction the security action
	 * @return the permission level
	 */
	protected BCnPermissionLevel resolveBasicPermissionLevel(BCiSessionBenutzer aSessionUser, BCnQuartzSecurityAction aSecurityAction) {

		BCiSecurityManager securityManager = aSessionUser.getCurrentSecurityManager();
		boolean possibleTo = securityManager.isPossibleTo(aSecurityAction);

		if (!possibleTo) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aSessionUser, BCcDataId aDataId, BCnQuartzSecurityAction aSecurityAction) {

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
	public BCnPermissionLevel resolveQuartzJobListViewingPermissionLevel(BCiSessionBenutzer aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnQuartzSecurityAction.VIEW_QUARTZ_JOB_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveQuartzJobViewingPermissionLevel(
			BCiSessionBenutzer aSessionUser, BCcDataId aQuartzJobId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnQuartzSecurityAction.VIEW_QUARTZ_JOB);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveQuartzJobModificationPermissionLevel(
			BCiSessionBenutzer aSessionUser, BCcDataId aQuartzJobId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnQuartzSecurityAction.MODIFY_QUARTZ_JOB);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveQuartzJobExecutionPermissionLevel(
			BCiSessionBenutzer aSessionUser, BCcDataId aQuartzJobId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnQuartzSecurityAction.EXECUTE_QUARTZ_JOB);
		return permissionLevel;
	}
}
