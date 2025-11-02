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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotteryPrizeParameterDefinitionOptionEO}
 * </p>
 * <p>
 * Description: Lottery prize parameter definition option EO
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
 * @date 5.10.2017 20:00:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryPrizeParameterDefinitionOptionEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.LP_PARAM_DEF_OPTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.LP_PARAM_DEF_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.LP_PARAM_DEF_OPTION_ID_NULLABLE, unique = true)
	private BCcDataId lotteryPrizeParameterDefinitionOptionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	private BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinition;

	@Nullable(BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.VALUE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.VALUE_LENGTH)
	@Column(name = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.VALUE_FIELD_NAME, nullable = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.VALUE_NULLABLE, length = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.VALUE_LENGTH)
	private String value;

	@Nullable(BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcLotteryPrizeParameterDefinitionOptionEO}
	 */
	public BCcLotteryPrizeParameterDefinitionOptionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getLotteryPrizeParameterDefinitionOptionId();
	}

	/**
	 * @return the trophyPrizeCategoryId
	 */
	public BCcDataId getLotteryPrizeParameterDefinitionOptionId() {
		return lotteryPrizeParameterDefinitionOptionId;
	}

	/**
	 * @return the lotteryPrizeParameterDefinition
	 */
	public BCcLotteryPrizeParameterDefinitionEO getLotteryPrizeParameterDefinition() {
		return lotteryPrizeParameterDefinition;
	}

	/**
	 * @param aLotteryPrizeParameterDefinition the lotteryPrizeParameterDefinition to set
	 */
	public void setLotteryPrizeParameterDefinition(BCcLotteryPrizeParameterDefinitionEO aLotteryPrizeParameterDefinition) {
		lotteryPrizeParameterDefinition = aLotteryPrizeParameterDefinition;
	}

	/**
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * @param aValue the value
	 */
	public void setValue(String aValue) {
		value = aValue;
	}

	@Override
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
