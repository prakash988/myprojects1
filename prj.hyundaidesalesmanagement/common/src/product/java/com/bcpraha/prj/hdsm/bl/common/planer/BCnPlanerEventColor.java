package com.bcpraha.prj.hdsm.bl.common.planer;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;


/**
 * <p>
 * Title: {@link BCnPlanerEventTyp}
 * </p>
 * <p>
 * Description: LW-planer event color
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/12/2019 1:41 PM
 */
@PlEnum(generateConstants = true)
public enum BCnPlanerEventColor implements BCiEnumItem {

	/* @formatter:off */
	DARK_RED("DARK_RED", 10),
	LIGHT_RED("LIGHT_RED", 11),
	ORANGE("ORANGE", 20),
	GREY("GREY", 30),
	DARK_GREEN("DARK_GREEN", 40),
	LIGHT_GREEN("LIGHT_GREEN", 41),
	WHITE("WHITE", 50);
	/* @formatter:on */

	/**
	 * Color text name
	 */
	private final String colorText;

	/**
	 * Priority of color
	 */
	private final Integer priority;

	BCnPlanerEventColor(final String aColor, final Integer aPriority) {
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
	 * @param aColorText text representation of the color
	 * @return enumeration with the given color text
	 */
	public static BCnPlanerEventColor getPlanerEventColor(final String aColorText) {
		for (BCnPlanerEventColor eventColor : values()) {
			if (eventColor.colorText.equals(aColorText)) {
				return eventColor;
			}
		}
		return null;
	}

	/**
	 * @return values of the enumeration
	 */
	public static BCnPlanerEventColor[] getSortedEventColor() {
		return values();
	}

}
