package com.bcpraha.prj.psafs.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;

/**
 * <p>
 * Title: {@link BCcExternalAOImportJob}
 * </p>
 * <p>
 * Description: External AO import job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.07.2018 14:23
 */
@Service
public class BCcExternalAOImportJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Override
	protected void executeJob() {
		externalSystemFacade.importExternalAOData();
	}

	@Override
	protected String getJobName() {
		return "External AO import job";
	}
}
