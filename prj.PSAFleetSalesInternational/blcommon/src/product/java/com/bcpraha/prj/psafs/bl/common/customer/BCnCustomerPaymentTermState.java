package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerPaymentTermState}
 * </p>
 * <p>
 * Description: customer payment term state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.03.2023 11:44
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerPaymentTermState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	IN_PROCESS("P", "In process", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMSTATE_INPROCESS, false),
	RUNNING("R", "Running", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMSTATE_RUNNING, false),
	HOLD("H","On hold",BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMSTATE_HOLD,false),
	RELEASED("L", "Released", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMSTATE_RELEASED, true),
	ACTIVE("A", "Active", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMSTATE_ACTIVE, true),
	EXPIRED("E", "Expired", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMSTATE_EXPIRED, true),
	CANCELED("C", "Canceled", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMSTATE_CANCELED, false),
	REFUSED("F", "Rejected", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPAYMENTTERMSTATE_REFUSED, false);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean isReleased;

	BCnCustomerPaymentTermState(String aItemCode, String aText, BCiResourceKey aLocalizationKey, boolean aIsReleased) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		isReleased = aIsReleased;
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

	/**
	 * @return is released
	 */
	public boolean isReleased() {
		return isReleased;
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
	public static BCnCustomerPaymentTermState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerPaymentTermState.values(), aItemCode);
	}
}