package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalState}
 * </p>
 * <p>
 * Description: Finance approval state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.05.2022 12:48
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	IN_PROCESS("P", "In process", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALSTATE_INPROCESS, true, false),
	RUNNING("R", "Running", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALSTATE_RUNNING, true, false),
	CANCELED("C", "Canceled", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALSTATE_CANCELED, false, false),
	APPROVED("A", "Approved", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALSTATE_APPROVED, false, true),
	REJECTED("E", "Rejected", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALSTATE_REJECTED, false, false),
	WON("W", "Won", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALSTATE_WON, false, true),
	LOST("L", "Lost", BCrgPSAFSBundle.FINANCE_ENUM_FINANCEAPPROVALSTATE_LOST, false, true);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean open;
	private final boolean approved;

	BCnFinancialApprovalState(String aItemCode, String aText, BCiResourceKey aLocalizationKey, boolean aOpen, boolean aApproved) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		open = aOpen;
		approved = aApproved;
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
	 * @return is open
	 */
	public boolean isOpen() {
		return open;
	}

	/**
	 * @return is approved
	 */
	public boolean isApproved() {
		return approved;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalState.values(), aItemCode);
	}
}