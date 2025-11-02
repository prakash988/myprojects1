package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcPromoCodeExpectedExceptions}
 * </p>
 * <p>
 * Description: promo code expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:24 AM
 */
public class BCcPromoCodeExpectedExceptions extends BCcExpectedExceptions implements BCiPromoCodeExpectedExceptions {

	private final Class<?> expectedPromoCodeDetailForNewException;

	/**
	 * Constructs {@link BCcPromoCodeExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcPromoCodeExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedPromoCodeDetailForNewException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedPromoCodeDetailForNewException exception class
	 */
	public BCcPromoCodeExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedPromoCodeDetailForNewException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedPromoCodeDetailForNewException = aExpectedPromoCodeDetailForNewException;
	}

	@Override
	public Class<?> getExpectedPromoCodeDetailForNewException() {
		return expectedPromoCodeDetailForNewException;
	}
}
