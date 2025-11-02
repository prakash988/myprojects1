package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcLotteryRestrictionTestParameter}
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
 * @date 19.07.2024 8:56
 */
public class BCcLotteryRestrictionTestParameter implements BCiLotteryRestrictionTestParameter {

	private final BCcDataId lotteryRestrictionId;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcLotteryRestrictionTestParameter}
	 *
	 * @param aLotteryRestrictionId lottery restriction id
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcLotteryRestrictionTestParameter(
			BCcDataId aLotteryRestrictionId,
			BCiExpectedExceptions aExpectedExceptions) {
		lotteryRestrictionId = aLotteryRestrictionId;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the lotteryRestrictionId
	 */
	@Override
	public BCcDataId getLotteryRestrictionId() {
		return lotteryRestrictionId;
	}

	/**
	 * @return the expectedExceptions
	 */
	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
