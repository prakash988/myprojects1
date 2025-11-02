package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCcCustomerContractExpectedExceptions;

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
 * @date May 20, 2014 6:15:17 PM
 * @version $Rev$
 */
public class BCcAdminUserExpectedExceptions extends BCcExpectedExceptions implements BCiAdminUserExpectedExceptions {

	private final Class<?> expectedAdminUserMergeExceptionClass;
	private final Class<?> expectedAdminUserReportGenerationExceptionClass;

	/**
	 * Constructs {@link BCcAdminUserExpectedExceptions}
	 * 
	 * @param aExceptionClass expected exceptions class
	 */
	public BCcAdminUserExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		this.expectedAdminUserMergeExceptionClass = aExceptionClass;
		this.expectedAdminUserReportGenerationExceptionClass = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCustomerContractExpectedExceptions}
	 * 
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aAdminUserMergeExceptionClass merge expected exception
	 * @param aAdminUserReportGenerationExceptionClass report generation expected exception
	 */
	public BCcAdminUserExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aAdminUserMergeExceptionClass,
			Class<?> aAdminUserReportGenerationExceptionClass) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		this.expectedAdminUserMergeExceptionClass = aAdminUserMergeExceptionClass;
		this.expectedAdminUserReportGenerationExceptionClass = aAdminUserReportGenerationExceptionClass;
	}

	@Override
	public Class<?> getExpectedAdminUserMergeExceptionClass() {
		return expectedAdminUserMergeExceptionClass;
	}

	@Override
	public Class<?> getExpectedAdminUserReportGenerationExceptionClass() {
		return this.expectedAdminUserReportGenerationExceptionClass;
	}
}
