package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnSalesRatingType}
 * </p>
 * <p>
 * Description: Sales rating type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 11:17
 */
@PlEnum(generateConstants = true)
public enum BCnSalesRatingType implements BCiLocalizedEnumItem {

	CUMULATIVE("Cumulative", BCrgSDSCBundle.COMPETITION_SALES_ENUM_SALESRATINGTYPE_CUMULATIVE),
	DEVELOPMENT("Development", BCrgSDSCBundle.COMPETITION_SALES_ENUM_SALESRATINGTYPE_DEVELOPMENT);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSalesRatingType(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
	}

	/**
	 * @return localization key.
	 */
	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return basic (short) text describing an enum type.
	 */
	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}
}
