package com.bcpraha.prj.psafs.bl.facade.customer.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;

/**
 * <p>
 * Title: {@link BCcCustomerProfileJob}
 * </p>
 * <p>
 * Description: Customer profile job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/22/2021 10:37 AM
 */
@Service
public class BCcCustomerProfileJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiCustomerFacade customerFacade;

	@Override
	protected void executeJob() {
		customerFacade.copyCustomerProfilesForNewYear();
	}

	@Override
	protected String getJobName() {
		return "Customer profile copy";
	}
}
