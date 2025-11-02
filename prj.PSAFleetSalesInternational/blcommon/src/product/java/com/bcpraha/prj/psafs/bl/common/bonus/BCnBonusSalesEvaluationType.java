package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusSalesEvaluationType}
 * </p>
 * <p>
 * Description: Bonus sale evaluation type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.3.2022 0:05
 */
@PlEnum(generateConstants = true)
public enum BCnBonusSalesEvaluationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	COUNTED(
			"C",
			"Counted",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSSALEEVALUATIONTYPE_COUNTED),
	PAID(
			"P",
			"Paid",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSSALEEVALUATIONTYPE_PAID);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBonusSalesEvaluationType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnBonusSalesEvaluationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusSalesEvaluationType.values(), aItemCode);
	}
}