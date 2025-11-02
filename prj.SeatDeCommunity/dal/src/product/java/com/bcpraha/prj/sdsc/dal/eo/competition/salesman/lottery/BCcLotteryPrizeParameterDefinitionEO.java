package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

import java.util.ArrayList;
import java.util.Collection;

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
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcLotteryPrizeParameterTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotteryPrizeParameterDefinitionEO}
 * </p>
 * <p>
 * Description: Lottery prize parameter definition EO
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
@Table(name = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryPrizeParameterDefinitionEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE, unique = true)
	private BCcDataId lotteryPrizeParameterDefinitionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_ID_NULLABLE)
	private BCcLotteryPrizeEO lotteryPrize;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_NAME_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_NAME_LENGTH)
	private String parameterName;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_TYPE_NULLABLE)
	@Type(type = BCcLotteryPrizeParameterTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_TYPE_NULLABLE)
	private BCnLotteryPrizeParameterType parameterType;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.IS_MANDATORY_NULLABLE)
	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.IS_MANDATORY_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.IS_MANDATORY_NULLABLE)
	private boolean isMandatory;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.LOTTERY_PRIZE_PARAMETER_DEFINITION_OPTION_EO.LOTTERY_PRIZE_PARAMETER_DEFINITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.LOTTERY_PRIZE_PARAMETER_DEFINITION_OPTION_EO.SORT_ORDER)
	private final Collection<BCcLotteryPrizeParameterDefinitionOptionEO> lotteryPrizeParameterDefinitionOptionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcLotteryPrizeParameterDefinitionEO}
	 */
	public BCcLotteryPrizeParameterDefinitionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getLotteryPrizeParameterDefinitionId();
	}

	/**
	 * @return the trophyPrizeCategoryId
	 */
	public BCcDataId getLotteryPrizeParameterDefinitionId() {
		return lotteryPrizeParameterDefinitionId;
	}

	/**
	 * @return the lotteryPrize
	 */
	public BCcLotteryPrizeEO getLotteryPrize() {
		return lotteryPrize;
	}

	/**
	 * @param aLotteryPrize the lotteryPrize to set
	 */
	public void setLotteryPrize(BCcLotteryPrizeEO aLotteryPrize) {
		lotteryPrize = aLotteryPrize;
	}

	/**
	 * @return the parameterName
	 */
	public String getParameterName() {
		return parameterName;
	}

	/**
	 * @param aParameterName the parameterName to set
	 */
	public void setParameterName(String aParameterName) {
		parameterName = aParameterName;
	}

	/**
	 * @return the parameter type
	 */
	public BCnLotteryPrizeParameterType getParameterType() {
		return parameterType;
	}

	/**
	 * @param aParameterType the parameter type
	 */
	public void setParameterType(BCnLotteryPrizeParameterType aParameterType) {
		parameterType = aParameterType;
	}

	/**
	 * @return "mandatory" flag
	 */
	public boolean isMandatory() {
		return isMandatory;
	}

	/**
	 * @param aMandatory "mandatory" flag
	 */
	public void setMandatory(boolean aMandatory) {
		isMandatory = aMandatory;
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

	/**
	 * @return the lottery prize parameter definition option collection
	 */
	public Collection<BCcLotteryPrizeParameterDefinitionOptionEO> getLotteryPrizeParameterDefinitionOptionCollection() {
		return lotteryPrizeParameterDefinitionOptionCollection;
	}
}
