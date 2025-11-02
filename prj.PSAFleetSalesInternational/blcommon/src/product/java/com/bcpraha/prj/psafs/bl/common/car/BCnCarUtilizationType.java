package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarUtilizationType}
 * </p>
 * <p>
 * Description: Car utilization type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 12:17
 */
@PlEnum(generateConstants = true)
public enum BCnCarUtilizationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PASSENGER_CAR(
			"P",
			"Pasenger carr",
			BCrgPSAFSBundle.BONUS_ENUM_CARUTILIZATIONTYPE_PASSENGERCAR),
	COMMERCIAL_CAR(
			"C",
			"Commercial car",
			BCrgPSAFSBundle.BONUS_ENUM_CARUTILIZATIONTYPE_COMMERCIALCAR);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarUtilizationType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCarUtilizationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarUtilizationType.values(), aItemCode);
	}

}