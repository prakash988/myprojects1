package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolBuybackType}
 * </p>
 * <p>
 * Description: protocol buyback type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 8.10.2020 12:16:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolBuybackType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NO_BUYBACK(
			"N",
			"No buyback",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBUYBACKTYPE_NOBUYBACK),
	SHORT_TERM_LEASER(
			"S",
			"Short Term Leaser",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBUYBACKTYPE_STL),
	LONG_TERM_LEASER(
			"L",
			"Long Term Leaser",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBUYBACKTYPE_LTL);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolBuybackType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolBuybackType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolBuybackType.values(), aItemCode);
	}
}
