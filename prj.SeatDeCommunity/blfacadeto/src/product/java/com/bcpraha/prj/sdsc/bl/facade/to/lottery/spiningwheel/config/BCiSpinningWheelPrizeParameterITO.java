package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeParameterITO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 13:03
 */
public interface BCiSpinningWheelPrizeParameterITO extends BCiInputDataObject {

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
	List<BCiSpinningWheelPrizeParameterOptionITO> getParameterOptionList();
}
