package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;


/**
 * <p>
 * Title: {@link BCcSalesmanLotteryStatus}
 * </p>
 * <p>
 * Description: Salesman lottery status
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 21.9.2012 11:05:54
 * @version $Rev: 2672 $
 */
public class BCcSalesmanLotteryStatus implements BCiSalesmanLotteryStatus {

	private final Integer totalCoins;
	private final Integer totalExtraCoins;
	private final Integer usedCoins;
	private final Integer usedExtraCoins;
	private final Integer totalLotteryTickets;
	private final Integer totalExtraLotteryTickets;
	private final Integer usedLotteryTickets;
	private final Integer usedExtraLotteryTickets;
	private final Integer lotteryDrawAttempts;
	private final Integer lotteryDrawExtraAttempts;

	/**
	 * Constructs {@link BCcSalesmanLotteryStatus}
	 * 
	 * @param aTotalCoins total number of won coins
	 * @param aTotalExtraCoins total number of won extra coins
	 * @param aUsedCoins number of already used coins
	 * @param aUsedExtraCoins number of already used extra coins
	 * @param aTotalLotteryTickets total number of won lottery tickets
	 * @param aTotalExtraLotteryTickets total number of won extra lottery tickets
	 * @param aUsedLotteryTickets number of already used lottery tickets
	 * @param aUsedExtraLotteryTickets number of already used extra lottery tickets
	 * @param aLotteryDrawAttempts current number of lottery draw attempts
	 * @param aLotteryDrawExtraAttempts current number of lottery draw extra attempts
	 */
	public BCcSalesmanLotteryStatus(
			Integer aTotalCoins,
			Integer aTotalExtraCoins,
			Integer aUsedCoins,
			Integer aUsedExtraCoins,
			Integer aTotalLotteryTickets,
			Integer aTotalExtraLotteryTickets,
			Integer aUsedLotteryTickets,
			Integer aUsedExtraLotteryTickets,
			Integer aLotteryDrawAttempts,
			Integer aLotteryDrawExtraAttempts) {
		super();
		totalCoins = aTotalCoins;
		totalExtraCoins = aTotalExtraCoins;
		usedCoins = aUsedCoins;
		usedExtraCoins = aUsedExtraCoins;
		totalLotteryTickets = aTotalLotteryTickets;
		totalExtraLotteryTickets = aTotalExtraLotteryTickets;
		usedLotteryTickets = aUsedLotteryTickets;
		usedExtraLotteryTickets = aUsedExtraLotteryTickets;
		lotteryDrawAttempts = aLotteryDrawAttempts;
		lotteryDrawExtraAttempts = aLotteryDrawExtraAttempts;
	}

	@Override
	public Integer getTotalCoins() {
		return totalCoins;
	}

	@Override
	public Integer getTotalExtraCoins() {
		return totalExtraCoins;
	}

	@Override
	public Integer getUsedCoins() {
		return usedCoins;
	}

	@Override
	public Integer getUsedExtraCoins() {
		return usedExtraCoins;
	}

	@Override
	public Integer getTotalLotteryTickets() {
		return totalLotteryTickets;
	}

	@Override
	public Integer getTotalExtraLotteryTickets() {
		return totalExtraLotteryTickets;
	}

	@Override
	public Integer getUsedLotteryTickets() {
		return usedLotteryTickets;
	}

	@Override
	public Integer getUsedExtraLotteryTickets() {
		return usedExtraLotteryTickets;
	}

	@Override
	public Integer getLotteryDrawAttempts() {
		return lotteryDrawAttempts;
	}

	@Override
	public Integer getLotteryDrawExtraAttempts() {
		return lotteryDrawExtraAttempts;
	}

}
