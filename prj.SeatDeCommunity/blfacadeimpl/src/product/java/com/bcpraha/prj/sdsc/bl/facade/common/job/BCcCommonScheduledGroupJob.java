package com.bcpraha.prj.sdsc.bl.facade.common.job;

import java.util.Arrays;
import java.util.List;

import com.bcpraha.common.spring.common.scheduling.job.BCiScheduledJob;

/**
 * <p>
 * Title: {@link BCcCommonScheduledGroupJob}
 * </p>
 * <p>
 * Description: Common group job implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Dec 2, 2014 11:33:12 AM
 * @version $Rev$
 */
public class BCcCommonScheduledGroupJob extends BCcCommonScheduledJob {

	private List<BCiScheduledJob> jobList;

	/**
	 * Sets jobs
	 * 
	 * @param aJobs Array of jobs
	 */
	public void setJobs(BCiScheduledJob[] aJobs) {
		if (aJobs == null) {
			jobList = null;
		}
		else {
			jobList = Arrays.asList(aJobs);
		}
	}

	@Override
	protected void executeJob() {
		if (jobList != null) {
			for (BCiScheduledJob job : jobList) {
				 job.execute();
			}
		}
	}

	@Override
	protected String getJobName() {
		return "Group job";
	}

}
