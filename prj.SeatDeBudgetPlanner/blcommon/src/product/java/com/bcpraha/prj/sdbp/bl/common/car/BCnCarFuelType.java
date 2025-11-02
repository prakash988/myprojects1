package com.bcpraha.prj.sdbp.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnCarFuelType}
 * </p>
 * <p>
 * Description: The car fuel type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/31/2021 6:01 PM
 */
@PlEnum(generateConstants = true)
public enum BCnCarFuelType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	PETROL("B", "Petrol", BCrgSDBPBundle.CAR_ENUM_CARFUELTYPE_PETROL),
	DIESEL("D", "Diesel", BCrgSDBPBundle.CAR_ENUM_CARFUELTYPE_DIESEL),
	GAS("G", "Gas", BCrgSDBPBundle.CAR_ENUM_CARFUELTYPE_GAS),
	ELECTRIC("E", "Electric", BCrgSDBPBundle.CAR_ENUM_CARFUELTYPE_ELECTRIC),
	HYBRID("H", "Hybrid", BCrgSDBPBundle.CAR_ENUM_CARFUELTYPE_HYBRID);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarFuelType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCarFuelType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarFuelType.values(), aItemCode);
	}

}