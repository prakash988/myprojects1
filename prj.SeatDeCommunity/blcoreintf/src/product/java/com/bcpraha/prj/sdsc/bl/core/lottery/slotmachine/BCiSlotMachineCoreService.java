package com.bcpraha.prj.sdsc.bl.core.lottery.slotmachine;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSlotMachineCoreService}
 * </p>
 * <p>
 * Description: Slot machine core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.11.2017 16:01
 */
public interface BCiSlotMachineCoreService {

	/**
	 * Copies slot machine period
	 *
	 * @param aSlotMachinePeriodId the identifier of the source slot machine period
	 * @param aLotteryId the identifier of the lottery
	 * @param aLotteryPeriodName lottery period name
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return the identifier of the new slot machine period
	 */
	BCcDataId copySlotMachinePeriod(
			BCcDataId aSlotMachinePeriodId,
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
