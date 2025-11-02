package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSpinningWheelPeriodState}
 * </p>
 * <p>
 * Description: Spinning wheel period state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 14:15
 */
@PlEnum(generateConstants = true)
public enum BCnSpinningWheelPeriodState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	INVALID("I", "Invalid", BCsResourceManagementUtils.createDummyResourceKey(
			"$$competition.enum.spinningwheelperiodstate.INVALID|||Invalid##")),
	PREVIEW("R", "Preview", BCsResourceManagementUtils.createDummyResourceKey(
			"$$competition.enum.spinningwheelperiodstate.PREVIEW|||Preview##")),
	PUBLISHED("P", "Published", BCsResourceManagementUtils.createDummyResourceKey(
			"$$competition.enum.spinningwheelperiodstate.PUBLISHED|||Published##"));
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSpinningWheelPeriodState(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnSpinningWheelPeriodState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSpinningWheelPeriodState.values(), aItemCode);
	}
}
