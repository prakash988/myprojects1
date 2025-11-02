package com.bcpraha.prj.psafs.bl.common.task;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnTaskTrafficLight}
 * </p>
 * <p>
 * Description: Task traffic light type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 20:24:06
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnTaskTrafficLight implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	NONE("N", "None", BCrgPSAFSBundle.TASK_ENUM_TRAFFICLIGHT_NONE),
	GREEN("G", "Green", BCrgPSAFSBundle.TASK_ENUM_TRAFFICLIGHT_GREEN),
	YELLOW("Y", "Yellow", BCrgPSAFSBundle.TASK_ENUM_TRAFFICLIGHT_YELLOW),
	RED("R", "Red", BCrgPSAFSBundle.TASK_ENUM_TRAFFICLIGHT_RED),
	UNRESOLVED(null, "Unresolved", BCrgPSAFSBundle.TASK_ENUM_TRAFFICLIGHT_UNRESOLVED);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnTaskTrafficLight(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnTaskTrafficLight findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTaskTrafficLight.values(), aItemCode);
	}

}
