package com.bcpraha.prj.hdsm.bl.facade.reportarchiv;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;

/**
 * <p>
 * Title: {@link BCcReportArchivJob}
 * </p>
 * <p>
 * Description: BCcReportArchivJob
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 15.09.2020 12:15
 */
@Service
public class BCcReportArchivJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiReportArchivFacade archivFacade;

	@Override
	protected void executeJob() {
		archivFacade.updateCreatorGeneratedReport();
	}

	@Override
	protected String getJobName() {
		return "Report archiv - default set creator";
	}
}
