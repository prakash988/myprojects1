package com.bcpraha.prj.sdbp.bl.common.planning;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPlanningInstrumentType}
 * </p>
 * <p>
 * Description: Planning instrument type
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
public enum BCnPlanningInstrumentType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	VOLUME_PLANNING_ROUND(
			"VPR",
			"PR",
			BCrgSDBPBundle.PLANNING_ENUM_PLANNINGINSTRUMENT_VOLUME_PLANNING_ROUND),
	VOLUME_BUDGET(
			"VB",
			"Budget",
			BCrgSDBPBundle.PLANNING_ENUM_PLANNINGINSTRUMENT_VOLUME_BUDGET),
	VOLUME_FORECAST(
			"VFC",
			"Forecasts",
			BCrgSDBPBundle.PLANNING_ENUM_PLANNINGINSTRUMENT_VOLUME_FORECAST),
	SALES_SUPPORT_PLANNING_ROUND(
			"TRIPR",
			"PR",
			BCrgSDBPBundle.PLANNING_ENUM_PLANNINGINSTRUMENT_SALES_SUPPORT_PLANNING_ROU),
	SALES_SUPPORT_BUDGET(
			"TRIB",
			"Budget",
			BCrgSDBPBundle.PLANNING_ENUM_PLANNINGINSTRUMENT_SALES_SUPPORT_BUDGET),
	SALES_SUPPORT_FORECAST(
			"TRIFC",
			"Forecasts",
			BCrgSDBPBundle.PLANNING_ENUM_PLANNINGINSTRUMENT_SALES_SUPPORT_FORECAST),
	FINANCIAL_SUPPORTS(
			"FS",
			"Supports",
			BCrgSDBPBundle.PLANNING_ENUM_PLANNINGINSTRUMENT_FINANCIAL_SUPPORTS),
	POTENTIAL_BASED_VOLUME_PLANNING(
			"PBV",
			"Potential based volume planning",
			BCrgSDBPBundle.PLANNING_ENUM_PLANNINGINSTRUMENT_POTENTIAL_BASED_VOLUME_PLA);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPlanningInstrumentType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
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
	public String getItemCode() {
		return itemCode;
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
	public static BCnPlanningInstrumentType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPlanningInstrumentType.values(), aItemCode);
	}

}
