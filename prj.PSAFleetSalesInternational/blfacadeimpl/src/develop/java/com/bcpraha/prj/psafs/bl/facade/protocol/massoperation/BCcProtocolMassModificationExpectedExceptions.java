package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol mass modification expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 26.04.2024 10:49
 */
public class BCcProtocolMassModificationExpectedExceptions extends BCcExpectedExceptions
		implements BCiProtocolMassModificationExpectedExceptions {

	private final Class<?> expectedAvailableProtocolMassModificationLeaserListException;
	private final Class<?> expectedProtocolMassModificationDataConsistencyStateCalculationException;
	private final Class<?> expectedProtocolMassViewingInternalCommentDataException;
	private final Class<?> expectedProtocolMassModificationInternalCommentDataException;

	/**
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolMassModificationExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedAvailableProtocolMassModificationLeaserListException = aExceptionClass;
		expectedProtocolMassModificationDataConsistencyStateCalculationException = aExceptionClass;
		expectedProtocolMassViewingInternalCommentDataException = aExceptionClass;
		expectedProtocolMassModificationInternalCommentDataException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedAvailableProtocolMassModificationLeaserListException exception class
	 * @param aExpectedProtocolMassModificationDataConsistencyStateCalculationException exception class
	 * @param aExpectedProtocolMassViewingInternalCommentDataException exception class
	 * @param aExpectedProtocolMassModificationInternalCommentDataException exception class
	 */
	public BCcProtocolMassModificationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedAvailableProtocolMassModificationLeaserListException,
			Class<?> aExpectedProtocolMassModificationDataConsistencyStateCalculationException,
			Class<?> aExpectedProtocolMassViewingInternalCommentDataException,
			Class<?> aExpectedProtocolMassModificationInternalCommentDataException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedAvailableProtocolMassModificationLeaserListException = aExpectedAvailableProtocolMassModificationLeaserListException;
		expectedProtocolMassModificationDataConsistencyStateCalculationException = aExpectedProtocolMassModificationDataConsistencyStateCalculationException;
		expectedProtocolMassViewingInternalCommentDataException = aExpectedProtocolMassViewingInternalCommentDataException;
		expectedProtocolMassModificationInternalCommentDataException = aExpectedProtocolMassModificationInternalCommentDataException;
	}

	@Override
	public Class<?> getExpectedAvailableProtocolMassModificationLeaserListException() {
		return expectedAvailableProtocolMassModificationLeaserListException;
	}

	@Override
	public Class<?> getExpectedProtocolMassModificationDataConsistencyStateCalculationException() {
		return expectedProtocolMassModificationDataConsistencyStateCalculationException;
	}

	@Override
	public Class<?> getExpectedProtocolMassViewingInternalCommentDataException() {
		return expectedProtocolMassViewingInternalCommentDataException;
	}

	@Override
	public Class<?> getExpectedProtocolMassModificationInternalCommentDataException() {
		return expectedProtocolMassModificationInternalCommentDataException;
	}
}
