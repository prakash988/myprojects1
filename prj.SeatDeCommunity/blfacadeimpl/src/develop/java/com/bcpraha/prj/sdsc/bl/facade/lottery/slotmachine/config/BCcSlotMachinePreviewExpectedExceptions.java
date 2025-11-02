package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

/**
 * <p>
 * Title: {@link BCcSlotMachinePreviewExpectedExceptions}
 * </p>
 * <p>
 * Description: Slot machine preview expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.10.2017 14:21
 */
public class BCcSlotMachinePreviewExpectedExceptions implements BCiSlotMachinePreviewExpectedExceptions {

	private final Class<?> expectedSlotMachinePreviewViewingException;
	private final Class<?> expectedSlotMachinePreviewModificationException;
	private final Class<?> expectedSlotMachinePreviewPlayingException;

	/**
	 * @param aExpectedSlotMachinePreviewViewingException expected exception
	 * @param aExpectedSlotMachinePreviewModificationException expected exception
	 * @param aExpectedSlotMachinePreviewPlayingException expected exception
	 */
	public BCcSlotMachinePreviewExpectedExceptions(
			Class<?> aExpectedSlotMachinePreviewViewingException,
			Class<?> aExpectedSlotMachinePreviewModificationException,
			Class<?> aExpectedSlotMachinePreviewPlayingException) {
		expectedSlotMachinePreviewViewingException = aExpectedSlotMachinePreviewViewingException;
		expectedSlotMachinePreviewModificationException = aExpectedSlotMachinePreviewModificationException;
		expectedSlotMachinePreviewPlayingException = aExpectedSlotMachinePreviewPlayingException;
	}

	/**
	 * @param aExpectedExceptions expected exception
	 */
	public BCcSlotMachinePreviewExpectedExceptions(
			Class<?> aExpectedExceptions) {
		expectedSlotMachinePreviewViewingException = aExpectedExceptions;
		expectedSlotMachinePreviewModificationException = aExpectedExceptions;
		expectedSlotMachinePreviewPlayingException = aExpectedExceptions;
	}

	@Override
	public Class<?> getExpectedSlotMachinePreviewViewingException() {
		return expectedSlotMachinePreviewViewingException;
	}

	@Override
	public Class<?> getExpectedSlotMachinePreviewModificationException() {
		return expectedSlotMachinePreviewModificationException;
	}

	@Override
	public Class<?> getExpectedSlotMachinePreviewPlayingException() {
		return expectedSlotMachinePreviewPlayingException;
	}
}
