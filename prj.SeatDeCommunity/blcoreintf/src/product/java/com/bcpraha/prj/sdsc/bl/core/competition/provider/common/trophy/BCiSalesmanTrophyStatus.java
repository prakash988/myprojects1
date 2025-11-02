package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.math.BigDecimal;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyState;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;

/**
 * <p>Title: {@link BCiSalesmanTrophyStatus}</p>
 * <p>Description: Salesman trophy status</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2362 $
 * @date 16.1.2011 11:10:19
 */
public interface BCiSalesmanTrophyStatus {

	/**
	 * Indicates whether the trophy is active for the salesman
	 *
	 * @return <code>true</code> if the trophy is active for the salesman; <code>false</code> otherwise
	 */
	boolean isActive();

	/**
	 * Indicates whether the trophy is visible for the salesman
	 *
	 * @return <code>true</code> if the trophy is visible for the salesman; <code>false</code> otherwise
	 */
	boolean isVisible();

	/**
	 * @return is won
	 */
	boolean isWon();

	/**
	 * @return trophy state
	 */
	BCnTrophyState getTrophyState();

	/**
	 * Gets the identifier of the latest trophy step which has been won. If there has not been won any trophy step yet, returns <code>null</code>
	 *
	 * @return the identifier of the latest trophy step
	 */
	BCcDataId getLastTrophyStepId();

	/**
	 * Get trophy award types
	 *
	 * @return trophy award types
	 */
	BCnTrophyAwardType[] getTrophyAwardTypes();

	/**
	 * Gets total points for the won trophies
	 *
	 * @return total points for the won trophies
	 */
	Integer getTotalPoints();

	/**
	 * Gets total coins for the won trophies
	 *
	 * @return total coins for the won trophies
	 */
	Integer getTotalCoins();

	/**
	 * Gets total bonus for the won trophies
	 *
	 * @return total bonus for the won trophies
	 */
	BigDecimal getTotalBonus();

	/**
	 * Gets total number of won lottery tickets
	 *
	 * @return total number of won lottery tickets
	 */
	Integer getTotalLotteryTickets();

	/**
	 * Gets list of trophy award field list
	 *
	 * @return list of trophy award field list
	 */
	List<BCiTrophyFieldItemOTO> getAwardFieldList();

	/**
	 * Gets list of custom fields
	 *
	 * @return list of custom fields
	 */
	List<BCiTrophyFieldItemOTO> getCustomFieldList();

}
