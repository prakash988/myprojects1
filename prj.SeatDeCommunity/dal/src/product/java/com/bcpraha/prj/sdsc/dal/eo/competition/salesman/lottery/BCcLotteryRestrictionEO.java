package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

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
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryRestrictionModeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryRestrictionTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcLotteryRestrictionEO}</p>
 * <p>Description: Lottery restriction EO</p>
 * <p>Copyright: Copyright (c) 2017 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2358 $
 * @date 31.10.2017 15:31:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryRestrictionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_RESTRICTION_ID_NULLABLE, unique = true)
	private BCcDataId lotteryRestrictionId;

	@Nullable(BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_ID_NULLABLE)
	private BCcLotteryEO lottery;

	@Nullable(BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SALESMAN_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Nullable(BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_TYPE_NULLABLE)
	@Type(type = BCcLotteryRestrictionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_TYPE_NULLABLE)
	private BCnLotteryRestrictionType restrictionType;

	@Nullable(BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_MODE_NULLABLE)
	@Type(type = BCcLotteryRestrictionModeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_MODE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_MODE_NULLABLE)
	private BCnLotteryRestrictionMode restrictionMode;

	@Nullable(BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	private BCcLotteryPeriodEO lotteryPeriod;

	@Nullable(BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	private BCcLotteryPrizeCategoryEO lotteryPrizeCategory;

	/**
	 * Constructs {@link BCcLotteryRestrictionEO}
	 */
	public BCcLotteryRestrictionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getLotteryRestrictionId();
	}

	/**
	 * @return the lotteryRestrictionId
	 */
	public BCcDataId getLotteryRestrictionId() {
		return lotteryRestrictionId;
	}

	/**
	 * @return the lottery
	 */
	public BCcLotteryEO getLottery() {
		return lottery;
	}

	/**
	 * @param aLottery the lottery to set
	 */
	public void setLottery(BCcLotteryEO aLottery) {
		lottery = aLottery;
	}

	/**
	 * @return identifier of the lottery
	 */
	public BCcDataId getLotteryId() {
		if (lottery == null) {
			return null;
		}
		else {
			return lottery.getLotteryId();
		}
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman to set
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

	/**
	 * @return identifier of the salesman
	 */
	public BCcDataId getSalesmanId() {
		if (salesman == null) {
			return null;
		}
		else {
			return salesman.getSalesmanId();
		}
	}

	/**
	 * @return the lottery restriction type
	 */
	public BCnLotteryRestrictionType getRestrictionType() {
		return restrictionType;
	}

	/**
	 * @param aRestrictionType the lottery restriction type
	 */
	public void setRestrictionType(BCnLotteryRestrictionType aRestrictionType) {
		restrictionType = aRestrictionType;
	}

	/**
	 * @return the lottery restriction mode
	 */
	public BCnLotteryRestrictionMode getRestrictionMode() {
		return restrictionMode;
	}

	/**
	 * @param aRestrictionMode the lottery restriction mode
	 */
	public void setRestrictionMode(BCnLotteryRestrictionMode aRestrictionMode) {
		restrictionMode = aRestrictionMode;
	}

	/**
	 * @return the lottery period
	 */
	public BCcLotteryPeriodEO getLotteryPeriod() {
		return lotteryPeriod;
	}

	/**
	 * @param aLotteryPeriod the lottery period
	 */
	public void setLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriod) {
		lotteryPeriod = aLotteryPeriod;
	}

	/**
	 * @return the lottery prize category
	 */
	public BCcLotteryPrizeCategoryEO getLotteryPrizeCategory() {
		return lotteryPrizeCategory;
	}

	/**
	 * @param aLotteryPrizeCategory the lottery prize category
	 */
	public void setLotteryPrizeCategory(BCcLotteryPrizeCategoryEO aLotteryPrizeCategory) {
		lotteryPrizeCategory = aLotteryPrizeCategory;
	}

}
