package com.bcpraha.prj.psafs.bl.facade.finance.approval.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalFacade;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalStateModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalStateModificationCommand}
 * </p>
 * <p>
 * Description: Financial Approval State Modification Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01.08.2022 13:58
 */
public class BCcFinancialApprovalStateModificationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	private final BCnFinancialApprovalState financialApprovalState;
	private final Boolean isInternational;

	/**
	 * Constructs {@link BCcFinancialApprovalStateModificationCommand}
	 *
	 * @param aFinancialApprovalState financial approval state
	 * @param aIsInternational is international
	 */
	public BCcFinancialApprovalStateModificationCommand(BCnFinancialApprovalState aFinancialApprovalState, Boolean aIsInternational) {
		financialApprovalState = aFinancialApprovalState;
		isInternational = aIsInternational;
	}

	@Override
	public BCcDataId execute(BCcDataId aFinancialApprovalId) {

		BCiFinancialApprovalFacade financialApprovalFacade = BCsFinancialApprovalWorkflowHelper.getFinancialApprovalFacade();
		BCiFinancialApprovalDetailOTO financialApprovalDetailOTO = financialApprovalFacade.getFinancialApprovalDetail(aFinancialApprovalId);

		BCiFinancialApprovalStateModificationResultOTO newFinancialApprovalStateModificationResultOTO = financialApprovalFacade.modifyFinancialApprovalState(
				aFinancialApprovalId,
				financialApprovalState,
				isInternational,
				financialApprovalDetailOTO.getChangeTimestamp());

		Assert.assertTrue(newFinancialApprovalStateModificationResultOTO.isSuccess());

		return aFinancialApprovalId;
	}
}
