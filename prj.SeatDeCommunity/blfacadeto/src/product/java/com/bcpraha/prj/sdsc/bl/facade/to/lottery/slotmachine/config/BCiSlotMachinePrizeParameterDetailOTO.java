package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeParameterDetailOTO}
 * </p>
 * <p>
 * Description: Slot machine prize parameter data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:54
 */
@PlTO
public interface BCiSlotMachinePrizeParameterDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return slot machine prize parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	BCcDataId getSlotMachinePrizeParameterId();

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
	List<BCiSlotMachinePrizeParameterOptionItemOTO> getParameterOptionList();

	/* Activity permissions */

	/**
	 * Indicates whether "slot machine prize parameter" can be modified or not
	 *
	 * @return permission level for the "slot machine prize parameter" modification
	 */
	BCnPermissionLevel getSlotMachinePrizeParameterModificationPermissionLevel();

	/**
	 * Indicates whether "slot machine prize parameter" can be deleted or not
	 *
	 * @return permission level for the "slot machine prize parameter" deletion
	 */
	BCnPermissionLevel getSlotMachinePrizeParameterDeletionPermissionLevel();

}
