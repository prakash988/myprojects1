package com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Type Authorization Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30.06.2022 13:41
 */
public interface BCiFinancialApprovalTypeAuthorizationTestParameter
		extends BCiExpectedExceptionsProvider<BCiFinancialApprovalTypeAuthorizationExpectedExceptions> {

	/**
	 * Gets the identifier of the transaction
	 *
	 * @return the identifier of the transaction
	 */
	BCcDataId getFinancialApprovalTypeAuthorizationId();

	/**
	 * Gets the identifier of the authorization group
	 *
	 * @return the identifier of the authorization group
	 */
	BCcDataId getAuthorizationGroupId();

	/**
	 * Gets the authorization group name
	 *
	 * @return the authorization group name
	 */
	String getAuthorizationGroupName();

	/**
	 * Gets the financial approval authorization type
	 *
	 * @return financial approval authorization type
	 */
	BCnFinancialApprovalAuthorizationType getAuthorizationType();

	/**
	 * Gets the financial approval authorization level
	 *
	 * @return financial approval authorization level
	 */
	BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel();

	/**
	 * @return ranking
	 */
	Integer getRanking();

	/**
	 * Gets the financial approval type authorization filtering condition
	 *
	 * @return the financial approval type authorization filtering condition
	 */
	BCcFilterBinaryCondition<?> getFinancialApprovalTypeAuthorizationFilterCondition();

	/**
	 * Gets expected number of financial type authorization approvals
	 *
	 * @return expected number of financial type authorization approvals
	 */
	Integer getExpectedFinancialApprovalTypeAuthorizationCount();

	/**
	 * @return expected financial approval type authorization user count
	 */
	Integer getExpectedFinancialApprovalTypeAuthorizationUserCount();
}
