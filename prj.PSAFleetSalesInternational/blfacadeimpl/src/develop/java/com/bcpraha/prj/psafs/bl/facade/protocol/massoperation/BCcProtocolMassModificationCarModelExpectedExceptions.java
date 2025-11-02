package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol mass modification car model expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 6/5/2024 10:49 AM
 */
public class BCcProtocolMassModificationCarModelExpectedExceptions extends BCcExpectedExceptions implements BCiProtocolMassModificationCarModelExpectedExceptions {

	private final Class<?> expectedProtocolMassModificationCarModelDataModificationException;
	private final Class<?> expectedProtocolMassModificationCarModelUpdateRuleModificationException;
	private final Class<?> expectedProtocolMassModificationCarModelDiscountBasisTypeModificationException;
	private final Class<?> expectedProtocolMassModificationCarModelDiscountModificationException;

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolMassModificationCarModelExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolMassModificationCarModelDataModificationException = aExceptionClass;
		expectedProtocolMassModificationCarModelUpdateRuleModificationException = aExceptionClass;
		expectedProtocolMassModificationCarModelDiscountBasisTypeModificationException = aExceptionClass;
		expectedProtocolMassModificationCarModelDiscountModificationException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse export exception class
	 * @param aBrowseExportExceptionClass browse export exception class
	 * @param aViewDetailExceptionClass view detail exception class
	 * @param aCreationExceptionClass creation exception class
	 * @param aModificationExceptionClass modification exception class
	 * @param aDeletionExceptionClass deletion exception class
	 * @param aExpectedProtocolMassModificationCarModelDataModificationException expected protocol mass modification car model data modification exception class
	 * @param aExpectedProtocolMassModificationCarModelUpdateRuleModificationException expected protocol mass modification car model update rule modification exception class
	 * @param aExpectedProtocolMassModificationCarModelDiscountBasisTypeModificationException expected protocol mass modification car model discount basis type modification exception class
	 * @param aExpectedProtocolMassModificationCarModelDiscountModificationException expected protocol mass modification car model discount modification exception class
	 */
	public BCcProtocolMassModificationCarModelExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolMassModificationCarModelDataModificationException,
			Class<?> aExpectedProtocolMassModificationCarModelUpdateRuleModificationException,
			Class<?> aExpectedProtocolMassModificationCarModelDiscountBasisTypeModificationException,
			Class<?> aExpectedProtocolMassModificationCarModelDiscountModificationException) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolMassModificationCarModelDataModificationException = aExpectedProtocolMassModificationCarModelDataModificationException;
		expectedProtocolMassModificationCarModelUpdateRuleModificationException = aExpectedProtocolMassModificationCarModelUpdateRuleModificationException;
		expectedProtocolMassModificationCarModelDiscountBasisTypeModificationException = aExpectedProtocolMassModificationCarModelDiscountBasisTypeModificationException;
		expectedProtocolMassModificationCarModelDiscountModificationException = aExpectedProtocolMassModificationCarModelDiscountModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolMassModificationCarModelDataModificationException() {
		return expectedProtocolMassModificationCarModelDataModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolMassModificationCarModelUpdateRuleModificationException() {
		return expectedProtocolMassModificationCarModelUpdateRuleModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolMassModificationCarModelDiscountBasisTypeModificationException() {
		return expectedProtocolMassModificationCarModelDiscountBasisTypeModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolMassModificationCarModelDiscountModificationException() {
		return expectedProtocolMassModificationCarModelDiscountModificationException;
	}

}
