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
 * Title: {@link BCnScoringGroupState}
 * </p>
 * <p>
 * Description: Scoring group state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 11:47
 */
@PlEnum(generateConstants = true)
public enum BCnScoringGroupState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	IN_PROCESS("P", "In process",	BCrgPSAFSBundle.PROTOCOL_ENUM_SCORINGGROUPSTATE_INPROCESS, false),
	RELEASED("R", "Released",	BCrgPSAFSBundle.PROTOCOL_ENUM_SCORINGGROUPSTATE_RELEASED, true),
	ACTIVE("A", "Active",	BCrgPSAFSBundle.PROTOCOL_ENUM_SCORINGGROUPSTATE_ACTIVE, true),
	EXPIRED("E", "Expired",	BCrgPSAFSBundle.PROTOCOL_ENUM_SCORINGGROUPSTATE_EXPIRED, true);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean released;

	BCnScoringGroupState(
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
	public static BCnScoringGroupState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnScoringGroupState.values(), aItemCode);
	}

	/**
	 * @return released states
	 */
	public static Set<BCnScoringGroupState> getReleasedStateSet() {
		return Arrays.stream(BCnScoringGroupState.values()).filter(BCnScoringGroupState::isReleased).collect(Collectors.toSet());
	}
}