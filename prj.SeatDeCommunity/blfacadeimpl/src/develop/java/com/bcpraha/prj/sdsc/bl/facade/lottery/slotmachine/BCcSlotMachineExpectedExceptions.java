package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine;

/**
 * <p>
 * Title: {@link BCcSlotMachineExpectedExceptions}
 * </p>
 * <p>
 * Description: Slot machine expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2017 15:36
 */
public class BCcSlotMachineExpectedExceptions implements BCiSlotMachineExpectedExceptions {

	private final Class<?> expectedSlotMachineViewingException;
	private final Class<?> expectedSlotMachinePlayingException;

	/**
	 * @param aExpectedSlotMachineViewingException expected exception
	 * @param aExpectedSlotMachinePlayingException expected exception
	 */
	public BCcSlotMachineExpectedExceptions(
			Class<?> aExpectedSlotMachineViewingException,
			Class<?> aExpectedSlotMachinePlayingException) {
		expectedSlotMachineViewingException = aExpectedSlotMachineViewingException;
		expectedSlotMachinePlayingException = aExpectedSlotMachinePlayingException;
	}

	/**
	 * @param aExpectedException expected exception
	 */
	public BCcSlotMachineExpectedExceptions(
			Class<?> aExpectedException) {
		expectedSlotMachineViewingException = aExpectedException;
		expectedSlotMachinePlayingException = aExpectedException;
	}

	@Override
	public Class<?> getExpectedSlotMachineViewingException() {
		return expectedSlotMachineViewingException;
	}

	@Override
	public Class<?> getExpectedSlotMachinePlayingException() {
		return expectedSlotMachinePlayingException;
	}
}
