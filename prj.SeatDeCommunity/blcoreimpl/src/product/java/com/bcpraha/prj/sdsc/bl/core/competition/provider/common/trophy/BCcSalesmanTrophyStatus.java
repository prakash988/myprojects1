package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.math.BigDecimal;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyState;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;

/**
 * <p>
 * Title: {@link BCcSalesmanTrophyStatus}
 * </p>
 * <p>
 * Description: Salesman trophy status
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 23.3.2011 14:53:44
 */
public class BCcSalesmanTrophyStatus implements BCiSalesmanTrophyStatus {

	private final boolean active;
	private final boolean visible;
	private final boolean won;
	private final BCnTrophyState trophyState;
	private final BCcDataId lastTrophyStepId;
	private final BCnTrophyAwardType[] trophyAwardTypes;
	private final Integer totalPoints;
	private final Integer totalCoins;
	private final BigDecimal totalBonus;
	private final Integer totalLotteryTickets;
	private final List<BCiTrophyFieldItemOTO> awardFieldList;
	private final List<BCiTrophyFieldItemOTO> customFieldList;

	/**
	 * Constructs {@link BCcSalesmanTrophyStatus}
	 *
	 * @param aActive Indicates whether the trophy is active for the salesman or not
	 * @param aVisible Indicates whether the trophy is visible for the salesman or not
	 * @param aWon Indicates whether the trophy is won by the salesman or not
	 * @param aTrophyState trophy state
	 * @param aLastTrophyStepId Identifier of the last trophy step
	 * @param aTrophyAwardTypes Array of trophy award types
	 * @param aTotalPoints Total points
	 * @param aTotalCoins Total coins
	 * @param aTotalBonus Total bonus
	 * @param aTotalLotteryTickets Total lottery tickets
	 * @param aAwardFieldList trophy award field list
	 * @param aCustomFieldList custom field list
	 */
	public BCcSalesmanTrophyStatus(
			boolean aActive,
			boolean aVisible,
			boolean aWon,
			BCnTrophyState aTrophyState, BCcDataId aLastTrophyStepId,
			BCnTrophyAwardType[] aTrophyAwardTypes,
			Integer aTotalPoints,
			Integer aTotalCoins,
			BigDecimal aTotalBonus,
			Integer aTotalLotteryTickets,
			List<BCiTrophyFieldItemOTO> aAwardFieldList,
			List<BCiTrophyFieldItemOTO> aCustomFieldList) {
		super();
		active = aActive;
		visible = aVisible;
		won = aWon;
		trophyState = aTrophyState;
		lastTrophyStepId = aLastTrophyStepId;
		trophyAwardTypes = aTrophyAwardTypes;
		totalPoints = aTotalPoints;
		totalCoins = aTotalCoins;
		totalBonus = aTotalBonus;
		totalLotteryTickets = aTotalLotteryTickets;
		awardFieldList = aAwardFieldList;
		customFieldList = aCustomFieldList;
	}

	@Override
	public boolean isActive() {
		return active;
	}

	@Override
	public boolean isVisible() {
		return visible;
	}

	@Override
	public boolean isWon() {
		return won;
	}

	@Override
	public BCnTrophyState getTrophyState() {
		return trophyState;
	}

	@Override
	public BCcDataId getLastTrophyStepId() {
		return lastTrophyStepId;
	}

	@Override
	public BCnTrophyAwardType[] getTrophyAwardTypes() {
		return trophyAwardTypes;
	}

	@Override
	public Integer getTotalPoints() {
		return totalPoints;
	}

	@Override
	public Integer getTotalCoins() {
		return totalCoins;
	}

	@Override
	public BigDecimal getTotalBonus() {
		return totalBonus;
	}

	@Override
	public Integer getTotalLotteryTickets() {
		return totalLotteryTickets;
	}

	@Override
	public List<BCiTrophyFieldItemOTO> getAwardFieldList() {
		return awardFieldList;
	}

	@Override
	public List<BCiTrophyFieldItemOTO> getCustomFieldList() {
		return customFieldList;
	}

}
