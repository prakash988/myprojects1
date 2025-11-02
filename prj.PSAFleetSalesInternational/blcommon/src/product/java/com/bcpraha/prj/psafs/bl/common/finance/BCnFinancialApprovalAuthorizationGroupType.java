package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalAuthorizationGroupType}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Group Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 15.11.2022 11:36
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalAuthorizationGroupType implements BCiPersistentItem<String> {

	/* @formatter:off */
	USER_ROLE_DEPENDENT_GROUP("R", "User role dependent group"),
	FINANCIAL_APPROVAL_CREATOR("C", "Financial approval creator"),
	HISTORICAL("H", "Historical");
	/* @formatter:on */

	private final String itemCode;
	private final String text;

	BCnFinancialApprovalAuthorizationGroupType(String aItemCode, String aText) {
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
	public static BCnFinancialApprovalAuthorizationGroupType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalAuthorizationGroupType.values(), aItemCode);
	}
}