package com.bcpraha.prj.psafs.bl.facade.finance.approval.type;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Type Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01.05.2022 14:55
 */
public interface BCiFinancialApprovalTypeExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return exception
	 */
	Class<?> getExpectedFinancialApprovalTypeDetailForNewViewingException();

}
