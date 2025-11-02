package com.bcpraha.prj.hdsm.bl.common.penetrationsRate;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;

/**
 * <p>
 * Title: {@link BCnPenetrationsRateColumnTyp}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 23.06.2023
 */

@PlEnum(generateConstants = true)
public enum BCnPenetrationsRateColumnTyp implements BCiPersistentItem<String>, BCiSortedEnumItem {
	/* @formatter:off */
	GESAMT("Gesamt", "G", 10),
	FINANCE("Finance", "F", 20),
	ANDERE("Andere", "A", 30),
	LEASING("Leasing", "L", 40);
	/* @formatter:on */

	private final String text;
	private final String itemCode;
	private final int sortIndex;

	BCnPenetrationsRateColumnTyp(final String aText, final String aItemCode, final int aSortIndex) {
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
	public static BCnPenetrationsRateColumnTyp findItem(String aItemCode) {
		for (BCnPenetrationsRateColumnTyp evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}
}