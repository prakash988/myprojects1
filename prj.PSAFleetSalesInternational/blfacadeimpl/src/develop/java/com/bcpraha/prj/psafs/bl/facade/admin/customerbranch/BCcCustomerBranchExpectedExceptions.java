package com.bcpraha.prj.psafs.bl.facade.admin.customerbranch;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerBranchExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer branch expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 18/04/2021 12:57
 */
public class BCcCustomerBranchExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerBranchExpectedExceptions {

	private final Class<?> detailForNewException;

	/**
	 * Constructs {@link BCcCustomerBranchExpectedExceptions}.
	 *
	 * @param aExceptionClass exception to be set to all of the expected exceptions at once
	 */
	public BCcCustomerBranchExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		detailForNewException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCustomerBranchExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aDetailForNewException detail for new expected exception
	 */
	public BCcCustomerBranchExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aDetailForNewException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		detailForNewException = aDetailForNewException;
	}

	@Override
	public Class<?> getExpectedDetailForNewException() {
		return detailForNewException;
	}
}
