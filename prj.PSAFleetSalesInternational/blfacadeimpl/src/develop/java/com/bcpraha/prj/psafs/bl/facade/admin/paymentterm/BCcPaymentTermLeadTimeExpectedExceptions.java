package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeExpectedExceptions}
 * </p>
 * <p>
 * Description: Payment term lead time expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 17:19
 */
public class BCcPaymentTermLeadTimeExpectedExceptions extends BCcExpectedExceptions
		implements BCiPaymentTermLeadTimeExpectedExceptions {

	private final Class<?> viewDetailForNewException;

	/**
	 * @param aExceptionClass ...
	 */
	public BCcPaymentTermLeadTimeExpectedExceptions(Class<?> aExceptionClass) {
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
	public BCcPaymentTermLeadTimeExpectedExceptions(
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
