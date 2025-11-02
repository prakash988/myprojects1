package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarModelOptionType}
 * </p>
 * <p>
 * Description: car model option type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2021 12:14 PM
 */
@PlEnum(generateConstants = true)
public enum BCnCarModelOptionType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	OPTION("O", "Option", BCrgPSAFSBundle.CAR_ENUM_CARMODELOPTION_OPTION),
	COLOR_AND_TRIM(
			"C",
			"Color and trim",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELOPTION_COLORANDTRIM),
	METALLIC_PAINT(
			"M",
			"Metallic paint",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELOPTION_METALLICPAINT),
	PACKAGE("P", "Package", BCrgPSAFSBundle.CAR_ENUM_CARMODELOPTION_PACKAGE);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarModelOptionType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCarModelOptionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarModelOptionType.values(), aItemCode);
	}
}