package com.bcpraha.prj.sdbp.bl.common.budget;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnBudgetAnalysisType}
 * </p>
 * <p>
 * Description: Budget analysis type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 06.07.2021 23:46
 */
@PlEnum(generateConstants = true)
public enum BCnBudgetAnalysisType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	MONETARY(
			"M",
			"Monetary",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISYPE_MONETARY),
	PENETRATION(
			"P",
			"Penetration",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISTYPE_PENETRATION),
	UPE(
			"U",
			"UPE",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISTYPE_UPE);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBudgetAnalysisType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnBudgetAnalysisType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBudgetAnalysisType.values(), aItemCode);
	}

}
