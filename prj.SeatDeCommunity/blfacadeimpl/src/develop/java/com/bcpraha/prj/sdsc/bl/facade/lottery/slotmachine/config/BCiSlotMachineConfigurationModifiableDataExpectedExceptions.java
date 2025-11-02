package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

/**
 * <p>
 * Title: {@link BCiSlotMachineConfigurationModifiableDataExpectedExceptions}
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
 * @date 05.10.2017 14:01
 */
public interface BCiSlotMachineConfigurationModifiableDataExpectedExceptions {

	/**
	 * @return expected exception for data view
	 */
	Class<?> getExpectedDataViewException();

	/**
	 * @return expected exception for data modification
	 */
	Class<?> getExpectedDataModificationException();

}
