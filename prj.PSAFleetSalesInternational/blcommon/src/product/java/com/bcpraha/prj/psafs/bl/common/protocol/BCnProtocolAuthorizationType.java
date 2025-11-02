package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolAuthorizationType}
 * </p>
 * <p>
 * Description: The protocol authorization type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 27.4.2022 11:10:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolAuthorizationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	DISCOUNT("D", "Discount", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONTYPE_DISCOUNT),
	MARGIN("M", "Margin", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONTYPE_MARGIN);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolAuthorizationType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolAuthorizationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolAuthorizationType.values(), aItemCode);
	}
}