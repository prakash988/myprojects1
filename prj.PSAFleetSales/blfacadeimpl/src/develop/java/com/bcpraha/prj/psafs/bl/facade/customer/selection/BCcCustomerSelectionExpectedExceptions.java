package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionExpectedExceptions}
 * </p>
 * <p>
 * Description: The customer selection expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 26. 8. 2014 22:26:37
 * @version $Rev$
 */
public class BCcCustomerSelectionExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerSelectionExpectedExceptions {

	private final Class<?> expectedCustomerInterestsModificationException;

	/**
	 * Constructs {@link BCcCustomerSelectionExpectedExceptions}
	 * 
	 * @param aBrowseViewExceptionClass ...	
	 * @param aBrowseExportExceptionClass ...
	 * @param aViewDetailExceptionClass ...
	 * @param aCreationExceptionClass ...
	 * @param aModificationExceptionClass ... 
	 * @param aDeletionExceptionClass ...
	 * @param aCustomerInterestsModificationExceptionClass ...
	 */
	public BCcCustomerSelectionExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aCustomerInterestsModificationExceptionClass) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedCustomerInterestsModificationException = aCustomerInterestsModificationExceptionClass;
	}

	/**
	 * Constructs {@link BCcCustomerSelectionExpectedExceptions}
	 * 
	 * @param aExceptionClass ...
	 */
	public BCcCustomerSelectionExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedCustomerInterestsModificationException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedCustomerInterestsModificationException() {
		return expectedCustomerInterestsModificationException;
	}

}
