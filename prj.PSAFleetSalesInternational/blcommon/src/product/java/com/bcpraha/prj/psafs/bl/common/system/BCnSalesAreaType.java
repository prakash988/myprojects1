package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnSalesAreaType}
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
public enum BCnSalesAreaType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	DEALER("D", "Dealer", BCrgPSAFSBundle.SYSTEM_ENUM_SALESAREATYPE_DEALER, BCnOwnerAreaType.DEALER),
	ZONE_MANAGER("Z", "Zone manager", BCrgPSAFSBundle.SYSTEM_ENUM_SALESAREATYPE_ZM, BCnOwnerAreaType.ZONE_MANAGER),
	F2M("F", "F2M leaser", BCrgPSAFSBundle.SYSTEM_ENUM_SALESAREATYPE_F2M, BCnOwnerAreaType.F2M);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnOwnerAreaType ownerAreaType;

	BCnSalesAreaType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnOwnerAreaType aOwnerAreaType) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		ownerAreaType = aOwnerAreaType;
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
	 * @return owner area type
	 */
	public BCnOwnerAreaType getOwnerAreaType() {
		return ownerAreaType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnSalesAreaType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSalesAreaType.values(), aItemCode);
	}
}