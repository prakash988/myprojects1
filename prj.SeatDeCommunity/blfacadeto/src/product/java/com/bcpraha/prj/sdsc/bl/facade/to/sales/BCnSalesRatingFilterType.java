package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnSalesRatingFilterType}
 * </p>
 * <p>
 * Description: Sales rating filter type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 11:19
 */
@PlEnum(generateConstants = true)
public enum BCnSalesRatingFilterType implements BCiLocalizedEnumItem {

	SALESMAN("Salesman", BCrgSDSCBundle.COMPETITION_SALES_ENUM_SALESRATINGFILTERTYPE_SALESMAN),
	DISTRICT("District", BCrgSDSCBundle.COMPETITION_SALES_ENUM_SALESRATINGFILTERTYPE_DISTRICT),
	REGION("Region", BCrgSDSCBundle.COMPETITION_SALES_ENUM_SALESRATINGFILTERTYPE_REGION);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSalesRatingFilterType(String aText, BCiResourceKey aLocalizationKey) {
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
