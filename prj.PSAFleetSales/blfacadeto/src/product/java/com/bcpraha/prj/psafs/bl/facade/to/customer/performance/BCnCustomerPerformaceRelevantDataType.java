package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerPerformaceRelevantDataType}
 * </p>
 * <p>
 * Description: Customer performance relevant data type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16. 11. 2016 15:47:50
 * @version $Rev$
 */
@PlEnum
public enum BCnCustomerPerformaceRelevantDataType implements BCiLocalizedEnumItem {


	/* @formatter:off */
	FIRST_REGISTRATION_DATE("First registration date", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPERFORMANCERELEVANTDATATYPE_REGISTRAT),
	SALES_CONTRACT_DATE("Sales contract date", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERPERFORMANCERELEVANTDATATYPE_SALES_CON);
	/* @formatter:on */

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerPerformaceRelevantDataType(String aText, BCiResourceKey aLocalizationKey) {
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
