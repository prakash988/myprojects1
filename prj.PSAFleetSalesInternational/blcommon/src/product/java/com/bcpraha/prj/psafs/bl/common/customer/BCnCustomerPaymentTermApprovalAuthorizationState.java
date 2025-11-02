package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerPaymentTermApprovalAuthorizationState}
 * </p>
 * <p>
 * Description: Customer payment term approval authorization state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.04.2023 11:10
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerPaymentTermApprovalAuthorizationState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	NONE("N", "None", BCrgPSAFSBundle.FINANCE_ENUM_CUSTOMERPAYMENTAPPROVALAUTHORIZATIONSTATE_NONE),
	PENDING("P", "Pending", BCrgPSAFSBundle.FINANCE_ENUM_CUSTOMERPAYMENTAPPROVALAUTHORIZATIONSTATE_PEND),
	EXPIRED("E", "Expired", BCrgPSAFSBundle.FINANCE_ENUM_CUSTOMERPAYMENTAPPROVALAUTHORIZATIONSTATE_EXPI),
	ACCEPTED("A", "Accepted", BCrgPSAFSBundle.FINANCE_ENUM_CUSTOMERPAYMENTAPPROVALAUTHORIZATIONSTATE_ACCE),
	REFUSED("R", "Refused", BCrgPSAFSBundle.FINANCE_ENUM_CUSTOMERPAYMENTAPPROVALAUTHORIZATIONSTATE_REFU);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerPaymentTermApprovalAuthorizationState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerPaymentTermApprovalAuthorizationState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerPaymentTermApprovalAuthorizationState.values(), aItemCode);
	}

}