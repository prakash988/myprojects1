package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

/**
 * <p>
 * Title: {@link BCiSpinningWheelConfigurationModifiableDataExpectedExceptions}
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
 * @date 19.07.2024 8:53
 */
public interface BCiSpinningWheelConfigurationModifiableDataExpectedExceptions {

	/**
	 * @return expected exception for data view
	 */
	Class<?> getExpectedDataViewException();

	/**
	 * @return expected exception for data modification
	 */
	Class<?> getExpectedDataModificationException();
}
