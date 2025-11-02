package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerPerformanceCustomerType}
 * </p>
 * <p>
 * Description: Customer performance customer type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16. 11. 2016 15:44:57
 * @version $Rev$
 */
@PlEnum
public enum BCnCustomerPerformanceCustomerType implements BCiLocalizedEnumItem {

	/* @formatter:off */
	ALL("Mandant", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPERFORMANCECUSTOMERTYPE_ALL, null),
	NEW("Mandant", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPERFORMANCECUSTOMERTYPE_NEW, true),
	ACTUAL("Mandant", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPERFORMANCECUSTOMERTYPE_ACTUAL, false);
	
	/* @formatter:on */
	private final String text;
	private final BCiResourceKey localizationKey;
	private final Boolean isNewCustomer;

	BCnCustomerPerformanceCustomerType(String aText, BCiResourceKey aLocalizationKey, Boolean aIsNewCustomer) {
		text = aText;
		localizationKey = aLocalizationKey;
		isNewCustomer = aIsNewCustomer;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	/**
	 * @return the isNewCustomer
	 */
	public Boolean getIsNewCustomer() {
		return isNewCustomer;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}
}
