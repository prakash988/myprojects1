package com.bcpraha.prj.sdsc.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnUserState}
 * </p>
 * <p>
 * Description: Types of the user state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2962 $
 * @date 15.10.2018 21:18:06
 */
public enum BCnUserState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	ACTIVE("A", "Active", BCrgSDSCBundle.ENUM_USERSTATE_ACTIVE),
	INACTIVE("I", "Inactive", BCrgSDSCBundle.ENUM_USERSTATE_INACTIVE),
	WITHDRAWN("W", "Withdrawn", BCrgSDSCBundle.ENUM_USERSTATE_WITHDRAWN);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnUserState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	 * @return Item by code
	 */
	public static BCnUserState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnUserState.values(), aItemCode);
	}

}
