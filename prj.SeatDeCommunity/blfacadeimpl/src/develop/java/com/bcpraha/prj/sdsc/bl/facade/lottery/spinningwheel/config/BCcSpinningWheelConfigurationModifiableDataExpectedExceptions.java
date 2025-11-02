package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

/**
 * <p>
 * Title: {@link BCcSpinningWheelConfigurationModifiableDataExpectedExceptions}
 * </p>
 * <p>
 * Description: Spinning wheel configuration modifiable data expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 9:08
 */
public class BCcSpinningWheelConfigurationModifiableDataExpectedExceptions
		implements BCiSpinningWheelConfigurationModifiableDataExpectedExceptions {

	private final Class<?> expectedDataViewException;
	private final Class<?> expectedDataModificationException;

	/**
	 * Constructs {@link BCcSpinningWheelConfigurationModifiableDataExpectedExceptions}
	 *
	 * @param aExpectedDataViewException expected data view exception
	 * @param aExpectedDataModificationException expected data modification exception
	 */
	public BCcSpinningWheelConfigurationModifiableDataExpectedExceptions(
			Class<?> aExpectedDataViewException,
			Class<?> aExpectedDataModificationException) {
		expectedDataViewException = aExpectedDataViewException;
		expectedDataModificationException = aExpectedDataModificationException;
	}

	/**
	 * Constructs {@link BCcSpinningWheelConfigurationModifiableDataExpectedExceptions}
	 *
	 * @param aExpectedException expected exception
	 */
	public BCcSpinningWheelConfigurationModifiableDataExpectedExceptions(Class<?> aExpectedException) {
		expectedDataViewException = aExpectedException;
		expectedDataModificationException = aExpectedException;
	}


	/**
	 * @return the expectedDataViewException
	 */
	@Override
	public Class<?> getExpectedDataViewException() {
		return expectedDataViewException;
	}

	/**
	 * @return the expectedDataModificationException
	 */
	@Override
	public Class<?> getExpectedDataModificationException() {
		return expectedDataModificationException;
	}
}
