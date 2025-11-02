package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolAuthorizationRestrictionValueType}
 * </p>
 * <p>
 * Description: The restriction value type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 15:04:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolAuthorizationRestrictionValueType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PERCENTAGE(
			"P",
			"Percentage",
			BCrgPSAFSBundle.PROTOCOL_ENUM_DISCOUNTVALUETYPE_PERCENTAGE),
	AMOUNT(
			"A",
			"Amount",
			BCrgPSAFSBundle.PROTOCOL_ENUM_DISCOUNTVALUETYPE_AMOUNT);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolAuthorizationRestrictionValueType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolAuthorizationRestrictionValueType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolAuthorizationRestrictionValueType.values(), aItemCode);
	}
}