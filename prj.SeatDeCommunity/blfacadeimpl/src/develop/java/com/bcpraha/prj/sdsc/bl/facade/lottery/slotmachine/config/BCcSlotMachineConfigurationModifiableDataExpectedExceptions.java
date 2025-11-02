package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

/**
 * <p>
 * Title: {@link BCcSlotMachineConfigurationModifiableDataExpectedExceptions}
 * </p>
 * <p>
 * Description: Slot machine configuration modifiable data expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.10.2017 14:04
 */
public class BCcSlotMachineConfigurationModifiableDataExpectedExceptions implements
		BCiSlotMachineConfigurationModifiableDataExpectedExceptions {

	private final Class<?> expectedDataViewException;
	private final Class<?> expectedDataModificationException;

	/**
	 * {@link BCcSlotMachineConfigurationModifiableDataExpectedExceptions}
	 *
	 * @param aExpectedDataViewException view exception
	 * @param aExpectedDataModificationException view exception
	 */
	public BCcSlotMachineConfigurationModifiableDataExpectedExceptions(
			Class<?> aExpectedDataViewException,
			Class<?> aExpectedDataModificationException) {
		expectedDataViewException = aExpectedDataViewException;
		expectedDataModificationException = aExpectedDataModificationException;
	}

	/**
	 * {@link BCcSlotMachineConfigurationModifiableDataExpectedExceptions}
	 *
	 * @param aExpectedException exception
	 */
	public BCcSlotMachineConfigurationModifiableDataExpectedExceptions(Class<?> aExpectedException) {
		expectedDataViewException = aExpectedException;
		expectedDataModificationException = aExpectedException;
	}

	@Override
	public Class<?> getExpectedDataViewException() {
		return expectedDataViewException;
	}

	@Override
	public Class<?> getExpectedDataModificationException() {
		return expectedDataModificationException;
	}
}
