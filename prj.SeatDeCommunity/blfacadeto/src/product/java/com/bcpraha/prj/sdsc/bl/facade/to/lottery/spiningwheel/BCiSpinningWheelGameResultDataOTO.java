package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelGameResultDataOTO}
 * </p>
 * <p>
 * Description: Spinning wheel game result data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2024 12:12
 */
@PlTO
public interface BCiSpinningWheelGameResultDataOTO extends BCiOutputDataObject {

	/**
	 * Indicates whether the game was won or not
	 *
	 * @return <code>true</code> if the game was won; otherwise <code>false</code>
	 */
	boolean isWon();

	/**
	 * Identifier of the lottery draw which is connected to this game
	 *
	 * @return Identifier of the lottery draw or <code>null</code> if the {@link #isWon()} flag is
	 * 		<code>false</code>
	 */
	BCcDataId getLotteryDrawId();

	/**
	 * @return spinning wheel slice id
	 */
	BCcDataId getSpinningWheelSliceId();

	/**
	 * If isWon=true and lotteryPrizeId is null,  user has to manually select prize
	 *
	 * @return identifier of the lottery prize
	 */
	BCcDataId getLotteryPrizeId();

}
