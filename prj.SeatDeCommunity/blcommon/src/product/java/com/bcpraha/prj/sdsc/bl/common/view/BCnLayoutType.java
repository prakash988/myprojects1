package com.bcpraha.prj.sdsc.bl.common.view;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnLayoutType}
 * </p>
 * <p>
 * Description: Layout type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.11.2018 16:14
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnLayoutType {
	SMALL("SM", 576, 1, 3),
	MEDIUM("ME", 768, 2, 6),
	LARGE("LA", 992, 3, 9),
	EXTRA_LARGE("EL", 1200, 4, 12);

	private final String layoutCode;
	private final int width;
	private final int layoutType;
	private final int columnCount;

	BCnLayoutType(String aLayoutCode, int aWidth, int aLayoutType, int aColumnCount) {
		layoutCode = aLayoutCode;
		width = aWidth;
		layoutType = aLayoutType;
		columnCount = aColumnCount;
	}

	/**
	 * @return width of the corresponding layout
	 */
	public int getWidth() {
		return width;
	}

	/**
	 * @return code for the corresponding layout
	 */
	public String getLayoutCode() {
		return layoutCode;
	}

	/**
	 * @return layout identifier
	 */
	public int getLayoutType() {
		return layoutType;
	}

	/**
	 * Gets columnCount
	 *
	 * @return columnCount
	 */
	public int getColumnCount() {
		return columnCount;
	}
}
