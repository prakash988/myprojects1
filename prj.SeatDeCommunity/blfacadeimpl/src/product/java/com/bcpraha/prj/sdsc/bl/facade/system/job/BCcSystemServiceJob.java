package com.bcpraha.prj.sdsc.bl.facade.system.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiForumFacade;

/**
 * <p>
 * Title: {@link BCcSystemServiceJob}
 * </p>
 * <p>
 * Description: System Service Job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 4/23/2019 1:36 PM
 */
@Service
public class BCcSystemServiceJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiForumFacade forumFacade;

	@Override
	protected void executeJob() {
		forumFacade.updateForumArticleData();
	}

	@Override
	protected String getJobName() {
		return "Update forums articles data";
	}
}
