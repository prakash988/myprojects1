package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnSlotMachineImageFieldType}
 * </p>
 * <p>
 * Description: Slot machine image field type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2017 14:24
 */
@PlEnum(generateConstants = true)
public enum BCnSlotMachineImageFieldType {
	WINNING_SLOT_MACHINE(95, 25),
	START_BUTTON(128, 54),
	EXTRA_START_BUTTON(128, 54),
	STOP_BUTTON(128, 54),
	SLOT_MACHINE_IMAGE(65, 85),
	SLOT_MACHINE_PANEL(695, 600),
	SLOT_MACHINE_BOX(316, 150),
	LEVER(35, 150),
	PUZZLE(105, 65),
	OVERVIEW_BACKGROUND(505, 400),
	PRIZE_OVERVIEW_BACKGROUND(695, 400),
	PRIZE(260, 189),
	PRIZE_CATEGORY_ICON(null, null);

	private final Integer width;
	private final Integer height;

	BCnSlotMachineImageFieldType(Integer aWidth, Integer aHeight) {
		height = aHeight;
		width = aWidth;
	}

	/**
	 * @return height
	 */
	public Integer getHeight() {
		return height;
	}

	/**
	 * @return width
	 */
	public Integer getWidth() {
		return width;
	}

}
