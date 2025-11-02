package com.bcpraha.prj.sdbp.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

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
			BCrgSDBPBundle.COMMON_CAR_ENUM_BCNCARBRAND),
	CUPRA(
			"C",
			"CUPRA",
			BCrgSDBPBundle.COMMON_CAR_ENUM_BCNCARBRAND1),
	AUDI(
			"A",
			"AUDI",
			BCrgSDBPBundle.CAR_ENUM_CARBRAND_AUDI),
	VW_PKW(
			"V",
			"VW PKW",
			BCrgSDBPBundle.CAR_ENUM_CARBRAND_VW_PKW),
	VW_NFZ(
			"N",
			"VW NFZ",
			BCrgSDBPBundle.CAR_ENUM_CARBRAND_VW_NFZ);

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