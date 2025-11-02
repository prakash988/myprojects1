package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerExpectedExceptions}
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
 * @date 28. 11. 2013 18:55:10
 */
public interface BCiCustomerExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected customer address data viewing exception
	 */
	Class<?> getExpectedCustomerAddressDataViewingException();

	/**
	 * @return expected customer address data modification exception
	 */
	Class<?> getExpectedCustomerAddressDataModificationException();

	/**
	 * @return expected customer care data viewing exception
	 */
	Class<?> getExpectedCustomerCareDataViewingException();

	/**
	 * @return expected customer care data modification exception
	 */
	Class<?> getExpectedCustomerCareDataModificationException();

	/**
	 * @return expected customer care type modification exception
	 */
	Class<?> getExpectedCustomerCareTypeModificationException();

	/**
	 * @return expected customer profile data viewing exception
	 */
	Class<?> getExpectedCustomerProfileDataViewingException();

	/**
	 * @return expected customer profile data modification exception
	 */
	Class<?> getExpectedCustomerProfileDataModificationException();

	/**
	 * @return expected customer interest data viewing exception
	 */
	Class<?> getExpectedCustomerInterestDataViewingException();

	/**
	 * @return expected customer interest data modification exception
	 */
	Class<?> getExpectedCustomerInterestDataModificationException();

	/**
	 * @return expected customer subsidiary data viewing exception
	 */
	Class<?> getExpectedCustomerSubsidiaryDataViewingException();

	/**
	 * @return expected customer subsidiary data modification exception
	 */
	Class<?> getExpectedCustomerSubsidiaryDataModificationException();

	/**
	 * @return expected customer subsidiary data import exception
	 */
	Class<?> getExpectedCustomerSubsidiaryGlobalDataImportException();

	/**
	 * @return expected customer view portlet exception
	 */
	Class<?> getExpectedCustomerViewPortletException();

	/**
	 * @return expected customer other user customers overview exception
	 */
	Class<?> getExpectedCustomerOtherUserCustomersOverviewException();

	/**
	 * @return expected customers updating exception
	 */
	Class<?> getExpectedCustomersUpdatingException();

	/**
	 * @return expected customer profiles copying for new year exception
	 */
	Class<?> getExpectedCustomerProfilesCopyingForNewYearException();

	/**
	 * @return expected simplified customer creation exception
	 */
	Class<?> getExpectedSimplifiedCustomerCreationException();

	/**
	 * @return expected external system customer data export scheduling exception
	 */
	Class<?> getExpectedExternalSystemCustomerDataExportSchedulingException();
}
