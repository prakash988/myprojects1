package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcAdminUserExpectedExceptions}
 * </p>
 * <p>
 * Description: Admin user expected exceptions implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date May 20, 2014 6:15:17 PM
 */
public class BCcAdminUserExpectedExceptions extends BCcExpectedExceptions implements BCiAdminUserExpectedExceptions {

	private final Class<?> expectedAdminUserReportGenerationExceptionClass;

	/**
	 * Constructs {@link BCcAdminUserExpectedExceptions}
	 *
	 * @param aExceptionClass expected exceptions class
	 */
	public BCcAdminUserExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		this.expectedAdminUserReportGenerationExceptionClass = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcAdminUserExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aAdminUserReportGenerationExceptionClass report generation expected exception
	 */
	public BCcAdminUserExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aAdminUserReportGenerationExceptionClass) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		this.expectedAdminUserReportGenerationExceptionClass = aAdminUserReportGenerationExceptionClass;
	}

	@Override
	public Class<?> getExpectedAdminUserReportGenerationExceptionClass() {
		return this.expectedAdminUserReportGenerationExceptionClass;
	}
}
