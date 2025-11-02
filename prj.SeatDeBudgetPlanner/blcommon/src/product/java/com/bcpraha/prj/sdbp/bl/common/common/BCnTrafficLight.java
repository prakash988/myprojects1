package com.bcpraha.prj.sdbp.bl.common.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnTrafficLight}
 * </p>
 * <p>
 * Description: The traffic light
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 04.04.2023 16:05:10
 */
@PlEnum(generateConstants = true)
public enum BCnTrafficLight implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	GREEN("G", "Green", BCrgSDBPBundle.COMMON_ENUM_TRAFFICLIGHT_GREEN),
	YELLOW("Y", "Yellow", BCrgSDBPBundle.COMMON_ENUM_TRAFFICLIGHT_YELLOW),
	RED("R", "Red", BCrgSDBPBundle.COMMON_ENUM_TRAFFICLIGHT_RED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	/**
	 * Constructs {@link BCnTrafficLight}
	 *
	 * @param aItemCode Code of the enum item
	 * @param aText Name of the enum item
	 */
	BCnTrafficLight(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnTrafficLight findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTrafficLight.values(), aItemCode);
	}

}