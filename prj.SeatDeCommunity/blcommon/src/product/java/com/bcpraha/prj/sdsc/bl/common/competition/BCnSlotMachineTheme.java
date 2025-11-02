package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnSlotMachineTheme}
 * </p>
 * <p>
 * Description: Slot Machine Theme type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/24/2020 1:24 PM
 */

@PlEnum(generateConstants = true)
public enum BCnSlotMachineTheme implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	SEAT("S", "SEAT", BCrgSDSCBundle.COMPETITION_ENUM_SLOTMACHINETHEMETYPE_SEAT),
	CUPRA("C", "CUPRA", BCrgSDSCBundle.COMPETITION_ENUM_SLOTMACHINETHEMETYPE_CUPRA);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSlotMachineTheme(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnSlotMachineTheme findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSlotMachineTheme.values(), aItemCode);
	}

}
