package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerType}
 * </p>
 * <p>
 * Description: Customer type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 20:24:06
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	CUSTOMER("C", "Customer", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERTYPE_CUSTOMER, true),
	PROSPECTIVE_CUSTOMER("P", "Prospective customer", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERTYPE_PROSPECTIVECUSTOMER, false),
	FORMER_CUSTOMER("F", "Former customer", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERTYPE_FORMERCUSTOMER, true),
	FORMER_PROSPECTIVE_CUSTOMER(
			"E",
			"Former prospective customer",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERTYPE_FORMERPROSPECTIVECUSTOMER,
			false);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean isCustomer;

	BCnCustomerType(String aItemCode, String aText, BCiResourceKey aLocalizationKey, boolean aIsCustomer) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		isCustomer = aIsCustomer;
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
	 * @return true, in case of customer; false in case of prospect
	 */
	public boolean isCustomer() {
		return isCustomer;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCustomerType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerType.values(), aItemCode);
	}

}
