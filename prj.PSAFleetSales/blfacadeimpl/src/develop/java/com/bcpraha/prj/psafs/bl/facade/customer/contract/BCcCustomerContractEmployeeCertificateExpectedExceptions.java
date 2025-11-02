package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerContractEmployeeCertificateExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer contract employee certificate expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 9. 12. 2015 13:54:46
 * @version $Rev$
 */
public class BCcCustomerContractEmployeeCertificateExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerContractEmployeeCertificateExpectedExceptions {

	private final Class<?> expectedCustomerContractEmployeeCertificateReportGenerationException;

	/**
	 * Constructs {@link BCcCustomerContractEmployeeCertificateExpectedExceptions}
	 * 
	 * @param aExceptionClass Exception class
	 */
	public BCcCustomerContractEmployeeCertificateExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		this.expectedCustomerContractEmployeeCertificateReportGenerationException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCustomerContractEmployeeCertificateExpectedExceptions}
	 * 
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedCustomerContractEmployeeCertificateReportGenerationException report generation
	 *        exception
	 */

	public BCcCustomerContractEmployeeCertificateExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedCustomerContractEmployeeCertificateReportGenerationException) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		this.expectedCustomerContractEmployeeCertificateReportGenerationException = aExpectedCustomerContractEmployeeCertificateReportGenerationException;
	}

	@Override
	public Class<?> getExpectedCustomerContractEmployeeCertificateReportGenerationException() {
		return expectedCustomerContractEmployeeCertificateReportGenerationException;
	}

}
