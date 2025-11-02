package com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalActionType}
 * </p>
 * <p>
 * Description: External action type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.05.2020 13:48
 */
public enum BCnExternalActionType implements BCiPersistentItem<String> {

	INCENTIVE_ACTION("I", "Incentive action"),
	BANK_ACTION("B", "Bank action");

	private final String itemCode;
	private final String text;

	BCnExternalActionType(String aItemCode, String aText) {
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
	 * @return type by item code
	 */
	public static BCnExternalActionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalActionType.values(), aItemCode);
	}

}
