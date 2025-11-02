package com.bcpraha.prj.sdbp.bl.common.planning.monetary;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnPromoteActionSectionType}
 * </p>
 * <p>
 * Description: Promote action section type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2020 16:35
 */
public enum BCnPromoteActionSectionType implements BCiPersistentItem<String> {

	BUDGET("B", "Budget"),
	TOC("T", "TOC");

	private final String itemCode;
	private final String text;

	BCnPromoteActionSectionType(
			String aItemCode,
			String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnPromoteActionSectionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPromoteActionSectionType.values(), aItemCode);
	}
}