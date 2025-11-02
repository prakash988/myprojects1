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
 * Title: {@link BCnProtocolRequestState}
 * </p>
 * <p>
 * Description: Protocol request state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/23/2020 10:41 AM
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolRequestState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CREATED("C", "Created", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTSTATE_CREATED, true),
	INITIALIZATION(
			"I",
			"Initialization",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTSTATE_INITIALIZATION, true),
	WAITING(
			"W",
			"In process",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTSTATE_INPROCESS, true),
	WAITING_FOR_FINANCE(
			"F",
			"Waiting for finance",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTSTATE_WAITINGFORFINANCE, true),
	APPROVED_BY_FINANCE("P", "Approved by finance", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTSTATE_APPROVEDBYFINANCE, true),
	DENIED_BY_FINANCE("D", "Denied by finance", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTSTATE_DENIEDBYFINANCE, true),
	APPROVED(
			"A",
			"Approved",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTSTATE_APPROVED, false),
	REJECTED(
			"R",
			"Rejected",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREQUESTSTATE_REJECTED, false);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean isOpen;

	BCnProtocolRequestState(String aItemCode, String aText, BCiResourceKey aLocalizationKey, boolean aIsOpen) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		isOpen = aIsOpen;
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
	 * @return is open
	 */
	public boolean isOpen() {
		return isOpen;
	}

	/**
	 * @return open states
	 */
	public static Set<BCnProtocolRequestState> getOpenStateSet() {
		return Arrays.stream(BCnProtocolRequestState.values()).filter(BCnProtocolRequestState::isOpen).collect(Collectors.toSet());
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolRequestState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolRequestState.values(), aItemCode);
	}
}