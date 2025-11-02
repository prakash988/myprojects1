package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSpinningWheelDataOTO}
 * </p>
 * <p>
 * Description: Spinning wheel data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2024 11:55
 */
@PlTO
public interface BCiSpinningWheelDataOTO extends BCiOutputDataObject {

	/**
	 * @return current points
	 */
	Integer getAvailableCoinCount();

	/**
	 * @return available free game count
	 */
	Integer getAvailableExtraCoinsCount();

	/**
	 * @return won prize category image id
	 */
	BCcDataId getWonPrizeCategoryImageId();

	/* Permissions */

	/**
	 * Indicates whether the spinning wheel can be played or not
	 *
	 * @return permission level for the spinning wheel play
	 */
	BCnPermissionLevel getSpinningWheelPlayPermissionLevel();

	/**
	 * Indicates whether the free spinning wheel can be played or not
	 *
	 * @return permission level for the free spinning wheel play
	 */
	BCnPermissionLevel getSpinningWheelExtraPlayPermissionLevel();

}
