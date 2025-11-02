package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeParameterOptionItemOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter value item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 12:59
 */
@PlTO
public interface BCiSpinningWheelPrizeParameterOptionItemOTO extends BCiOutputDataObject {

	/**
	 * @return prize parameter definition option id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	BCcDataId getPrizeParameterDefinitionOptionId();

	/**
	 * @return value
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.VALUE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LP_PARAM_DEF_OPTION_ENTITY.VALUE_LENGTH)
	String getValue();
}
