package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 28. 11. 2013 18:57:08
 */
public class BCcCustomerExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerExpectedExceptions {

	private final Class<?> expectedCustomerAddressDataViewingException;
	private final Class<?> expectedCustomerAddressDataModificationException;
	private final Class<?> expectedCustomerCareDataViewingException;
	private final Class<?> expectedCustomerCareDataModificationException;
	private final Class<?> expectedCustomerCareTypeModificationException;
	private final Class<?> expectedCustomerProfileDataViewingException;
	private final Class<?> expectedCustomerProfileDataModificationException;
	private final Class<?> expectedCustomerInterestDataViewingException;
	private final Class<?> expectedCustomerInterestDataModificationException;
	private final Class<?> expectedCustomerSubsidiaryDataViewingException;
	private final Class<?> expectedCustomerSubsidiaryDataModificationException;
	private final Class<?> expectedCustomerSubsidiaryGlobalDataImportException;
	private final Class<?> expectedCustomerViewPortletException;
	private final Class<?> expectedCustomerOtherUserCustomersOverviewException;
	private final Class<?> expectedCustomersUpdatingException;
	private final Class<?> expectedCustomerProfilesCopyingForNewYearException;
	private final Class<?> expectedSimplifiedCustomerCreationException;
	private final Class<?> expectedExternalSystemCustomerDataExportSchedulingException;

