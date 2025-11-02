package com.bcpraha.prj.sdsc.bl.common.sale;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnSaleRegistrationFilterType}
 * </p>
 * <p>
 * Description: The sale registration filter type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 675 $
 * @date 13.2.2019 20:44:06
 */
@PlEnum(generateConstants = true)
public enum BCnSaleRegistrationFilterType implements BCiLocalizedEnumItem {

	ALL_SALES("All sales", BCrgSDSCBundle.ENUM_SALEREGISTRATIONFILTERTYPE_ALL),
	RATED_SALES(
			"Rated sales",
			BCrgSDSCBundle.ENUM_SALEREGISTRATIONFILTERTYPE_RATED),
	UNRATED_SALES(
			"Unrated sales",
			BCrgSDSCBundle.ENUM_SALEREGISTRATIONFILTERTYPE_UNRATED),
	INVALID_SALES(
			"Invalid sales",
			BCrgSDSCBundle.ENUM_SALEREGISTRATIONFILTERTYPE_INVALID);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSaleRegistrationFilterType(String aText, BCiResourceKey aLocalizationKey) {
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
