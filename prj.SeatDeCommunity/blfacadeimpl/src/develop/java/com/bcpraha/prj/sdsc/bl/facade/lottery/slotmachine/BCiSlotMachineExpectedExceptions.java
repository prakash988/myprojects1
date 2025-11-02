package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine;

/**
 * <p>
 * Title: {@link BCiSlotMachineExpectedExceptions}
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
 * @date 29.08.2017 15:34
 */
public interface BCiSlotMachineExpectedExceptions {

	/**
	 * @return slot machine viewing expected exceptions
	 */
	Class<?> getExpectedSlotMachineViewingException();

	/**
	 * @return slot machine viewing expected exceptions
	 */
	Class<?> getExpectedSlotMachinePlayingException();
}
