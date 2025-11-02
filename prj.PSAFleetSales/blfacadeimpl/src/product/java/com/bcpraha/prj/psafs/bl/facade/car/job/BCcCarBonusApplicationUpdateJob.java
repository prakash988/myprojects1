package com.bcpraha.prj.psafs.bl.facade.car.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.car.BCiCarFacade;
import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationUpdateJob}
 * </p>
 * <p>
 * Description: Car bonus application update job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/17/2019 3:06 PM
 */
public class BCcCarBonusApplicationUpdateJob extends BCcCommonSessionScheduledJob {

	private static final int DELETED_CAR_BONUS_APPLICATIONS_MAX_MONTHS = 12;

	@Autowired
	private BCiCarFacade carFacade;

	@Override
	protected void executeJob() {
		for (BCnMandant mandant : BCnMandant.values()) {
			carFacade.updateCarBonusApplications(mandant, DELETED_CAR_BONUS_APPLICATIONS_MAX_MONTHS);
		}
	}

	@Override
	protected String getJobName() {
		return "Car bonus application update";
	}
}
