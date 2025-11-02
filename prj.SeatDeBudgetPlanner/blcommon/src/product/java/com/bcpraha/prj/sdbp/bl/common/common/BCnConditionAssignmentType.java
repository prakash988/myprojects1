package com.bcpraha.prj.sdbp.bl.common.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnConditionAssignmentType}
 * </p>
 * <p>
 * Description: Condition assignment type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.09.2021 14:07
 */
@PlEnum(generateConstants = true)
public enum BCnConditionAssignmentType implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	IGNORE(
			"N",
			"Ignore",
			BCrgSDBPBundle.COMMON_ENUM_CONDITIONASSIGNMENTTYPE_IGNORE,
			false),
	INCLUDE(
			"I",
			"Include",
			BCrgSDBPBundle.COMMON_ENUM_CONDITIONASSIGNMENTTYPE_INCLUDE,
			true),
	EXCLUDE(
			"E",
			"Exclude",
			BCrgSDBPBundle.COMMON_ENUM_CONDITIONASSIGNMENTTYPE_EXCLUDE,
			false);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean included;

	BCnConditionAssignmentType(String aItemCode, String aText, BCiResourceKey aLocalizationKey, boolean aIncluded) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		included = aIncluded;
	}

	/**
	 * Gets included
	 *
	 * @return value of included
	 */
	public boolean isIncluded() {
		return included;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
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
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnConditionAssignmentType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnConditionAssignmentType.values(), aItemCode);
	}
}
