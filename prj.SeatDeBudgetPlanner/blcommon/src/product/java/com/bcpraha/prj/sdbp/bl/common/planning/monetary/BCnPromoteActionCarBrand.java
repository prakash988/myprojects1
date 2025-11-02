package com.bcpraha.prj.sdbp.bl.common.planning.monetary;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPromoteActionCarBrand}
 * </p>
 * <p>
 * Description: The promote action car brand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 675 $
 * @date 29.5.2020 13:20:06
 */
@PlEnum(generateConstants = true)
public enum BCnPromoteActionCarBrand implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	SEAT_CUPRA(
			"A",
			"SEAT_CUPRA",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONCARBRAND_SEAT_CUPRA,
			null),
	SEAT(
			"S",
			"SEAT",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONCARBRAND_SEAT,
			BCnCarBrand.SEAT),
	CUPRA(
			"C",
			"CUPRA",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONCARBRAND_CUPRA,
			BCnCarBrand.CUPRA),
	AUDI(
			"U",
			"AUDI",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONCARBRAND_AUDI,
			BCnCarBrand.AUDI),
	VW_PKW(
			"V",
			"VW PKW",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONCARBRAND_VW_PKW,
			BCnCarBrand.VW_PKW),
	VW_NFZ(
			"N",
			"VW NFZ",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONCARBRAND_VW_NFZ,
			BCnCarBrand.VW_NFZ);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnCarBrand carBrand;

	BCnPromoteActionCarBrand(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnCarBrand aCarBrand) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		carBrand = aCarBrand;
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
	 * @return the carBrand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnPromoteActionCarBrand findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPromoteActionCarBrand.values(), aItemCode);
	}

}