package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolBaseConditionCcbType}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 15.05.2023 22:28
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolBaseConditionCcbType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	CASH(
			"C",
			"Separate",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBASECONDITIONSCCBTYPE_CASH),
	LEASER(
			"L",
			"Leaser",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBASECONDITIONSCCBTYPE_LEASER);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolBaseConditionCcbType(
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
	public static BCnProtocolBaseConditionCcbType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolBaseConditionCcbType.values(), aItemCode);
	}


}