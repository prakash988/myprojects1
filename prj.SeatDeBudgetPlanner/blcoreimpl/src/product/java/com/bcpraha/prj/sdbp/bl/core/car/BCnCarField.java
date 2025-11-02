package com.bcpraha.prj.sdbp.bl.core.car;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnCarField}
 * </p>
 * <p>
 * Description: Car Field
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 30.09.2021 14:52
 */
public enum BCnCarField implements BCiLocalizedEnumItem {
	PRODUCTION_DATE("Production Date", BCrgSDBPBundle.CAR_CORE_ENUM_CARFIELD_PRODUCTION_DATE),
	CALCULATED_TRANSSHIP_POINT_ARRIVAL_DATE(
			"Calculated Transship Point Arrival Date",
			BCrgSDBPBundle.CAR_CORE_ENUM_CARFIELD_CALCULATED_TRANSSHIP_POINT_ARRIVAL_D),
	CURRENT_TRANSSHIP_POINT_ARRIVAL_DATE(
			"Current Transship Point Arrival Date",
			BCrgSDBPBundle.CAR_CORE_ENUM_CARFIELD_CURRENT_TRANSSHIP_POINT_ARRIVAL_DATE),
	CALCULATED_TRANSSHIP_POINT_DEPARTURE_DATE(
			"Calculated Transship Point Departure Date",
			BCrgSDBPBundle.CAR_CORE_ENUM_CARFIELD_CALCULATED_TRANSSHIP_POINT_DEPARTURE),
	CURRENT_TRANSSHIP_POINT_DEPARTURE_DATE(
			"Current Transship Point Departure Date",
			BCrgSDBPBundle.CAR_CORE_ENUM_CARFIELD_CURRENT_TRANSSHIP_POINT_DEPARTURE_DA),
	CALCULATED_STOCK_ARRIVAL_DATE("Calculated Stock Arrival Date", BCrgSDBPBundle.CAR_CORE_ENUM_CARFIELD_CALCULATED_STOCK_ARRIVAL_DATE),
	CURRENT_STOCK_ARRIVAL_DATE("Current Stock Arrival Date", BCrgSDBPBundle.CAR_CORE_ENUM_CARFIELD_CURRENT_STOCK_ARRIVAL_DATE),
	CALCULATED_CUSTOMER_DELIVERY_DATE(
			"Calculated Customer Delivery Date",
			BCrgSDBPBundle.CAR_CORE_ENUM_CARFIELD_CALCULATED_CUSTOMER_DELIVERY_DATE),
	CURRENT_CUSTOMER_DELIVERY_DATE("Current Customer Delivery Date", BCrgSDBPBundle.CAR_CORE_ENUM_CARFIELD_CURRENT_CUSTOMER_DELIVERY_DATE);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarField(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}
}
