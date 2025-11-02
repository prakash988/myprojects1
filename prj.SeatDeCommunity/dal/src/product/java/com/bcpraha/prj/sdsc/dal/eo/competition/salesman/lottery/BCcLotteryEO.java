package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotteryEO}
 * </p>
 * <p>
 * Description: Lottery EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 10.9.2012 12:20:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_ID_NULLABLE, unique = true)
	private BCcDataId lotteryId;

	@Column(name = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_NAME_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_NAME_LENGTH)
	private String lotteryName;

	@Column(name = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_CODE_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_CODE_LENGTH)
	private String lotteryCode;

	@Column(name = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_TYPE_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_ENTITY.LOTTERY_TYPE_LENGTH)
	@Type(type = BCcLotteryTypeEnumUserType.PATH)
	private BCnLotteryType lotteryType;

	@OneToMany(mappedBy = BCcgEntityMetadata.LOTTERY_PERIOD_EO.LOTTERY, fetch = FetchType.LAZY)
	@OrderBy(value = BCcgEntityMetadata.LOTTERY_PERIOD_EO.VALID_SINCE)
	private final Collection<BCcLotteryPeriodEO> lotteryPeriodCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.LOTTERY_SALE_EVALUATION_GROUP_EO.LOTTERY, fetch = FetchType.LAZY)
	private final Collection<BCcLotterySaleEvaluationGroupEO> lotterySaleEvaluationGroupCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.LOTTERY_RESTRICTION_EO.LOTTERY, fetch = FetchType.LAZY)
	private final Collection<BCcLotteryRestrictionEO> lotteryRestrictionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcLotteryEO}
	 */
	public BCcLotteryEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getLotteryId();
	}

	/**
	 * @return the lotteryId
	 */
	public BCcDataId getLotteryId() {
		return lotteryId;
	}

	/**
	 * @return the lotteryName
	 */
	public String getLotteryName() {
		return lotteryName;
	}

	/**
	 * @param aLotteryName the lotteryName to set
	 */
	public void setLotteryName(String aLotteryName) {
		lotteryName = aLotteryName;
	}

	/**
	 * @return the lotteryCode
	 */
	public String getLotteryCode() {
		return lotteryCode;
	}

	/**
	 * @param aLotteryCode the lotteryCode to set
	 */
	public void setLotteryCode(String aLotteryCode) {
		lotteryCode = aLotteryCode;
	}

	/**
	 * @return the lotteryType
	 */
	public BCnLotteryType getLotteryType() {
		return lotteryType;
	}

	/**
	 * @param aLotteryType the lotteryType to set
	 */
	public void setLotteryType(BCnLotteryType aLotteryType) {
		lotteryType = aLotteryType;
	}

	/**
	 * @return the lotteryPeriodCollection
	 */
	public Collection<BCcLotteryPeriodEO> getLotteryPeriodCollection() {
		return lotteryPeriodCollection;
	}

	/**
	 * @return the lotterySaleEvaluationGroupCollection
	 */
	public Collection<BCcLotterySaleEvaluationGroupEO> getLotterySaleEvaluationGroupCollection() {
		return lotterySaleEvaluationGroupCollection;
	}

	/**
	 * @return the lottery restriction collection
	 */
	public Collection<BCcLotteryRestrictionEO> getLotteryRestrictionCollection() {
		return lotteryRestrictionCollection;
	}
}
