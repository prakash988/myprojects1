package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationTestParameter}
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
 * @date 24.05.2022 11:46
 */
public interface BCiFinancialApprovalAuthorizationTestParameter
		extends BCiExpectedExceptionsProvider<BCiFinancialApprovalAuthorizationExpectedExceptions> {

	/**
	 * Gets the identifier of the financial approval
	 *
	 * @return the identifier of the financial approval
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * Gets the identifier of the financial approval authorization
	 *
	 * @return the identifier of the financial approval authorization
	 */
	BCcDataId getFinancialApprovalAuthorizationId();

	/**
	 * Gets the financial approval filtering authorization condition
	 *
	 * @return the financial approval filtering authorization condition
	 */
	BCcFilterBinaryCondition<?> getFinancialApprovalAuthorizationFilterCondition();

	/**
	 * Gets expected number of financial authorization approvals
	 *
	 * @return expected number of financial authorization approvals
	 */
	Integer getExpectedFinancialApprovalAuthorizationCount();
}
