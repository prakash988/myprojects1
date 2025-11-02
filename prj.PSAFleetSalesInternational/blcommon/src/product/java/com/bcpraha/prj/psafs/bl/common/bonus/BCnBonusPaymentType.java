package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusPaymentType}
 * </p>
 * <p>
 * Description: Bonus payment type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.03.2022 10:17
 */
public enum BCnBonusPaymentType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	ORIGINAL("O", "Original", BCrgPSAFSBundle.BONUS_ENUM_BONUSPAYMENTTYPE_ORIGINAL),
	DELTA("D", "Delta", BCrgPSAFSBundle.BONUS_ENUM_BONUSPAYMENTTYPE_ORIGINAL1);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey resourceKey;

	BCnBonusPaymentType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnBonusPaymentType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusPaymentType.values(), aItemCode);
	}

}