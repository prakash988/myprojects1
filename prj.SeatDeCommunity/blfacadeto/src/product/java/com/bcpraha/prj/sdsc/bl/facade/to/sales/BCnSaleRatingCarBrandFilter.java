package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCnSaleRatingCarBrandFilter}
 * </p>
 * <p>
 * Description: Sale rating car brand filter type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/7/2023 10:12 AM
 */
@PlEnum(generateConstants = true)
public enum BCnSaleRatingCarBrandFilter implements BCiLocalizedEnumItem {

	SEAT(
			"SEAT",
			BCrgSDSCBundle.SALES_ENUM_SALERATINGCARBRANDTYPE_SEAT, BCnCarBrand.SEAT),
	CUPRA(
			"CUPRA",
			BCrgSDSCBundle.SALES_ENUM_SALERATINGCARBRANDTYPE_CUPRA, BCnCarBrand.CUPRA),
	ALL(
			"All",
			BCrgSDSCBundle.SALES_ENUM_SALERATINGCARBRANDTYPE_ALL, null);

	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnCarBrand carBrand;

	BCnSaleRatingCarBrandFilter(String aText, BCiResourceKey aLocalizationKey, BCnCarBrand aCarBrand) {
		text = aText;
		localizationKey = aLocalizationKey;
		carBrand = aCarBrand;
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
	 * @return car brand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}
}
