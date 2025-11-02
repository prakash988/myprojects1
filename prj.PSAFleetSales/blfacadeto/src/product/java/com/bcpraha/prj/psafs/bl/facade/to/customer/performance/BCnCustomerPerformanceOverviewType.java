package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerPerformanceOverviewType}
 * </p>
 * <p>
 * Description: Customer performance overview type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15. 11. 2016 15:29:15
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerPerformanceOverviewType implements BCiLocalizedEnumItem {

	/* @formatter:off */
	MANDANT("Mandant", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPERFORMANCEOVERVIEW_MANDANT),
	KAM("KAM", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPERFORMANCEOVERVIEW_KAM),
	CUSTOMER("Customer", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPERFORMANCEOVERVIEW_CUSTOMER),
	CUSTOMER_CONTRACT_TYPE("Customer contract type", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPERFORMANCEOVERVIEW_CONTRACT); 
	/* @formatter:on */

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerPerformanceOverviewType(String aText, BCiResourceKey aLocalizationKey) {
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
