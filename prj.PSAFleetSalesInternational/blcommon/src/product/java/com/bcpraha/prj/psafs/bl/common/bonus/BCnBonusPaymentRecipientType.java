package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusPaymentRecipientType}
 * </p>
 * <p>
 * Description: Bonus payment recipient type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 04.08.2021 12:46
 */
@PlEnum(generateConstants = true)
public enum BCnBonusPaymentRecipientType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CUSTOMER(
			"C",
			"Customer",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSPAYMENTRECIPIENTTYPE_CUSTOMER),
	ALL_BONUS_RECIPIENTS(
			"R",
			"All bonus recipients",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSPAYMENTRECIPIENTTYPE_ALLBONUSRECIPENTS);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey resourceKey;

	BCnBonusPaymentRecipientType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnBonusPaymentRecipientType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusPaymentRecipientType.values(), aItemCode);
	}

}