package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolAuthorizationLevel}
 * </p>
 * <p>
 * Description: The protocol authorization level
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 14:41:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolAuthorizationLevel implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	SUPERVISOR("S", "Supervisor/POA", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONLEVEL_SUPERVISOR),
	BACK_OFFICE("B", "Backoffice", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONLEVEL_BACKOFFICE),
	HEAD_OF_KEY_ACCOUNT_MANAGER("H", "Head of NKAM", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONLEVEL_HKAM),
	KEY_ACCOUNT_MANAGER("K", "NKAM", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONLEVEL_KAM),
	HEAD_OF_ZONE_MANAGER("E", "Head of ZM", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONLEVEL_HZM),
	ZONE_MANAGER("Z", "ZM", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONLEVEL_ZM);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolAuthorizationLevel(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolAuthorizationLevel findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolAuthorizationLevel.values(), aItemCode);
	}
}