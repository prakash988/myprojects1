package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

/**
 * <p>
 * Title: {@link BCiSlotMachinePreviewExpectedExceptions}
 * </p>
 * <p>
 * Description: Slot machine preview
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.10.2017 14:15
 */
public interface BCiSlotMachinePreviewExpectedExceptions {

	/**
	 * @return slot machine viewing expected exceptions
	 */
	Class<?> getExpectedSlotMachinePreviewViewingException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedSlotMachinePreviewModificationException();

	/**
	 * @return slot machine viewing expected exceptions
	 */
	Class<?> getExpectedSlotMachinePreviewPlayingException();

}
