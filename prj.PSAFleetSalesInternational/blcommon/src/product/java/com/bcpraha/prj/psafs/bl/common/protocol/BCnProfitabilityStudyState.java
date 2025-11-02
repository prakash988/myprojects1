package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProfitabilityStudyState}
 * </p>
 * <p>
 * Description: profitability study state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/14/2021 12:48 AM
 */
@PlEnum(generateConstants = true)
public enum BCnProfitabilityStudyState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CREATED(
			"C",
			"Created",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROFITABILITYSTUDYSTATE_CREATED),
	IN_PROCESS(
			"P",
			"In process",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROFITABILITYSTUDYSTATE_INPROCESS),
	REJECTED(
			"R",
			"Rejected",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROFITABILITYSTUDYSTATE_REJECTED),
	VALIDATED(
			"V",
			"Validated",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROFITABILITYSTUDYSTATE_VALIDATED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProfitabilityStudyState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProfitabilityStudyState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProfitabilityStudyState.values(), aItemCode);
	}
}