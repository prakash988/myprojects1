package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnSlotMachinePeriodState}
 * </p>
 * <p>
 * Description: Slot machine period state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.10.2017 15:22
 */
@PlEnum(generateConstants = true)
public enum BCnSlotMachinePeriodState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	INVALID("I", "Invalid", BCrgSDSCBundle.COMPETITION_ENUM_SLOTMACHINEPERIODSTATE_INVALID),
	PREVIEW("R", "Preview", BCrgSDSCBundle.COMPETITION_ENUM_SLOTMACHINEPERIODSTATE_PREVIEW),
	PUBLISHED("P", "Published", BCrgSDSCBundle.COMPETITION_ENUM_SLOTMACHINEPERIODSTATE_PUBLISHED);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSlotMachinePeriodState(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnSlotMachinePeriodState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSlotMachinePeriodState.values(), aItemCode);
	}
}
