package com.bcpraha.prj.psafs.bl.common.extsys.c1st;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnC1stCustomerType}
 * </p>
 * <p>
 * Description: Customer type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.01.2021 17:13
 */
public enum BCnC1stCustomerType implements BCiPersistentItem<String> {

	B2B("B2B", "B2B"),
	B2C("B2C", "B2C");

	private final String itemCode;
	private final String text;

	BCnC1stCustomerType(String aItemCode, String aText) {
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
	public static BCnC1stCustomerType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnC1stCustomerType.values(), aItemCode);
	}

}
