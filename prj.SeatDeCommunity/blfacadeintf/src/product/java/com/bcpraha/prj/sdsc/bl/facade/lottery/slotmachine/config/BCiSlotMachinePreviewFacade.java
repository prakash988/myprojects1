package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePreviewDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePreviewITO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePreviewFacade}
 * </p>
 * <p>
 * Description: Slot machine preview facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.10.2017 12:14
 */
@Validated
public interface BCiSlotMachinePreviewFacade {

	/**
	 * Gets slot machine view
	 *
	 * @param aSlotMachinePeriodId The identifier of the competition
	 * @return slot machine view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineViewOTO getSlotMachineView(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets slot machine data
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return slot machine data OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeDataOTO getSlotMachinePrizeData(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Shuffles slot machine
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @param aUseExtraCoins Indicates whether the extra coins are used
	 * @return the result of the slot machine game
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineGameResultOTO playSlotMachine(
			@NotNull BCcDataId aSlotMachinePeriodId,
			boolean aUseExtraCoins);

	/**
	 * Gets prize selection data
	 *
	 * @param aSlotMachinePreviewDrawId Identifier of the lottery draw
	 * @return slot machine prize selection data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeSelectionDataOTO getPrizeSelectionData(@NotNull BCcDataId aSlotMachinePreviewDrawId);

	/**
	 * Gets slot machine prize parameter data OTO
	 *
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @return slot machine prize parameter data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeParameterDataOTO getPrizeParameterData(
			@NotNull BCcDataId aLotteryPrizeId);

	/**
	 * Selects slot machine prize
	 *
	 * @param aSlotMachinePrizeSelectionITO slot machine prize selection data
	 */
	void selectSlotMachinePrize(@NotNull @Valid @ValidTO BCiSlotMachinePrizeSelectionITO aSlotMachinePrizeSelectionITO);

	/**
	 * Gets the data of the "slot machine preview"
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return the data of the "slot machine preview"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePreviewDataOTO getSlotMachinePreviewData(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Generates slot machine preview draw
	 *
	 * @param aSlotMachinePreviewITO preview data
	 */
	void modifySlotMachinePreview(@NotNull @Valid @ValidTO BCiSlotMachinePreviewITO aSlotMachinePreviewITO);

	/**
	 * Resets slot machine preview draws
	 *
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 */
	void deleteSlotMachinePreview(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets list of available slot machine images
	 *
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 * @return slot machine image list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineImageList(@NotNull BCcDataId aSlotMachinePeriodId);
}
