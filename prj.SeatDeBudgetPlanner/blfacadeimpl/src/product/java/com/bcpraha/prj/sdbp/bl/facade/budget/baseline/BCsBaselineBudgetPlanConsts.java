package com.bcpraha.prj.sdbp.bl.facade.budget.baseline;

/**
 * <p>
 * Title: {@link BCsBaselineBudgetPlanConsts}
 * </p>
 * <p>
 * Description: Baseline Budget Plan Consts
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.03.2021 10:25
 */
public final class BCsBaselineBudgetPlanConsts {

	public static final int HEADER_HEIGHT = 2;

	public static final int CAR_MODEL_ORDER_COLUMN_INDEX = 0;
	public static final int CAR_BRAND_COLUMN_INDEX = 1;
	public static final int CAR_MODEL_BRAND_CODE_COLUMN_INDEX = 2;
	public static final int CAR_MODEL_CODE_COLUMN_INDEX = 3;
	public static final int CAR_MODEL_NAME_COLUMN_INDEX = 4;
	public static final int UPE_COLUMN_INDEX = 5;
	public static final int BUDGET_COLUMN_INDEX = 6;
	public static final int LEASING_RATE_INDEX = 7;
	public static final int FINANCING_RATE_COLUMN_INDEX = 8;
	public static final int SERVICE_RATE_COLUMN_INDEX = 9;
	public static final int MAINTENANCE_RATE_COLUMN_INDEX = 10;

	public static final int HIDDEN_COLUMN_INDEX = 11;
	public static final int VALID_FORMAT_CODE_ROW_NUM = 0;
	public static final int CUSTOMER_CATEGORY_CODE_ROW_NUM = 1;
	public static final String VALID_FORMAT_CODE = "baseline_budget_plan_template";

	private BCsBaselineBudgetPlanConsts() {
	}
}
