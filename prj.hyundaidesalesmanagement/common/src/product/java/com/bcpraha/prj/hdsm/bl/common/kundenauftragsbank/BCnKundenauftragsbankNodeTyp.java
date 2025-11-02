package com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;

/**
 * <p>
 * Title: {@link BCnKundenauftragsbankNodeTyp}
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
 * @author vaclav.pustejovsky
 * @date 27.10.2022 8:47
 */
@PlEnum(generateConstants = true)
public enum BCnKundenauftragsbankNodeTyp implements BCiPersistentItem<String>, BCiSortedEnumItem {
	/* @formatter:off */
	GESAMT("Gesamt", "G", 10),
	REGION("Region", "R", 20),
	DISTRIKT("Distrikt", "D", 30),
	HAENDLER("Händler", "H", 40),
	GROUP_MODEL("GroupModel", "K", 50),
	MODEL("Auto", "M", 60);


	/* @formatter:on */

	private final String text;
	private final String itemCode;
	private final int sortIndex;

	BCnKundenauftragsbankNodeTyp(final String aText, final String aItemCode, final int aSortIndex) {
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
	public static BCnKundenauftragsbankNodeTyp findItem(String aItemCode) {
		for (BCnKundenauftragsbankNodeTyp evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}
}
