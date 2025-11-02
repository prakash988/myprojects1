package com.bcpraha.prj.sdbp.bl.core.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.lib.customer.common.quartz.bl.common.job.BCnQuartzSecurityAction;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiQuartzJobSecurityResolver}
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
 * @date 25.01.2018 9:13
 */
public interface BCiQuartzJobSecurityResolver extends BCiCommonSecurityResolver<BCnQuartzSecurityAction> {

	/**
	 * Resolves permission level for quartz job list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for quartz job list viewing
	 */
	BCnPermissionLevel resolveQuartzJobListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for quartz job viewing
	 *
	 * @param aSessionUser Session user
	 * @param aQuartzJobId the identifier of the job
	 * @return permission level for quartz job viewing
	 */
	BCnPermissionLevel resolveQuartzJobViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aQuartzJobId);

	/**
	 * Resolves permission level for quartz job modification
	 *
	 * @param aSessionUser Session user
	 * @param aQuartzJobId the identifier of the job
	 * @return permission level for quartz job modification
	 */
	BCnPermissionLevel resolveQuartzJobModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aQuartzJobId);

	/**
	 * Resolves permission level for quartz job execution
	 *
	 * @param aSessionUser Session user
	 * @param aQuartzJobId the identifier of the job
	 * @return permission level for quartz job execution
	 */
	BCnPermissionLevel resolveQuartzJobExecutionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aQuartzJobId);

}
