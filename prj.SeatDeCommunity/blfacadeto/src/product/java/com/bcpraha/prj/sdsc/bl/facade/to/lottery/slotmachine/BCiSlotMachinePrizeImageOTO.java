package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeImageOTO}
 * </p>
 * <p>
 * Description: Slot machine prize category image OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.11.2017 15:11
 */
@PlTO
public interface BCiSlotMachinePrizeImageOTO extends BCiComponentSkinOTO {

	/**
	 * @return width
	 */
	Integer getWidth();

	/**
	 * @return height
	 */
	Integer getHeight();

}
