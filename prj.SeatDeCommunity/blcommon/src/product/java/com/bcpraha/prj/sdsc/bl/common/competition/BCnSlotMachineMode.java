package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnSlotMachineMode}
 * </p>
 * <p>
 * Description: Slot machine mode
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2017 11:25
 */
@PlEnum(generateConstants = true)
public enum BCnSlotMachineMode implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	SIMPLE("S", "Simple",  BCrgSDSCBundle.COMPETITION_ENUM_SLOTMACHINEMODE_SIMPLE),
	COMPLEX("C", "Complex", BCrgSDSCBundle.COMPETITION_ENUM_SLOTMACHINEMODE_COMPLEX);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSlotMachineMode(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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
	public static BCnSlotMachineMode findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSlotMachineMode.values(), aItemCode);
	}

}
