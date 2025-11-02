package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachineInfoLayoutDefinitionDataITO}
 * </p>
 * <p>
 * Description: Slot machine info layout definition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2017 12:42
 */
@PlTO
public interface BCiSlotMachineInfoLayoutDefinitionDataITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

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
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_ID_NULLABLE)
	BCcDataId getWinningSlotMachineImageId();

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
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	BCcDataId getStartButtonEnabledImageId();

	/**
	 * @return start button disabled image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	BCcDataId getStartButtonDisabledImageId();

	/**
	 * @return start button pressed image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	BCcDataId getStartButtonPressedImageId();

	/**
	 * @return extra start button enabled image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_NULLABLE)
	BCcDataId getExtraStartButtonEnabledImageId();

	/**
	 * @return extra start button disabled image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_NULLABLE)
	BCcDataId getExtraStartButtonDisabledImageId();

	/**
	 * @return extra start button pressed image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_NULLABLE)
	BCcDataId getExtraStartButtonPressedImageId();

	/**
	 * @return stop button enabled image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.STOP_BUTTON_ID_NULLABLE)
	BCcDataId getStopButtonEnabledImageId();

	/**
	 * @return stop button disabled image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.STOP_BUTTON_ID_NULLABLE)
	BCcDataId getStopButtonDisabledImageId();

	/**
	 * @return stop button pressed image
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.STOP_BUTTON_ID_NULLABLE)
	BCcDataId getStopButtonPressedImageId();

}
