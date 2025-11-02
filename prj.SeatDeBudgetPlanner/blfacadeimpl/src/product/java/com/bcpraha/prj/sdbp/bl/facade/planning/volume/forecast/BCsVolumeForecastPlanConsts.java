package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast;

/**
 * <p>
 * Title: {@link BCsVolumeForecastPlanConsts}
 * </p>
 * <p>
 * Description: Volume Forecast Plan Consts
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30.05.2022 18:28
 */
public final class BCsVolumeForecastPlanConsts {

	public static final int DATA_NAME_COLUMN_INDEX = 0;
	public static final int DATA_CODE_COLUMN_INDEX = 14;
	public static final int CAR_BRAND_COLUMN_INDEX = 15;
	public static final int MONTH_ROW_INDEX = 4;

	public static final int VALUES_START_COLUMN_INDEX = 2;
	public static final int VALUES_START_ROW_INDEX = 7;

	public static final String VALID_FORMAT_CODE = "volume_forecast_plan_template";
	public static final String TOTAL_CUSTOMER_CATEGORIES_SECTION_CODE = "total_customer_category_code";

	private BCsVolumeForecastPlanConsts() {
	}
}
