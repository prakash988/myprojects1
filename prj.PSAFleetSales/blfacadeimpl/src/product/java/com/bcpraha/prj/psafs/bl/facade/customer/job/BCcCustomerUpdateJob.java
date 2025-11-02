package com.bcpraha.prj.psafs.bl.facade.customer.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;

/**
 * <p>
 * Title: {@link BCcCustomerUpdateJob}
 * </p>
 * <p>
 * Description: Customer update job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 11. 12. 2013 14:49:35
 */
public class BCcCustomerUpdateJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiCustomerFacade customerFacade;

	@Override
	protected void executeJob() {
		for (BCnMandant mandant : BCnMandant.values()) {
			customerFacade.updateCustomers(mandant);
		}
	}

	@Override
	protected String getJobName() {
		return "Customer update";
	}

}
