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
 * Title: {@link BCnProtocolState}
 * </p>
 * <p>
 * Description: Protocol state
 * <strong>WARNING: This type has to be according to the order, name and code always compatible with the type BCnPmsProtocolState in the psa.ws library!!!</strong>
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 22.9.2020 21:43:06
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	CREATING("X", "Creating", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_CREATE, false, true, true),
	IN_PROCESS("P", "In process", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_APPLIED, false, true, true),
	WAITING_FOR_FINANCE("B", "Waiting for finance", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_BACKOFFICEPROCESSING, false, true, true),
	APPROVED_BY_FINANCE("O", "Approved by finance", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSTATE_APPROVEDBYFINANCE, false, true, true),
	DENIED_BY_FINANCE("D", "Refused by finance", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSTATE_DENIEDBYFINANCE, false, true, true),
	WAITING_FOR_CUSTOMER("W", "Waiting for customer", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSTATE_WAITINGFORCUSTOMER, false, true, true),
	RELEASED("L", "Released", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_RELEASED, true, true, true),
	ACTIVE("A", "Active", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_ACTIVE, true, true, true),
	EXPIRED("E", "Expired", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_EXPIRED, true, false, true),
	REFUSED("F", "Refused", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_REFUSED, false, false, false),
	CANCELED("C", "Canceled", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_CANCELED, false, false, false);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean released;
	private final boolean open;
	private final boolean valid;

	BCnProtocolState(String aItemCode, String aText, BCiResourceKey aLocalizationKey, boolean aReleased, boolean aOpen, boolean aValid) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		released = aReleased;
		open = aOpen;
		valid = aValid;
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
	 * @return released
	 */
	public boolean isReleased() {
		return released;
	}

	/**
	 * @return is open
	 */
	public boolean isOpen() {
		return open;
	}

	/**
	 * @return valid
	 */
	public boolean isValid() {
		return valid;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolState.values(), aItemCode);
	}

	/**
	 * @return open states
	 */
	public static BCnProtocolState[] getOpenStates() {
		return Arrays.stream(BCnProtocolState.values()).filter(BCnProtocolState::isOpen).toArray(BCnProtocolState[]::new);
	}

	/**
	 * @return open states
	 */
	public static Set<BCnProtocolState> getOpenStateSet() {
		return Arrays.stream(BCnProtocolState.values()).filter(BCnProtocolState::isOpen).collect(Collectors.toSet());
	}

	/**
	 * @return valid states
	 */
	public static BCnProtocolState[] getValidStates() {
		return Arrays.stream(BCnProtocolState.values()).filter(BCnProtocolState::isValid).toArray(BCnProtocolState[]::new);
	}

	/**
	 * @return valid states
	 */
	public static Set<BCnProtocolState> getValidStateSet() {
		return Arrays.stream(BCnProtocolState.values()).filter(BCnProtocolState::isValid).collect(Collectors.toSet());
	}

	/**
	 * @return valid states
	 */
	public static BCnProtocolState[] getReleasedStates() {
		return Arrays.stream(BCnProtocolState.values()).filter(BCnProtocolState::isReleased).toArray(BCnProtocolState[]::new);
	}

	/**
	 * @return valid states
	 */
	public static Set<BCnProtocolState> getReleasedStateSet() {
		return Arrays.stream(BCnProtocolState.values()).filter(BCnProtocolState::isReleased).collect(Collectors.toSet());
	}

}