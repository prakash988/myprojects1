package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusType}
 * </p>
 * <p>
 * Description: Bonus type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2021 12:57
 */
@PlEnum(generateConstants = true)
public enum BCnBonusType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	VOLUME("V", "Volume", BCrgPSAFSBundle.BONUS_ENUM_BONUSTYPE_VOLUME),
	RANGE("R", "Range", BCrgPSAFSBundle.BONUS_ENUM_BONUSTYPE_RANGE),
	LUMP("L", "Lump", BCrgPSAFSBundle.BONUS_ENUM_BONUSTYPE_LUMP);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey resourceKey;

	BCnBonusType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
		itemCode = aItemCode;
		text = aText;
		resourceKey = aResourceKey;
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

	@Override
	public BCiResourceKey getLocalizationKey() {
		return resourceKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnBonusType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusType.values(), aItemCode);
	}

}