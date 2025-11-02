package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiLotteryRestrictionTestParameter}
 * </p>
 * <p>
 * Description: Lottery restriction test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 8:43
 */
public interface BCiLotteryRestrictionTestParameter {

	/**
	 * @return identifier of the lottery restriction
	 */
	BCcDataId getLotteryRestrictionId();

	/**
	 * @return expected exceptions
	 */
	BCiExpectedExceptions getExpectedExceptions();
}
