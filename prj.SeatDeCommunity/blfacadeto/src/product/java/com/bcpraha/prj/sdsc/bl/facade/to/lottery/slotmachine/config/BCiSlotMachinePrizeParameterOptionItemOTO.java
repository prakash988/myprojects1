package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeParameterOptionItemOTO}
 * </p>
 * <p>
 * Description: Slot machine prize parameter value item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.10.2017 14:00
 */
@PlTO
public interface BCiSlotMachinePrizeParameterOptionItemOTO extends BCiOutputDataObject {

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
