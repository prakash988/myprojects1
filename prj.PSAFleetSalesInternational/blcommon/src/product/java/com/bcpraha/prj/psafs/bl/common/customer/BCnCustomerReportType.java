package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerReportType}
 * </p>
 * <p>
 * Description: Customer report type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 27.05.2021 16:09
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerReportType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CUSTOMER(
			"C",
			"Customer",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTTYPE_CUSTOMER),
	CUSTOMER_LEASER(
			"L",
			"Customer leaser",
			BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERREPORTTYPE_CUSTOMERLEASER);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerReportType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerReportType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerReportType.values(), aItemCode);
	}

}