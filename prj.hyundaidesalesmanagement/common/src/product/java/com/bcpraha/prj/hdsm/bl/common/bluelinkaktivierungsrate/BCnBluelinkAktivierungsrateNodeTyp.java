package com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;

/**
 * <p>
 * Title: {@link BCnBluelinkAktivierungsrateNodeTyp}
 * </p>
 * <p>
 * Description: kunden auftrag bank node type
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
public enum BCnBluelinkAktivierungsrateNodeTyp implements BCiPersistentItem<String>, BCiSortedEnumItem {
	/* @formatter:off */
	GESAMT("Haen", "G", 10),
	REGION("Region", "R", 20),
	DISTRIKT("Distrikt", "D", 30),
	HAENDLER("Händler", "H", 40);


	/* @formatter:on */

	private final String text;
	private final String itemCode;
	private final int sortIndex;

	BCnBluelinkAktivierungsrateNodeTyp(final String aText, final String aItemCode, final int aSortIndex) {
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
	public static BCnBluelinkAktivierungsrateNodeTyp findItem(String aItemCode) {
		for (BCnBluelinkAktivierungsrateNodeTyp evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}
}
