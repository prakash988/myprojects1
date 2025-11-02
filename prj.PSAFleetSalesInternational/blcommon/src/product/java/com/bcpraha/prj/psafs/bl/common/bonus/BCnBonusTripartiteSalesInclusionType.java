package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusTripartiteSalesInclusionType}
 * </p>
 * <p>
 * Description: Bonus tripartite sales inclusion type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 04.03.2022 17:55
 */
@PlEnum(generateConstants = true)
public enum BCnBonusTripartiteSalesInclusionType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	COUNTED(
			"C",
			"Counted",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSTRIPARTITESALESINCLUSIONTYPE_COUNTED),
	PAID(
			"P",
			"Paid",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSTRIPARTITESALESINCLUSIONTYPE_PAID);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey resourceKey;

	BCnBonusTripartiteSalesInclusionType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnBonusTripartiteSalesInclusionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusTripartiteSalesInclusionType.values(), aItemCode);
	}

}