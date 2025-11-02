package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotteryPeriodEO}
 * </p>
 * <p>
 * Description: Lottery period EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 22.8.2017 17:44:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryPeriodEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE, unique = true)
	private BCcDataId lotteryPeriodId;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_ID_NULLABLE)
	private BCcLotteryEO lottery;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_LENGTH)
	private String lotteryPeriodName;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.NO_PRIZE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.NO_PRIZE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PERIOD_ENTITY.NO_PRIZE_COUNT_NULLABLE)
	private Integer noPrizeCount;

	@OneToMany(mappedBy = BCcgEntityMetadata.LOTTERY_PRIZE_CATEGORY_EO.LOTTERY_PERIOD, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.LOTTERY_PRIZE_CATEGORY_EO.PRIZE_CATEGORY_NUMBER + ", "
			+ BCcgEntityMetadata.LOTTERY_PRIZE_CATEGORY_EO.SORT_ORDER)
	private final Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcLotteryPeriodEO}
	 */
	public BCcLotteryPeriodEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getLotteryPeriodId();
	}

	/**
	 * @return the lotteryPeriodId
	 */
	public BCcDataId getLotteryPeriodId() {
		return lotteryPeriodId;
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
	 * @return the lottery period name
	 */
	public String getLotteryPeriodName() {
		return lotteryPeriodName;
	}

	/**
	 * @param aLotteryPeriodName the lottery period name
	 */
	public void setLotteryPeriodName(String aLotteryPeriodName) {
		lotteryPeriodName = aLotteryPeriodName;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince to set
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil to set
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the noPrizeCount
	 */
	public Integer getNoPrizeCount() {
		return noPrizeCount;
	}

	/**
	 * @param aNoPrizeCount the noPrizeCount to set
	 */
	public void setNoPrizeCount(Integer aNoPrizeCount) {
		noPrizeCount = aNoPrizeCount;
	}

	/**
	 * @return the lotteryPrizeCategoryCollection
	 */
	public Collection<BCcLotteryPrizeCategoryEO> getLotteryPrizeCategoryCollection() {
		return lotteryPrizeCategoryCollection;
	}

}
