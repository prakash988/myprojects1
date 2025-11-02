package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusRecipientType}
 * </p>
 * <p>
 * Description: Bonus recipient type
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
public enum BCnBonusRecipientType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CUSTOMER("C", "Customer", BCrgPSAFSBundle.BONUS_ENUM_BONUSRECIPIENTTYPE_CUSTOMER),
	LEASER("L", "Leaser", BCrgPSAFSBundle.BONUS_ENUM_BONUSRECIPIENTTYPE_LEASER),
	BROKER("B", "Broker", BCrgPSAFSBundle.BONUS_ENUM_BONUSRECIPIENTTYPE_BROKER);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey resourceKey;

	BCnBonusRecipientType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnBonusRecipientType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusRecipientType.values(), aItemCode);
	}

}