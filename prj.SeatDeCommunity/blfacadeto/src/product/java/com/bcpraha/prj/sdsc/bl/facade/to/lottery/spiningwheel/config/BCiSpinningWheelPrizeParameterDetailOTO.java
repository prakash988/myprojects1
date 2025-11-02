package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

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
 * Title: {@link BCiSpinningWheelPrizeParameterDetailOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 12:57
 */
@PlTO
public interface BCiSpinningWheelPrizeParameterDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return spinning wheel prize parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	BCcDataId getSpinningWheelPrizeParameterId();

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
	List<BCiSpinningWheelPrizeParameterOptionItemOTO> getParameterOptionList();

	/* Activity permissions */

	/**
	 * Indicates whether "spinning wheel prize parameter" can be modified or not
	 *
	 * @return permission level for the "spinning wheel prize parameter" modification
	 */
	BCnPermissionLevel getSpinningWheelPrizeParameterModificationPermissionLevel();

	/**
	 * Indicates whether "spinning wheel prize parameter" can be deleted or not
	 *
	 * @return permission level for the "spinning wheel prize parameter" deletion
	 */
	BCnPermissionLevel getSpinningWheelPrizeParameterDeletionPermissionLevel();
}
