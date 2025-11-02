package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineGameResultDataOTO}
 * </p>
 * <p>
 * Description: The slot machine game result data OTO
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
 * @date 10. 8. 2017 15:05:36
 */
@PlTO
public interface BCiSlotMachineGameResultDataOTO extends BCiOutputDataObject {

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
	 * <code>false</code>
	 */
	BCcDataId getLotteryDrawId();

	/**
	 * @return first drum result
	 */
	Integer getFirstDrumResult();

	/**
	 * @return second rum result
	 */
	Integer getSecondDrumResult();

	/**
	 * @return third drum result
	 */
	Integer getThirdDrumResult();

}
