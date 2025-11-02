package com.bcpraha.prj.sdbp.bl.common.planning.monetary;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPromoteActionSalesType}
 * </p>
 * <p>
 * Description: Promote action sales type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.02.2020 23:59
 */
@PlEnum(generateConstants = true)
public enum BCnPromoteActionSalesType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	DEALER(
			"D",
			"Dealer",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONSALESTYPE_DEALER),
	AGENCY(
			"A",
			"Agency",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONSALESTYPE_AGENCY);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPromoteActionSalesType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey) {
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
	public static BCnPromoteActionSalesType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPromoteActionSalesType.values(), aItemCode);
	}
}
