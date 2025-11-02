package com.bcpraha.prj.psafs.bl.facade.customer.job;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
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
@Service
public class BCcCustomerUpdateJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiCustomerFacade customerFacade;

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	protected void executeJob() {
		BCsCommonUtils.logExecutionTime(() -> {
			customerFacade.updateCustomers();
			return null;
		}, getJobName(), log);

	}

	@Override
	protected String getJobName() {
		return "Customer update";
	}

}
