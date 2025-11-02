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
 * @date 28. 11. 2013 18:55:10
 * @version $Rev$
 */
public interface BCiCustomerExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected customer other mandant linking exception
	 */
	Class<?> getExpectedCustomerOtherMandantLinkingException();

	/**
	 * @return expected customer other mandant unlinking exception
	 */
	Class<?> getExpectedCustomerOtherMandantUnlinkingException();

	/**
	 * @return expected customer dealer access data viewing exception
	 */
	Class<?> getExpectedCustomerDealerAccessDataViewingException();

	/**
	 * @return expected customer dealer access data modification exception
	 */
	Class<?> getExpectedCustomerDealerAccessDataModificationException();

	/**
	 * @return expected customer subsidiary data viewing exception
	 */
	Class<?> getExpectedCustomerSubsidiaryDataViewingException();

	/**
	 * @return expected customer subsidiary data modification exception
	 */
	Class<?> getExpectedCustomerSubsidiaryDataModificationException();

	/**
	 * @return expected customer user data viewing exception
	 */
	Class<?> getExpectedCustomerUserDataViewingException();

	/**
	 * @return expected customer user data modification exception
	 */
	Class<?> getExpectedCustomerUserDataModificationException();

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
}
