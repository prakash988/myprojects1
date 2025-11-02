package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcScoringGroupExpectedExceptions}
 * </p>
 * <p>
 * Description: Scoring group expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 26.07.2023 9:01
 */
public class BCcScoringGroupExpectedExceptions extends BCcExpectedExceptions implements BCiScoringGroupExpectedExceptions {

	private final Class<?> expectedScoringGroupBaseDataException;
	private final Class<?> expectedScoringGroupBaseDataForNewException;
	private final Class<?> expectedScoringGroupAttributesValidationException;
	private final Class<?> expectedAvailableProtocolTypeListException;
	private final Class<?> expectedScoringGroupProtocolTypesAdditionException;
	private final Class<?> expectedScoringGroupStateModificationException;
	private final Class<?> expectedScoringGroupsUpdatingException;
	private final Class<?> expectedScoringGroupHistoryDataException;

	/**
	 * @param aExceptionClass exception class
	 */
	public BCcScoringGroupExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedScoringGroupBaseDataException = aExceptionClass;
		expectedScoringGroupBaseDataForNewException = aExceptionClass;
		expectedScoringGroupAttributesValidationException = aExceptionClass;
		expectedAvailableProtocolTypeListException = aExceptionClass;
		expectedScoringGroupProtocolTypesAdditionException = aExceptionClass;
		expectedScoringGroupStateModificationException = aExceptionClass;
		expectedScoringGroupsUpdatingException = aExceptionClass;
		expectedScoringGroupHistoryDataException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass expected exception class
	 * @param aBrowseExportExceptionClass expected exception class
	 * @param aViewDetailExceptionClass expected exception class
	 * @param aCreationExceptionClass expected exception class
	 * @param aModificationExceptionClass expected exception class
	 * @param aDeletionExceptionClass expected exception class
	 * @param aExpectedScoringGroupBaseDataException expected exception class
	 * @param aExpectedScoringGroupBaseDataForNewException expected exception class
	 * @param aExpectedScoringGroupAttributesValidationException expected exception class
	 * @param aExpectedAvailableProtocolTypeListException expected exception class
	 * @param aExpectedScoringGroupProtocolTypesAdditionException expected exception class
	 * @param aExpectedScoringGroupStateModificationException expected exception class
	 * @param aExpectedScoringGroupsUpdatingException expected exception class
	 * @param aExpectedScoringGroupHistoryDataException expected exception class
	 */
	public BCcScoringGroupExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedScoringGroupBaseDataException,
			Class<?> aExpectedScoringGroupBaseDataForNewException,
			Class<?> aExpectedScoringGroupAttributesValidationException,
			Class<?> aExpectedAvailableProtocolTypeListException,
			Class<?> aExpectedScoringGroupProtocolTypesAdditionException,
			Class<?> aExpectedScoringGroupStateModificationException,
			Class<?> aExpectedScoringGroupsUpdatingException,
			Class<?> aExpectedScoringGroupHistoryDataException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedScoringGroupBaseDataException = aExpectedScoringGroupBaseDataException;
		expectedScoringGroupBaseDataForNewException = aExpectedScoringGroupBaseDataForNewException;
		expectedScoringGroupAttributesValidationException = aExpectedScoringGroupAttributesValidationException;
		expectedAvailableProtocolTypeListException = aExpectedAvailableProtocolTypeListException;
		expectedScoringGroupProtocolTypesAdditionException = aExpectedScoringGroupProtocolTypesAdditionException;
		expectedScoringGroupStateModificationException = aExpectedScoringGroupStateModificationException;
		expectedScoringGroupsUpdatingException = aExpectedScoringGroupsUpdatingException;
		expectedScoringGroupHistoryDataException = aExpectedScoringGroupHistoryDataException;
	}

	/**
	 * @return the expectedScoringGroupBaseDataException
	 */
	@Override
	public Class<?> getExpectedScoringGroupBaseDataException() {
		return expectedScoringGroupBaseDataException;
	}

	/**
	 * @return the expectedScoringGroupBaseDataForNewException
	 */
	@Override
	public Class<?> getExpectedScoringGroupBaseDataForNewException() {
		return expectedScoringGroupBaseDataForNewException;
	}

	/**
	 * @return the expectedScoringGroupAttributesValidationException
	 */
	@Override
	public Class<?> getExpectedScoringGroupAttributesValidationException() {
		return expectedScoringGroupAttributesValidationException;
	}

	/**
	 * @return the expectedAvailableProtocolTypeListException
	 */
	@Override
	public Class<?> getExpectedAvailableProtocolTypeListException() {
		return expectedAvailableProtocolTypeListException;
	}

	/**
	 * @return the expectedScoringGroupProtocolTypesAdditionException
	 */
	@Override
	public Class<?> getExpectedScoringGroupProtocolTypesAdditionException() {
		return expectedScoringGroupProtocolTypesAdditionException;
	}

	@Override
	public Class<?> getExpectedScoringGroupStateModificationException() {
		return expectedScoringGroupStateModificationException;
	}

	@Override
	public Class<?> getExpectedScoringGroupsUpdatingException() {
		return expectedScoringGroupsUpdatingException;
	}

	@Override
	public Class<?> getExpectedScoringGroupHistoryDataException() {
		return expectedScoringGroupHistoryDataException;
	}
}
