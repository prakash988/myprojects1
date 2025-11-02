package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyExpectedExceptions}
 * </p>
 * <p>
 * Description: profitability study expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/1/2021 10:45 AM
 */
public class BCcProfitabilityStudyExpectedExceptions extends BCcExpectedExceptions implements BCiProfitabilityStudyExpectedExceptions {

	private final Class<?> expectedProfitabilityStudyManualCreationException;
	private final Class<?> expectedProfitabilityStudyAutomaticCreationException;
	private final Class<?> expectedProfitabilityStudyDataUpdateSchedulingException;
	private final Class<?> expectedProfitabilityStudyMessageListViewingException;

	/**
	 * Constructs {@link BCcProfitabilityStudyExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProfitabilityStudyExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProfitabilityStudyManualCreationException = aExceptionClass;
		expectedProfitabilityStudyAutomaticCreationException = aExceptionClass;
		expectedProfitabilityStudyDataUpdateSchedulingException = aExceptionClass;
		expectedProfitabilityStudyMessageListViewingException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedProfitabilityStudyManualCreationException exception class
	 * @param aExpectedProfitabilityStudyAutomaticCreationException exception class
	 * @param aExpectedProfitabilityStudyDataUpdateSchedulingException exception class
	 * @param aExpectedProfitabilityStudyMessageListViewingException exception class
	 */
	public BCcProfitabilityStudyExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProfitabilityStudyManualCreationException,
			Class<?> aExpectedProfitabilityStudyAutomaticCreationException,
			Class<?> aExpectedProfitabilityStudyDataUpdateSchedulingException,
			Class<?> aExpectedProfitabilityStudyMessageListViewingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProfitabilityStudyManualCreationException = aExpectedProfitabilityStudyManualCreationException;
		expectedProfitabilityStudyAutomaticCreationException = aExpectedProfitabilityStudyAutomaticCreationException;
		expectedProfitabilityStudyDataUpdateSchedulingException = aExpectedProfitabilityStudyDataUpdateSchedulingException;
		expectedProfitabilityStudyMessageListViewingException = aExpectedProfitabilityStudyMessageListViewingException;
	}

	@Override
	public Class<?> getExpectedProfitabilityStudyManualCreationException() {
		return expectedProfitabilityStudyManualCreationException;
	}

	@Override
	public Class<?> getExpectedProfitabilityStudyAutomaticCreationException() {
		return expectedProfitabilityStudyAutomaticCreationException;
	}

	@Override
	public Class<?> getExpectedProfitabilityStudyDataUpdateSchedulingException() {
		return expectedProfitabilityStudyDataUpdateSchedulingException;
	}

	@Override
	public Class<?> getExpectedProfitabilityStudyMessageListViewingException() {
		return expectedProfitabilityStudyMessageListViewingException;
	}
}
