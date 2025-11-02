package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestExpectedExceptions}
 * </p>
 * <p>
 * Description: financial approval request expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 24.05.2022 11:47
 */
public interface BCiFinancialApprovalRequestExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected get available financial approval request type list exception
	 */
	Class<?> getExpectedGetAvailableFinancialApprovalRequestTypeListException();
}
