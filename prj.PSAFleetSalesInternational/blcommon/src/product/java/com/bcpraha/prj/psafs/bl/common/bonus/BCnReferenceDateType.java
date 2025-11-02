package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnReferenceDateType}
 * </p>
 * <p>
 * Description: Reference date type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 2:23 PM
 */
@PlEnum(generateConstants = true)
public enum BCnReferenceDateType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	// Phase 2
	//FIXED("F", "Fixed", BCrgPSAFSBundle.BONUS_ENUM_REFERENCEDATETYPE_FIXED),

	ORDER("O", "Order", BCrgPSAFSBundle.BONUS_ENUM_REFERENCEDATETYPE_ORDER),
	DELIVERY("D", "Delivery", BCrgPSAFSBundle.BONUS_ENUM_REFERENCEDATETYPE_DELIVERY),
	REGISTRATION(
			"R",
			"Registration",
			BCrgPSAFSBundle.BONUS_ENUM_REFERENCEDATETYPE_REGISTRATION);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnReferenceDateType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnReferenceDateType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnReferenceDateType.values(), aItemCode);
	}
}