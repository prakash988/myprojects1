package com.bcpraha.prj.sdsc.bl.common.sale;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSaleRegistrationState}
 * </p>
 * <p>
 * Description: Sale registration state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 05.03.2020 14:30
 */
@PlEnum(generateConstants = true)
public enum BCnSaleRegistrationState implements BCiPersistentItem<String> {

	VALID("V", "Valid"),
	INVALID("I", "Invalid"),
	DELETED("D", "Deleted");

	private final String itemCode;
	private final String text;

	BCnSaleRegistrationState(String aItemCode, String aText) {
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
	public static BCnSaleRegistrationState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSaleRegistrationState.values(), aItemCode);
	}
}
