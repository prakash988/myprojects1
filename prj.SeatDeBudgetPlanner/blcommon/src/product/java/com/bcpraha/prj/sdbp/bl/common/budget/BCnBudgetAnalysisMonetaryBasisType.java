package com.bcpraha.prj.sdbp.bl.common.budget;

import java.util.Map;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnBudgetAnalysisMonetaryBasisType}
 * </p>
 * <p>
 * Description: Budget Analysis Comparison Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22.03.2021 13:36
 */
@PlEnum(generateConstants = true)
public enum BCnBudgetAnalysisMonetaryBasisType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	BASELINE_BUDGET(
			"B",
			"Baseline budget",
			Map.of(BCnBudgetAnalysisType.MONETARY, BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETNANALYSISMONETARYBASISTYPE_BASELIN)),
	PROMOTE_ACTION_PLAN(
			"P",
			"Promote action - planned amount",
			Map.of(
					BCnBudgetAnalysisType.MONETARY,
					BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PROMOTEA1,
					BCnBudgetAnalysisType.UPE,
					BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PROMOTEA8,
					BCnBudgetAnalysisType.PENETRATION,
					BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PROMOTEA7)),
	PROMOTE_ACTION_ACTUAL(
			"A",
			"Promote action - actual amount",
			Map.of(
					BCnBudgetAnalysisType.MONETARY,
					BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PROMOTEA,
					BCnBudgetAnalysisType.UPE,
					BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PROMOTEA5,
					BCnBudgetAnalysisType.PENETRATION,
					BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PROMOTEA6)),
	PROMOTE_ACTION_ACTUAL_AND_FORECAST(
			"F",
			"Promote action - actual and forecast amount",
			Map.of(
					BCnBudgetAnalysisType.MONETARY,
					BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PROMOTEA2,
					BCnBudgetAnalysisType.UPE,
					BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PROMOTEA4,
					BCnBudgetAnalysisType.PENETRATION,
					BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PROMOTEA3)),
	PENETRATION_PERCENTAGE(
			"E",
			"Penetration - percentage",
			Map.of(BCnBudgetAnalysisType.PENETRATION, BCrgSDBPBundle.COMMON_BUDGET_ENUM_BUDGETANALYSISMONETARYBASISTYPE_PENETRAT));

	private final String itemCode;
	private final String text;
	private final Map<BCnBudgetAnalysisType, BCiResourceKey> localizationMap;

	BCnBudgetAnalysisMonetaryBasisType(
			String aItemCode,
			String aText,
			Map<BCnBudgetAnalysisType, BCiResourceKey> aLocalizationMap) {
		itemCode = aItemCode;
		text = aText;
		localizationMap = aLocalizationMap;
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
		BCiResourceKey resourceKey = localizationMap.get(BCnBudgetAnalysisType.MONETARY);
		if (resourceKey == null) {
			resourceKey = localizationMap.values().stream().findFirst().orElse(null);
		}
		return resourceKey;
	}

	/**
	 * @param aBudgetAnalysisType analysis type
	 * @return localization key
	 */
	public BCiResourceKey getLocalizationKey(BCnBudgetAnalysisType aBudgetAnalysisType) {
		BCiResourceKey resourceKey = localizationMap.get(aBudgetAnalysisType);
		if (resourceKey != null) {
			return resourceKey;
		}

		return getLocalizationKey();
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnBudgetAnalysisMonetaryBasisType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBudgetAnalysisMonetaryBasisType.values(), aItemCode);
	}

}
