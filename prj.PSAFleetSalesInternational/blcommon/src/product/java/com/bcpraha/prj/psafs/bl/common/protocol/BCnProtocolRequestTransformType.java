package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolRequestTransformType}
 * </p>
 * <p>
 * Description: protocol request transform type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.11.2020 21:45:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolRequestTransformType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	CHANGED_VALIDITY(
			"V",
			"Changed validity",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTTRANSFORMTYPE_CHANGEDVALIDITY),
	NEW_CAR_MODEL(
			"N",
			"New car model",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTTRANSFORMTYPE_NEWCARMODEL),
	REPLACE_CAR_MODEL(
			"R",
			"Replace car model",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTTRANSFORMTYPE_REPLACECARMODEL),
	CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS(
			"O",
			"Changed options or versions",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTTRANSFORMTYPE_CHANGEDOPTIONSOR),
	CHANGED_DISCOUNT(
			"D",
			"Changed discount",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTTRANSFORMTYPE_CHANGEDDISCOUNT);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolRequestTransformType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolRequestTransformType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolRequestTransformType.values(), aItemCode);
	}
}