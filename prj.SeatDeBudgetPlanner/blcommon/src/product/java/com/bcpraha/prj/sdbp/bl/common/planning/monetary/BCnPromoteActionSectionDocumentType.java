package com.bcpraha.prj.sdbp.bl.common.planning.monetary;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnPromoteActionSectionDocumentType}
 * </p>
 * <p>
 * Description: Promote action section document type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2020 16:47
 */
@PlEnum(generateConstants = true)
public enum BCnPromoteActionSectionDocumentType implements BCiPersistentItem<String> {

	BUDGET_PLAN("P", "Budget plan"),
	INTERNAL("I", "Internal"),
	DEALER("D", "Dealer"),
	CUSTOMER("C", "Customer");

	private final String itemCode;
	private final String text;

	BCnPromoteActionSectionDocumentType(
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
	public static BCnPromoteActionSectionDocumentType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPromoteActionSectionDocumentType.values(), aItemCode);
	}
}