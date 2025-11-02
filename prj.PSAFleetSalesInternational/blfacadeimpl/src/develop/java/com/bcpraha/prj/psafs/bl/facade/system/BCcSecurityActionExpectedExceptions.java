package com.bcpraha.prj.psafs.bl.facade.system;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSecurityActionExpectedExceptions}
 * </p>
 * <p>
 * Description: SecurityActionExpectedExceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 28-04-2023 13:28
 */
public class BCcSecurityActionExpectedExceptions extends BCcExpectedExceptions implements BCiSecurityActionExpectedExceptions {


	/**
	 * @param aExceptionClass ExceptionClass
	 */
	public BCcSecurityActionExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
	}

	/**
	 * @param aBrowseViewExceptionClass BrowseViewExceptionClass
	 * @param aBrowseExportExceptionClass BrowseExportExceptionClass
	 * @param aViewDetailExceptionClass ViewDetailExceptionClass
	 * @param aCreationExceptionClass CreationExceptionClass
	 * @param aModificationExceptionClass ModificationExceptionClass
	 * @param aDeletionExceptionClass DeletionExceptionClass
	 */
	public BCcSecurityActionExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
	}

}
