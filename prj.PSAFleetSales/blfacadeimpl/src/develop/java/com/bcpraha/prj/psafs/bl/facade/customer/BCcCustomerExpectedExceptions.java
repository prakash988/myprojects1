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

	private final Class<?> expectedCustomerOtherMandantLinkingException;
	private final Class<?> customerOtherMandantUnlinkingExceptionClass;
	private final Class<?> expectedCustomerDealerAccessDataViewingException;
	private final Class<?> expectedCustomerDealerAccessDataModificationException;
	private final Class<?> expectedCustomerSubsidiaryDataViewingException;
	private final Class<?> expectedCustomerSubsidiaryDataModificationException;
	private final Class<?> expectedCustomerUserDataViewingException;
	private final Class<?> expectedCustomerUserDataModificationException;
	private final Class<?> expectedCustomerViewPortletException;
	private final Class<?> expectedCustomerOtherUserCustomersOverviewException;
	private final Class<?> expectedCustomersUpdatingException;

	/**
	 * Constructs {@link BCcCustomerExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcCustomerExpectedExceptions(Class<?> aExceptionClass) {

		super(aExceptionClass);

		this.expectedCustomerOtherUserCustomersOverviewException = aExceptionClass;
		this.expectedCustomerViewPortletException = aExceptionClass;
		this.expectedCustomerOtherMandantLinkingException = aExceptionClass;
		this.customerOtherMandantUnlinkingExceptionClass = aExceptionClass;
		this.expectedCustomerDealerAccessDataViewingException = aExceptionClass;
		this.expectedCustomerDealerAccessDataModificationException = aExceptionClass;
		this.expectedCustomerSubsidiaryDataViewingException = aExceptionClass;
		this.expectedCustomerSubsidiaryDataModificationException = aExceptionClass;
		this.expectedCustomerUserDataViewingException = aExceptionClass;
		this.expectedCustomerUserDataModificationException = aExceptionClass;
		this.expectedCustomersUpdatingException = aExceptionClass;

	}

	/**
	 * Constructs {@link BCcCustomerExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedCustomerOtherMandantLinkingException expected customer other mandant linking
	 *        exception
	 * @param aCustomerOtherMandantUnlinkingExceptionClass expected customer other mandant unlinking
	 *        exception
	 * @param aExpectedCustomerDealerAccessDataViewingException expected exception for the customer
	 *        dealer access data viewing
	 * @param aExpectedCustomerDealerAccessDataModificationException expected exception for the
	 *        customer dealer access data modification
	 * @param aExpectedCustomerSubsidiaryDataViewingException expected exception for the customer
	 *        subsidiary data viewing
	 * @param aExpectedCustomerSubsidiaryDataModificationException expected exception for the customer
	 *        subsidiary data modification
	 * @param aExpectedCustomerUserDataViewingException expected exception for the customer user data
	 *        viewing
	 * @param aExpectedCustomerUserDataModificationException expected exception for the customer user
	 *        data modification
	 * @param aExpectedCustomerViewPortletException expected view portlet exception
	 * @param aExpectedCustomerOtherUserCustomersOverviewException expected OtherUserCustomersOverview
	 * @param aExpectedCustomersUpdatingException expected customers updating exception
	 */
	public BCcCustomerExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedCustomerOtherMandantLinkingException,
			Class<?> aCustomerOtherMandantUnlinkingExceptionClass,
			Class<?> aExpectedCustomerDealerAccessDataViewingException,
			Class<?> aExpectedCustomerDealerAccessDataModificationException,
			Class<?> aExpectedCustomerSubsidiaryDataViewingException,
			Class<?> aExpectedCustomerSubsidiaryDataModificationException,
			Class<?> aExpectedCustomerUserDataViewingException,
			Class<?> aExpectedCustomerUserDataModificationException,
			Class<?> aExpectedCustomerViewPortletException,
			Class<?> aExpectedCustomerOtherUserCustomersOverviewException,
			Class<?> aExpectedCustomersUpdatingException) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedCustomerOtherMandantLinkingException = aExpectedCustomerOtherMandantLinkingException;
		customerOtherMandantUnlinkingExceptionClass = aCustomerOtherMandantUnlinkingExceptionClass;
		expectedCustomerDealerAccessDataViewingException = aExpectedCustomerDealerAccessDataViewingException;
		expectedCustomerDealerAccessDataModificationException = aExpectedCustomerDealerAccessDataModificationException;
		expectedCustomerSubsidiaryDataViewingException = aExpectedCustomerSubsidiaryDataViewingException;
		expectedCustomerSubsidiaryDataModificationException = aExpectedCustomerSubsidiaryDataModificationException;
		expectedCustomerUserDataViewingException = aExpectedCustomerUserDataViewingException;
		expectedCustomerUserDataModificationException = aExpectedCustomerUserDataModificationException;
		expectedCustomerViewPortletException = aExpectedCustomerViewPortletException;
		expectedCustomerOtherUserCustomersOverviewException = aExpectedCustomerOtherUserCustomersOverviewException;
		expectedCustomersUpdatingException = aExpectedCustomersUpdatingException;
	}

	@Override
	public Class<?> getExpectedCustomerOtherMandantLinkingException() {
		return expectedCustomerOtherMandantLinkingException;
	}

	@Override
	public Class<?> getExpectedCustomerOtherMandantUnlinkingException() {
		return customerOtherMandantUnlinkingExceptionClass;
	}

	@Override
	public Class<?> getExpectedCustomerDealerAccessDataViewingException() {
		return expectedCustomerDealerAccessDataViewingException;
	}

	@Override
	public Class<?> getExpectedCustomerDealerAccessDataModificationException() {
		return expectedCustomerDealerAccessDataModificationException;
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
	public Class<?> getExpectedCustomerUserDataViewingException() {
		return expectedCustomerUserDataViewingException;
	}

	@Override
	public Class<?> getExpectedCustomerUserDataModificationException() {
		return expectedCustomerUserDataModificationException;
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
}
