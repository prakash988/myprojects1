package com.bcpraha.prj.sdbp.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnCustomerCategoryIncentiveType}
 * </p>
 * <p>
 * Description: Customer category incentive type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.10.2023 9:21
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerCategoryIncentiveType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PRIVATE(
			"P",
			"Private",
			BCrgSDBPBundle.CUSTOMER_ENUM_CUSTOMERCATEGORYINCENTIVETYPE_PRIVATE),
	COMMERCIAL(
			"C",
			"Commercial",
			BCrgSDBPBundle.CUSTOMER_ENUM_CUSTOMERCATEGORYINCENTIVETYPE_COMMERCIAL);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerCategoryIncentiveType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCustomerCategoryIncentiveType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerCategoryIncentiveType.values(), aItemCode);
	}
}