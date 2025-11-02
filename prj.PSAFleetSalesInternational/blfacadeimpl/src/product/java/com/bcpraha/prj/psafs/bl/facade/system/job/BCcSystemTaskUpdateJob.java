package com.bcpraha.prj.psafs.bl.facade.system.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemFacade;

/**
 * <p>
 * Title: {@link BCcSystemTaskUpdateJob}
 * </p>
 * <p>
 * Description: System task execution update job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 22.02.2024 13:00
 */
@Service
public class BCcSystemTaskUpdateJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiSystemFacade systemFacade;

	@Override
	protected void executeJob() {
		systemFacade.updateTasks();
	}

	@Override
	protected String getJobName() {
		return "System task execution update job";
	}
}
