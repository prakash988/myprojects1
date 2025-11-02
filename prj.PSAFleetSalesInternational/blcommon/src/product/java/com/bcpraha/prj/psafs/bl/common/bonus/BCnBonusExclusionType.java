package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusExclusionType}
 * </p>
 * <p>
 * Description: bonus exclusion type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 12:00
 */
@PlEnum(generateConstants = true)
public enum BCnBonusExclusionType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NOT_COUNTED(
			"C",
			"C",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSEXCLUSIONTYPE_NOTCOUNTED),
	NOT_PAID("P", "P", BCrgPSAFSBundle.BONUS_ENUM_BONUSEXCLUSIONTYPE_NOTPAID);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBonusExclusionType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnBonusExclusionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusExclusionType.values(), aItemCode);
	}

}