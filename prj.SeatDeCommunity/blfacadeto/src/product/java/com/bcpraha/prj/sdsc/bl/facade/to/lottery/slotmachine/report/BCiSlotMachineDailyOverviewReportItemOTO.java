package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiSlotMachineDailyOverviewReportItemOTO}
 * </p>
 * <p>
 * Description: Slot machine daily overview report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2017 10:48
 */
public interface BCiSlotMachineDailyOverviewReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return date
	 */
	Date getDate();

	/**
	 * @return the salesmanWithAcceptedAgreementCount
	 */
	Integer getSalesmanWithAcceptedAgreementCount();

	/**
	 * @return the loggedSalesmanCount
	 */
	Integer getLoggedSalesmanCount();

	/**
	 * @return the salesmanWithRegisteredCarsCount
	 */
	Integer getSalesmanWithRegisteredCarsCount();

	/**
	 * @return the registeredCarCount
	 */
	Integer getRegisteredCarCount();

	/**
	 * @return the playingSalesmanCount
	 */
	Integer getPlayingSalesmanCount();

	/**
	 * @return the lotteryDrawCount
	 */
	Integer getLotteryDrawCount();

	/**
	 * @return the usedLotteryCoinCount
	 */
	Integer getUsedLotteryCoinCount();

	/**
	 * @return the usedExtraLotteryCoinCount
	 */
	Integer getUsedExtraLotteryCoinCount();

	/**
	 * @return the freePlayLotteryDrawCount
	 */
	Integer getFreePlayLotteryDrawCount();

	/**
	 * @return the winnerLotteryDrawCount
	 */
	Integer getWinnerLotteryDrawCount();

	/**
	 * @return the noWinnerLotteryDrawCount
	 */
	Integer getNoWinnerLotteryDrawCount();

	/**
	 * @return the remainingLotteryDrawCount
	 */
	Integer getRemainingLotteryDrawCount();

	/**
	 * @return the remainingFreePlayCount
	 */
	Integer getRemainingFreePlayCount();

	/**
	 * @return the remainingLotteryPrizeCount
	 */
	Integer getRemainingLotteryPrizeCount();

	/**
	 * @return remaining coin count
	 */
	Integer getRemainingCoinCount();

	/**
	 * @return the dayCount
	 */
	Integer getDayCount();

	/**
	 * @return the averageLotteryDrawsPerDay
	 */
	Integer getAverageLotteryDrawsPerDay();

	/**
	 * @return the lotteryDrawsPerDayDelta
	 */
	Integer getLotteryDrawsPerDayDelta();

	/**
	 * @return the remainingDayCount
	 */
	Integer getRemainingDayCount();

	/**
	 * @return the averageRemainingLotteryDrawsPerDay
	 */
	Integer getAverageRemainingLotteryDrawsPerDay();

	/**
	 * @return the remainingLotteryDrawsDelta
	 */
	Integer getRemainingLotteryDrawsDelta();
}
