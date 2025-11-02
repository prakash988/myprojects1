package com.bcpraha.prj.sdbp.bl.common.budget;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnBudgetAnalysisVisibilityType}
 * </p>
 * <p>
 * Description: Budget Analysis Visibility Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.03.2021 13:36
 */
@PlEnum(generateConstants = true)
public enum BCnBudgetAnalysisVisibilityType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PRIVATE(
			"P",
			"Private",
			BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISVISIBILITYTYPE_PRIVATE),
	SHARED(
			"S",
			"Shared",
			BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISVISIBILITYTYPE_SHARED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBudgetAnalysisVisibilityType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnBudgetAnalysisVisibilityType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBudgetAnalysisVisibilityType.values(), aItemCode);
	}
}
