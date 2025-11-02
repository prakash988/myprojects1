package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachineInfoLayoutDefinitionDataOTO}
 * </p>
 * <p>
 * Description: Slot machine info layout definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.09.2017 17:17
 */
@PlTO
public interface BCiSlotMachineInfoLayoutDefinitionDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

	/* Slot machine info */

	/**
	 * @return current prize label
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_LABEL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_LABEL_LENGTH)
	String getCurrentPrizeLabel();

	/**
	 * @return current prize text
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_TEXT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_TEXT_LENGTH)
	String getCurrentPrizeText();

	/**
	 * @return winning slot machine image label
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_LABEL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_LABEL_LENGTH)
	String getWinningSlotMachineImageLabel();

	/**
	 * @return winning slot machine image
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getWinningSlotMachineImage();

	/**
	 * @return coins per attempt label
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.COINS_PER_ATTEMPT_LABEL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.COINS_PER_ATTEMPT_LABEL_LENGTH)
	String getCoinsPerAttemptLabel();

	/**
	 * @return available coins label
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_COINS_LABEL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_COINS_LABEL_LENGTH)
	String getAvailableCoinsLabel();

	/**
	 * @return available extra coins label;
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_EXTRA_COINS_LABEL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_EXTRA_COINS_LABEL_LENGTH)
	String getAvailableExtraCoinsLabel();

	/* Buttons */

	/**
	 * @return start button enabled image
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getStartButtonEnabledImage();

	/**
	 * @return start button disabled image
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getStartButtonDisabledImage();

	/**
	 * @return start button pressed image
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getStartButtonPressedImage();

	/**
	 * @return extra start button enabled image
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getExtraStartButtonEnabledImage();

	/**
	 * @return extra start button disabled image
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getExtraStartButtonDisabledImage();

	/**
	 * @return extra start button pressed image
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getExtraStartButtonPressedImage();

	/**
	 * @return stop button enabled image
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.STOP_BUTTON_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getStopButtonEnabledImage();

	/**
	 * @return stop button disabled image
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.STOP_BUTTON_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getStopButtonDisabledImage();

	/**
	 * @return stop button pressed image
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.STOP_BUTTON_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getStopButtonPressedImage();

	/* Activity permissions */

	/**
	 * Indicates whether "slot machine info layout definition" can be modified or not
	 *
	 * @return permission level for the "slot machine info layout definition modification
	 */
	BCnPermissionLevel getSlotMachineInfoLayoutDefinitionDataModificationPermissionLevel();

}
