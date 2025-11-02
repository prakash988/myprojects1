package com.bcpraha.prj.sdsc.bl.common.sale;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnCarBrand}
 * </p>
 * <p>
 * Description: The car brand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.02.2019 15:59
 */
@PlEnum(generateConstants = true)
public enum BCnCarBrand implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	SEAT(
			"S",
			"SEAT",
			BCrgSDSCBundle.COMMON_CAR_ENUM_CARBRAND_SEAT),
	CUPRA(
			"C",
			"CUPRA",
			BCrgSDSCBundle.COMMON_CAR_ENUM_CARBRAND_CUPRA);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarBrand(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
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
	public static BCnCarBrand findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarBrand.values(), aItemCode);
	}
}
