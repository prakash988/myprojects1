package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineInfoPanelOTO}
 * </p>
 * <p>
 * Description: Slot machine info panel OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 9. 8. 2017 9:16:12
 * @version $Rev$
 */
@PlTO
public interface BCiSlotMachineInfoPanelOTO extends BCiOutputDataObject {

	/**
	 * @return top line
	 */
	String getTopLine();

	/**
	 * @return title
	 */
	String getTitle();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return current prize label
	 */
	String getCurrentPrizeLabel();

	/**
	 * @return current prize label
	 */
	String getWinningImageLabel();

	/**
	 * @return required coin count label
	 */
	String getCoinsPerAttemptLabel();

	/**
	 * @return current coin count label
	 */
	String getAvailableCoinCountLabel();

	/**
	 * @return available free game count
	 */
	String getAvailableExtraCoinsLabel();

	/**
	 * @return start button
	 */
	BCiButtonSkinOTO getStartButton();

	/**
	 * @return get free start button
	 */
	BCiButtonSkinOTO getExtraStartButton();

	/**
	 * @return get stop button
	 */
	BCiButtonSkinOTO getStopButton();

	/**
	 * @return info background color
	 */
	String getBackgroundColor();

}
