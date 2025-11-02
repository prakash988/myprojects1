package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelExpectedExceptions}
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
 * @date 24.10.2020 22:27:00
 */
public class BCcProtocolCarModelExpectedExceptions extends BCcExpectedExceptions implements BCiProtocolCarModelExpectedExceptions {

	private final Class<?> expectedProtocolCarModelCarCountModificationException;
	private final Class<?> expectedProtocolCarModelDiscountModificationException;
	private final Class<?> expectedProtocolCarModelDealerRestMarginModificationException;
	private final Class<?> expectedProtocolCarModelDealerRestMarginAmountModificationException;
	private final Class<?> expectedProtocolCarModelDiscountTypeModificationException;
	private final Class<?> expectedProtocolCarModelCarModelCommentModificationException;
	private final Class<?> expectedProtocolCarModelPremiumCommentModificationException;
	private final Class<?> expectedViewCarModelDetailException;
	private final Class<?> expectedViewCarModelDetailForNewException;
	private final Class<?> expectedCarModelCreationException;
	private final Class<?> expectedCarModelModificationException;
	private final Class<?> expectedCarModelAddingException;
	private final Class<?> expectedCarModelRemovingException;
	private final Class<?> expectedAvailableCarModelListException;
	private final Class<?> expectedProfitabilityStudyCarModelDetailException;

