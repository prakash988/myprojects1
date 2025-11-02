package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSpinningWheelPrizeParameterTestParameter}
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
 * @date 19.07.2024 8:59
 */
public class BCcSpinningWheelPrizeParameterTestParameter implements BCiSpinningWheelPrizeParameterTestParameter {

	private final BCcDataId spinningWheelPrizeParameterId;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcSpinningWheelPrizeParameterTestParameter}
	 *
	 * @param aSpinningWheelPrizeParameterId spinning wheel prize parameter id
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcSpinningWheelPrizeParameterTestParameter(
			BCcDataId aSpinningWheelPrizeParameterId,
			BCiExpectedExceptions aExpectedExceptions) {
		spinningWheelPrizeParameterId = aSpinningWheelPrizeParameterId;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the spinningWheelPrizeParameterId
	 */
	@Override
	public BCcDataId getSpinningWheelPrizeParameterId() {
		return spinningWheelPrizeParameterId;
	}

	/**
	 * @return the expectedExceptions
	 */
	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
