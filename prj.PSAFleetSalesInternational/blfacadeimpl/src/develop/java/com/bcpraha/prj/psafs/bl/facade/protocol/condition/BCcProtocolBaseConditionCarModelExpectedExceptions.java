package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol Base Condition Car Model Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 04.04.2022 1:48
 */
public class BCcProtocolBaseConditionCarModelExpectedExceptions extends BCcExpectedExceptions
		implements BCiProtocolBaseConditionCarModelExpectedExceptions {

	private final Class<?> expectedProtocolBaseConditionCarModelDataModificationException;
	private final Class<?> expectedProtocolBaseConditionCarModelDefaultDiscountModificationException;
	private final Class<?> expectedProtocolBaseConditionCarModelDefaultDealerRestMarginModificationException;
	private final Class<?> expectedProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationException;
	private final Class<?> expectedProtocolBaseConditionCarModelDefaultVersionModificationException;
	private final Class<?> expectedProtocolBaseConditionCarModelAdditionException;
	private final Class<?> expectedProtocolBaseConditionCarModelRemovalException;

	/**
	 * Constructs {@link BCcProtocolBaseConditionCarModelExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolBaseConditionCarModelExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolBaseConditionCarModelDataModificationException = aExceptionClass;
		expectedProtocolBaseConditionCarModelDefaultDiscountModificationException = aExceptionClass;
		expectedProtocolBaseConditionCarModelDefaultDealerRestMarginModificationException = aExceptionClass;
		expectedProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationException = aExceptionClass;
		expectedProtocolBaseConditionCarModelDefaultVersionModificationException = aExceptionClass;
		expectedProtocolBaseConditionCarModelAdditionException = aExceptionClass;
		expectedProtocolBaseConditionCarModelRemovalException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcProtocolBaseConditionCarModelExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedProtocolBaseConditionCarModelDataModificationException exception class
	 * @param aExpectedDefaultDiscountModificationException exception class
	 * @param aExpectedDefaultDealerRestMarginModificationException exception class
	 * @param aExpectedDefaultDealerRestMarginAmountModificationException exception class
	 * @param aExpectedDefaultVersionModificationException exception class
	 * @param aExpectedProtocolBaseConditionCarModelAdditionException exception class
	 * @param aExpectedProtocolBaseConditionCarModelRemovalException exception class
	 */
	public BCcProtocolBaseConditionCarModelExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolBaseConditionCarModelDataModificationException,
			Class<?> aExpectedDefaultDiscountModificationException,
			Class<?> aExpectedDefaultDealerRestMarginModificationException,
			Class<?> aExpectedDefaultDealerRestMarginAmountModificationException,
			Class<?> aExpectedDefaultVersionModificationException,
			Class<?> aExpectedProtocolBaseConditionCarModelAdditionException,
			Class<?> aExpectedProtocolBaseConditionCarModelRemovalException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolBaseConditionCarModelDataModificationException = aExpectedProtocolBaseConditionCarModelDataModificationException;
		expectedProtocolBaseConditionCarModelDefaultDiscountModificationException = aExpectedDefaultDiscountModificationException;
		expectedProtocolBaseConditionCarModelDefaultDealerRestMarginModificationException = aExpectedDefaultDealerRestMarginModificationException;
		expectedProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationException = aExpectedDefaultDealerRestMarginAmountModificationException;
		expectedProtocolBaseConditionCarModelDefaultVersionModificationException = aExpectedDefaultVersionModificationException;
		expectedProtocolBaseConditionCarModelAdditionException = aExpectedProtocolBaseConditionCarModelAdditionException;
		expectedProtocolBaseConditionCarModelRemovalException = aExpectedProtocolBaseConditionCarModelRemovalException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionCarModelDataModificationException() {
		return expectedProtocolBaseConditionCarModelDataModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionCarModelDefaultDiscountModificationException() {
		return expectedProtocolBaseConditionCarModelDefaultDiscountModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionCarModelDefaultDealerRestMarginModificationException() {
		return expectedProtocolBaseConditionCarModelDefaultDealerRestMarginModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationException() {
		return expectedProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionCarModelDefaultVersionModificationException() {
		return expectedProtocolBaseConditionCarModelDefaultVersionModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionCarModelAdditionException() {
		return expectedProtocolBaseConditionCarModelAdditionException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionCarModelRemovalException() {
		return expectedProtocolBaseConditionCarModelRemovalException;
	}
}
