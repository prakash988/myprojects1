package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCustomerAccountType}
 * </p>
 * <p>
 * Description: Customer account type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomáš Zvara
 * @date 17. 5. 2018 13:02
 */
public enum BCnCustomerAccountType implements BCiPersistentItem<String> {

	LEASER("1", "Leaser"),
	NON_LEASER("2", "Non Leaser");

	private final String itemCode;
	private final String text;

	BCnCustomerAccountType(String aItemCode, String aText) {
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
	public static BCnCustomerAccountType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerAccountType.values(), aItemCode);
	}
}
