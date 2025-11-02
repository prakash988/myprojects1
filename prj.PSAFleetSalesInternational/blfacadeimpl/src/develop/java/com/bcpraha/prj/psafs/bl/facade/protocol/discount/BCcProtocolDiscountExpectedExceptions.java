package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolDiscountExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol discount expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:11 AM
 */
public class BCcProtocolDiscountExpectedExceptions extends BCcExpectedExceptions implements BCiProtocolDiscountExpectedExceptions {

	private final Class<?> expectedProtocolDiscountDataViewingException;

	/**
	 * Constructs {@link BCcProtocolDiscountExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolDiscountExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolDiscountDataViewingException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcProtocolDiscountExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedProtocolDiscountDataViewingException exception class
	 */
	public BCcProtocolDiscountExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolDiscountDataViewingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		expectedProtocolDiscountDataViewingException = aExpectedProtocolDiscountDataViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolDiscountDataViewingException() {
		return expectedProtocolDiscountDataViewingException;
	}
}
