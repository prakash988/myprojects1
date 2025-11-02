package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineViewOTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineFacade}
 * </p>
 * <p>
 * Description: Slot machine facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 2. 8. 2017 10:17:26
 */
@Validated
public interface BCiSlotMachineFacade {

	/**
	 * Gets slot machine url
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return slot machine url
	 */
	String getSlotMachineUrl(@NotNull BCcDataId aCompetitionId);

	/**
	 * Gets slot machine view
	 *
	 * @param aCompetitionId The identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @return slot machine view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineViewOTO getSlotMachineView(@NotNull BCcDataId aCompetitionId, BCcDataId aSalesmanId);

	/**
	 * Gets slot machine data
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @return slot machine data OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeDataOTO getSlotMachinePrizeData(
			@NotNull BCcDataId aLotterySaleEvaluationGroupId,
			@NotNull BCcDataId aLotteryPeriodId);

	/**
	 * Shuffles slot machine
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aUseExtraCoins Indicates whether the extra coins are used
	 * @return the result of the slot machine game
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineGameResultOTO playSlotMachine(
			@NotNull BCcDataId aLotterySaleEvaluationGroupId,
			@NotNull BCcDataId aLotteryPeriodId,
			boolean aUseExtraCoins);

	/**
	 * Gets prize selection data
	 *
	 * @param aLotteryDrawId Identifier of the lottery draw
	 * @return slot machine prize selection data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeSelectionDataOTO getPrizeSelectionData(@NotNull BCcDataId aLotteryDrawId);

	/**
	 * Gets slot machine prize parameter data OTO
	 *
	 * @param aLotteryDrawId Identifier of the lottery draw
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @return slot machine prize parameter data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeParameterDataOTO getPrizeParameterData(
			@NotNull BCcDataId aLotteryDrawId,
			@NotNull BCcDataId aLotteryPrizeId);

	/**
	 * Selects slot machine prize
	 *
	 * @param aSlotMachinePrizeSelectionITO slot machine prize selection data
	 */
	void selectSlotMachinePrize(@NotNull @Valid @ValidTO BCiSlotMachinePrizeSelectionITO aSlotMachinePrizeSelectionITO);

}
