package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiLotterySaleEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiTrophySaleEvaluationResult;


/**
 * <p>Title: {@link BCcSaleRegistrationEvaluationResult}</p>
 * <p>Description: Sale registration evaluation result</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 16.1.2011 13:55:40
 * @version $Rev: 2672 $
 *
 */
public class BCcSaleRegistrationEvaluationResult implements BCiSaleRegistrationEvaluationResult {

	private final boolean relevantSaleRegistration;
	private final boolean validSaleRegistration;
	private final Integer points;
	private final Integer coins;
	private final Integer lotteryTickets;
	private final String[] invalidSaleRegistrationReasons;
	private final Map<BCcDataId, BCiTrophySaleEvaluationResult> trophySaleEvaluationMap;
	private final Map<BCcDataId, BCiLotterySaleEvaluationResult> lotterySaleEvaluationMap;
	
	/**
	 * Constructs {@link BCcSaleRegistrationEvaluationResult}
	 * @param aRelevantSaleRegistration Relevant sale registration
	 * @param aValidSaleRegistration Valid sale registration
	 * @param aInvalidSaleRegistrationReasons Array of invalid sale registrations
	 * @param aPoints Points
	 * @param aCoins Coins
	 * @param aLotteryTickets Lottery tickets
	 * @param aTrophySaleEvaluationMap Trophy sale evaluation map
	 * @param aLotterySaleEvaluationMap Lottery sale evaluation map
	 */
	public BCcSaleRegistrationEvaluationResult(
			boolean aRelevantSaleRegistration,
			boolean aValidSaleRegistration,
			String[] aInvalidSaleRegistrationReasons,
			Integer aPoints,
			Integer aCoins,
			Integer aLotteryTickets,
			Map<BCcDataId, BCiTrophySaleEvaluationResult> aTrophySaleEvaluationMap,
			Map<BCcDataId, BCiLotterySaleEvaluationResult> aLotterySaleEvaluationMap) {
		super();
		relevantSaleRegistration = aRelevantSaleRegistration;
		validSaleRegistration = aValidSaleRegistration;
		points = aPoints;
		coins = aCoins;
		lotteryTickets = aLotteryTickets; 
		invalidSaleRegistrationReasons = aInvalidSaleRegistrationReasons;
		trophySaleEvaluationMap = aTrophySaleEvaluationMap;
		lotterySaleEvaluationMap = aLotterySaleEvaluationMap;
	}

	@Override
	public boolean isRelevantSaleRegistration() {
		return relevantSaleRegistration;
	}

	@Override
	public boolean isValidSaleRegistration() {
		return validSaleRegistration;
	}

	@Override
	public String[] getInvalidSaleRegistrationReasons() {
		return invalidSaleRegistrationReasons;
	}
	
	@Override
	public Integer getPoints() {
		return points;
	}

	@Override
	public Integer getCoins() {
		return coins;
	}

	@Override
	public Integer getLotteryTickets() {
		return lotteryTickets;
	}

	@Override
	public Map<BCcDataId, BCiTrophySaleEvaluationResult> getTrophySaleEvaluationMap() {
		return trophySaleEvaluationMap;
	}

	@Override
	public Map<BCcDataId, BCiLotterySaleEvaluationResult> getLotterySaleEvaluationMap() {
		return lotterySaleEvaluationMap;
	}

}
