package com.bcpraha.prj.psafs.bl.facade.customer.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerUserFacade;

/**
 * <p>
 * Title: {@link BCcCustomerUserDeactivationJob}
 * </p>
 * <p>
 * Description: Customer user deactivation job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2018 21:39
 */
public class BCcCustomerUserDeactivationJob extends BCcCommonSessionScheduledJob {

	private int passwordMaxAge = 30;

	@Autowired
	private BCiCustomerUserFacade customerUserFacade;

	/**
	 * @param aPasswordMaxAge max age
	 */
	public void setPasswordMaxAge(int aPasswordMaxAge) {
		passwordMaxAge = aPasswordMaxAge;
	}

	@Override
	protected void executeJob() {
		customerUserFacade.deactivateCustomerUsers(passwordMaxAge);
	}

	@Override
	protected String getJobName() {
		return "Customer user deactivation job";
	}
}
