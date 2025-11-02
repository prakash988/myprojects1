package com.bcpraha.prj.sdbp.bl.common.planning.volume;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPotentialVolumePlanningSectionType}
 * </p>
 * <p>
 * Description: Potential volume planning section type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.09.2021 13:58
 */
@PlEnum(generateConstants = true)
public enum BCnPotentialVolumePlanningSectionType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CUSTOMER_DELIVERY(
			"C",
			"Customer",
			BCrgSDBPBundle.PLANNING_VOLUME_ENUM_POTENTIALVOLUMEPLANNINGSECTIONTYPE_CUS),
	STOCK_ARRIVAL(
			"U",
			"Stock arrival",
			BCrgSDBPBundle.PLANNING_VOLUME_ENUM_POTENTIALVOLUMEPLANNINGSECTIONTYPE_STO),
	DEALER_DELIVERY(
			"D",
			"Stock",
			BCrgSDBPBundle.PLANNING_VOLUME_ENUM_POTENTIALVOLUMEPLANNINGSECTIONTYPE_DEA),
	IMPORTER_ARRIVAL(
			"I",
			"Import",
			BCrgSDBPBundle.PLANNING_VOLUME_ENUM_POTENTIALVOLUMEPLANNINGSECTIONTYPE_IMP);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPotentialVolumePlanningSectionType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnPotentialVolumePlanningSectionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPotentialVolumePlanningSectionType.values(), aItemCode);
	}

}
