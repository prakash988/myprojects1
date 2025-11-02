package com.bcpraha.prj.psafs.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;

/**
 * <p>
 * Title: {@link BCcExternalDialogImportJob}
 * </p>
 * <p>
 * Description: External DIALOG import job implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 13. 11. 2015 13:48:20
 */
@Service
public class BCcExternalDialogImportJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Override
	protected void executeJob() {
		externalSystemFacade.importExternalDialogData();
	}

	@Override
	protected String getJobName() {
		return "DIALOG import";
	}
}
