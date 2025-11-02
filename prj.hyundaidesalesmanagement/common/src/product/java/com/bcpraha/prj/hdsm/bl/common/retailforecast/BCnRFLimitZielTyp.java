package com.bcpraha.prj.hdsm.bl.common.retailforecast;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnRFLimitZielTyp}
 * </p>
 * <p>
 * Description: BCnRFLimitZielTyp
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 15.10.2020 13:01
 */
@PlEnum(generateConstants = true)
public enum BCnRFLimitZielTyp implements BCiPersistentItem<String> {
	/* @formatter:off */
	LIMIT("Limit", "L"), // limit
	ZIEL("Ziel", "Z"); // Ziel
	/* @formatter:on */

	private final String text;
	private final String itemCode;

	BCnRFLimitZielTyp(final String aText, final String aItemCode) {
		this.text = aText;
		this.itemCode = aItemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnRFLimitZielTyp findItem(String aItemCode) {
		for (BCnRFLimitZielTyp evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}
}