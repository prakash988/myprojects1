package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcBonusPaymentExpectedExceptions}
 * </p>
 * <p>
 * Description: bonus payment expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/12/2022 1:39 PM
 */
public class BCcBonusPaymentExpectedExceptions extends BCcExpectedExceptions implements BCiBonusPaymentExpectedExceptions{

	private final Class<?> expectedBonusPaymentAsPaidMarkException;
	private final Class<?> expectedBonusPaymentAsUnpaidMarkException;

	/**
	 * Constructs {@link BCcBonusPaymentExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcBonusPaymentExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedBonusPaymentAsPaidMarkException = aExceptionClass;
		expectedBonusPaymentAsUnpaidMarkException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcBonusPaymentExportSelectionExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedBonusPaymentAsPaidMarkException exception class
	 * @param aExpectedBonusPaymentAsUnpaidMarkException exception class
	 */
	public BCcBonusPaymentExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedBonusPaymentAsPaidMarkException,
			Class<?> aExpectedBonusPaymentAsUnpaidMarkException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		expectedBonusPaymentAsPaidMarkException = aExpectedBonusPaymentAsPaidMarkException;
		expectedBonusPaymentAsUnpaidMarkException = aExpectedBonusPaymentAsUnpaidMarkException;
	}

	@Override
	public Class<?> getExpectedBonusPaymentAsPaidMarkException() {
		return expectedBonusPaymentAsPaidMarkException;
	}

	@Override
	public Class<?> getExpectedBonusPaymentAsUnpaidMarkException() {
		return expectedBonusPaymentAsUnpaidMarkException;
	}
}
