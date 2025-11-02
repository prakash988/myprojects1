package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerSelectionType}
 * </p>
 * <p>
 * Description: Customer selection type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 11.8.2014 14:14:06
 * @version $Rev: 243 $
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerSelectionType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	CUSTOMER("C", "Customer", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERSELECTIONTYPE_CUSTOMER, false, false), 
	CUSTOMER_WITH_MAIN_CUSTOMER_PERSON("CMCP", "Customer with main customer person", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERSELECTIONTYPE_CUSTOMERWITHMAINCUSTOME, true, false), 
	CUSTOMER_WITH_ALL_CUSTOMER_PERSONS("CACP", "Customer with all customer persons", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERSELECTIONTYPE_CUSTOMERWITHALLCUSTOMER, true, false), 
	CUSTOMER_PERSON("CP", "Customer person", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERSELECTIONTYPE_CUSTOMERPERSON, true, true); 
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean isPreferredCustomerPersonAddress;
	private final boolean isPreferredCustomerPersonInterest;

	BCnCustomerSelectionType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			boolean aIsPreferredCustomerPersonAddress,
			boolean aIsPreferredCustomerPersonInterest) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		isPreferredCustomerPersonAddress = aIsPreferredCustomerPersonAddress;
		isPreferredCustomerPersonInterest = aIsPreferredCustomerPersonInterest;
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
	 * @return the isPreferredCustomerPersonAddress
	 */
	public boolean isPreferredCustomerPersonAddress() {
		return isPreferredCustomerPersonAddress;
	}

	/**
	 * @return the isPreferredCustomerPersonInterest
	 */
	public boolean isPreferredCustomerPersonInterest() {
		return isPreferredCustomerPersonInterest;
	}

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCustomerSelectionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerSelectionType.values(), aItemCode);
	}

}
