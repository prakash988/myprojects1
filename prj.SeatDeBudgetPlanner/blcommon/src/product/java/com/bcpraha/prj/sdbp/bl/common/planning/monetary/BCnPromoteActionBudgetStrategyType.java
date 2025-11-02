package com.bcpraha.prj.sdbp.bl.common.planning.monetary;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnPromoteActionBudgetStrategyType}
 * </p>
 * <p>
 * Description: Promote action budget strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2020 16:47
 */
public enum BCnPromoteActionBudgetStrategyType implements BCiPersistentItem<String> {

	NONE("N", "None", false),
	SIMPLE("S", "Simple", true),
	PLANNING_SHEET("P", "Planning sheet", true);

	private final String itemCode;
	private final String text;
	private final boolean isBudgetPlanSupported;

	BCnPromoteActionBudgetStrategyType(
			String aItemCode,
			String aText, boolean aIsBudgetPlanSupported) {
		itemCode = aItemCode;
		text = aText;
		isBudgetPlanSupported = aIsBudgetPlanSupported;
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

	/**
	 * @return the budgetPlanSupported
	 */
	public boolean isBudgetPlanSupported() {
		return isBudgetPlanSupported;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnPromoteActionBudgetStrategyType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPromoteActionBudgetStrategyType.values(), aItemCode);
	}
}