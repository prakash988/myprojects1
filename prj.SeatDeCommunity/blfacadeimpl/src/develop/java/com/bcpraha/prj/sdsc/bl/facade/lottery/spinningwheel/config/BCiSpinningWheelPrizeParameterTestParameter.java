package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeParameterTestParameter}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter test parameter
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
public interface BCiSpinningWheelPrizeParameterTestParameter {

	/**
	 * @return spinning wheel prize parameter id
	 */
	BCcDataId getSpinningWheelPrizeParameterId();

	/**
	 * @return expected exceptions
	 */
	BCiExpectedExceptions getExpectedExceptions();
}
