package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeCategoryExpectedExceptions}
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
 * @date 19.07.2024 8:54
 */
public interface BCiSpinningWheelPrizeCategoryExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedViewingSpinningWheelPrizeCategoryMonetaryDataException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedModificationSpinningWheelPrizeCategoryMonetaryDataException();
}
