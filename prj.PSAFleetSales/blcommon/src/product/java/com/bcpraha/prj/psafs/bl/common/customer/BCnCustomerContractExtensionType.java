package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerContractExtensionType}
 * </p>
 * <p>
 * Description: Customer contract extension type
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
 * @version $Rev: 246 $
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerContractExtensionType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	PENDING("P", "Pending", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTEXTENSIONTYPE_PENDING), 
	EXTENDED("E", "Extended", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTEXTENSIONTYPE_EXTENDED), 
	NOT_REQUIRED("N", "Not required", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTEXTENSIONTYPE_NOTREQUIRED); 
	/* @formatter:on */
	
	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerContractExtensionType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerContractExtensionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerContractExtensionType.values(), aItemCode);
	}

}
