package com.bcpraha.prj.sdbp.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdbp.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.sdbp.bl.facade.extsys.BCiExternalSystemFacade;

/**
 * <p>
 * Title: {@link BCcExternalDwhImportJob}
 * </p>
 * <p>
 * Description: The external DWH system job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.10.2021 16:09
 */
@Service
public class BCcExternalDwhImportJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Override
	protected void executeJob() {
		externalSystemFacade.importExternalDwhData();
	}

	@Override
	protected String getJobName() {
		return "external DWH data import";
	}
}
