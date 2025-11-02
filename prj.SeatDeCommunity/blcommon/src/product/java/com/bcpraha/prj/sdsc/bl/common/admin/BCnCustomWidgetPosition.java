package com.bcpraha.prj.sdsc.bl.common.admin;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnCustomWidgetPosition}
 * </p>
 * <p>
 * Description: The custom widget position
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22.08.2017 15:10
 */
@PlEnum(generateConstants = true)
public enum BCnCustomWidgetPosition implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	/* @formatter:off */
	LEFT_TOP("LT", "left top", BCrgSDSCBundle.ADMIN_ENUM_WIDGET_POSITION_LEFT_TOP),
	LEFT_BOTTOM("LB", "left bottom", BCrgSDSCBundle.ADMIN_ENUM_WIDGET_POSITION_LEFT_BOTTOM),
	RIGHT_TOP("RT", "right top", BCrgSDSCBundle.ADMIN_ENUM_WIDGET_POSITION_RIGHT_TOP),
	RIGHT_BOTTOM("RB", "right bottom", BCrgSDSCBundle.ADMIN_ENUM_WIDGET_POSITION_RIGHT_BOTTOM);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomWidgetPosition(String aItemCode, String aText, BCiResourceKey aResourceKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aResourceKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return the item by code
	 */
	public static BCnCustomWidgetPosition findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomWidgetPosition.values(), aItemCode);
	}

}
