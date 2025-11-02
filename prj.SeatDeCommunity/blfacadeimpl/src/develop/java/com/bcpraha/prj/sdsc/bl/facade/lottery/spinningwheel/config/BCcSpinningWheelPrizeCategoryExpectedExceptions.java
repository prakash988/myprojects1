package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSpinningWheelPrizeCategoryExpectedExceptions}
 * </p>
 * <p>
 * Description: Spinning wheel prize category expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 9:02
 */
public class BCcSpinningWheelPrizeCategoryExpectedExceptions extends BCcExpectedExceptions
		implements BCiSpinningWheelPrizeCategoryExpectedExceptions {

	private final Class<?> expectedViewingSpinningWheelPrizeCategoryMonetaryDataException;
	private final Class<?> expectedModificationSpinningWheelPrizeCategoryMonetaryDataException;

	/**
	 * @param aExceptionClass expected exception
	 */
	public BCcSpinningWheelPrizeCategoryExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedViewingSpinningWheelPrizeCategoryMonetaryDataException = aExceptionClass;
		expectedModificationSpinningWheelPrizeCategoryMonetaryDataException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcSpinningWheelPrizeCategoryExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass expected exception
	 * @param aBrowseExportExceptionClass expected exception
	 * @param aViewDetailExceptionClass expected exception
	 * @param aCreationExceptionClass expected exception
	 * @param aModificationExceptionClass expected exception
	 * @param aDeletionExceptionClass expected exception
	 * @param aExpectedViewingSpinningWheelPrizeCategoryMonetaryDataException expected exception
	 * @param aExpectedModificationSpinningWheelPrizeCategoryMonetaryDataException expected exception
	 */
	public BCcSpinningWheelPrizeCategoryExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedViewingSpinningWheelPrizeCategoryMonetaryDataException,
			Class<?> aExpectedModificationSpinningWheelPrizeCategoryMonetaryDataException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedViewingSpinningWheelPrizeCategoryMonetaryDataException = aExpectedViewingSpinningWheelPrizeCategoryMonetaryDataException;
		expectedModificationSpinningWheelPrizeCategoryMonetaryDataException = aExpectedModificationSpinningWheelPrizeCategoryMonetaryDataException;
	}

	/**
	 * @return the expectedViewingSpinningWheelPrizeCategoryMonetaryDataException
	 */
	@Override
	public Class<?> getExpectedViewingSpinningWheelPrizeCategoryMonetaryDataException() {
		return expectedViewingSpinningWheelPrizeCategoryMonetaryDataException;
	}

	/**
	 * @return the expectedModificationSpinningWheelPrizeCategoryMonetaryDataException
	 */
	@Override
	public Class<?> getExpectedModificationSpinningWheelPrizeCategoryMonetaryDataException() {
		return expectedModificationSpinningWheelPrizeCategoryMonetaryDataException;
	}
}
