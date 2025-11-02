package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSlotMachineDataOTO}
 * </p>
 * <p>
 * Description: Slot machine data OTO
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
 * @date 2. 8. 2017 11:13:56
 */
@PlTO
public interface BCiSlotMachineDataOTO extends BCiOutputDataObject {

	/**
	 * @return current prize
	 */
	String getCurrentPrize();

	/**
	 * @return current prize image id
	 */
	BCcDataId getWinningImageId();

	/**
	 * @return required points
	 */
	Integer getCoinsPerAttempt();

	/**
	 * @return current points
	 */
	Integer getAvailableCoinCount();

	/**
	 * @return available free game count
	 */
	Integer getAvailableExtraCoinsCount();

	/* Security actions */

	/**
	 * Indicates whether the slot machine can be played or not
	 *
	 * @return permission level for the slot machine play
	 */
	BCnPermissionLevel getSlotMachinePlayPermissionLevel();

	/**
	 * Indicates whether the free slot machine can be played or not
	 *
	 * @return permission level for the free slot machine play
	 */
	BCnPermissionLevel getSlotMachineExtraPlayPermissionLevel();

}
