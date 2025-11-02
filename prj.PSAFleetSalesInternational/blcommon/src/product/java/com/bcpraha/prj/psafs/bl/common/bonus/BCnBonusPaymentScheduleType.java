package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusPaymentScheduleType}
 * </p>
 * <p>
 * Description: Bonus payment schedule type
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
public enum BCnBonusPaymentScheduleType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	WEEKLY(
			"W",
			"Weekly",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSPAYMENTSCHEDULETYPE_WEEKLY),
	MONTHLY(
			"M",
			"Monthly",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSPAYMENTSCHEDULETYPE_MONTHLY),
	YEARLY(
			"Y",
			"Yearly",
			BCrgPSAFSBundle.BONUS_ENUM_BONUSPAYMENTSCHEDULETYPE_YEARLY);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey resourceKey;

	BCnBonusPaymentScheduleType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnBonusPaymentScheduleType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusPaymentScheduleType.values(), aItemCode);
	}

}