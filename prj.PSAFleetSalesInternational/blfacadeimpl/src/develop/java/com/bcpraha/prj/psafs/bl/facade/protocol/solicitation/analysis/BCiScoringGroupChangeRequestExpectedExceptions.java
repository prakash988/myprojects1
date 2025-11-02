package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

/**
 * <p>
 * Title: {@link BCiScoringGroupChangeRequestExpectedExceptions}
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
 * @date 22.11.2023 14:25
 */
public interface BCiScoringGroupChangeRequestExpectedExceptions {

	/**
	 * Returns the expected creation exception
	 *
	 * @return the expected creation exception
	 */
	Class<?> getExpectedScoringGroupChangeRequestCreationException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedScoringGroupChangeRequestExecutionDataViewingException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedScoringGroupChangeRequestExecutionException();

	/**
	 * Returns the expected modification exception
	 *
	 * @return the expected modification exception
	 */
	Class<?> getExpectedScoringGroupChangeRequestCancellationException();

	/**
	 * Returns the expected modification exception
	 *
	 * @return the expected modification exception
	 */
	Class<?> getExpectedScoringGroupChangeRequestCarModelDiscountModificationException();

}
