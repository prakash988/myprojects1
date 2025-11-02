package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalBuybackType}
 * </p>
 * <p>
 * Description: financial approval buyback type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.06.2022 15:02
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalBuybackType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	NONE("N", "None", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALBUYBACKTYPE_NONE),
	BRAND("B", "Brand", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALBUYBACKTYPE_BRAND),
	NETWORK("E", "Network", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALBUYBACKTYPE_NETWORK);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnFinancialApprovalBuybackType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnFinancialApprovalBuybackType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalBuybackType.values(), aItemCode);
	}
}