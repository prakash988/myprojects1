package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolOperationDataConsistencyState}
 * </p>
 * <p>
 * Description: Protocol operation data consistency state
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
@PlEnum (generateConstants = true)
public enum BCnProtocolOperationDataConsistencyState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	OK(
			"O",
			"Ok",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONDATACONSISTENCYSTATE_NEW),
	WARNING(
			"W",
			"Warning",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONDATACONSISTENCYSTATE_WARNING),
	INFO(
			"I",
			"Info",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONDATACONSISTENCYSTATE_INFO),
	ERROR(
			"E",
			"Error",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONDATACONSISTENCYSTATE_CANCELL),
	UNKNOWN(
			"U",
			"Unknown",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONDATACONSISTENCYSTATE_UNKNOWN);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolOperationDataConsistencyState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolOperationDataConsistencyState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolOperationDataConsistencyState.values(), aItemCode);
	}
}