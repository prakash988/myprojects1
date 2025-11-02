package com.bcpraha.prj.psafs.bl.facade.finance.approval.workflow;

import java.util.List;
import java.util.stream.Collectors;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalFacade;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCcgdFinancialApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCigdFinancialApprovalAuthorizationITO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationModificationCommand}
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
public class BCcFinancialApprovalAuthorizationModificationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	private final BCcDataId authorizationGroupId;
	private final boolean isApproved;

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationModificationCommand}
	 *
	 * @param aAuthorizationGroupId financial approval authorization group ID
	 * @param aIsApproved is approved
	 */
	public BCcFinancialApprovalAuthorizationModificationCommand(BCcDataId aAuthorizationGroupId, boolean aIsApproved) {
		authorizationGroupId = aAuthorizationGroupId;
		isApproved = aIsApproved;
	}

	@Override
	public BCcDataId execute(BCcDataId aFinancialApprovalId) {

		BCiFinancialApprovalFacade financialApprovalFacade = BCsFinancialApprovalWorkflowHelper.getFinancialApprovalFacade();

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();
		BCiFinancialApprovalAuthorizationBrowseViewOTO financialApprovalAuthorizationBrowseViewOTO = financialApprovalFacade.getFinancialApprovalAuthorizationBrowseView(
				aFinancialApprovalId,
				emptyFilter);

		List<BCiFinancialApprovalAuthorizationItemOTO> financialApprovalAuthorizationItemList = financialApprovalAuthorizationBrowseViewOTO.getData().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(authorizationGroupId, e.getAuthorizationGroupId()))
				.collect(Collectors.toList());
		Assert.assertEquals(financialApprovalAuthorizationItemList.size(), 1);

		BCiFinancialApprovalAuthorizationItemOTO financialApprovalAuthorizationItem = financialApprovalAuthorizationItemList.get(0);
		Assert.assertEquals(financialApprovalAuthorizationItem.getAuthorizationState(), BCnFinancialApprovalAuthorizationState.PENDING);

		BCigdFinancialApprovalAuthorizationITO financialApprovalAuthorizationITO = new BCcgdFinancialApprovalAuthorizationITO();
		financialApprovalAuthorizationITO.setFinancialApprovalAuthorizationId(financialApprovalAuthorizationItem.getFinancialApprovalAuthorizationId());
		financialApprovalAuthorizationITO.setApproved(isApproved);
		financialApprovalAuthorizationITO.setComment("Workflow test comment");

		financialApprovalFacade.modifyFinancialApprovalAuthorization(financialApprovalAuthorizationITO);

		BCiFinancialApprovalAuthorizationBrowseViewOTO financialApprovalAuthorizationModifiedBrowseViewOTO = financialApprovalFacade.getFinancialApprovalAuthorizationBrowseView(
				aFinancialApprovalId,
				emptyFilter);
		BCiFinancialApprovalAuthorizationItemOTO financialApprovalAuthorizationModifiedItem = financialApprovalAuthorizationModifiedBrowseViewOTO.getData().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(authorizationGroupId, e.getAuthorizationGroupId()))
				.collect(Collectors.toList()).get(0);
		Assert.assertEquals(
				financialApprovalAuthorizationModifiedItem.getAuthorizationState(),
				isApproved ? BCnFinancialApprovalAuthorizationState.ACCEPTED : BCnFinancialApprovalAuthorizationState.REFUSED);

		return aFinancialApprovalId;
	}
}
