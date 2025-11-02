package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerField}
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
public enum BCnCustomerField implements BCiLocalizedEnumItem {
	CUSTOMER_NATIONAL_IDENT("customer national ident", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_CUSTOMERNATIONALIDENT),
	CUSTOMER_LEGAL_NAME("CUSTOMER_LEGAL_NAME", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_CUSTOMELEGALNAME),
	CUSTOMER_COMMERCIAL_NAME("CUSTOMER_COMMERCIAL_NAME", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_CUSTOMERCOMMERCIALNAME),
	CUSTOMER_BUSINESS_TYPE("CUSTOMER_BUSINESS_TYPE", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_CUSTOMERBUSINESSTYPE),
	STREET("STREET", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_STREET),
	STREET_NUMBER("STREET_NUMBER", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_STREETNUMBER),
	CITY("CITY", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_CITY),
	ZIP("ZIP", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_ZIP),
	COUNTRY("COUNTRY", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_COUNTRY),
	PHONE("PHONE", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_PHONE),
	EMAIL("EMAIL", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_EMAIL),
	WWW("WWW", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_WWW),
	CUSTOMER_ORIGIN("CUSTOMER_ORIGIN", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_CUSTOMERORIGIN),
	CUSTOMER_BRANCH("CUSTOMER_BRANCH", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_CUSTOMERBRANCH),
	CUSTOMER_CATEGORY("CUSTOMER_CATEGORY", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_CUSTOMERCATEGORY),
	CUSTOMER_TRAFFIC_LIGHT("CUSTOMER_TRAFFIC_LIGHT", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_CUSTOMERTRAFFICLIGHT),
	EMPLOYEE_COUNT("EMPLOYEE_COUNT", BCrgPSAFSBundle.ENUM_CUSTOMER_CUSTOMERFIELD_EMPLOYEECOUNT);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerField(String aText, BCiResourceKey aLocalizationKey) {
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
