package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolBehavior}
 * </p>
 * <p>
 * Description: protocol behavior
 * <strong>WARNING: This type has to be according to the order, name and code always compatible with the type BCnPmsProtocolBehavior in the psa.ws library!!!</strong>
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/3/2021 1:19 PM
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolBehavior implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	STANDARD("S", "Standard", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBEHAVIOR_STANDARD),
	TENDER("T", "Tender", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBEHAVIOR_TENDER);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolBehavior(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolBehavior findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolBehavior.values(), aItemCode);
	}
}
