package com.bcpraha.prj.sdsc.bl.facade.system.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemFacade;

/**
 * <p>
 * Title: {@link BCcUserStateUpdateJob}
 * </p>
 * <p>
 * Description: User state update job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.12.2018 16:29
 */
@Service
public class BCcUserStateUpdateJob extends BCcCommonSessionScheduledJob {

	private static final int INACTIVE_MAX_DAY_COUNT = 28;

	@Autowired
	private BCiSystemFacade systemFacade;

	@Override
	protected void executeJob() {
		systemFacade.updateUsersState();
		systemFacade.withdrawInactiveUsers(INACTIVE_MAX_DAY_COUNT);
	}

	@Override
	protected String getJobName() {
		return "User state update job";
	}
}
