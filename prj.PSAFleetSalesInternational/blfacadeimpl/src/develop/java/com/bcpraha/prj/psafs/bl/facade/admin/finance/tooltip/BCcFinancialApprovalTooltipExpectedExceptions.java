package com.bcpraha.prj.psafs.bl.facade.admin.finance.tooltip;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTooltipExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Tooltip Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 08.08.2022 17:08
 */
public class BCcFinancialApprovalTooltipExpectedExceptions extends BCcExpectedExceptions implements
		BCiFinancialApprovalTooltipExpectedExceptions {

	/**
	 * Constructs {@link BCcFinancialApprovalTooltipExpectedExceptions}.
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcFinancialApprovalTooltipExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
	}

	/**
	 * Constructs {@link BCcFinancialApprovalTooltipExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 */
	public BCcFinancialApprovalTooltipExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
	}
}