	/**
	 * Constructs {@link BCcCustomerExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcCustomerExpectedExceptions(Class<?> aExceptionClass) {

		super(aExceptionClass);

		this.expectedCustomerAddressDataViewingException = aExceptionClass;
		this.expectedCustomerAddressDataModificationException = aExceptionClass;
		this.expectedCustomerCareDataViewingException = aExceptionClass;
		this.expectedCustomerCareDataModificationException = aExceptionClass;
		this.expectedCustomerCareTypeModificationException = aExceptionClass;
		this.expectedCustomerProfileDataViewingException = aExceptionClass;
		this.expectedCustomerProfileDataModificationException = aExceptionClass;
		this.expectedCustomerInterestDataViewingException = aExceptionClass;
		this.expectedCustomerInterestDataModificationException = aExceptionClass;
		this.expectedCustomerSubsidiaryDataViewingException = aExceptionClass;
		this.expectedCustomerSubsidiaryDataModificationException = aExceptionClass;
		this.expectedCustomerSubsidiaryGlobalDataImportException = aExceptionClass;
		this.expectedCustomerViewPortletException = aExceptionClass;
		this.expectedCustomerOtherUserCustomersOverviewException = aExceptionClass;
		this.expectedCustomersUpdatingException = aExceptionClass;
		this.expectedCustomerProfilesCopyingForNewYearException = aExceptionClass;
		this.expectedSimplifiedCustomerCreationException = aExceptionClass;
		this.expectedExternalSystemCustomerDataExportSchedulingException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCustomerExpectedExceptions}
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedCustomerAddressDataViewingException expected exception for the customer address data viewing
	 * @param aExpectedCustomerAddressDataModificationException expected exception for the customer address data modification
	 * @param aExpectedCustomerCareDataViewingException expected exception for the customer care data viewing
	 * @param aExpectedCustomerCareDataModificationException expected exception for the customer care data modification
	 * @param aExpectedCustomerCareTypeModificationException exception
	 * @param aExpectedCustomerProfileDataViewingException expected exception for the customer profile data viewing
	 * @param aExpectedCustomerProfileDataModificationException expected exception for the customer profile data modification
	 * @param aExpectedCustomerInterestDataViewingException expected exception for the customer interest data viewing
	 * @param aExpectedCustomerInterestDataModificationException expected exception for the customer interest data modification
	 * @param aExpectedCustomerSubsidiaryDataViewingException expected exception for the customer subsidiary data viewing
	 * @param aExpectedCustomerSubsidiaryDataModificationException expected exception for the customer subsidiary data modification
	 * @param aExpectedCustomerSubsidiaryGlobalDataImportException expected exception for the customer subsidiary data import
	 * @param aExpectedCustomerViewPortletException expected view portlet exception
	 * @param aExpectedCustomerOtherUserCustomersOverviewException expected OtherUserCustomersOverview
	 * @param aExpectedCustomersUpdatingException expected customers updating exception
	 * @param aExpectedCustomerProfilesCopyingForNewYearException expected customer profiles copying exception
	 * @param aExpectedSimplifiedCustomerCreationException exception
	 * @param aExpectedExternalSystemCustomerDataExportSchedulingException expected external system customer data export scheduling exception
	 */
	public BCcCustomerExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedCustomerAddressDataViewingException,
			Class<?> aExpectedCustomerAddressDataModificationException,
			Class<?> aExpectedCustomerCareDataViewingException,
			Class<?> aExpectedCustomerCareDataModificationException,
			Class<?> aExpectedCustomerCareTypeModificationException,
			Class<?> aExpectedCustomerProfileDataViewingException,
			Class<?> aExpectedCustomerProfileDataModificationException,
			Class<?> aExpectedCustomerInterestDataViewingException,
			Class<?> aExpectedCustomerInterestDataModificationException,
			Class<?> aExpectedCustomerSubsidiaryDataViewingException,
			Class<?> aExpectedCustomerSubsidiaryDataModificationException,
			Class<?> aExpectedCustomerSubsidiaryGlobalDataImportException,
			Class<?> aExpectedCustomerViewPortletException,
			Class<?> aExpectedCustomerOtherUserCustomersOverviewException,
			Class<?> aExpectedCustomersUpdatingException,
			Class<?> aExpectedCustomerProfilesCopyingForNewYearException,
			Class<?> aExpectedSimplifiedCustomerCreationException,
			Class<?> aExpectedExternalSystemCustomerDataExportSchedulingException) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedCustomerAddressDataViewingException = aExpectedCustomerAddressDataViewingException;
		expectedCustomerAddressDataModificationException = aExpectedCustomerAddressDataModificationException;
		expectedCustomerCareDataViewingException = aExpectedCustomerCareDataViewingException;
		expectedCustomerCareDataModificationException = aExpectedCustomerCareDataModificationException;
		expectedCustomerCareTypeModificationException = aExpectedCustomerCareTypeModificationException;
		expectedCustomerProfileDataViewingException = aExpectedCustomerProfileDataViewingException;
		expectedCustomerProfileDataModificationException = aExpectedCustomerProfileDataModificationException;
		expectedCustomerInterestDataViewingException = aExpectedCustomerInterestDataViewingException;
		expectedCustomerInterestDataModificationException = aExpectedCustomerInterestDataModificationException;
		expectedCustomerSubsidiaryDataViewingException = aExpectedCustomerSubsidiaryDataViewingException;
		expectedCustomerSubsidiaryDataModificationException = aExpectedCustomerSubsidiaryDataModificationException;
		expectedCustomerSubsidiaryGlobalDataImportException = aExpectedCustomerSubsidiaryGlobalDataImportException;
		expectedCustomerViewPortletException = aExpectedCustomerViewPortletException;
		expectedCustomerOtherUserCustomersOverviewException = aExpectedCustomerOtherUserCustomersOverviewException;
		expectedCustomersUpdatingException = aExpectedCustomersUpdatingException;
		expectedCustomerProfilesCopyingForNewYearException = aExpectedCustomerProfilesCopyingForNewYearException;
		expectedSimplifiedCustomerCreationException = aExpectedSimplifiedCustomerCreationException;
		expectedExternalSystemCustomerDataExportSchedulingException = aExpectedExternalSystemCustomerDataExportSchedulingException;
	}

	@Override
	public Class<?> getExpectedCustomerAddressDataViewingException() {
		return expectedCustomerAddressDataViewingException;
	}

	@Override
	public Class<?> getExpectedCustomerAddressDataModificationException() {
		return expectedCustomerAddressDataModificationException;
	}

	@Override
	public Class<?> getExpectedCustomerCareDataViewingException() {
		return expectedCustomerCareDataViewingException;
	}

	@Override
	public Class<?> getExpectedCustomerCareDataModificationException() {
		return expectedCustomerCareDataModificationException;
	}

	@Override
	public Class<?> getExpectedCustomerCareTypeModificationException() {
		return expectedCustomerCareTypeModificationException;
	}

	@Override
	public Class<?> getExpectedCustomerProfileDataViewingException() {
		return expectedCustomerProfileDataViewingException;
	}

	@Override
	public Class<?> getExpectedCustomerProfileDataModificationException() {
		return expectedCustomerProfileDataModificationException;
	}

	@Override
	public Class<?> getExpectedCustomerInterestDataViewingException() {
		return expectedCustomerInterestDataViewingException;
	}

	@Override
	public Class<?> getExpectedCustomerInterestDataModificationException() {
		return expectedCustomerInterestDataModificationException;
	}

	@Override
	public Class<?> getExpectedCustomerSubsidiaryDataViewingException() {
		return expectedCustomerSubsidiaryDataViewingException;
	}

	@Override
	public Class<?> getExpectedCustomerSubsidiaryDataModificationException() {
		return expectedCustomerSubsidiaryDataModificationException;
	}

	@Override
	public Class<?> getExpectedCustomerSubsidiaryGlobalDataImportException() {
		return expectedCustomerSubsidiaryGlobalDataImportException;
	}

	@Override
	public Class<?> getExpectedCustomerViewPortletException() {
		return expectedCustomerViewPortletException;
	}

	@Override
	public Class<?> getExpectedCustomerOtherUserCustomersOverviewException() {
		return expectedCustomerOtherUserCustomersOverviewException;
	}

	@Override
	public Class<?> getExpectedCustomersUpdatingException() {
		return expectedCustomersUpdatingException;
	}

	@Override
	public Class<?> getExpectedCustomerProfilesCopyingForNewYearException() {
		return expectedCustomerProfilesCopyingForNewYearException;
	}

	@Override
	public Class<?> getExpectedSimplifiedCustomerCreationException() {
		return expectedSimplifiedCustomerCreationException;
	}

	@Override
	public Class<?> getExpectedExternalSystemCustomerDataExportSchedulingException() {
		return expectedExternalSystemCustomerDataExportSchedulingException;
	}
}
