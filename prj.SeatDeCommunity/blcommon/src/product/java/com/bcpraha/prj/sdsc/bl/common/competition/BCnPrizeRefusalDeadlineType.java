package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnPrizeRefusalDeadlineType}
 * </p>
 * <p>
 * Description: The prize refusal deadline type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 13.5.2019 9:19:06
 */

@PlEnum(generateConstants = true)
public enum BCnPrizeRefusalDeadlineType implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	NONE("N", "None", BCrgSDSCBundle.ENUM_PRIZEREFUSALDEADLINETYPE_NONE),
	HOURS(
			"H",
			"Hours",
			BCrgSDSCBundle.ENUM_PRIZEREFUSALDEADLINETYPE_HOURS),
	DAYS(
			"D",
			"Days",
			BCrgSDSCBundle.ENUM_PRIZEREFUSALDEADLINETYPE_DAYS),
	ABSOLUTE(
			"A",
			"Absolute",
			BCrgSDSCBundle.ENUM_PRIZEREFUSALDEADLINETYPE_ABSOLUTE);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPrizeRefusalDeadlineType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	 * @return Registration type by code
	 */
	public static BCnPrizeRefusalDeadlineType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnPrizeRefusalDeadlineType.values(), aItemCode);
	}

}
