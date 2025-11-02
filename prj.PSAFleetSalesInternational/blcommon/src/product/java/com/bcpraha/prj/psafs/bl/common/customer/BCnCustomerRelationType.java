package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerRelationType}
 * </p>
 * <p>
 * Description: Customer relation type
 * <strong>WARNING: This type has to be according to the order, name and code always compatible with the type BCnPmsCustomerRelationType in the psa.ws library!!!</strong>
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 20:24:06
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerRelationType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	NONE("N", "None", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERRELATIONTYPE_NONE), 
	MASTER("M", "Master", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERRELATIONTYPE_MASTER), 
	SLAVE("S", "Slave", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERRELATIONTYPE_SLAVE); 
	/* @formatter:on */
	
	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerRelationType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerRelationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerRelationType.values(), aItemCode);
	}

}
