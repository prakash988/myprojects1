package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelPrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelPrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelPrizeSelectionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.BCiSpinningWheelViewOTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelFacade}
 * </p>
 * <p>
 * Description:  Spinning wheel facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.07.2024 15:03
 */
@Validated
public interface BCiSpinningWheelFacade {

	/**
	 * Gets spinning wheel url
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return spinning wheel url
	 */
	String getSpinningWheelUrl(@NotNull BCcDataId aCompetitionId);

	/**
	 * Gets spinning wheel view
	 *
	 * @param aCompetitionId The identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @return spinning wheel view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelViewOTO getSpinningWheelView(@NotNull BCcDataId aCompetitionId, BCcDataId aSalesmanId);

	/**
	 * Gets spinning wheel data
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @return spinning wheel data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelDataOTO getSpinningWheelData(@NotNull BCcDataId aLotterySaleEvaluationGroupId, @NotNull BCcDataId aLotteryPeriodId);

	/**
	 * Spins wheel
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aUseExtraCoins Indicates whether the extra coins are used
	 * @return the result of the slot machine game
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelGameResultOTO playSpinningWheel(
			@NotNull BCcDataId aLotterySaleEvaluationGroupId,
			@NotNull BCcDataId aLotteryPeriodId,
			boolean aUseExtraCoins);

	/**
	 * Gets prize selection data
	 *
	 * @param aLotteryDrawId Identifier of the lottery draw
	 * @return spinning wheel prize selection data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPrizeSelectionDataOTO getPrizeSelectionData(@NotNull BCcDataId aLotteryDrawId);

	/**
	 * Gets spinning wheel prize parameter data OTO
	 *
	 * @param aLotteryDrawId Identifier of the lottery draw
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @return spinning wheel prize parameter data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPrizeParameterDataOTO getPrizeParameterData(
			@NotNull BCcDataId aLotteryDrawId,
			@NotNull BCcDataId aLotteryPrizeId);

	/**
	 * Selects spinning wheel prize
	 *
	 * @param aSpinningWheelPrizeSelectionITO spinning wheel prize selection data
	 */
	void selectSpinningWheelPrize(@NotNull @Valid @ValidTO BCiSpinningWheelPrizeSelectionITO aSpinningWheelPrizeSelectionITO);

}
