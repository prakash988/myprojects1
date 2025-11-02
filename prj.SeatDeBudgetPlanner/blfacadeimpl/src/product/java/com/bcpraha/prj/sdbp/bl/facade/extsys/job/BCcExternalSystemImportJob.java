package com.bcpraha.prj.sdbp.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdbp.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiExternalActionFacade;

/**
 * <p>
 * Title: {@link BCcExternalSystemImportJob}
 * </p>
 * <p>
 * Description: external system import job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/16/2020 9:53 AM
 */
@Service
public class BCcExternalSystemImportJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiExternalActionFacade externalActionFacade;

	@Override
	protected void executeJob() {
		externalActionFacade.updateAllExternalActionData();
	}

	@Override
	protected String getJobName() {
		return "external system import";
	}
}