	/**
	 * Constructs {@link BCcProtocolCarModelExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolCarModelExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolCarModelCarCountModificationException = aExceptionClass;
		expectedProtocolCarModelDiscountModificationException = aExceptionClass;
		expectedProtocolCarModelDealerRestMarginModificationException = aExceptionClass;
		expectedProtocolCarModelDealerRestMarginAmountModificationException = aExceptionClass;
		expectedProtocolCarModelDiscountTypeModificationException = aExceptionClass;
		expectedProtocolCarModelCarModelCommentModificationException = aExceptionClass;
		expectedProtocolCarModelPremiumCommentModificationException = aExceptionClass;
		expectedViewCarModelDetailException = aExceptionClass;
		expectedViewCarModelDetailForNewException = aExceptionClass;
		expectedCarModelCreationException = aExceptionClass;
		expectedCarModelModificationException = aExceptionClass;
		expectedCarModelAddingException = aExceptionClass;
		expectedCarModelRemovingException = aExceptionClass;
		expectedAvailableCarModelListException = aExceptionClass;
		expectedProfitabilityStudyCarModelDetailException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcProtocolCarModelExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedProtocolCarModelCarCountModificationException exception class
	 * @param aExpectedProtocolCarModelDiscountModificationException exception class
	 * @param aExpectedProtocolCarModelDealerRestMarginModificationException exception class
	 * @param aExpectedProtocolCarModelDealerRestMarginAmountModificationException exception class
	 * @param aExpectedProtocolCarModelDiscountTypeModificationException exception class
	 * @param aExpectedProtocolCarModelCarModelCommentModificationException exception class
	 * @param aExpectedProtocolCarModelPremiumCommentModificationException exception class
	 * @param aExpectedViewCarModelDetailException exception class
	 * @param aExpectedViewCarModelDetailForNewException exception class
	 * @param aExpectedCarModelCreationException exception class
	 * @param aExpectedCarModelModificationException exception class
	 * @param aExpectedCarModelAddingException exception class
	 * @param aExpectedCarModelRemovingException exception class
	 * @param aExpectedAvailableCarModelListException exception class
	 * @param aExpectedProfitabilityStudyCarModelDetailException exception class
	 */
	public BCcProtocolCarModelExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolCarModelCarCountModificationException,
			Class<?> aExpectedProtocolCarModelDiscountModificationException,
			Class<?> aExpectedProtocolCarModelDealerRestMarginModificationException,
			Class<?> aExpectedProtocolCarModelDealerRestMarginAmountModificationException,
			Class<?> aExpectedProtocolCarModelDiscountTypeModificationException,
			Class<?> aExpectedProtocolCarModelCarModelCommentModificationException,
			Class<?> aExpectedProtocolCarModelPremiumCommentModificationException,
			Class<?> aExpectedViewCarModelDetailException,
			Class<?> aExpectedViewCarModelDetailForNewException,
			Class<?> aExpectedCarModelCreationException,
			Class<?> aExpectedCarModelModificationException,
			Class<?> aExpectedCarModelAddingException,
			Class<?> aExpectedCarModelRemovingException,
			Class<?> aExpectedAvailableCarModelListException,
			Class<?> aExpectedProfitabilityStudyCarModelDetailException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolCarModelCarCountModificationException = aExpectedProtocolCarModelCarCountModificationException;
		expectedProtocolCarModelDiscountModificationException = aExpectedProtocolCarModelDiscountModificationException;
		expectedProtocolCarModelDealerRestMarginModificationException = aExpectedProtocolCarModelDealerRestMarginModificationException;
		expectedProtocolCarModelDealerRestMarginAmountModificationException = aExpectedProtocolCarModelDealerRestMarginAmountModificationException;
		expectedProtocolCarModelDiscountTypeModificationException = aExpectedProtocolCarModelDiscountTypeModificationException;
		expectedProtocolCarModelCarModelCommentModificationException = aExpectedProtocolCarModelCarModelCommentModificationException;
		expectedProtocolCarModelPremiumCommentModificationException = aExpectedProtocolCarModelPremiumCommentModificationException;
		expectedViewCarModelDetailException = aExpectedViewCarModelDetailException;
		expectedViewCarModelDetailForNewException = aExpectedViewCarModelDetailForNewException;
		expectedCarModelCreationException = aExpectedCarModelCreationException;
		expectedCarModelModificationException = aExpectedCarModelModificationException;
		expectedCarModelAddingException = aExpectedCarModelAddingException;
		expectedCarModelRemovingException = aExpectedCarModelRemovingException;
		expectedAvailableCarModelListException = aExpectedAvailableCarModelListException;
		expectedProfitabilityStudyCarModelDetailException = aExpectedProfitabilityStudyCarModelDetailException;
	}

	@Override
	public Class<?> getExpectedProtocolCarModelCarCountModificationException() {
		return expectedProtocolCarModelCarCountModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolCarModelDiscountModificationException() {
		return expectedProtocolCarModelDiscountModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolCarModelDealerRestMarginModificationException() {
		return expectedProtocolCarModelDealerRestMarginModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolCarModelDealerRestMarginAmountModificationException() {
		return expectedProtocolCarModelDealerRestMarginAmountModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolCarModelDiscountTypeModificationException() {
		return expectedProtocolCarModelDiscountTypeModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolCarModelCarModelCommentModificationException() {
		return expectedProtocolCarModelCarModelCommentModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolCarModelPremiumCommentModificationException() {
		return expectedProtocolCarModelPremiumCommentModificationException;
	}

	@Override
	public Class<?> getExpectedViewCarModelDetailException() {
		return expectedViewCarModelDetailException;
	}

	@Override
	public Class<?> getExpectedViewCarModelDetailForNewException() {
		return expectedViewCarModelDetailForNewException;
	}

	@Override
	public Class<?> getExpectedCarModelCreationException() {
		return expectedCarModelCreationException;
	}

	@Override
	public Class<?> getExpectedCarModelModificationException() {
		return expectedCarModelModificationException;
	}

	@Override
	public Class<?> getExpectedCarModelAddingException() {
		return expectedCarModelAddingException;
	}

	@Override
	public Class<?> getExpectedCarModelRemovingException() {
		return expectedCarModelRemovingException;
	}

	@Override
	public Class<?> getExpectedAvailableCarModelListException() {
		return expectedAvailableCarModelListException;
	}

	@Override
	public Class<?> getExpectedProfitabilityStudyCarModelDetailException() {
		return expectedProfitabilityStudyCarModelDetailException;
	}
}
