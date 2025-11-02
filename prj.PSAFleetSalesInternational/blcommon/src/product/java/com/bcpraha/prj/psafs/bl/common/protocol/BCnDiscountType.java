package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnDiscountType}
 * </p>
 * <p>
 * Description: The discount type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 8.10.2020 12:16:00
 */
@PlEnum(generateConstants = true)
public enum BCnDiscountType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	DISCOUNT_WITHOUT_OPTIONS(
			"N",
			"Discount without options",
			BCrgPSAFSBundle.PROTOCOL_ENUM_DISCOUNTTYPE_WITHOUTOPTIONS),
	DISCOUNT_WITH_OPTIONS(
			"O",
			"Discount with options",
			BCrgPSAFSBundle.PROTOCOL_ENUM_DISCOUNTTYPE_WITHOPTIONS);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnDiscountType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnDiscountType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnDiscountType.values(), aItemCode);
	}
}