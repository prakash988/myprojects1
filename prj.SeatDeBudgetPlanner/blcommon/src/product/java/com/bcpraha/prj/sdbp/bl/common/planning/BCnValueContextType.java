package com.bcpraha.prj.sdbp.bl.common.planning;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnValueContextType}
 * </p>
 * <p>
 * Description: value context type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/7/2019 1:20 PM
 */
public enum BCnValueContextType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PLANNED_DATA(
			"P",
			"Planned data",
			BCrgSDBPBundle.PLANNING_ENUM_VALUECONTEXTTYPE_PLANNED_DATA,
			true),
	DEFAULT_DATA(
			"D",
			"Default data",
			BCrgSDBPBundle.PLANNING_ENUM_VALUECONTEXTTYPE_DEFAULT_DATA,
			false),
	TOTAL_MARKET_DATA(
			"M",
			"Total market data",
			BCrgSDBPBundle.PLANNING_ENUM_VALUECONTEXTTYPE_TOTAL_MARKET_DATA,
			false),
	TOTAL_YEAR_PLANNED_DATA(
			"Y",
			"Total year planned data",
			BCrgSDBPBundle.PLANNING_ENUM_VALUECONTEXTTYPE_TOTAL_YEAR_PLANNED_DATA,
			true),
	TOTAL_YEAR_DEFAULT_DATA(
			"Z",
			"Total year default data",
			BCrgSDBPBundle.PLANNING_ENUM_VALUECONTEXTTYPE_TOTAL_YEAR_DEFAULT_DATA,
			false),

	SALES_SUPPORT_SEAT_PLANNED_DATA(
			"S",
			"Sales support seat planned data",
			BCrgSDBPBundle.PLANNING_ENUM_VALUECONTEXTTYPE_SALES_SUPPORT_SEAT_PLANNED_D,
			true),
	SALES_SUPPORT_SEAT_BANK_PLANNED_DATA(
			"B",
			"Sales support seat bank planned data",
			BCrgSDBPBundle.PLANNING_ENUM_VALUECONTEXTTYPE_SALES_SUPPORT_SEAT_BANK_PLAN,
			true);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean planningContext;

	BCnValueContextType(String aItemCode, String aText, BCiResourceKey aLocalizationKey, boolean aPlanningContext) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		planningContext = aPlanningContext;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * Indicates whether given context is a planning context
	 *
	 * @return <code>true</code> if the context is planning context
	 */
	public boolean isPlanningContext() {
		return planningContext;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnValueContextType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnValueContextType.values(), aItemCode);
	}

}
