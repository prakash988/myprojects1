package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolBaseConditionTcoUsageType}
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
public enum BCnProtocolBaseConditionTcoUsageType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	PROTOCOL_BASE_CONDITION(
			"P",
			"Protocol base condition",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBASECONDITIONSTCOUSAGETYPE_PROTOCOLBA),
	LEASER(
			"L",
			"Leaser",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBASECONDITIONSTCOUSAGETYPE_LEASER);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolBaseConditionTcoUsageType(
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
	public static BCnProtocolBaseConditionTcoUsageType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolBaseConditionTcoUsageType.values(), aItemCode);
	}


}