package com.bcpraha.prj.hdsm.bl.common.retailforecast;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;

/**
 * <p>
 * Title: {@link BCnPortletGraphCheckmark}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.11.2020 14:09
 */
public enum BCnPortletGraphCheckmark implements BCiPersistentItem<String> {

	NONE("", "N", 10),
	SINGLE("", "S", 20),
	DOUBLE("", "D", 30);

	private final String text;
	private final String itemCode;
	private final int sortIndex;

	BCnPortletGraphCheckmark(final String aText, final String aItemCode, final int aSortIndex) {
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
	public String getName() {
		return name();
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnPortletGraphCheckmark findItem(String aItemCode) {
		for (BCnPortletGraphCheckmark evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}
}

