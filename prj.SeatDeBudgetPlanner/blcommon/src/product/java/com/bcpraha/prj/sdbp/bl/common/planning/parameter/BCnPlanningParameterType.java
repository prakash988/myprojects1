package com.bcpraha.prj.sdbp.bl.common.planning.parameter;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPlanningParameterType}
 * </p>
 * <p>
 * Description: Planning parameter type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 16:30
 */
@PlEnum(generateConstants = true)
public enum BCnPlanningParameterType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	TRANSIT(
			"T",
			"Transit",
			BCrgSDBPBundle.PLANNING_PARAMETER_ENUM_PLANNINGPARAMETERTYPE_TRANSIT),
	TRANSSHIP(
			"P",
			"Transship",
			BCrgSDBPBundle.PLANNING_PARAMETER_ENUM_PLANNINGPARAMETERTYPE_TRANSSHIP),
	TRANSIT_TO_DEALER(
			"D",
			"Dealer",
			BCrgSDBPBundle.PLANNING_PARAMETER_ENUM_PLANNINGPARAMETERTYPE_TRANSITTODEAL),
	STOCK(
			"S",
			"Stock",
			BCrgSDBPBundle.PLANNING_PARAMETER_ENUM_PLANNINGPARAMETERTYPE_STOCK);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPlanningParameterType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnPlanningParameterType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPlanningParameterType.values(), aItemCode);
	}

}
