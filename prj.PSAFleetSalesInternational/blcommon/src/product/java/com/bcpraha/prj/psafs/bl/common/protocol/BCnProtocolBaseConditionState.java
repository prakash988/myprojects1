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
 * Title: {@link BCnProtocolBaseConditionState}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2023 15:55
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolBaseConditionState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	IN_PROCESS(
			"P",
			"In process",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBASECONDITIONSTATE_INPROCESS, false),
	RELEASED(
			"R",
			"Released",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBASECONDITIONSTATE_RELEASED, true),
	ACTIVE("A", "Active", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBASECONDITIONSTATE_ACTIVE,
			true),
	EXPIRED(
			"E",
			"Expired",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBASECONDITIONSTATE_EXPIRED, true);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean released;

	BCnProtocolBaseConditionState(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey, boolean aReleased) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		released = aReleased;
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
	 * @return is released
	 */
	public boolean isReleased() {
		return released;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolBaseConditionState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolBaseConditionState.values(), aItemCode);
	}

	/**
	 * @return released states
	 */
	public static Set<BCnProtocolBaseConditionState> getReleasedStateSet() {
		return Arrays.stream(BCnProtocolBaseConditionState.values()).filter(BCnProtocolBaseConditionState::isReleased).collect(Collectors.toSet());
	}

}