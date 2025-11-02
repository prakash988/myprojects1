package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolOperationType}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 10:54
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolOperationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NEW("N", "New protocol", BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONTYPE_NEW),
	NEW_INVALID("I", "Invalid", BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONTYPE_INVALID),
	TERMINATED(
			"T",
			"Terminated protocol",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONTYPE_TERMINATED),
	REFUSED(
			"C",
			"Cancelled/rejected protocol",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONTYPE_CANCELLED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolOperationType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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
	public String getText() {
		return text;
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
	public static BCnProtocolOperationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolOperationType.values(), aItemCode);
	}

}