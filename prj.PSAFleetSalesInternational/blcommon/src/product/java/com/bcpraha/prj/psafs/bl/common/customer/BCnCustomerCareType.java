package com.bcpraha.prj.psafs.bl.common.customer;

import java.util.Arrays;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;

/**
 * <p>
 * Title: {@link BCnCustomerCareType}
 * </p>
 * <p>
 * Description: Customer care type
 * <strong>WARNING: This type has to be according to the order, name and code always compatible with the type BCnPmsCustomerCareType in the psa.ws library!!!</strong>
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 20:24:06
 */

@PlEnum(generateConstants = true)
public enum BCnCustomerCareType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	DEALER("D", "Dealer", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCARETYPE_DEALER, BCnProtocolLevel.LOCAL),
	KEY_ACCOUNT_MANAGER("K", "KAM", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCARETYPE_KAM, BCnProtocolLevel.NATIONAL);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnProtocolLevel protocolLevel;

	BCnCustomerCareType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnProtocolLevel aProtocolLevel) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		protocolLevel = aProtocolLevel;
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
	 * @return protocol level
	 */
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCustomerCareType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerCareType.values(), aItemCode);
	}

	/**
	 * @param aProtocolLevel protocol level
	 * @return customer care type for given protocol level
	 */
	public static BCnCustomerCareType resolveCustomerCareType(BCnProtocolLevel aProtocolLevel) {
		return Arrays.stream(BCnCustomerCareType.values())
				.filter(e -> BCsObjectUtils.objectsEqual(e.getProtocolLevel(), aProtocolLevel))
				.findFirst().orElse(null);
	}

}
