package com.bcpraha.prj.sdbp.bl.facade.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.lib.customer.common.quartz.bl.facade.job.BCiQuartzTOResolver;
import com.bcpraha.lib.customer.common.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.customer.common.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.lib.customer.common.quartz.bl.facade.to.job.BCiQuartzJobITO;
import com.bcpraha.lib.customer.common.quartz.bl.common.metadata.BCcgdQuartzSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiQuartzJobSecurityResolver;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;

/**
 * <p>
 * Title: {@link BCcAdminFacade}
 * </p>
 * <p>
 * Description: Admin facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @since 8. 12. 2016 15:44:07
 */
@Service
public class BCcAdminFacade extends BCcCommonFacade implements BCiAdminFacade {

	private static final String QUARTZ_JOB_ID_PARAM_NAME = "aQuartzJobId";

	@Autowired
	private BCiQuartzJobSecurityResolver quartzJobSecurityResolver;

	@Autowired
	private BCiQuartzTOResolver quartzTOResolver;

	/* Quartz jobs */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB_LIST)
	public BCiQuartzJobBrowseViewOTO getQuartzJobBrowseView() {
		BCiQuartzJobBrowseViewOTO quartzJobBrowseView = quartzTOResolver.getQuartzJobBrowseView(
				(aDataId, aSecurityAction) -> quartzJobSecurityResolver.resolvePermissionLevel(getSessionUser(), aDataId, aSecurityAction));
		return quartzJobBrowseView;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.VIEW_QUARTZ_JOB, paramName = QUARTZ_JOB_ID_PARAM_NAME)
	public BCiQuartzJobDetailOTO getQuartzJobDetail(BCcDataId aQuartzJobId) {
		BCiQuartzJobDetailOTO quartzJobDetailOTO = quartzTOResolver.getQuartzJobDetail(
				aQuartzJobId,
				(aDataId, aSecurityAction) -> quartzJobSecurityResolver.resolvePermissionLevel(getSessionUser(), aDataId, aSecurityAction));

		return quartzJobDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.MODIFY_QUARTZ_JOB, paramName = "aQuartzJobITO.quartzJobId")
	public void modifyQuartJob(BCiQuartzJobITO aQuartzJobITO) {
		quartzTOResolver.modifyQuartzJob(aQuartzJobITO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdQuartzSecurityMetadata.QUARTZ_SECURITY_ACTION.EXECUTE_QUARTZ_JOB, paramName = QUARTZ_JOB_ID_PARAM_NAME)
	public void executeQuartJob(BCcDataId aQuartzJobId) {
		quartzTOResolver.executeQuartzJob(aQuartzJobId);
	}
}
