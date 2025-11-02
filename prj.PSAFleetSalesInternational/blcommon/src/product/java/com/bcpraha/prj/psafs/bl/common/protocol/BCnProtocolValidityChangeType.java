package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolValidityChangeType}
 * </p>
 * <p>
 * Description: The protocol validity change type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.05.2024 16:39
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolValidityChangeType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	EXTENSION("E", "Extension", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLVALIDITYCHANGETYPE_EXTENSION),
	REDUCTION("R", "Reduction", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLVALIDITYCHANGETYPE_REDUCTION),
	NO_CHANGE("N", "No change", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLVALIDITYCHANGETYPE_NOCHANGE);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolValidityChangeType(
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
	public static BCnProtocolValidityChangeType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolValidityChangeType.values(), aItemCode);
	}

}