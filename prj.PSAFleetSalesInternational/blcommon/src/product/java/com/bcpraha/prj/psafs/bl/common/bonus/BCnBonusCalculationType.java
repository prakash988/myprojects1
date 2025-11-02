package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusCalculationType}
 * </p>
 * <p>
 * Description: Bonus calculation type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 2:22 PM
 */
@PlEnum(generateConstants = true)
public enum BCnBonusCalculationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	AMOUNT_PER_CAR(
			"C",
			"C",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSCALCULATIONTYPE_AMOUNTPERCAR),
	AMOUNT_PER_THRESHOLD(
			"G",
			"G",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSCALCULATIONTYPE_AMOUNTPERTRESHOLD),
	PRICE_PERCENTAGE(
			"L",
			"L",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSCALCULATIONTYPE_PRICEPERCENTAGE),
	SOLD_PRICE_PERCENTAGE(
			"P",
			"P",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSCALCULATIONTYPE_SOLDPRICEPERCENTAGE);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBonusCalculationType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnBonusCalculationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusCalculationType.values(), aItemCode);
	}
}