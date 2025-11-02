package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalFacade;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationUpdateJob}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Update Job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.06.2022 15:54
 */
@Service
public class BCcFinancialApprovalAuthorizationUpdateJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiFinancialApprovalFacade financialApprovalFacade;

	@Override
	protected void executeJob() {
		financialApprovalFacade.updateFinancialApprovalAuthorizations();
		financialApprovalFacade.notifyPendingFinancialApprovalAuthorizations();
	}

	@Override
	protected String getJobName() {
		return "Financial approval authorization update job";
	}
}
