package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnTrophyConditionMode}
 * </p>
 * <p>
 * Description: Condition types of trophy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 9:03 AM
 */
public enum BCnTrophyConditionMode implements BCiPersistentItem<String> {

	AND("A", "AND"),
	OR("O", "OR");

	private final String itemCode;
	private final String text;

	BCnTrophyConditionMode(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return Registration type by code
	 */
	public static BCnTrophyConditionMode findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTrophyConditionMode.values(), aItemCode);
	}
}
