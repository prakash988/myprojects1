package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolMassModificationCarModelUpdateRule}
 * </p>
 * <p>
 * Description: The protocol mass modification car model update rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 03.05.2024 10:34
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolMassModificationCarModelUpdateRule implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	REPLACE(
			"R",
			"Replace",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSMODIFICATIONDCARMODELUPDATERULE_R),
	CREATE_OR_REPLACE(
			"B",
			"Create or replace",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSMODIFICATIONDCARMODELUPDATERULE_C),
	CREATE(
			"C",
			"Create",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSMODIFICATIONDCARMODELUPDATERULE_C1),
	TERMINATE(
			"T",
					"Terminate",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSMODIFICATIONDCARMODELUPDATERULE_T),
	NONE(
			"N",
					"None",
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSMODIFICATIONDCARMODELUPDATERULE_N);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolMassModificationCarModelUpdateRule(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolMassModificationCarModelUpdateRule findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolMassModificationCarModelUpdateRule.values(), aItemCode);
	}

}