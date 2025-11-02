package com.bcpraha.prj.psafs.bl.facade.admin.finance.document;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalDocumentTypeExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Document Type expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 09:33
 */
public class BCcFinancialApprovalDocumentTypeExpectedExceptions extends BCcExpectedExceptions implements BCiFinancialApprovalDocumentTypeExpectedExceptions {

	/**
	 * Constructs {@link BCcFinancialApprovalDocumentTypeExpectedExceptions}.
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcFinancialApprovalDocumentTypeExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
	}

	/**
	 * Constructs {@link BCcFinancialApprovalDocumentTypeExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 */
	public BCcFinancialApprovalDocumentTypeExpectedExceptions(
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
