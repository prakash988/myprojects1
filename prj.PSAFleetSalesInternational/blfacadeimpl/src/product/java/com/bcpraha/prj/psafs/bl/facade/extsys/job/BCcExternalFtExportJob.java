package com.bcpraha.prj.psafs.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;

/**
 * <p>
 * Title: {@link BCcExternalFtExportJob}
 * </p>
 * <p>
 * Description: External FT export job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 18.11.2022 15:31
 */
@Service
public class BCcExternalFtExportJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Override
	protected void executeJob() {
		externalSystemFacade.exportExternalFtData();
	}

	@Override
	protected String getJobName() {
		return "FT export job";
	}
}