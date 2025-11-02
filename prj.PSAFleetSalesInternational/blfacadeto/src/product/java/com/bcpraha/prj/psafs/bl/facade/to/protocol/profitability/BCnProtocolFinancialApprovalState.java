package com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolFinancialApprovalState}
 * </p>
 * <p>
 * Description: Protocol financial approval state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.08.2022 12:33
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolFinancialApprovalState implements BCiLocalizedEnumItem {

	NONE("None", BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLFINANCIALAPPROVALSTATE_NONE),
	IN_PROCESS(
			"In process",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLFINANCIALAPPROVALSTATE_INPROCESS),
	APPROVED(
			"Approved",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLFINANCIALAPPROVALSTATE_APPROVED),
	REJECTED(
			"Rejected",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLFINANCIALAPPROVALSTATE_REJECTED);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolFinancialApprovalState(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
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

}