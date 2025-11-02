package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcBonusPaymentExportSelectionExpectedExceptions}
 * </p>
 * <p>
 * Description: bonus payment export selection expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/6/2022 5:51 PM
 */
public class BCcBonusPaymentExportSelectionExpectedExceptions extends BCcExpectedExceptions implements BCiBonusPaymentExportSelectionExpectedExceptions {

	private final Class<?> expectedBonusPaymentExportSelectionException;

	/**
	 * Constructs {@link BCcBonusPaymentExportSelectionExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcBonusPaymentExportSelectionExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedBonusPaymentExportSelectionException = aExceptionClass;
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
	 * @param aExpectedBonusPaymentExportSelectionException exception class
	 */
	public BCcBonusPaymentExportSelectionExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedBonusPaymentExportSelectionException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedBonusPaymentExportSelectionException = aExpectedBonusPaymentExportSelectionException;
	}

	@Override
	public Class<?> getExpectedBonusPaymentsExportedSelectionPreparationException() {
		return expectedBonusPaymentExportSelectionException;
	}

}
