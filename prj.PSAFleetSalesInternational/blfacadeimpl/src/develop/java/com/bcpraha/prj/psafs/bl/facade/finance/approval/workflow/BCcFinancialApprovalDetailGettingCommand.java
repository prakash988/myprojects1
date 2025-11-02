package com.bcpraha.prj.psafs.bl.facade.finance.approval.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalFacade;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalDetailOTO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalDetailGettingCommand}
 * </p>
 * <p>
 * Description: Financial Approval Detail Getting Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03.08.2022 16:47
 */
public class BCcFinancialApprovalDetailGettingCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	/**
	 * Constructs {@link BCcFinancialApprovalDetailGettingCommand}.
	 */
	public BCcFinancialApprovalDetailGettingCommand() {
	}

	@Override
	public BCcDataId execute(BCcDataId aFinancialApprovalId) {

		BCiFinancialApprovalFacade financialApprovalFacade = BCsFinancialApprovalWorkflowHelper.getFinancialApprovalFacade();

		BCiFinancialApprovalDetailOTO financialApprovalDetailOTO = financialApprovalFacade.getFinancialApprovalDetail(aFinancialApprovalId);

		assertFinancialApprovalDetail(financialApprovalDetailOTO);

		return aFinancialApprovalId;
	}

	/**
	 * @param aFinancialApprovalDetailOTO assert detail
	 */
	public void assertFinancialApprovalDetail(BCiFinancialApprovalDetailOTO aFinancialApprovalDetailOTO) {
	}
}
