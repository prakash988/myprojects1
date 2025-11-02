package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

/**
 * <p>
 * Title: {@link BCsPromoteActionBudgetPlanConsts}
 * </p>
 * <p>
 * Description: Promote action budget plan consts
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.07.2020 10:54
 */
public final class BCsPromoteActionBudgetPlanConsts {

	public static final int ROW_OFFSET = 4;

	public static final int CAR_BRAND_NAME_COLUMN_INDEX = 1;
	public static final int CAR_MODEL_NAME_COLUMN_INDEX = 2;

	public static final int AVERAGE_UPE_STATIC_COLUMN_INDEX = 3;
	public static final int AVERAGE_UPE_COLUMN_INDEX = 4;
	public static final int UPE_WITH_TAX_COLUMN_INDEX = 5;

	public static final int TOTAL_VOLUME_VALUE_COLUMN_INDEX = 7;
	public static final int VOLUME_VALUE_COLUMN_INDEX = 8;

	public static final int PLANNED_PRICE_PER_CAR_RATE_COLUMN_INDEX = 10;
	public static final int PLANNED_PRICE_PER_CAR_COLUMN_INDEX = 11;
	public static final int DATA_SOURCE_IN_PERCENT_COLUMN_INDEX = 12;
	public static final int DATA_SOURCE_IN_UNITS_COLUMN_INDEX = 13;
	public static final int PLANNED_BUDGET_COLUMN_INDEX = 14;

	public static final int BUDGET_PER_CAR_RATE_COLUMN_INDEX = 16;
	public static final int BUDGET_PER_CAR_COLUMN_INDEX = 17;
	public static final int PLANNED_VOLUME_VALUE_RATE_COLUMN_INDEX = 18;
	public static final int PLANNED_VOLUME_VALUE_COLUMN_INDEX = 19;

	public static final int DATA_CODE_COLUMN_INDEX = 20;
	public static final int WEIGHTED_UPE_COLUMN_INDEX = 21;

	public static final String VALID_FORMAT_CODE = "promote_action_plan_template";
	public static final String TOTAL_CUSTOMER_CATEGORIES_SECTION_CODE = "total_customer_category_code";

	private BCsPromoteActionBudgetPlanConsts() {
	}
}
