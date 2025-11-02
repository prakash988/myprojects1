package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnOwnerAreaType}
 * </p>
 * <p>
 * Description: Sales area type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.11.2021 16:06
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnOwnerAreaType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	KEY_ACCOUNT_MANAGER("K", "Key account manager", BCrgPSAFSBundle.SYSTEM_ENUM_OWNERAREATYPE_KAM),
	ZONE_MANAGER("Z", "Zone manager", BCrgPSAFSBundle.SYSTEM_ENUM_OWNERAREATYPE_ZM),
	F2M("F", "F2M", BCrgPSAFSBundle.SYSTEM_ENUM_OWNERAREATYPE_F2M),
	/* The dealer sales area type can't be assigned as the owner area. It's added for completeness */
	DEALER("D", "Dealer", BCrgPSAFSBundle.SYSTEM_ENUM_OWNERAREATYPE_DEALER);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnOwnerAreaType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnOwnerAreaType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnOwnerAreaType.values(), aItemCode);
	}
}