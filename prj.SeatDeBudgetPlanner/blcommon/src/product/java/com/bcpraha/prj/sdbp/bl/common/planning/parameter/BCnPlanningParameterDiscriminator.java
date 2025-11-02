package com.bcpraha.prj.sdbp.bl.common.planning.parameter;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPlanningParameterDiscriminator}
 * </p>
 * <p>
 * Description: Planning parameter discriminator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 16:45
 */
@PlEnum(generateConstants = true)
public enum BCnPlanningParameterDiscriminator implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	CUSTOMER_CATEGORY(
			"C",
			"Customer category",
			BCrgSDBPBundle.PLANNING_PARAMETER_ENUM_PLANNINGPARAMETERDISCRIMINATOR_CUST),
	PR_CODE(
			"P",
			"PR code",
			BCrgSDBPBundle.PLANNING_PARAMETER_ENUM_PLANNINGPARAMETERDISCRIMINATOR_PRCO),
	NADIN_ACTION(
			"N",
			"Nadin action",
			BCrgSDBPBundle.PLANNING_PARAMETER_ENUM_PLANNINGPARAMETERDISCRIMINATOR_NADIN),
	CAR_MODEL(
			"M",
					"Car Model",
			BCsResourceManagementUtils.createDummyResourceKey("$$planning.parameter.enum.planningparameterdiscriminator.CAR_MODEL||uc|Modell##"));

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPlanningParameterDiscriminator(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnPlanningParameterDiscriminator findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPlanningParameterDiscriminator.values(), aItemCode);
	}

}
