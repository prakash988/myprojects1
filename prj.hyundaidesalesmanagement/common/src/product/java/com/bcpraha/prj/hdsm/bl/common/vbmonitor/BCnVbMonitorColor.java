package com.bcpraha.prj.hdsm.bl.common.vbmonitor;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnVbMonitorColor}
 * </p>
 * <p>
 * Description: VB Monitor colors
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/15/2019 3:40 PM
 */
@PlEnum(generateConstants = true)
public enum BCnVbMonitorColor  implements BCiEnumItem {

	/* @formatter:off */
	BLUE("BLUE", 1),
	ORANGE("ORANGE", 2);

	/* @formatter:on */

	/**
	 * Color text name
	 */
	private final String colorText;

	/**
	 * Priority of color
	 */
	private final Integer priority;

	BCnVbMonitorColor(final String aColor, final Integer aPriority) {
		this.colorText = aColor;
		this.priority = aPriority;
	}

	@Override
	public String getText() {
		return colorText;
	}

	@Override
	public String getName() {
		return colorText;
	}

	/**
	 * @return text representation of the color
	 */
	public String getColorText() {
		return this.colorText;
	}

	/**
	 * @return Priority of color - use summary tab create union of another sub tab.
	 */
	public Integer getPriority() {
		return this.priority;
	}

	/**
	 * Get color by name
	 *
	 * @param aName text representation of the color
	 * @return enumeration with the given color text
	 */
	public static BCnVbMonitorColor getColorByName(final String aName) {
		for (BCnVbMonitorColor vfwEventColor : values()) {
			if (vfwEventColor.colorText.equals(aName)) {
				return vfwEventColor;
			}
		}
		return null;
	}

	/**
	 * @return values of the enumeration
	 */
	public static BCnVbMonitorColor[] getSortedEventColor() {
		return values();
	}
}
