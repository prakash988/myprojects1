package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalSalesType}
 * </p>
 * <p>
 * Description: financial approval sales type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.06.2022 14:58
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalSalesType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	DIRECT("D", "direct", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALSALESTYPE_DIRECT),
	CENTRALIZED("C", "centralized", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALSALESTYPE_CENTRALIZED),
	NETWORK("N", "network", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALSALESTYPE_NETWORK),
	OWN_NETWORK("O", "ownnetwork", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALSALESTYPE_OWNNETWORK);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnFinancialApprovalSalesType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnFinancialApprovalSalesType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalSalesType.values(), aItemCode);
	}
}