package com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnExternalApplicationState}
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
public enum BCnExternalApplicationState implements BCiPersistentItem<String> {

	NEW("N", "New"),
	VALID("G", "Valid"),
	BOOKED("B", "Booked"),
	EXPORTED("E", "Exported"),
	DECLINED("A", "Declined"),
	DELETED("L", "Deleted");

	private final String itemCode;
	private final String text;

	BCnExternalApplicationState(String aItemCode, String aText) {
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
	public static BCnExternalApplicationState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalApplicationState.values(), aItemCode);
	}

}
