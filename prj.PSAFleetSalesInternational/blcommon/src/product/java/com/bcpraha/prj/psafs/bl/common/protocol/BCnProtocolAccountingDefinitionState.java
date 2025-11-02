package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolAccountingDefinitionState}
 * </p>
 * <p>
 * Description: Protocol accounting definition state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.05.2023 9:47
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolAccountingDefinitionState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	NEW(
			"N",
			"New",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLACCOUNTINGDEFINITIONSTATE_NEW),
	ACTIVE(
			"A",
			"Active",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLACCOUNTINGDEFINITIONSTATE_ACTIVE),
	TERMINATED(
			"T",
			"Expired",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLACCOUNTINGDEFINITIONSTATE_TERMINATED),
	INACTIVE(
			"I",
			"Inactive",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLACCOUNTINGDEFINITIONSTATE_INACTIVE),
	OUTDATED(
			"O",
			"Active",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLBASECONDITIONSTATE_OUTDATED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolAccountingDefinitionState(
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
	public static BCnProtocolAccountingDefinitionState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolAccountingDefinitionState.values(), aItemCode);
	}

}