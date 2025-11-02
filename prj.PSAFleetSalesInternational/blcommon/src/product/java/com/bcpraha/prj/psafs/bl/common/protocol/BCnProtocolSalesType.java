package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolSalesType}
 * </p>
 * <p>
 * Description: sales type
 * <strong>WARNING: This type has to be according to the order, name and code always compatible with the type BCnPmsProtocolSalesType in the psa.ws library!!!</strong>
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/19/2020 10:25 AM
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolSalesType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	DIRECT("D", "Direct", BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLSALESTYPE_DIRECT),
	INDIRECT("I", "Indirect", BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLSALESTYPE_INDIRECT),
	CENTRALIZED("C", "Centralized", BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLSALESTYPE_CENTRALIZED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolSalesType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolSalesType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolSalesType.values(), aItemCode);
	}
}
