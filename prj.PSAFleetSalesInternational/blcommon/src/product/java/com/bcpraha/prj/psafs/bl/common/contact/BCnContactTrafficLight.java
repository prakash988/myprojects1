package com.bcpraha.prj.psafs.bl.common.contact;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnContactTrafficLight}
 * </p>
 * <p>
 * Description: Contact traffic light type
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
public enum BCnContactTrafficLight implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	CLOSED("N", "Closed", BCrgPSAFSBundle.CONTACT_ENUM_TRAFFICLIGHT_CLOSED),
	GREEN("G", "Green", BCrgPSAFSBundle.CONTACT_ENUM_TRAFFICLIGHT_GREEN),  
	YELLOW("Y", "Yellow", BCrgPSAFSBundle.CONTACT_ENUM_TRAFFICLIGHT_YELLOW),
	RED("R", "Red", BCrgPSAFSBundle.CONTACT_ENUM_TRAFFICLIGHT_RED),   
	PLANNED(null, "Planned", BCrgPSAFSBundle.CONTACT_ENUM_TRAFFICLIGHT_PLANNED);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnContactTrafficLight(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnContactTrafficLight findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnContactTrafficLight.values(), aItemCode);
	}

}
