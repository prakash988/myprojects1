package com.bcpraha.prj.sdsc.bl.core.lottery.spinningwheel;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSpinningWheelCoreService}
 * </p>
 * <p>
 * Description: Spinning wheel core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 24.07.2024 10:27
 */
public interface BCiSpinningWheelCoreService {

	/**
	 * Copies spinning wheel period
	 *
	 * @param aSpinningWheelPeriodId the identifier of the source spinning wheel period
	 * @param aLotteryId the identifier of the lottery
	 * @param aLotteryPeriodName lottery period name
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return the identifier of the new spinning wheel period
	 */
	BCcDataId copySpinningWheelPeriod(
			BCcDataId aSpinningWheelPeriodId,
			BCcDataId aLotteryId,
			String aLotteryPeriodName,
			Date aValidSince,
			Date aValidUntil);

	/**
	 * Resolves prize definition year
	 *
	 * @param aLotteryId the identifier of the lottery
	 * @return prize definition year
	 */
	Integer resolvePrizeDefinitionYear(BCcDataId aLotteryId);

}

