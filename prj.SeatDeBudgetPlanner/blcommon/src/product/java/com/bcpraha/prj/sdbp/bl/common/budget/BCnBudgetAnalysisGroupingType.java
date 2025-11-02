package com.bcpraha.prj.sdbp.bl.common.budget;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnBudgetAnalysisGroupingType}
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
 * @author simon.kohout
 * @date 15.04.2021 15:01
 */
@PlEnum(generateConstants = true)
public enum BCnBudgetAnalysisGroupingType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CAR_MODEL(
			"M",
			"Car model",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISDATATYPE_CARMODEL),
	CUSTOMER_CATEGORY(
			"C",
			"Customer category",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISDATATYPE_CUSTOMER),
	PROMOTE_ACTION(
			"P",
			"Promote action",
			BCrgSDBPBundle.COMMON_BUDGET_ANALYSIS_ENUM_BUDGETANALYSISDATATYPE_PROMOTEA);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBudgetAnalysisGroupingType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnBudgetAnalysisGroupingType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBudgetAnalysisGroupingType.values(), aItemCode);
	}

}
