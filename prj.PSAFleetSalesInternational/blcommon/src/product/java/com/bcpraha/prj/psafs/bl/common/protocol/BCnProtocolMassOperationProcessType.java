package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolMassOperationProcessType}
 * </p>
 * <p>
 * Description: Protocol mass operation process type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.05.2024 14:36
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolMassOperationProcessType implements BCiLocalizedEnumItem {

	DATA_CONSISTENCY_CALCULATION(
			"Data consistency calculation",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONPROCESSTYPE_DATACONSISTE),
	EXECUTION(
			"Execution",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONPROCESSTYPE_EXECUTION);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolMassOperationProcessType(String aText, BCiResourceKey aLocalizationKey) {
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}
}