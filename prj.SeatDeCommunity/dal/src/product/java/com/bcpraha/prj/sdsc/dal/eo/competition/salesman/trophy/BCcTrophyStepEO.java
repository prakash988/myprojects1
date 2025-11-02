package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyBonusType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophyBonusTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTrophyStepEO}
 * </p>
 * <p>
 * Description: Trophy step EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2930 $
 * @date 26.1.2011 22:11:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.SEQUENCE_NAME)
})
public class BCcTrophyStepEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_ID_NULLABLE, unique = true)
	private BCcDataId trophyStepId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_ID_NULLABLE)
	private BCcTrophyEO trophy;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_NAME_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_NAME_LENGTH)
	private String trophyStepName;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_NAME_FORMATTED_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_NAME_FORMATTED_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_NAME_FORMATTED_LENGTH)
	private String trophyStepNameFormatted;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_AWARD_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_AWARD_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_STEP_AWARD_LENGTH)
	private String trophyStepAward;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_TYPE_IMAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_TYPE_IMAGE_CODE_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_TYPE_IMAGE_CODE_LENGTH)
	private String trophyTypeImageCode;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_OVERLAY_IMAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_OVERLAY_IMAGE_CODE_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_OVERLAY_IMAGE_CODE_LENGTH)
	private String trophyOverlayImageCode;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_IMAGE_ID_NULLABLE)
	private BCcImageEO trophyImage;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_AWARD_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_AWARD_DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_AWARD_DESCRIPTION_LENGTH)
	private String trophyAwardDescription;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.COUNT_NULLABLE)
	private Integer count;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.PERCENTAGE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.PERCENTAGE_NULLABLE)
	private BigDecimal percentage;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.POINTS_NULLABLE)
	private Integer points;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.POINT_AWARD_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.POINT_AWARD_DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.POINT_AWARD_DESCRIPTION_LENGTH)
	private String pointAwardDescription;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.COINS_NULLABLE)
	private Integer coins;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.COIN_AWARD_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.COIN_AWARD_DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.COIN_AWARD_DESCRIPTION_LENGTH)
	private String coinAwardDescription;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.BONUS_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.BONUS_NULLABLE)
	private BigDecimal bonus;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.BONUS_AWARD_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.BONUS_AWARD_DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.BONUS_AWARD_DESCRIPTION_LENGTH)
	private String bonusAwardDescription;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.BONUS_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.BONUS_TYPE_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.BONUS_TYPE_LENGTH)
	@Type(type = BCcTrophyBonusTypeEnumUserType.PATH)
	private BCnTrophyBonusType bonusType;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.PRESENT_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.PRESENT_NAME_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.PRESENT_NAME_LENGTH)
	private String presentName;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.LOTTERY_PRIZES_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.LOTTERY_PRIZES_NULLABLE)
	private Integer lotteryPrizes;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.LOTTERY_PRIZE_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.LOTTERY_PRIZE_NAME_NULLABLE, length = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.LOTTERY_PRIZE_NAME_LENGTH)
	private String lotteryPrizeName;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_LIMIT_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.TROPHY_LIMIT_NULLABLE)
	private Integer trophyLimit;

	@Column(name = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSC_TROPHY_STEP_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcTrophyStepEO}
	 */
	public BCcTrophyStepEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getTrophyStepId();
	}

	/**
	 * @return the trophyStepId
	 */
	public BCcDataId getTrophyStepId() {
		return trophyStepId;
	}

	/**
	 * @return the trophy
	 */
	public BCcTrophyEO getTrophy() {
		return trophy;
	}

	/**
	 * @param aTrophy the trophy to set
	 */
	public void setTrophy(BCcTrophyEO aTrophy) {
		trophy = aTrophy;
	}

	/**
	 * @return the trophy identifier
	 */
	public BCcDataId getTrophyId() {
		if (trophy == null) {
			return null;
		}
		else {
			return trophy.getTrophyId();
		}

	}

	/**
	 * @return the trophyStepName
	 */
	public String getTrophyStepName() {
		return trophyStepName;
	}

	/**
	 * @param aTrophyStepName the trophyStepName to set
	 */
	public void setTrophyStepName(String aTrophyStepName) {
		trophyStepName = aTrophyStepName;
	}

	/**
	 * @return the trophyStepNameFormatted
	 */
	public String getTrophyStepNameFormatted() {
		return trophyStepNameFormatted;
	}

	/**
	 * @param aTrophyStepNameFormatted the trophyStepNameFormatted to set
	 */
	public void setTrophyStepNameFormatted(String aTrophyStepNameFormatted) {
		trophyStepNameFormatted = aTrophyStepNameFormatted;
	}

	/**
	 * @return the trophyStepAward
	 */
	public String getTrophyStepAward() {
		return trophyStepAward;
	}

	/**
	 * @param aTrophyStepAward the trophyStepAward to set
	 */
	public void setTrophyStepAward(String aTrophyStepAward) {
		trophyStepAward = aTrophyStepAward;
	}

	/**
	 * @return the trophyTypeImageCode
	 */
	public String getTrophyTypeImageCode() {
		return trophyTypeImageCode;
	}

	/**
	 * @param aTrophyTypeImageCode the trophyTypeImageCode to set
	 */
	public void setTrophyTypeImageCode(String aTrophyTypeImageCode) {
		trophyTypeImageCode = aTrophyTypeImageCode;
	}

	/**
	 * @return the trophyOverlayImageCode
	 */
	public String getTrophyOverlayImageCode() {
		return trophyOverlayImageCode;
	}

	/**
	 * @param aTrophyOverlayImageCode the trophyOverlayImageCode to set
	 */
	public void setTrophyOverlayImageCode(String aTrophyOverlayImageCode) {
		trophyOverlayImageCode = aTrophyOverlayImageCode;
	}

	/**
	 * @return the trophyImage
	 */
	public BCcImageEO getTrophyImage() {
		return trophyImage;
	}

	/**
	 * @param aTrophyImage the trophyImage
	 */
	public void setTrophyImage(BCcImageEO aTrophyImage) {
		trophyImage = aTrophyImage;
	}

	/**
	 * @return the trophyAwardDescription
	 */
	public String getTrophyAwardDescription() {
		return trophyAwardDescription;
	}

	/**
	 * @param aTrophyAwardDescription the trophyAwardDescription to set
	 */
	public void setTrophyAwardDescription(String aTrophyAwardDescription) {
		trophyAwardDescription = aTrophyAwardDescription;
	}

	/**
	 * @return the count
	 */
	public Integer getCount() {
		return count;
	}

	/**
	 * @param aCount the count to set
	 */
	public void setCount(Integer aCount) {
		count = aCount;
	}

	/**
	 * @return the percentage
	 */
	public BigDecimal getPercentage() {
		return percentage;
	}

	/**
	 * @param aPercentage the percentage to set
	 */
	public void setPercentage(BigDecimal aPercentage) {
		percentage = aPercentage;
	}

	/**
	 * @return the points
	 */
	public Integer getPoints() {
		return points;
	}

	/**
	 * @param aPoints the points to set
	 */
	public void setPoints(Integer aPoints) {
		points = aPoints;
	}

	/**
	 * Gets pointAwardDescription
	 *
	 * @return pointAwardDescription
	 */
	public String getPointAwardDescription() {
		return pointAwardDescription;
	}

	/**
	 * Sets pointAwardDescription
	 *
	 * @param aPointAwardDescription pointAwardDescription
	 */
	public void setPointAwardDescription(String aPointAwardDescription) {
		pointAwardDescription = aPointAwardDescription;
	}

	/**
	 * @return the coins
	 */
	public Integer getCoins() {
		return coins;
	}

	/**
	 * @param aCoins the coins to set
	 */
	public void setCoins(Integer aCoins) {
		coins = aCoins;
	}

	/**
	 * Gets coinAwardDescription
	 *
	 * @return coinAwardDescription
	 */
	public String getCoinAwardDescription() {
		return coinAwardDescription;
	}

	/**
	 * Sets coinAwardDescription
	 *
	 * @param aCoinAwardDescription coinAwardDescription
	 */
	public void setCoinAwardDescription(String aCoinAwardDescription) {
		coinAwardDescription = aCoinAwardDescription;
	}

	/**
	 * @return the bonus
	 */
	public BigDecimal getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus the bonus to set
	 */
	public void setBonus(BigDecimal aBonus) {
		bonus = aBonus;
	}

	/**
	 * Gets bonusAwardDescription
	 *
	 * @return bonusAwardDescription
	 */
	public String getBonusAwardDescription() {
		return bonusAwardDescription;
	}

	/**
	 * Sets bonusAwardDescription
	 *
	 * @param aBonusAwardDescription bonusAwardDescription
	 */
	public void setBonusAwardDescription(String aBonusAwardDescription) {
		bonusAwardDescription = aBonusAwardDescription;
	}

	/**
	 * @return the bonusType
	 */
	public BCnTrophyBonusType getBonusType() {
		return bonusType;
	}

	/**
	 * @param aBonusType the bonusType to set
	 */
	public void setBonusType(BCnTrophyBonusType aBonusType) {
		bonusType = aBonusType;
	}

	/**
	 * @return the presentName
	 */
	public String getPresentName() {
		return presentName;
	}

	/**
	 * @param aPresentName the presentName to set
	 */
	public void setPresentName(String aPresentName) {
		presentName = aPresentName;
	}

	/**
	 * @return the lotteryPrizes
	 */
	public Integer getLotteryPrizes() {
		return lotteryPrizes;
	}

	/**
	 * @param aLotteryPrizes the lotteryPrizes to set
	 */
	public void setLotteryPrizes(Integer aLotteryPrizes) {
		lotteryPrizes = aLotteryPrizes;
	}

	/**
	 * @return the lotteryPrizeName
	 */
	public String getLotteryPrizeName() {
		return lotteryPrizeName;
	}

	/**
	 * @param aLotteryPrizeName the lotteryPrizeName to set
	 */
	public void setLotteryPrizeName(String aLotteryPrizeName) {
		lotteryPrizeName = aLotteryPrizeName;
	}

	/**
	 * @return the trophyLimit
	 */
	public Integer getTrophyLimit() {
		return trophyLimit;
	}

	/**
	 * @param aTrophyLimit the trophyLimit to set
	 */
	public void setTrophyLimit(Integer aTrophyLimit) {
		trophyLimit = aTrophyLimit;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

}
