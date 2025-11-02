package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol car model expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.10.2020 22:26:00
 */
public interface BCiProtocolCarModelExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected modify protocol car model car count exception
	 */
	Class<?> getExpectedProtocolCarModelCarCountModificationException();

	/**
	 * @return expected modify protocol car model discount exception
	 */
	Class<?> getExpectedProtocolCarModelDiscountModificationException();

	/**
	 * @return expected modify protocol car model dealer rest margin exception
	 */
	Class<?> getExpectedProtocolCarModelDealerRestMarginModificationException();

	/**
	 * @return expected modify protocol car model dealer rest margin amount exception
	 */
	Class<?> getExpectedProtocolCarModelDealerRestMarginAmountModificationException();

	/**
	 * @return expected modify protocol car model discount type exception
	 */
	Class<?> getExpectedProtocolCarModelDiscountTypeModificationException();

	/**
	 * @return expected modify protocol car model car model comment exception
	 */
	Class<?> getExpectedProtocolCarModelCarModelCommentModificationException();

	/**
	 * @return expected modify protocol car model premium comment exception
	 */
	Class<?> getExpectedProtocolCarModelPremiumCommentModificationException();

	/**
	 * @return expected car model detail exception
	 */
	Class<?> getExpectedViewCarModelDetailException();

	/**
	 * @return expected car model detail for new exception
	 */
	Class<?> getExpectedViewCarModelDetailForNewException();

	/**
	 * @return expected create car model exception
	 */
	Class<?> getExpectedCarModelCreationException();

	/**
	 * @return expected modify car model exception
	 */
	Class<?> getExpectedCarModelModificationException();

	/**
	 * @return expected add car model exception
	 */
	Class<?> getExpectedCarModelAddingException();

	/**
	 * @return expected remove car model exception
	 */
	Class<?> getExpectedCarModelRemovingException();

	/**
	 * @return expected available car model list exception
	 */
	Class<?> getExpectedAvailableCarModelListException();

	/**
	 * @return expected profitability study car model detail exception
	 */
	Class<?> getExpectedProfitabilityStudyCarModelDetailException();
}
