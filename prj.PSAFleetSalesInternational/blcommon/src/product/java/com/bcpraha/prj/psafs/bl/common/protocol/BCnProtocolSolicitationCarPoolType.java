package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolSolicitationCarPoolType}
 * </p>
 * <p>
 * Description: Protocol solicitation car pool type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.09.2023 9:25
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolSolicitationCarPoolType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	LEGACY(
			"L",
			"Legacy",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSOLICITATIONCARPOOLTYPE_LEGACY),
	LAST_SOLICITATION(
			"S",
			"Solicitation",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSOLICITATIONCARPOOLTYPE_LASTSOLICITAT),
	EXTERNAL(
			"E",
			"External",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSOLICITATIONCARPOOLTYPE_EXTERNAL);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolSolicitationCarPoolType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolSolicitationCarPoolType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolSolicitationCarPoolType.values(), aItemCode);
	}
}