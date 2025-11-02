package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolRequestCarModelState}
 * </p>
 * <p>
 * Description: Protocol request car model state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.11.2020 21:51:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolRequestCarModelState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NONE(
			"N",
			"Not modified",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTCARMODELSTATE_NONE),
	PENDING(
			"P",
			"Pending",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTCARMODELSTATE_PENDING),
	ACCEPTED(
			"A",
			"Accepted",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTCARMODELSTATE_ACCEPTED),
	REJECTED(
			"R",
			"Rejected",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTCARMODELSTATE_REJECTED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolRequestCarModelState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolRequestCarModelState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolRequestCarModelState.values(), aItemCode);
	}
}
