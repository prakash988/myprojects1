package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

/**
 * <p>
 * Title: {@link BCcScoringGroupChangeRequestExpectedExceptions}
 * </p>
 * <p>
 * Description: Scoring group change request expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 22.11.2023 14:40
 */
public class BCcScoringGroupChangeRequestExpectedExceptions implements BCiScoringGroupChangeRequestExpectedExceptions {

	private final Class<?> expectedScoringGroupChangeRequestCreationException;
	private final Class<?> expectedScoringGroupChangeRequestCancellationException;
	private final Class<?> expectedScoringGroupChangeRequestCarModelDiscountModificationException;
	private final Class<?> expectedScoringGroupChangeRequestExecutionDataViewingException;
	private final Class<?> expectedScoringGroupChangeRequestExecutionException;

	/**
	 * Constructs {@link BCcScoringGroupChangeRequestExpectedExceptions}
	 *
	 * @param aExceptionClass default exception
	 */
	public BCcScoringGroupChangeRequestExpectedExceptions(Class<?> aExceptionClass) {
		expectedScoringGroupChangeRequestCreationException = expectedScoringGroupChangeRequestCancellationException = expectedScoringGroupChangeRequestCarModelDiscountModificationException = expectedScoringGroupChangeRequestExecutionDataViewingException = expectedScoringGroupChangeRequestExecutionException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcScoringGroupChangeRequestExpectedExceptions}
	 * @param aExpectedScoringGroupChangeRequestCreationException creation exception
	 * @param aExpectedScoringGroupChangeRequestExecutionDataViewingException exception
	 * @param aExpectedScoringGroupChangeRequestExecutionException exception
	 * @param aExpectedScoringGroupChangeRequestCancellationException modification exception
	 * @param aExpectedScoringGroupChangeRequestCarModelDiscountModificationException exception
	 */
	public BCcScoringGroupChangeRequestExpectedExceptions(
			Class<?> aExpectedScoringGroupChangeRequestCreationException,
			Class<?> aExpectedScoringGroupChangeRequestExecutionDataViewingException,
			Class<?> aExpectedScoringGroupChangeRequestExecutionException,
			Class<?> aExpectedScoringGroupChangeRequestCancellationException,
			Class<?> aExpectedScoringGroupChangeRequestCarModelDiscountModificationException) {
		expectedScoringGroupChangeRequestCreationException = aExpectedScoringGroupChangeRequestCreationException;
		expectedScoringGroupChangeRequestCancellationException = aExpectedScoringGroupChangeRequestCancellationException;
		expectedScoringGroupChangeRequestCarModelDiscountModificationException = aExpectedScoringGroupChangeRequestCarModelDiscountModificationException;
		expectedScoringGroupChangeRequestExecutionDataViewingException = aExpectedScoringGroupChangeRequestExecutionDataViewingException;
		expectedScoringGroupChangeRequestExecutionException = aExpectedScoringGroupChangeRequestExecutionException;
	}

	@Override
	public Class<?> getExpectedScoringGroupChangeRequestCreationException() {
		return expectedScoringGroupChangeRequestCreationException;
	}

	@Override
	public Class<?> getExpectedScoringGroupChangeRequestExecutionDataViewingException() {
		return expectedScoringGroupChangeRequestExecutionDataViewingException;
	}

	@Override
	public Class<?> getExpectedScoringGroupChangeRequestExecutionException() {
		return expectedScoringGroupChangeRequestExecutionException;
	}

	@Override
	public Class<?> getExpectedScoringGroupChangeRequestCancellationException() {
		return expectedScoringGroupChangeRequestCancellationException;
	}

	@Override
	public Class<?> getExpectedScoringGroupChangeRequestCarModelDiscountModificationException() {
		return expectedScoringGroupChangeRequestCarModelDiscountModificationException;
	}
}
