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
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotteryPrizeParameterValueEO}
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
@Table(name = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryPrizeParameterValueEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LOTTERY_PRIZE_PARAM_VALUE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LOTTERY_PRIZE_PARAM_VALUE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LOTTERY_PRIZE_PARAM_VALUE_ID_NULLABLE, unique = true)
	private BCcDataId lotteryPrizeParameterValueId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LOTTERY_DRAW_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LOTTERY_DRAW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LOTTERY_DRAW_ID_NULLABLE)
	private BCcLotteryDrawEO lotteryDraw;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	private BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinition;

	@Nullable(BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LP_PARAM_DEF_OPTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LP_PARAM_DEF_OPTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LP_PARAM_DEF_OPTION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.LP_PARAM_DEF_OPTION_ID_NULLABLE)
	private BCcLotteryPrizeParameterDefinitionOptionEO lotteryPrizeParameterDefinitionOption;

	@Nullable(BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.VALUE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.VALUE_LENGTH)
	@Column(name = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.VALUE_FIELD_NAME, nullable = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.VALUE_NULLABLE, length = BCcgMetadata.DSC_LP_PARAM_VALUE_ENTITY.VALUE_LENGTH)
	private String value;

	/**
	 * Constructs {@link BCcLotteryPrizeParameterValueEO}
	 */
	public BCcLotteryPrizeParameterValueEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getLotteryPrizeParameterValueId();
	}

	/**
	 * @return the lotteryPrizeParameterValueId
	 */
	public BCcDataId getLotteryPrizeParameterValueId() {
		return lotteryPrizeParameterValueId;
	}

	/**
	 * @return the lottery draw
	 */
	public BCcLotteryDrawEO getLotteryDraw() {
		return lotteryDraw;
	}

	/**
	 * @param aLotteryDraw the lottery draw
	 */
	public void setLotteryDraw(BCcLotteryDrawEO aLotteryDraw) {
		lotteryDraw = aLotteryDraw;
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
	 * @return the lottery prize parameter definition option
	 */
	public BCcLotteryPrizeParameterDefinitionOptionEO getLotteryPrizeParameterDefinitionOption() {
		return lotteryPrizeParameterDefinitionOption;
	}

	/**
	 * @param aLotteryPrizeParameterDefinitionOption the lottery prize parameter definition option
	 */
	public void setLotteryPrizeParameterDefinitionOption(BCcLotteryPrizeParameterDefinitionOptionEO aLotteryPrizeParameterDefinitionOption) {
		lotteryPrizeParameterDefinitionOption = aLotteryPrizeParameterDefinitionOption;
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

}
