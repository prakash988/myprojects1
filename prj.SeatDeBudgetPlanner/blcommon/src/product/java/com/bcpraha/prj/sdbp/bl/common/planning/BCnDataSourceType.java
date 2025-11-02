package com.bcpraha.prj.sdbp.bl.common.planning;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnDataSourceType}
 * </p>
 * <p>
 * Description: The order state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2019 8:59
 */
@PlEnum(generateConstants = true)
public enum BCnDataSourceType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	DELIVERY_TO_CUSTOMER(
			"AK",
			"AK",
			BCrgSDBPBundle.PLANNING_ENUM_DATASOURCETYPE_DELIVERY_TO_CUSTOMER),
	DESY_ORDERS(
			"AE",
			"AE",
			BCrgSDBPBundle.PLANNING_ENUM_DATASOURCETYPE_DESY_ORDERS),
	WHOLESALE("WS", "WS", BCrgSDBPBundle.PLANNING_ENUM_DATASOURCETYPE_WHOLESALE),
	SOLD_DEMO_CARS(
			"VA",
			"VFW",
			BCrgSDBPBundle.PLANNING_ENUM_DATASOURCETYPE_SOLD_DEMOCARS),
	PRODUCTION(
			"PR",
			"Produktion",
			BCrgSDBPBundle.PLANNING_ENUM_DATASOURCETYPE_PRODUCTION);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnDataSourceType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnDataSourceType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnDataSourceType.values(), aItemCode);
	}

}
