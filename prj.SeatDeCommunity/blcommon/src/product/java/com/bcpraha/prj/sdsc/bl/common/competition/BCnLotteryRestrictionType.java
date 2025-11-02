package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnLotteryRestrictionType}
 * </p>
 * <p>
 * Description: Types of lottery restrictions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 31.10.2017 15:36:06
 */
@PlEnum(generateConstants = true)
public enum BCnLotteryRestrictionType implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	LOTTERY("L", "Lottery", BCrgSDSCBundle.ENUM_LOTTERYRESTRICTIONTYPE_LOTTERY),
	LOTTERY_PERIOD(
			"P",
			"Lottery period",
			BCrgSDSCBundle.ENUM_LOTTERYRESTRICTIONTYPE_LOTTERYPERIOD),
	LOTTERY_PRIZE_CATEGORY(
			"C",
			"Lottery prize category",
			BCrgSDSCBundle.ENUM_LOTTERYRESTRICTIONTYPE_PRIZECATEGORY);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnLotteryRestrictionType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return the item type by code
	 */
	public static BCnLotteryRestrictionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnLotteryRestrictionType.values(), aItemCode);
	}

}
