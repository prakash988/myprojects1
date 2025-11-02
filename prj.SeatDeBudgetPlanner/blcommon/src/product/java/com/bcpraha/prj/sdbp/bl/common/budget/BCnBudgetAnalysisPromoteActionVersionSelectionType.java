package com.bcpraha.prj.sdbp.bl.common.budget;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnBudgetAnalysisPromoteActionVersionSelectionType}
 * </p>
 * <p>
 * Description: Budget analysis promote action selection type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14.04.2021 14:02
 */
@PlEnum(generateConstants = true)
public enum BCnBudgetAnalysisPromoteActionVersionSelectionType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PUBLISHED(
			"P",
			"Published",
			BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISPROMOTEACTIONVERSIONSELECT1),
	LAST(
			"L",
			"Last",
			BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISPROMOTEACTIONVERSIONSELECT2),
	MANUAL(
			"M",
			"Manual",
			BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISPROMOTEACTIONVERSIONSELECT);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBudgetAnalysisPromoteActionVersionSelectionType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnBudgetAnalysisPromoteActionVersionSelectionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBudgetAnalysisPromoteActionVersionSelectionType.values(), aItemCode);
	}
}
