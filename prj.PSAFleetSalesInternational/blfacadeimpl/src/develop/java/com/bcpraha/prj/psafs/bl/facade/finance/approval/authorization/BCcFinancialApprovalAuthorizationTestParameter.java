package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationTestParameter}
 * </p>
 * <p>
 * Description: financial approval authorization test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 24.05.2022 11:55
 */
public class BCcFinancialApprovalAuthorizationTestParameter implements BCiFinancialApprovalAuthorizationTestParameter {

	private final BCcDataId financialApprovalId;
	private final BCcDataId financialApprovalAuthorizationId;
	private final BCcFilterBinaryCondition<?> financialApprovalAuthorizationFilterCondition;
	private final Integer expectedFinancialApprovalAuthorizationCount;
	private final BCiFinancialApprovalAuthorizationExpectedExceptions expectedExceptions;

	/**
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aFinancialApprovalAuthorizationId identifier of the financial approval authorization
	 * @param aFinancialApprovalAuthorizationFilterCondition financial approval authorization filter condition
	 * @param aExpectedFinancialApprovalAuthorizationCount expected financial approval authorization count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalAuthorizationTestParameter(
			BCcDataId aFinancialApprovalId,
			BCcDataId aFinancialApprovalAuthorizationId,
			BCcFilterBinaryCondition<?> aFinancialApprovalAuthorizationFilterCondition,
			Integer aExpectedFinancialApprovalAuthorizationCount,
			BCiFinancialApprovalAuthorizationExpectedExceptions aExpectedExceptions) {
		financialApprovalId = aFinancialApprovalId;
		financialApprovalAuthorizationId = aFinancialApprovalAuthorizationId;
		financialApprovalAuthorizationFilterCondition = aFinancialApprovalAuthorizationFilterCondition;
		expectedFinancialApprovalAuthorizationCount = aExpectedFinancialApprovalAuthorizationCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getFinancialApprovalId() {
		return financialApprovalId;
	}

	@Override
	public BCcDataId getFinancialApprovalAuthorizationId() {
		return financialApprovalAuthorizationId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getFinancialApprovalAuthorizationFilterCondition() {
		return financialApprovalAuthorizationFilterCondition;
	}

	@Override
	public Integer getExpectedFinancialApprovalAuthorizationCount() {
		return expectedFinancialApprovalAuthorizationCount;
	}

	@Override
	public BCiFinancialApprovalAuthorizationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
