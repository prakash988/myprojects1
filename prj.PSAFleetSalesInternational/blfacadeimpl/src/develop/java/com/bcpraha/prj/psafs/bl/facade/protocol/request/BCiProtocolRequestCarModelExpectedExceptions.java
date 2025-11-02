package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol request car model expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/23/2020 5:56 AM
 */
public interface BCiProtocolRequestCarModelExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected protocol request protocol data modification exception
	 */
	Class<?> getExpectedProtocolRequestCarModelBulkApprovalException();

	/**
	 * @return expected protocol request protocol data modification exception
	 */
	Class<?> getExpectedProtocolRequestCarModelBulkRejectionException();

	/**
	 * @return expected protocol request car model detail viewing exception
	 */
	Class<?> getExpectedViewProtocolRequestCarModelDetailException();

	/**
	 * @return expected protocol request car model replacing exception
	 */
	Class<?> getExpectedProtocolRequestCarModelReplacingException();

	/**
	 * @return expected protocol request car model modification exception
	 */
	Class<?> getExpectedProtocolRequestCarModelModificationException();

	/**
	 * @return expected protocol request car model modification exception
	 */
	Class<?> getExpectedProtocolRequestCarModelStateSwitchingException();

	/**
	 * @return expected protocol request car model resetting exception
	 */
	Class<?> getExpectedProtocolRequestCarModelResettingException();

	/**
	 * @return expected car model detail viewing exception
	 */
	Class<?> getExpectedViewCarModelDetailException();

	/**
	 * @return expected car model detail for new viewing exception
	 */
	Class<?> getExpectedViewCarModelDetailForNewException();

	/**
	 * @return expected car model creation exception
	 */
	Class<?> getExpectedCarModelCreationException();

	/**
	 * @return expected car model modification exception
	 */
	Class<?> getExpectedCarModelModificationException();

	/**
	 * @return expected car model adding exception
	 */
	Class<?> getExpectedCarModelAddingException();

	/**
	 * @return expected available car model list exception
	 */
	Class<?> getExpectedAvailableCarModelListException();

	/**
	 * @return expected car model list adding exception
	 */

	Class<?> getExpectedCarModelListAddingException();

	/**
	 * @return expected available car model detail exception
	 */
	Class<?> getExpectedAvailableCarModelDetailException();

	/**
	 * @return expected find responsible users exception
	 */
	Class<?> getExpectedFindResponsibleUsersException();

	/**
	 * @return expected profitability study car model detail exception
	 */
	Class<?> getExpectedProfitabilityStudyCarModelDetailException();
}
