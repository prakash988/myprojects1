package com.bcpraha.prj.hdsm.bl.core.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityResolver;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.lib.customers.common.quartz.bl.common.job.BCnQuartzSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiQuartzJobSecurityResolver}
 * </p>
 * <p>
 * Description: BCiQuartzJobSecurityResolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/3/2020 12:24 PM
 */
public interface BCiQuartzJobSecurityResolver extends BCiSecurityResolver<BCcDataId, BCnQuartzSecurityAction, BCiSessionBenutzer> {

	// In case of Quartz scheduler, we need a composite ID because of implementation of the Quartz - that's why we use BCcDataId in this case
	// and we cannot use the common securityResolver iface as usually

	/**
	 * Resolves permission level for quartz job list viewing
	 *
	 * @return permission level for quartz job list viewing
	 */
	BCnPermissionLevel resolveQuartzJobListViewingPermissionLevel(BCiSessionBenutzer aSessionUser);

	/**
	 * Resolves permission level for quartz job viewing
	 *
	 * @return permission level for quartz job viewing
	 */
	BCnPermissionLevel resolveQuartzJobViewingPermissionLevel(BCiSessionBenutzer aSessionUser, BCcDataId aQuartzJobId);

	/**
	 * Resolves permission level for quartz job modification
	 *
	 * @return permission level for quartz job modification
	 */
	BCnPermissionLevel resolveQuartzJobModificationPermissionLevel(BCiSessionBenutzer aSessionUser, BCcDataId aQuartzJobId);

	/**
	 * Resolves permission level for quartz job execution
	 *
	 * @return permission level for quartz job execution
	 */
	BCnPermissionLevel resolveQuartzJobExecutionPermissionLevel(BCiSessionBenutzer aSessionUser, BCcDataId aQuartzJobId);

}
