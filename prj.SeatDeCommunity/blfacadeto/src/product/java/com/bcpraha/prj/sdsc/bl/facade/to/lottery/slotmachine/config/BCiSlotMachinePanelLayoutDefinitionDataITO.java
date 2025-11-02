package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePanelLayoutDefinitionDataITO}
 * </p>
 * <p>
 * Description: Slot machine panel layout definition data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.09.2017 16:42
 */
@PlTO
public interface BCiSlotMachinePanelLayoutDefinitionDataITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return slot machine panel background image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PANEL_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	BCcDataId getSlotMachinePanelBackgroundImageId();

	/**
	 * @return slot machine box background image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	BCcDataId getSlotMachineBoxBackgroundImageId();

	/**
	 * @return slot machine image list
	 */
	@Valid
	List<BCiSlotMachineImageITO> getSlotMachineImageList();

	/**
	 * @return slot machine X
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.X_NULLABLE)
	Integer getSlotMachineX();

	/**
	 * @return slot machine Y
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.Y_NULLABLE)
	Integer getSlotMachineY();

	/* Lever */

	/**
	 * @return lever X
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_X_NULLABLE)
	Integer getLeverX();

	/**
	 * @return lever y
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_Y_NULLABLE)
	Integer getLeverY();

	/**
	 * @return lever image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_IMAGE_ID_NULLABLE)
	BCcDataId getLeverImageId();

	/**
	 * @return lever animation
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.LEVER_ANIMATION_ID_NULLABLE)
	BCcDataId getLeverAnimationId();

	/**
	 * @return lever start delay
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_BOX_ENTITY.START_DELAY_NULLABLE)
	Integer getLeverStartDelay();

}
