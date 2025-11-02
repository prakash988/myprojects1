package com.bcpraha.prj.sdbp.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnCustomerCategoryStructureState}
 * </p>
 * <p>
 * Description: Customer structure state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2023 13:01
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerCategoryStructureState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	IN_PROCESS(
			"P",
			"in proces",
			BCrgSDBPBundle.CUSTOMER_ENUM_CUSTOMERCATEGORYSTRUCTURESTATE_INPROCESS),
	ACTIVE(
			"A",
			"active",
			BCrgSDBPBundle.CUSTOMER_ENUM_CUSTOMERCATEGORYSTRUCTURESTATE_ACTIVE),
	EXPIRED(
			"E",
			"expired",
			BCrgSDBPBundle.CUSTOMER_ENUM_CUSTOMERCATEGORYSTRUCTURESTATE_EXPIRED),
	CANCELED(
			"C",
			"cancelled",
			BCsResourceManagementUtils.createDummyResourceKey("$$customer.enum.customercategorystructurestate.canceled|||Canceled##"));

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerCategoryStructureState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerCategoryStructureState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerCategoryStructureState.values(), aItemCode);
	}
}