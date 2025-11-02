package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolFinancingType}
 * </p>
 * <p>
 * Description: Protocol financing type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 246 $
 * @date 05.11.2021 9:45:06
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolFinancingType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CASH_PROTOCOL("C", "Cash protocol", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLFINANCINGTYPE_CASHPROTOCOL),
	CAN_BE_F2M_PROTOCOL(
			"N",
			"Can be F2M protocol",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLFINANCINGTYPE_CANBEF2MPROTOCOL),
	F2M_PROTOCOL("F", "F2M protocol", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLFINANCINGTYPE_F2MPROTOCOL);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolFinancingType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolFinancingType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolFinancingType.values(), aItemCode);
	}

}