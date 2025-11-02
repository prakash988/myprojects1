package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolLevel}
 * </p>
 * <p>
 * Description: protocol level
 * <strong>WARNING: This type has to be according to the order, name and code always compatible with the type BCnPmsProtocolLevel in the psa.ws library!!!</strong>
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/19/2020 10:24 AM
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolLevel implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NATIONAL("N", "National", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLLEVEL_NATIONAL),
	LOCAL("L", "Local", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLLEVEL_LOCAL),
	DELEGATION_GRID("D", "Delegation grid", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLLEVEL_DELEGATIONGRID);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolLevel(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolLevel findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolLevel.values(), aItemCode);
	}
}
