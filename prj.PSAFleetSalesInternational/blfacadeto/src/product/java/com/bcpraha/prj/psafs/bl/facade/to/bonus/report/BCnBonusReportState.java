package com.bcpraha.prj.psafs.bl.facade.to.bonus.report;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnBonusReportState}
 * </p>
 * <p>
 * Description: Protocol report state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.05.2021 15:42
 */
@PlEnum(generateConstants = true)
public enum BCnBonusReportState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* HPTASK simon.kohout 18.03.2022 15:08 create specific localizations - common enums? */
	NOT_GENERATED(
			"N",
			"Not generated",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREPORTSTATE_NOTGENERATED),
	GENERATED("G", "Generated", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREPORTSTATE_GENERATED),
	OUTDATED(
			"O",
			"Outdated",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLREPORTSTATE_OUTDATED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBonusReportState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnBonusReportState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusReportState.values(), aItemCode);
	}

}
