package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalDocumentOriginType}
 * </p>
 * <p>
 * Description: Financial Approval Document Origin Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.02.2023 11:00
 */
public enum BCnFinancialApprovalDocumentOriginType implements BCiPersistentItem<String> {

	/* @formatter:off */
	USER("U", "User"),
	PROFITABILITY_STUDY("P", "Profitability study");
	/* @formatter:on */

	private final String itemCode;
	private final String text;

	BCnFinancialApprovalDocumentOriginType(String aItemCode, String aText) {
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
	public static BCnFinancialApprovalDocumentOriginType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalDocumentOriginType.values(), aItemCode);
	}
}