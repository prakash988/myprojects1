package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolMassOperationGroupType}
 * </p>
 * <p>
 * Description: Protocol mass operation group type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.04.2024 14:53
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolMassOperationGroupType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PROTOCOL_BASE_CONDITION(
			"B",
			"Protocol base condition",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONGROUPTYPE_PROTOCOLBASECO),
	GLOBAL(
			"G",
			"Global",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSOPERATIONGROUPTYPE_GLOBAL);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolMassOperationGroupType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolMassOperationGroupType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolMassOperationGroupType.values(), aItemCode);
	}

}