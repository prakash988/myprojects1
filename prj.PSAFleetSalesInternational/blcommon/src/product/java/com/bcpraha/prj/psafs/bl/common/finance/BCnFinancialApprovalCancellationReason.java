package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalCancellationReason}
 * </p>
 * <p>
 * Description: Finance approval cancellation reason
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 12.03.2024 21:00
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalCancellationReason implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	USER("U", "User", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALCANCELLATIONREASON_USER),
	PROTOCOL_CHANGES("P", "Protocol changes", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALCANCELLATIONREASON_PROTOCOL),
	PROTOCOL_REQUEST_CHANGES("R", "Protocol request changes", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALCANCELLATIONREASON_PROTOCOLREQU);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnFinancialApprovalCancellationReason(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnFinancialApprovalCancellationReason findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalCancellationReason.values(), aItemCode);
	}
}