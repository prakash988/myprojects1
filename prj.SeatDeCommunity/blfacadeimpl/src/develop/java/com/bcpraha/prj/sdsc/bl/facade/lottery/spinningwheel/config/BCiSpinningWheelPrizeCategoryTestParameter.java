package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeCategoryTestParameter}
 * </p>
 * <p>
 * Description: Spinning wheel prize category test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 8:42
 */
public interface BCiSpinningWheelPrizeCategoryTestParameter {

	/**
	 * @return spinning wheel prize category id
	 */
	BCcDataId getSpinningWheelPrizeCategoryId();

	/**
	 * @return expected spinning wheel prize category count
	 */
	Integer getExpectedSpinningWheelPrizeCategoryCount();

	/**
	 * @return expected exceptions
	 */
	BCiSpinningWheelPrizeCategoryExpectedExceptions getExpectedExceptions();
}
