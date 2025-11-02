package com.bcpraha.prj.sdsc.bl.facade.prize;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.bl.facade.common.job.BCcCommonSessionScheduledJob;

/**
 * <p>
 * Title: {@link BCcPrizeUpdateJob}
 * </p>
 * <p>
 * Description: Prize Update Job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.06.2019 9:52
 */
@Service
public class BCcPrizeUpdateJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiPrizeFacade prizeFacade;

	@Override
	protected void executeJob() {
		prizeFacade.acceptPrizes();
	}

	@Override
	protected String getJobName() {
		return "Prize Update Job";
	}
}
