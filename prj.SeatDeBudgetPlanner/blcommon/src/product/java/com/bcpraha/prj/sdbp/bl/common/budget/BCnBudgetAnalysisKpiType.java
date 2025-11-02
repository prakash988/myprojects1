package com.bcpraha.prj.sdbp.bl.common.budget;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnBudgetAnalysisKpiType}
 * </p>
 * <p>
 * Description: Budget analysis value type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.04.2021 15:03
 */
@PlEnum(generateConstants = true)
public enum BCnBudgetAnalysisKpiType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	AVERAGE_AMOUNT(
			"A",
			"Avarage amount",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISVALUETYPE_AVARAGE),
	TOTAL_AMOUNT(
			"T",
			"Total amount",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISVALUETYPE_TOTALAM),
	CAR_COUNT(
			"C",
			"Car count",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISVALUETYPE_CARCOUNT),
	PENETRATION_PERCENTAGE(
			"P",
			"Penetration - percentage",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISKPITYPE_PENETRATI),
	PENETRATION_CAR_COUNT(
			"E",
			"Penetration - car count",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISKPITYPE_PENETRATI1),
	UPE(
			"U",
			"UPE",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISKPITYPE_UPE);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBudgetAnalysisKpiType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnBudgetAnalysisKpiType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBudgetAnalysisKpiType.values(), aItemCode);
	}

}
