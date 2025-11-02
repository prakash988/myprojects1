package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerPaymentTermApprovalState}
 * </p>
 * <p>
 * Description: Customer payment term approval state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.04.2023 9:22
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerPaymentTermApprovalState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	RUNNING(
			"R",
			"Running",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMAPPROVALSTATE_RUNNING),
	ACCEPTED(
			"A",
			"Accepted",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMAPPROVALSTATE_ACCEPTED),
	REFUSED(
			"E",
			"Refused",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMAPPROVALSTATE_REFUSED),
	CANCELLED(
			"C",
			"Cancelled",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMAPPROVALSTATE_CANCELLED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerPaymentTermApprovalState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCustomerPaymentTermApprovalState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerPaymentTermApprovalState.values(), aItemCode);
	}

}