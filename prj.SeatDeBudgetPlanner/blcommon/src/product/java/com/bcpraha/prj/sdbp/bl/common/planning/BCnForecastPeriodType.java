package com.bcpraha.prj.sdbp.bl.common.planning;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnForecastPeriodType}
 * </p>
 * <p>
 * Description: The order state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2019 8:59
 */
@PlEnum(generateConstants = true)
public enum BCnForecastPeriodType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	FORECAST_0_12(
			"FC00",
			"FC 0+12",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_0_12,
			0,
			12),
	FORECAST_1_11(
			"FC01",
			"FC 1+11",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_1_11,
			1,
			11),
	FORECAST_2_10(
			"FC02",
			"FC 2+10",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_2_10,
			2,
			10),
	FORECAST_3_9(
			"FC03",
			"FC 3+9",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_3_9,
			3,
			9),
	FORECAST_4_8(
			"FC04",
			"FC 4+8",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_4_8,
			4,
			8),
	FORECAST_5_7(
			"FC05",
			"FC 5+7",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_5_7,
			5,
			7),
	FORECAST_6_6(
			"FC06",
			"FC 6+6",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_6_6,
			6,
			6),
	FORECAST_7_5(
			"FC07",
			"FC 7+5",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_7_5,
			7,
			5),
	FORECAST_8_4(
			"FC08",
			"FC 8+4",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_8_4,
			8,
			4),
	FORECAST_9_3(
			"FC09",
			"FC 9+3",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_9_3,
			9,
			3),
	FORECAST_10_2(
			"FC10",
			"FC 10+2",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_10_2,
			10,
			2),
	FORECAST_11_1(
			"FC11",
			"FC 11+1",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_11_1,
			11,
			1),
	FORECAST_12_0(
			"FC12",
			"FC 12+0",
			BCrgSDBPBundle.PLANNING_ENUM_FORECASTPERIODTYPE_FORECAST_12_0,
			12,
			0);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final int actualPeriod;
	private final int plannedPeriod;

	BCnForecastPeriodType(String aItemCode, String aText, BCiResourceKey aLocalizationKey, int aActualPeriod, int aPlannedPeriod) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		actualPeriod = aActualPeriod;
		plannedPeriod = aPlannedPeriod;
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

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Gets actualPeriod
	 *
	 * @return actualPeriod
	 */
	public int getActualPeriod() {
		return actualPeriod;
	}

	/**
	 * Gets plannedPeriod
	 *
	 * @return plannedPeriod
	 */
	public int getPlannedPeriod() {
		return plannedPeriod;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnForecastPeriodType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnForecastPeriodType.values(), aItemCode);
	}

}
