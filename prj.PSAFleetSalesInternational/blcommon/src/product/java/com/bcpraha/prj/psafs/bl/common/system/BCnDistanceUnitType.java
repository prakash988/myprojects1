package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnDistanceUnitType}
 * </p>
 * <p>
 * Description: The distance unit type.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev: 367 $
 * @date 06.07.2021 23:00:24
 */
@PlEnum(generateConstants = true)
public enum BCnDistanceUnitType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	KM("K", "Km",
			BCrgPSAFSBundle.SYSTEM_ENUM_DISTANCEUNITTYPE_KM),
	MILE("M", "Mile",
			BCrgPSAFSBundle.SYSTEM_ENUM_DISTANCEUNITTYPE_MILE);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey resourceKey;

	BCnDistanceUnitType(
			final String aItemCode,
			final String aText,
			BCiResourceKey aResourceKey) {
		this.text = aText;
		this.itemCode = aItemCode;
		resourceKey = aResourceKey;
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
	public String getName() {
		return name();
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return resourceKey;
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnDistanceUnitType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnDistanceUnitType.values(), aItemCode);
	}

}