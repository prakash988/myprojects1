package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerContractAdvertisingSubsidyType}
 * </p>
 * <p>
 * Description: Customer contract advertising subsidy type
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
public enum BCnCustomerContractAdvertisingSubsidyType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	PERCENTAGE("P", "Percentage", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTADVERTISINGSUBSIDYTYPE_PERCEN), 
	EURO("E", "Euro", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACTADVERTISINGSUBSIDYTYPE_EURO);
	/* @formatter:on */
	
	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerContractAdvertisingSubsidyType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerContractAdvertisingSubsidyType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerContractAdvertisingSubsidyType.values(), aItemCode);
	}

}
