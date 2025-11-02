package com.bcpraha.prj.psafs.bl.facade.admin.finance.user;

import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalUserTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval User Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.08.2022 22:12
 */
public class BCcFinancialApprovalUserTestParameter extends BCcCommonTestParameter
		implements BCiFinancialApprovalUserTestParameter {

	private final Integer expectedFinancialApprovalUserCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcFinancialApprovalUserTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aExpectedFinancialApprovalUserCount expected financial approval user count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalUserTestParameter(
			BCiUserTestParameter aUserTestParameter,
			int aExpectedFinancialApprovalUserCount,
			BCiExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		expectedFinancialApprovalUserCount = aExpectedFinancialApprovalUserCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public int getExpectedFinancialApprovalUserCount() {
		return expectedFinancialApprovalUserCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
