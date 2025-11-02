package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcMultiplierTrophyEO}
 * </p>
 * <p>
 * Description: Multiplier trophy EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 26.1.2011 22:23:23
 */
@Entity
@Table(name = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.TROPHY_ID_FIELD_NAME)
public class BCcMultiplierTrophyEO extends BCcTrophyEO {

	@Column(name = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.MULTIPLIER_FIELD_NAME, nullable = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.MULTIPLIER_NULLABLE)
	private BigDecimal multiplier;

	@Column(name = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.MULTIPLY_POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.MULTIPLY_POINTS_NULLABLE)
	private boolean multiplyPoints;

	@Column(name = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.MULTIPLY_COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.MULTIPLY_COINS_NULLABLE)
	private boolean multiplyCoins = false;

	@Column(name = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.MULTIPLY_LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_MULTIPLIER_TROPHY_ENTITY.MULTIPLY_LOTTERY_TICKETS_NULLABLE)
	private boolean multiplyLotteryTickets;

	/**
	 * @return the multiplier
	 */
	public BigDecimal getMultiplier() {
		return multiplier;
	}

	/**
	 * @param aMultiplier the multiplier to set
	 */
	public void setMultiplier(BigDecimal aMultiplier) {
		multiplier = aMultiplier;
	}

	/**
	 * @return the multiplyPoints
	 */
	public boolean isMultiplyPoints() {
		return multiplyPoints;
	}

	/**
	 * @param aMultiplyPoints the multiplyPoints to set
	 */
	public void setMultiplyPoints(boolean aMultiplyPoints) {
		multiplyPoints = aMultiplyPoints;
	}

	/**
	 * @return the multiplyCoins
	 */
	public boolean isMultiplyCoins() {
		return multiplyCoins;
	}

	/**
	 * @param aMultiplyCoins the multiplyCoins to set
	 */
	public void setMultiplyCoins(boolean aMultiplyCoins) {
		multiplyCoins = aMultiplyCoins;
	}

	/**
	 * @return the multiplyLotteryTickets
	 */
	public boolean isMultiplyLotteryTickets() {
		return multiplyLotteryTickets;
	}

	/**
	 * @param aMultiplyLotteryTickets the multiplyLotteryTickets to set
	 */
	public void setMultiplyLotteryTickets(boolean aMultiplyLotteryTickets) {
		multiplyLotteryTickets = aMultiplyLotteryTickets;
	}

}
