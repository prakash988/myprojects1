package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnSpinningWheelImageFieldType}
 * </p>
 * <p>
 * Description: Spinning wheel image field type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 16:25
 */
@PlEnum(generateConstants = true)
public enum BCnSpinningWheelImageFieldType {

	PRIZE(260, 189);

	private final Integer width;
	private final Integer height;

	BCnSpinningWheelImageFieldType(Integer aWidth, Integer aHeight) {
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
