package com.bcpraha.prj.sdbp.bl.common.planning.monetary;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPromoteActionVersionState}
 * </p>
 * <p>
 * Description: Promote action version state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.02.2020 23:40
 */
@PlEnum(generateConstants = true)
public enum BCnPromoteActionVersionState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NOT_PUBLISHED(
			"N",
			"Not published",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONVERSIONSTATE_NOTPUBLISH),
	PUBLISHED(
			"P",
			"Published",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONVERSIONNSTATE_PUBLISHED),
	PREVIOUSLY_PUBLISHED(
			"R",
			"Previously published",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONVERSIONSTATE_PREVIOUSLY),
	DISCARDED(
			"D",
			"Discarted",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONVERSIONSTATE_DISCARDED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPromoteActionVersionState(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey) {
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
	public static BCnPromoteActionVersionState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPromoteActionVersionState.values(), aItemCode);
	}
}
