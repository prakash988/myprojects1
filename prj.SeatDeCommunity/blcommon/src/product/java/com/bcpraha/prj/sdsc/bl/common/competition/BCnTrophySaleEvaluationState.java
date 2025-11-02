package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnTrophySaleEvaluationState}
 * </p>
 * <p>
 * Description: The trophy sale evaluation state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 18.11.2019 18:57
 */
public enum BCnTrophySaleEvaluationState implements BCiPersistentItem<String> {

	ACTIVE("A", "Active"),
	FROZEN("F", "Frozen");

	private final String itemCode;
	private final String text;

	BCnTrophySaleEvaluationState(String aItemCode, String aText) {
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
	public static BCnTrophySaleEvaluationState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTrophySaleEvaluationState.values(), aItemCode);
	}
}
