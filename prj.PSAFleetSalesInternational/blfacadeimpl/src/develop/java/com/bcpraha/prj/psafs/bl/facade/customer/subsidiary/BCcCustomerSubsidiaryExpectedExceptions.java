package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer subsidiary expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/8/2022 6:03 PM
 */
public class BCcCustomerSubsidiaryExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerSubsidiaryExpectedExceptions{

	private final Class<?> expectedGenerationCustomerSubsidiaryDataImportTemplateException;
	private final Class<?> expectedImportingCustomerSubsidiaryDataException;

	/**
	 * @param aExceptionClass ...
	 */
	public BCcCustomerSubsidiaryExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedGenerationCustomerSubsidiaryDataImportTemplateException = aExceptionClass;
		expectedImportingCustomerSubsidiaryDataException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass ...
	 * @param aBrowseExportExceptionClass ...
	 * @param aViewDetailExceptionClass ...
	 * @param aCreationExceptionClass ...
	 * @param aModificationExceptionClass ...
	 * @param aDeletionExceptionClass ...
	 * @param aExpectedGenerationCustomerSubsidiaryDataImportTemplateException ...
	 * @param aExpectedImportingCustomerSubsidiaryDataException ...
	 */
	public BCcCustomerSubsidiaryExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedGenerationCustomerSubsidiaryDataImportTemplateException,
			Class<?> aExpectedImportingCustomerSubsidiaryDataException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedGenerationCustomerSubsidiaryDataImportTemplateException = aExpectedGenerationCustomerSubsidiaryDataImportTemplateException;
		expectedImportingCustomerSubsidiaryDataException = aExpectedImportingCustomerSubsidiaryDataException;
	}

	@Override
	public Class<?> getExpectedGenerationCustomerSubsidiaryDataImportTemplateException() {
		return expectedGenerationCustomerSubsidiaryDataImportTemplateException;
	}

	@Override
	public Class<?> getExpectedImportingCustomerSubsidiaryDataException() {
		return expectedImportingCustomerSubsidiaryDataException;
	}
}
