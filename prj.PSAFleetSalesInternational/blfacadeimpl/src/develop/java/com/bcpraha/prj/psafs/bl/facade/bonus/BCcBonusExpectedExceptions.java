package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcBonusExpectedExceptions}
 * </p>
 * <p>
 * Description: Bonus Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/2/2021 2:13 PM
 */
public class BCcBonusExpectedExceptions extends BCcExpectedExceptions implements BCiBonusExpectedExceptions {

	private final Class<?> expectedBonusBaseDataViewingException;
	private final Class<?> expectedBonusBaseDataModificationException;
	private final Class<?> expectedBonusCustomerRecipientDataViewingException;
	private final Class<?> expectedBonusCustomerRecipientDataModificationException;
	private final Class<?> expectedBonusConfigurationDataViewingException;
	private final Class<?> expectedBonusConfigurationDataModificationException;
	private final Class<?> expectedBonusExclusionsDataViewingException;
	private final Class<?> expectedBonusExclusionsDataModificationException;
	private final Class<?> expectedBonusPaymentDataViewingException;
	private final Class<?> expectedBonusPaymentDataModificationException;

	/**
	 * Constructs {@link BCcBonusExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcBonusExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedBonusBaseDataViewingException = aExceptionClass;
		expectedBonusBaseDataModificationException = aExceptionClass;
		expectedBonusCustomerRecipientDataViewingException = aExceptionClass;
		expectedBonusCustomerRecipientDataModificationException = aExceptionClass;
		expectedBonusConfigurationDataViewingException = aExceptionClass;
		expectedBonusConfigurationDataModificationException = aExceptionClass;
		expectedBonusExclusionsDataViewingException = aExceptionClass;
		expectedBonusExclusionsDataModificationException = aExceptionClass;
		expectedBonusPaymentDataViewingException = aExceptionClass;
		expectedBonusPaymentDataModificationException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcBonusExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedBonusBaseDataViewingException exception class
	 * @param aExpectedBonusBaseDataModificationException exception class
	 * @param aExpectedBonusCustomerRecipientDataViewingException exception class
	 * @param aExpectedBonusCustomerRecipientDataModificationException exception class
	 * @param aExpectedBonusConfigurationDataViewingException exception class
	 * @param aExpectedBonusConfigurationDataModificationException exception class
	 * @param aExpectedBonusExclusionsDataViewingException exception class
	 * @param aExpectedBonusExclusionsDataModificationException exception class
	 * @param aExpectedBonusPaymentDataViewingException exception class
	 * @param aExpectedBonusPaymentDataModificationException exception class
	 */
	public BCcBonusExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedBonusBaseDataViewingException,
			Class<?> aExpectedBonusBaseDataModificationException,
			Class<?> aExpectedBonusCustomerRecipientDataViewingException,
			Class<?> aExpectedBonusCustomerRecipientDataModificationException,
			Class<?> aExpectedBonusConfigurationDataViewingException,
			Class<?> aExpectedBonusConfigurationDataModificationException,
			Class<?> aExpectedBonusExclusionsDataViewingException,
			Class<?> aExpectedBonusExclusionsDataModificationException,
			Class<?> aExpectedBonusPaymentDataViewingException,
			Class<?> aExpectedBonusPaymentDataModificationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedBonusBaseDataViewingException = aExpectedBonusBaseDataViewingException;
		expectedBonusBaseDataModificationException = aExpectedBonusBaseDataModificationException;
		expectedBonusCustomerRecipientDataViewingException = aExpectedBonusCustomerRecipientDataViewingException;
		expectedBonusCustomerRecipientDataModificationException = aExpectedBonusCustomerRecipientDataModificationException;
		expectedBonusConfigurationDataViewingException = aExpectedBonusConfigurationDataViewingException;
		expectedBonusConfigurationDataModificationException = aExpectedBonusConfigurationDataModificationException;
		expectedBonusExclusionsDataViewingException = aExpectedBonusExclusionsDataViewingException;
		expectedBonusExclusionsDataModificationException = aExpectedBonusExclusionsDataModificationException;
		expectedBonusPaymentDataViewingException = aExpectedBonusPaymentDataViewingException;
		expectedBonusPaymentDataModificationException = aExpectedBonusPaymentDataModificationException;
	}

	@Override
	public Class<?> getExpectedBonusBaseDataViewingException() {
		return expectedBonusBaseDataViewingException;
	}

	@Override
	public Class<?> getExpectedBonusBaseDataModificationException() {
		return expectedBonusBaseDataModificationException;
	}

	@Override
	public Class<?> getExpectedBonusCustomerRecipientDataViewingException() {
		return expectedBonusCustomerRecipientDataViewingException;
	}

	@Override
	public Class<?> getExpectedBonusCustomerRecipientDataModificationException() {
		return expectedBonusCustomerRecipientDataModificationException;
	}

	@Override
	public Class<?> getExpectedBonusConfigurationDataViewingException() {
		return expectedBonusConfigurationDataViewingException;
	}

	@Override
	public Class<?> getExpectedBonusConfigurationDataModificationException() {
		return expectedBonusConfigurationDataModificationException;
	}

	@Override
	public Class<?> getExpectedBonusExclusionsDataViewingException() {
		return expectedBonusExclusionsDataViewingException;
	}

	@Override
	public Class<?> getExpectedBonusExclusionsDataModificationException() {
		return expectedBonusExclusionsDataModificationException;
	}

	@Override
	public Class<?> getExpectedBonusPaymentDataViewingException() {
		return expectedBonusPaymentDataViewingException;
	}

	@Override
	public Class<?> getExpectedBonusPaymentDataModificationException() {
		return expectedBonusPaymentDataModificationException;
	}
}
