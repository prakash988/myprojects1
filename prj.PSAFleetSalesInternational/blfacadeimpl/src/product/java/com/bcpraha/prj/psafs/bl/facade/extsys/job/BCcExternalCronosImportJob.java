package com.bcpraha.prj.psafs.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;

/**
 * <p>
 * Title: {@link BCcExternalCronosImportJob}
 * </p>
 * <p>
 * Description: External cronos import job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 4. 02. 2021 10:44:04
 */
@Service
public class BCcExternalCronosImportJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Override
	protected void executeJob() {
		externalSystemFacade.importExternalCronosData();
		externalSystemFacade.importExternalIsisData();
		externalSystemFacade.exportExternalDialogData();
	}

	@Override
	protected String getJobName() {
		return "Cronos import";
	}
}
