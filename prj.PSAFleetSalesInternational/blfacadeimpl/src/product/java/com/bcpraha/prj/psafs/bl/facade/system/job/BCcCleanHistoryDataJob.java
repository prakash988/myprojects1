package com.bcpraha.prj.psafs.bl.facade.system.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemFacade;

/**
 * <p>
 * Title: {@link BCcCleanHistoryDataJob}
 * </p>
 * <p>
 * Description: Clean history data job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 11.01.2024 17:08
 */
@Service
public class BCcCleanHistoryDataJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiSystemFacade systemFacade;

	@Override
	protected void executeJob() {
		systemFacade.cleanHistoryData();
	}

	@Override
	protected String getJobName() {
		return "Clean history data";
	}

}
