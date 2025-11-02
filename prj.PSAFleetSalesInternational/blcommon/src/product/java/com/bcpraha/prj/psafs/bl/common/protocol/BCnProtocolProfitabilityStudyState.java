package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolProfitabilityStudyState}
 * </p>
 * <p>
 * Description: Protocol profitability study state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.06.2021 10:28
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolProfitabilityStudyState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NOT_STARTED("N", "Not started", BCrgPSAFSBundle.ENUM_PROTOCOL_PROFITABILITY_NOTSTARTED),
	IN_PROCESS("P", "In process", BCrgPSAFSBundle.ENUM_PROTOCOL_PROFITABILITY_INPROCESS),
	ERROR(
			"E",
			"Error",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROFITABILITY_PROFITABILITYSTUDYSTATE_ERROR),
	VALIDATED("V", "Validated", BCrgPSAFSBundle.ENUM_PROTOCOL_PROFITABILITY_VALIDATED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolProfitabilityStudyState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	 * @return type by item code
	 */
	public static BCnProtocolProfitabilityStudyState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolProfitabilityStudyState.values(), aItemCode);
	}

}