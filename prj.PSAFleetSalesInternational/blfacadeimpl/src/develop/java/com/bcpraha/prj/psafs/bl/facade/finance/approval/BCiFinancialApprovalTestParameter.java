package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 16:02
 */
public interface BCiFinancialApprovalTestParameter extends BCiExpectedExceptionsProvider<BCiFinancialApprovalExpectedExceptions> {

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * Gets the identifier of the financial approval
	 *
	 * @return the identifier of the financial approval
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * Gets the identifier of the financial approval authorization group
	 *
	 * @return the identifier of the financial approval authorization group
	 */
	BCcDataId getFinancialApprovalAuthorizationGroupId();

	/**
	 * @return customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return user id
	 */
	BCcDataId getUserId();

	/**
	 * @return profitability study
	 */
	BCcDataId getProfitabilityStudyId();

	/**
	 * @return financial approval customer category id
	 */
	BCcDataId getFinancialApprovalCustomerCategoryId();

	/**
	 * @return financial approval car segment id
	 */
	BCcDataId getFinancialApprovalCarSegmentId();

	/**
	 * Gets the financial approval filtering condition
	 *
	 * @return the financial approval filtering condition
	 */
	BCcFilterLogicalNode getFinancialApprovalFilterCondition();

	/**
	 * @return user default parameter for getFinancialApprovalAuthorizationOverview
	 */
	boolean getUseDefaultOverview();

	/**
	 * @return whether to copy Source Financial Approval Documents
	 */
	Boolean getCopySourceFinancialApprovalDocuments();

	/**
	 * Gets expected number of financial approvals
	 *
	 * @return expected number of financial approvals
	 */
	Integer getExpectedFinancialApprovalCount();

	/**
	 * Gets expected number of available financial approvals
	 *
	 * @return expected number of available financial approvals
	 */
	Integer getExpectedAvailableFinancialApprovalCount();
}
