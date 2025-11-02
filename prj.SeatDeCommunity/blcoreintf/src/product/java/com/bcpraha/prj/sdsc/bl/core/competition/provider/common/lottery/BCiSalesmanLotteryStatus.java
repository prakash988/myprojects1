package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

/**
 * <p>
 * Title: {@link BCiSalesmanLotteryStatus}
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
 * @date 21.9.2012 10:11:19
 * @version $Rev: 1749 $
 */
public interface BCiSalesmanLotteryStatus {

	/**
	 * Gets total number of won coins
	 * 
	 * @return total number of won coins
	 */
	Integer getTotalCoins();

	/**
	 * Gets total number of won extra coins
	 * 
	 * @return total number of won extra coins
	 */
	Integer getTotalExtraCoins();

	/**
	 * Gets number of already used coins
	 * 
	 * @return number of already used coins
	 */
	Integer getUsedCoins();

	/**
	 * Gets number of already used extra coins
	 * 
	 * @return number of already used extra coins
	 */
	Integer getUsedExtraCoins();

	/**
	 * Gets total number of won lottery tickets
	 * 
	 * @return total number of won lottery tickets
	 */
	Integer getTotalLotteryTickets();

	/**
	 * Gets total number of won extra lottery tickets
	 * 
	 * @return total number of won extra lottery tickets
	 */
	Integer getTotalExtraLotteryTickets();

	/**
	 * Gets number of already used lottery tickets
	 * 
	 * @return number of already used lottery tickets
	 */
	Integer getUsedLotteryTickets();

	/**
	 * Gets number of already used extra lottery tickets
	 * 
	 * @return number of already used extra lottery tickets
	 */
	Integer getUsedExtraLotteryTickets();

	/**
	 * Gets current number of lottery draw attempts
	 * 
	 * @return current number of lottery draw attempts
	 */
	Integer getLotteryDrawAttempts();

	/**
	 * Gets current number of lottery draw extra attempts
	 * 
	 * @return current number of lottery draw extra attempts
	 */
	Integer getLotteryDrawExtraAttempts();

}
