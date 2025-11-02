package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiLotterySaleEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiTrophySaleEvaluationResult;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationEvaluationResult}
 * </p>
 * <p>
 * Description: Sale registration evaluation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 16.1.2011 11:10:19
 * @version $Rev: 2525 $
 */
public interface BCiSaleRegistrationEvaluationResult {

	/**
	 * Indicates whether the sale registration is relevant of the evaluation group
	 * 
	 * @return <code>true</code> if the sale registration is relevant; <code>false</code> otherwise
	 */
	boolean isRelevantSaleRegistration();

	/**
	 * Indicates whether the sale registration is valid
	 * 
	 * @return <code>true</code> if the sale registration is valid; <code>false</code> otherwise
	 */
	boolean isValidSaleRegistration();

	/**
	 * Gets array of reasons why the sale registration is invalid
	 * 
	 * @return array of reasons why the sale registration is invalid
	 */
	String[] getInvalidSaleRegistrationReasons();

	/**
	 * Gets points
	 * 
	 * @return points
	 */
	Integer getPoints();

	/**
	 * Gets coins
	 * 
	 * @return coins
	 */
	Integer getCoins();

	/**
	 * Gets lottery tickets
	 * 
	 * @return lottery tickets
	 */
	Integer getLotteryTickets();

	/**
	 * Gets map with points and lottery tickets for given trophy sale evaluation groups
	 * 
	 * @return map with points and lottery tickets for given trophy sale evaluation groups
	 */
	Map<BCcDataId, BCiTrophySaleEvaluationResult> getTrophySaleEvaluationMap();

	/**
	 * Gets map with lottery tickets for given lottery sale evaluation groups
	 * 
	 * @return map with lottery tickets for given lottery sale evaluation groups
	 */
	Map<BCcDataId, BCiLotterySaleEvaluationResult> getLotterySaleEvaluationMap();
	
//	/**
//	 * Gets map with points for given duel sale evaluation groups
//	 * 
//	 * @return map with points for given duel sale evaluation groups
//	 */
//	Map<BCcDataId, BCiDuelSaleEvaluationResult> getDuelSaleEvaluationMap();

}
