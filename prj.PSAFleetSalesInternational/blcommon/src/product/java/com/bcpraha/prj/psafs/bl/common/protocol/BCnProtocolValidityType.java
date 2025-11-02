package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolValidityType}
 * </p>
 * <p>
 * Description: ProtocolValidityType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 12:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolValidityType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	END_OF_MONTH("EM", "End of month",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLVALIDITYTYPE_ENDOFMONTH),
	END_OF_QUARTER("EQ", "End of quarter",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLVALIDITYTYPE_ENDOFQUARTER),
	END_OF_YEAR("EY", "End of year",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLVALIDITYTYPE_ENDOFYEAR),
	END_OF_BASE_CONDITION("EBC", "End of Base Condition",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLVALIDITYTYPE_ENDOFBASECONDITION),
	END_OF_30_DAYS("30", "30 days",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLVALIDITYTYPE_30DAYS),
	END_OF_90_DAYS("90", "90 days",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLVALIDITYTYPE_90DAYS);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolValidityType(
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
	public static BCnProtocolValidityType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolValidityType.values(), aItemCode);
	}

}