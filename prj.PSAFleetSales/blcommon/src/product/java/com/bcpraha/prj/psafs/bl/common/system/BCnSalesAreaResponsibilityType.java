package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnSalesAreaResponsibilityType}
 * </p>
 * <p>
 * Description: The sales area responsibility type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 26.3.2015 09:06:06
 * @version $Rev: 365 $
 */

@PlEnum(generateConstants = true, generateFields = true)
public enum BCnSalesAreaResponsibilityType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	NONE("N", "None", BCrgPSAFSBundle.SYSTEM_ENUM_SALESAREARESPONSIBILITY_NONE),
	KEY_ACCOUNT_MANAGER("K", "Key account manager", BCrgPSAFSBundle.SYSTEM_ENUM_SALESAREARESPONSIBILITY_KAM),
	B2B_SMALL_FLEET("B", "B2B small fleet", BCrgPSAFSBundle.SYSTEM_ENUM_SALESAREARESPONSIBILITY_B2B);
	/* @formatter:on */

	/**
	 * Resolves a sales area responsibility type for the given user role
	 * 
	 * @param aUserRole user role
	 * @return resolved type
	 */
	public static BCnSalesAreaResponsibilityType forUserRole(BCnUserRole aUserRole) {
		if (aUserRole == null) {
			return null;
		}
		switch (aUserRole) {
		case KEY_ACCOUNT_MANAGER:
			return BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER;
		case B2B_SMALL_FLEET:
			return BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET;
		default:
			return null;
		}
	}

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSalesAreaResponsibilityType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnSalesAreaResponsibilityType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSalesAreaResponsibilityType.values(), aItemCode);
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem#getLocalizationKey()
	 */
	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

}
