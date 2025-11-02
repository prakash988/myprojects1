package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeParameterITO}
 * </p>
 * <p>
 * Description: Slot machine prize parameter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.10.2017 8:11
 */
public interface BCiSlotMachinePrizeParameterITO extends BCiInputDataObject {

	/**
	 * @return parameter name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_NAME_LENGTH)
	String getParameterName();

	/**
	 * @return parameter type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.PARAMETER_TYPE_NULLABLE)
	BCnLotteryPrizeParameterType getParameterType();

	/**
	 * @return is mandatory
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.IS_MANDATORY_NULLABLE)
	boolean getIsMandatory();

	/**
	 * @return available value list
	 */
	@Valid
	List<BCiSlotMachinePrizeParameterOptionITO> getParameterOptionList();

}
