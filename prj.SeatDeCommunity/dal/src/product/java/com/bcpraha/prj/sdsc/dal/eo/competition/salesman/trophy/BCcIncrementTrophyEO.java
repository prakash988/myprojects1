package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcIncrementTrophyEO}
 * </p>
 * <p>
 * Description: Increment trophy EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 1.3.2016 11:14:23
 */
@Entity
@Table(name = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.TROPHY_ID_FIELD_NAME)
public class BCcIncrementTrophyEO extends BCcTrophyEO {

	@Column(name = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.INCREMENT_VALUE_FIELD_NAME, nullable = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.INCREMENT_VALUE_NULLABLE)
	private Integer incrementValue;

	@Column(name = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.INCREMENT_POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.INCREMENT_POINTS_NULLABLE)
	private boolean incrementPoints;

	@Column(name = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.INCREMENT_COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.INCREMENT_COINS_NULLABLE)
	private boolean incrementCoins = false;

	@Column(name = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.INCREMENT_LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_INCREMENT_TROPHY_ENTITY.INCREMENT_LOTTERY_TICKETS_NULLABLE)
	private boolean incrementLotteryTickets;

	/**
	 * @return the incrementValue
	 */
	public Integer getIncrementValue() {
		return incrementValue;
	}

	/**
	 * @param aIncrementValue the incrementValue to set
	 */
	public void setIncrementValue(Integer aIncrementValue) {
		incrementValue = aIncrementValue;
	}

	/**
	 * @return the incrementPoints
	 */
	public boolean isIncrementPoints() {
		return incrementPoints;
	}

	/**
	 * @param aIncrementPoints the incrementPoints to set
	 */
	public void setIncrementPoints(boolean aIncrementPoints) {
		incrementPoints = aIncrementPoints;
	}

	/**
	 * @return the incrementCoins
	 */
	public boolean isIncrementCoins() {
		return incrementCoins;
	}

	/**
	 * @param aIncrementCoins the incrementCoins to set
	 */
	public void setIncrementCoins(boolean aIncrementCoins) {
		incrementCoins = aIncrementCoins;
	}

	/**
	 * @return the incrementLotteryTickets
	 */
	public boolean isIncrementLotteryTickets() {
		return incrementLotteryTickets;
	}

	/**
	 * @param aIncrementLotteryTickets the incrementLotteryTickets to set
	 */
	public void setIncrementLotteryTickets(boolean aIncrementLotteryTickets) {
		incrementLotteryTickets = aIncrementLotteryTickets;
	}

}
