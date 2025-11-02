package com.bcpraha.prj.psafs.bl.facade.finance.approval.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalAuthorizationRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalFacade;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCcgdFinancialApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCigdFinancialApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestSummaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestSummaryListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCnFinancialApprovalAuthorizationRequestFilterType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRequestModificationCommand}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Modification Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03.08.2022 15:36
 */
public class BCcFinancialApprovalAuthorizationRequestModificationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	private final boolean isApproved;

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationRequestModificationCommand}
	 *
	 * @param aIsApproved is approved
	 */
	public BCcFinancialApprovalAuthorizationRequestModificationCommand(boolean aIsApproved) {
		isApproved = aIsApproved;
	}

	@Override
	public BCcDataId execute(BCcDataId aFinancialApprovalId) {

		BCiFinancialApprovalAuthorizationRequestFacade financialApprovalAuthorizationRequestFacade = BCsFinancialApprovalWorkflowHelper.getFinancialApprovalAuthorizationRequestFacade();
		BCiFinancialApprovalFacade financialApprovalFacade = BCsFinancialApprovalWorkflowHelper.getFinancialApprovalFacade();
		BCiFinancialApprovalAuthorizationRequestSummaryListOTO financialApprovalAuthorizationRequestSummaryList = financialApprovalAuthorizationRequestFacade.getFinancialApprovalAuthorizationRequestSummaryList();

		BCiFinancialApprovalAuthorizationRequestSummaryItemOTO financialApprovalAuthorizationRequestSummaryItemOTO = financialApprovalAuthorizationRequestSummaryList.getSummaryList().stream().filter(
				e -> BCnFinancialApprovalAuthorizationRequestFilterType.PENDING.equals(
						e.getFilterType())).findFirst().orElse(null);

		Assert.assertNotNull(financialApprovalAuthorizationRequestSummaryItemOTO);
		Assert.assertEquals(financialApprovalAuthorizationRequestSummaryItemOTO.getRequestCount(), 1);

		BCiFinancialApprovalAuthorizationRequestListOTO financialApprovalAuthorizationRequestList = financialApprovalAuthorizationRequestFacade.getFinancialApprovalAuthorizationRequestList(
				BCnFinancialApprovalAuthorizationRequestFilterType.PENDING);

		BCiFinancialApprovalAuthorizationRequestItemOTO financialApprovalAuthorizationRequestItemOTO = financialApprovalAuthorizationRequestList.getRequestList().stream().filter(
						e -> BCsObjectUtils.objectsEqual(
								aFinancialApprovalId,
								e.getFinancialApprovalId()))
				.findFirst()
				.orElse(null);
		Assert.assertNotNull(financialApprovalAuthorizationRequestItemOTO);

		BCiFinancialApprovalAuthorizationRequestOTO financialApprovalAuthorizationRequestOTO = financialApprovalAuthorizationRequestFacade.getFinancialApprovalAuthorizationRequest(
				financialApprovalAuthorizationRequestItemOTO.getFinancialApprovalAuthorizationId());
		Assert.assertNotNull(financialApprovalAuthorizationRequestOTO);

		BCigdFinancialApprovalAuthorizationITO financialApprovalAuthorizationITO = new BCcgdFinancialApprovalAuthorizationITO();
		financialApprovalAuthorizationITO.setFinancialApprovalAuthorizationId(financialApprovalAuthorizationRequestItemOTO.getFinancialApprovalAuthorizationId());
		financialApprovalAuthorizationITO.setApproved(isApproved);
		financialApprovalAuthorizationITO.setComment("Workflow test comment");

		financialApprovalFacade.modifyFinancialApprovalAuthorization(financialApprovalAuthorizationITO);

		return aFinancialApprovalId;
	}
}
