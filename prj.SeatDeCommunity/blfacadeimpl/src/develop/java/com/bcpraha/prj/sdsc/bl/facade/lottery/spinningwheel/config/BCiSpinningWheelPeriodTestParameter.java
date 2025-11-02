package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPeriodTestParameter}
 * </p>
 * <p>
 * Description: Spinning wheel period test parameter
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
public interface BCiSpinningWheelPeriodTestParameter extends BCiExpectedExceptionsProvider<BCiSpinningWheelPeriodExpectedExceptions> {

	/**
	 * @return spinning wheel period id
	 */
	BCcDataId getSpinningWheelPeriodId();

	/**
	 * @return date from which the spinning wheel period is valid
	 */
	Date getSpinningWheelPeriodValidSince();

	/**
	 * @return no prize count
	 */
	Integer getNoPrizeCount();

	/**
	 * @return expected spinning wheel period count
	 */
	Integer getExpectedSpinningWheelPeriodCount();

	/**
	 * @return spinning wheel period expected exceptions
	 */
	BCiSpinningWheelPeriodExpectedExceptions getExpectedExceptions();
}
