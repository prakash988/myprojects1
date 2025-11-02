package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerLeaserType}
 * </p>
 * <p>
 * Description: Customer leaser type
 * <strong>WARNING: This type has to be according to the order, name and code always compatible with the type BCnPmsCustomerLeaserType in the psa.ws library!!!</strong>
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
public enum BCnCustomerLeaserType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	CAPTIVE("C", "Captive", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERLEASERTYPE_CAPTIVE),
	EXTERNAL("E", "External", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERLEASERTYPE_EXTERNAL);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerLeaserType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerLeaserType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerLeaserType.values(), aItemCode);
	}

}
