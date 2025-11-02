package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolHistoryChangeType}
 * </p>
 * <p>
 * Description: protocol history change type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 19.05.2021 23:46:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolHistoryChangeType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	PROTOCOL(
			"P",
			"Protocol",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLHISTORYCHANGETYPE_PROTOCOL),
	PROTOCOL_CAR_MODEL(
			"C",
			"Protocol car model",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLHISTORYCHANGETYPE_PROTOCOLCARMODEL),
	PROTOCOL_DEALER_ACCESS(
			"D",
			"Protocol dealer access",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLHISTORYCHANGETYPE_PROTOCOLDEALERACCESS),
	PROTOCOL_LEASER(
			"L",
					"Protocol leaser",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLHISTORYCHANGETYPE_PROTOCOLLEASER),
	PROTOCOL_BENEFIT(
			"B",
					"Protocol benefit",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLHISTORYCHANGETYPE_PROTOCOLBENEFIT),
	PROTOCOL_REQUEST(
			"R",
					"Protocol request",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLHISTORYCHANGETYPE_PROTOCOLREQUEST),
	FINANCIAL_APPROVAL(
			"F",
					"Financial approval",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLHISTORYCHANGETYPE_FINANCIALAPPROVAL);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolHistoryChangeType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolHistoryChangeType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolHistoryChangeType.values(), aItemCode);
	}
}