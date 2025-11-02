package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCnFinancialApprovalAuthorizationRequestFilterType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRequestTestParameter}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 14:29
 */
public class BCcFinancialApprovalAuthorizationRequestTestParameter extends BCcCommonTestParameter
		implements BCiFinancialApprovalAuthorizationRequestTestParameter {

	private final BCcDataId financialApprovalAuthorizationId;
	private final BCnFinancialApprovalAuthorizationRequestFilterType filterType;
	private final Integer expectedFinancialApprovalAuthorizationRequestCount;
	private final BCiFinancialApprovalAuthorizationRequestExpectedExceptions expectedExceptions;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aFinancialApprovalAuthorizationId authorization id
	 * @param aFilterType filter type
	 * @param aExpectedFinancialApprovalAuthorizationRequestCount expected count
	 * @param aExpectedExceptions expected exception
	 */
	public BCcFinancialApprovalAuthorizationRequestTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aFinancialApprovalAuthorizationId,
			BCnFinancialApprovalAuthorizationRequestFilterType aFilterType,
			Integer aExpectedFinancialApprovalAuthorizationRequestCount,
			BCiFinancialApprovalAuthorizationRequestExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		financialApprovalAuthorizationId = aFinancialApprovalAuthorizationId;
		filterType = aFilterType;
		expectedFinancialApprovalAuthorizationRequestCount = aExpectedFinancialApprovalAuthorizationRequestCount;
		expectedExceptions = aExpectedExceptions;
	}

	public BCcDataId getFinancialApprovalAuthorizationId() {
		return financialApprovalAuthorizationId;
	}

	@Override
	public BCnFinancialApprovalAuthorizationRequestFilterType getFilterType() {
		return filterType;
	}

	@Override
	public Integer getExpectedFinancialApprovalAuthorizationRequestCount() {
		return expectedFinancialApprovalAuthorizationRequestCount;
	}

	@Override
	public BCiFinancialApprovalAuthorizationRequestExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
