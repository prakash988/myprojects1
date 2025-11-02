package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolOperationExecutionState}
 * </p>
 * <p>
 * Description: Protocol mass operation execution state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.05.2024 11:56
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolOperationExecutionState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NONE(
			"N",
			"None",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONEXECUTIONSTATE_NONE),
	IN_PROCESS(
			"P",
			"In process",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONEXECUTIONSTATE_INPROCESS),
	DONE(
			"D",
			"Done",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIONEXECUTIONSTATE_DONE),
	ERROR(
			"E",
			"Error",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLOPERATIOEXECUTIONNSTATE_ERROR);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolOperationExecutionState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolOperationExecutionState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolOperationExecutionState.values(), aItemCode);
	}
}