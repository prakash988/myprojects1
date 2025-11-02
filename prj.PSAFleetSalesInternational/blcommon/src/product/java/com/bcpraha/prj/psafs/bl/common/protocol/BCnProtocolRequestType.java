package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolRequestType}
 * </p>
 * <p>
 * Description: protocol request type
 * <strong>WARNING: This type has to be according to the order, name and code always compatible with the type BCnPmsProtocolRequestType in the psa.ws library!!!</strong>
 *
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/23/2020 10:48 AM
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolRequestType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	REQUEST_FOR_DISCOUNT(
			"R",
			"Request for discount",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTTYPE_REQUESTFORDISCOUNT),
	SOLICITATION(
			"S",
			"Solicitation",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTTYPE_SOLICITATION),
	REQUEST_FOR_CANCELLATION(
			"C",
			"Cancellation",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTTYPE_REQUESTFORCANCELLATION);
//	SPLIT_OF_BASE_CONDITIONS(
//			"B",
//			"Split of the base conditions",
//			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTTYPE_SPLITOFBASECONDITION);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolRequestType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolRequestType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolRequestType.values(), aItemCode);
	}
}