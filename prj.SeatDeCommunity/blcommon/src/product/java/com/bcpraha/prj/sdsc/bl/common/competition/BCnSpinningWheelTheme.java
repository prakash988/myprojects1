package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSpinningWheelTheme}
 * </p>
 * <p>
 * Description: Spinning wheel theme type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 15:52
 */
@PlEnum(generateConstants = true)
public enum BCnSpinningWheelTheme implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	SEAT("S", "SEAT", BCsResourceManagementUtils.createDummyResourceKey(
			"$$competition.enum.spinningwheelthemetype.SEAT|||SEAT##")),
	CUPRA("C", "CUPRA", BCsResourceManagementUtils.createDummyResourceKey(
			"$$competition.enum.spinningwheelthemetype.CUPRA|||Cupra##"));

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSpinningWheelTheme(String aItemCode, String aText, BCiResourceKey aResourceKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aResourceKey;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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
	 * @return the item by code
	 */
	public static BCnSpinningWheelTheme findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSpinningWheelTheme.values(), aItemCode);
	}
}
