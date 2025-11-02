package com.bcpraha.prj.psafs.bl.facade.system.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemFacade;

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
 * @version $Rev$
 * @date 16.3.2013 21:52:43
 */
@Service
public class BCcCleanDatabaseJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiSystemFacade systemFacade;

	private int temporaryDataMaxAge = 24;

	/**
	 * @param aTemporaryDataMaxAge temporary data max age
	 */
	public void setTemporaryDataMaxAge(int aTemporaryDataMaxAge) {
		temporaryDataMaxAge = aTemporaryDataMaxAge;
	}

	@Override
	protected void executeJob() {
		systemFacade.cleanDatabase(temporaryDataMaxAge);
	}

	@Override
	protected String getJobName() {
		return "Clean database";
	}

}
