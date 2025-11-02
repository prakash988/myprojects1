package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolMassOperationContext}
 * </p>
 * <p>
 * Description: The protocol mass operation context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 10:54
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolMassOperationContext implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	GLOBAL(
			"G",
			"Global",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONCONTEXT_GLOBAL),
	PROTOCOL_CREATION(
			"C",
			"Protocol creation",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONCONTEXT_PROTOCOLCREATION),
	PROTOCOL_MODIFICATION(
			"M",
			"Protocol modification",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONCONTEXT_PROTOCOLMODIFICA);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolMassOperationContext(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolMassOperationContext findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolMassOperationContext.values(), aItemCode);
	}

}