package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusState}
 * </p>
 * <p>
 * Description: Bonus state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2021 12:57
 */
@PlEnum(generateConstants = true)
public enum BCnBonusState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	IN_PROCESS("P", "In process", BCrgPSAFSBundle.BONUS_ENUM_BONUSSTATE_INPROCESS),
	ACTIVE("A", "Active", BCrgPSAFSBundle.BONUS_ENUM_BONUSSTATE_ACTIVE),
	RELEASED("L", "Released", BCrgPSAFSBundle.BONUS_ENUM_BONUSSTATE_RELEASED),
	EXPIRED("E", "Terminated", BCrgPSAFSBundle.BONUS_ENUM_BONUSSTATE_TERMINATED),
	CANCELLED("C", "Cancelled", BCrgPSAFSBundle.BONUS_ENUM_BONUSSTATE_CANCELLED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey resourceKey;

	BCnBonusState(String aItemCode, String aText, BCiResourceKey aResourceKey) {
		itemCode = aItemCode;
		text = aText;
		resourceKey = aResourceKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return resourceKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnBonusState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusState.values(), aItemCode);
	}

}