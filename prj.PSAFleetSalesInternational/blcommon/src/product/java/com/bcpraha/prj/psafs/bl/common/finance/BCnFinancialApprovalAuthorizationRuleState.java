package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalAuthorizationRuleState}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule State
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.08.2022 17:02
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalAuthorizationRuleState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	ACTIVE("A", "Active", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALAUTHORIZATIONRULESTATE_ACTIVE),
	INACTIVE("I", "Inactive", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALAUTHORIZATIONRULESTATE_INACTI);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnFinancialApprovalAuthorizationRuleState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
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
	public static BCnFinancialApprovalAuthorizationRuleState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalAuthorizationRuleState.values(), aItemCode);
	}
}