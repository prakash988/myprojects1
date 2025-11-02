package com.bcpraha.prj.psafs.bl.common.protocol;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolMassOperationState}
 * </p>
 * <p>
 * Description: Protocol mass operation state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 22:53
 */

@PlEnum(generateConstants = true)
public enum BCnProtocolMassOperationState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	INITIALIZATION(
			"I",
			"Initialization",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONSTATE_INITIALIZATION,
			true),
	IN_PROCESS(
			"P",
			"In process",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONSTATE_INPROCESS, true),
	READY_FOR_EXECUTION(
			"R",
			"Ready for execution",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONSTATE_READYFOREXECUTION,
			true),
	SCHEDULED_EXECUTION(
			"S",
			"In execution",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONSTATE_SCHEDULEDEXECUTION,
			true),
	IN_EXECUTION(
			"X",
			"In execution",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONSTATE_INEXECUTION,
			true),
	EXECUTED(
			"E",
			"Executed",
			/* HPTASK roman.kunovsky 17.04.2024 14:34 rename key and value */
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONSTATE_APPROVED, false),
	CANCELLED(
			"C",
			"Cancelled",
			/* HPTASK roman.kunovsky 17.04.2024 14:34 rename key and value */
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONSTATE_REJECTED, false);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean open;

	BCnProtocolMassOperationState(String aItemCode, String aText, BCiResourceKey aLocalizationKey, boolean aOpen) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		open = aOpen;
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
	 * @return is open
	 */
	public boolean isOpen() {
		return open;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolMassOperationState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolMassOperationState.values(), aItemCode);
	}

	/**
	 * @return open states
	 */
	public static Set<BCnProtocolMassOperationState> getOpenStateSet() {
		return Arrays.stream(BCnProtocolMassOperationState.values()).filter(BCnProtocolMassOperationState::isOpen).collect(Collectors.toSet());
	}
}