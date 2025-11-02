package com.bcpraha.prj.hdsm.bl.common.retailforecast;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;

/**
 * <p>
 * Title: {@link BCnForecastWertNodeTyp}
 * </p>
 * <p>
 * Description: BCnForecastWertTyp
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/12/2020 8:14 AM
 */
@PlEnum(generateConstants = true)
public enum BCnForecastWertNodeTyp implements BCiPersistentItem<String>, BCiSortedEnumItem {
	/* @formatter:off */
	GESAMT("Gesamt", "G", 10),
	REGION("Region", "R", 20),
	DISTRIKT("Distrikt", "D", 30),
	HAENDLER("Händler", "H", 40),
	VERTRIEB_KANAL("Vertrieb kanal", "VK", 50);
	/* @formatter:on */

	private final String text;
	private final String itemCode;
	private final int sortIndex;

	BCnForecastWertNodeTyp(final String aText, final String aItemCode, final int aSortIndex) {
		this.text = aText;
		this.itemCode = aItemCode;
		this.sortIndex = aSortIndex;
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
	public int getSortIndex() {
		return sortIndex;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnForecastWertNodeTyp findItem(String aItemCode) {
		for (BCnForecastWertNodeTyp evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}
}
