package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerPersonField}
 * </p>
 * <p>
 * Description: Definition of customer fields
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 23. 1. 2014 14:05:58
 */
public enum BCnCustomerPersonField implements BCiLocalizedEnumItem {
	SALUTATION("SALUTATION", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERPERSONFIELD_SALUTATION),
	FIRST_NAME("FIRST_NAME", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERPERSONFIELD_FIRSTNAME),
	LAST_NAME("LAST_NAME", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERPERSONFIELD_LASTNAME),
	STREET("STREET", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERPERSONFIELD_STREET),
	STREET_NUMBER("STREET_NUMBER", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERPERSONFIELD_STREETNUMBER),
	CITY("CITY", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERPERSONFIELD_CITY),
	ZIP("ZIP", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERPERSONFIELD_ZIP),
	BUSINESS_PHONE("BUSINESS_PHONE", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERPERSONFIELD_BUSINESSPHONE),
	EMAIL("EMAIL", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERPERSONFIELD_EMAIL);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerPersonField(String aText, BCiResourceKey aLocalizationKey) {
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

}
