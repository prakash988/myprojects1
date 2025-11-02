package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTestParameter}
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
 * @date 20.04.2022 16:01
 */
public class BCcFinancialApprovalTestParameter implements BCiFinancialApprovalTestParameter {

	private final BCcDataId mandantId;
	private final BCcDataId financialApprovalId;
	private final BCcDataId financialApprovalAuthorizationGroupId;
	private final BCcDataId customerId;
	private final BCcDataId protocolId;
	private final BCcDataId protocolRequestId;
	private final BCcDataId userId;
	private final BCcDataId profitabilityStudyId;
	private final BCcDataId financialApprovalCustomerCategoryId;
	private final BCcDataId financialApprovalCarSegmentId;
	private final BCcFilterLogicalNode financialApprovalFilterCondition;
	private final boolean useDefaultOverview;
	private final Boolean copySourceFinancialApprovalDocuments;
	private final Integer expectedFinancialApprovalCount;
	private final Integer expectedAvailableFinancialApprovalCount;
	private final BCiFinancialApprovalExpectedExceptions expectedExceptions;

	/**
	 * @param aMandantId mandant id
	 * @param aFinancialApprovalId financial approval id
	 * @param aFinancialApprovalAuthorizationGroupId financial approval authorization group id
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aUserId identifier of the user
	 * @param aProfitabilityStudyId identifier of the profitability study
	 * @param aFinancialApprovalCustomerCategoryId identifier of the financial approval customer category
	 * @param aFinancialApprovalCarSegmentId identifier of the financial approval car segment
	 * @param aFinancialApprovalFilterCondition financial approval filter condition
	 * @param aUseDefaultOverview use default overview
	 * @param aCopySourceFinancialApprovalDocuments copy source financial approval documents
	 * @param aExpectedFinancialApprovalCount expected financial approval count
	 * @param aExpectedAvailableFinancialApprovalCount expected financial approval count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalTestParameter(
			BCcDataId aMandantId,
			BCcDataId aFinancialApprovalId,
			BCcDataId aFinancialApprovalAuthorizationGroupId,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aUserId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			BCcDataId aFinancialApprovalCarSegmentId,
			BCcFilterLogicalNode aFinancialApprovalFilterCondition,
			boolean aUseDefaultOverview,
			Boolean aCopySourceFinancialApprovalDocuments,
			Integer aExpectedFinancialApprovalCount,
			Integer aExpectedAvailableFinancialApprovalCount,
			BCiFinancialApprovalExpectedExceptions aExpectedExceptions) {
		mandantId = aMandantId;
		financialApprovalId = aFinancialApprovalId;
		financialApprovalAuthorizationGroupId = aFinancialApprovalAuthorizationGroupId;
		customerId = aCustomerId;
		protocolId = aProtocolId;
		protocolRequestId = aProtocolRequestId;
		userId = aUserId;
		profitabilityStudyId = aProfitabilityStudyId;
		financialApprovalCustomerCategoryId = aFinancialApprovalCustomerCategoryId;
		financialApprovalCarSegmentId = aFinancialApprovalCarSegmentId;
		financialApprovalFilterCondition = aFinancialApprovalFilterCondition;
		useDefaultOverview = aUseDefaultOverview;
		copySourceFinancialApprovalDocuments = aCopySourceFinancialApprovalDocuments;
		expectedFinancialApprovalCount = aExpectedFinancialApprovalCount;
		expectedAvailableFinancialApprovalCount = aExpectedAvailableFinancialApprovalCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public BCcDataId getFinancialApprovalId() {
		return financialApprovalId;
	}

	@Override
	public BCcDataId getFinancialApprovalAuthorizationGroupId() {
		return financialApprovalAuthorizationGroupId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	@Override
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	@Override
	public BCcDataId getUserId() {
		return userId;
	}

	@Override
	public BCcDataId getProfitabilityStudyId() {
		return profitabilityStudyId;
	}

	@Override
	public BCcDataId getFinancialApprovalCustomerCategoryId() {
		return financialApprovalCustomerCategoryId;
	}

	@Override
	public BCcDataId getFinancialApprovalCarSegmentId() {
		return financialApprovalCarSegmentId;
	}

	@Override
	public BCcFilterLogicalNode getFinancialApprovalFilterCondition() {
		return financialApprovalFilterCondition;
	}

	@Override
	public boolean getUseDefaultOverview() {
		return useDefaultOverview;
	}

	@Override
	public Boolean getCopySourceFinancialApprovalDocuments() {
		return copySourceFinancialApprovalDocuments;
	}

	@Override
	public Integer getExpectedFinancialApprovalCount() {
		return expectedFinancialApprovalCount;
	}

	@Override
	public Integer getExpectedAvailableFinancialApprovalCount() {
		return expectedAvailableFinancialApprovalCount;
	}

	@Override
	public BCiFinancialApprovalExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
