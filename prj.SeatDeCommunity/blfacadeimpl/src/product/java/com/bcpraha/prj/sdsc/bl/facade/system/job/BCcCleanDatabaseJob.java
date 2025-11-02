package com.bcpraha.prj.sdsc.bl.facade.system.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdsc.bl.facade.common.job.BCcCommonSessionScheduledJob;

/**
 * <p>
 * Title: {@link BCcCleanDatabaseJob}
 * </p>
 * <p>
 * Description: Clean database job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 16.3.2013 21:52:43
 * @version $Rev: 24 $
 */
@Service
public class BCcCleanDatabaseJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiSystemCoreService systemCoreService;

	private int temporaryDataMaxAge = 24;

	/**
	 * @param aTemporaryDataMaxAge temporary data max age
	 */
	public void setTemporaryDataMaxAge(int aTemporaryDataMaxAge) {
		temporaryDataMaxAge = aTemporaryDataMaxAge;
	}

	@Override
	protected void executeJob() {
		systemCoreService.cleanDatabase(temporaryDataMaxAge);
	}

	@Override
	protected String getJobName() {
		return "Clean database";
	}

}
