package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeTypeExpectedExceptions}
 * </p>
 * <p>
 * Description: Payment term lead time type expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 17:13
 */
public class BCcPaymentTermLeadTimeTypeExpectedExceptions extends BCcExpectedExceptions
		implements BCiPaymentTermLeadTimeTypeExpectedExceptions {

	private final Class<?> viewDetailForNewException;

	/**
	 * @param aExceptionClass ...
	 */
	public BCcPaymentTermLeadTimeTypeExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		viewDetailForNewException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass ...
	 * @param aBrowseExportExceptionClass ...
	 * @param aViewDetailExceptionClass ...
	 * @param aCreationExceptionClass ...
	 * @param aModificationExceptionClass ...
	 * @param aDeletionExceptionClass ...
	 * @param aViewDetailForNewException ...
	 */
	public BCcPaymentTermLeadTimeTypeExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aViewDetailForNewException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		viewDetailForNewException = aViewDetailForNewException;
	}

	@Override
	public Class<?> getExpectedViewDetailForNewException() {
		return viewDetailForNewException;
	}
}
