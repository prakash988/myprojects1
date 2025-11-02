package com.bcpraha.prj.psafs.bl.facade.admin.finance.user;

import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalUserTestParameter}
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
public interface BCiFinancialApprovalUserTestParameter extends BCiCommonTestParameter,
		BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return expected number of found financial approval users
	 */
	int getExpectedFinancialApprovalUserCount();
}
