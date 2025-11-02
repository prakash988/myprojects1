package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalAuthorizationType}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.06.2022 8:45
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalAuthorizationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	OPINION("O", "Opinion", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALAUTHORIZATIONTYPE_OPINION),
	VALIDATION("V", "Validation", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALAUTHORIZATIONTYPE_VALIDATION);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnFinancialApprovalAuthorizationType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnFinancialApprovalAuthorizationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalAuthorizationType.values(), aItemCode);
	}
}