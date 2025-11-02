package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerBuyPhaseState}
 * </p>
 * <p>
 * Description: Customer buy phase state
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
public enum BCnCustomerBuyPhaseState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	UNKNOWN("U", "Unknown", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERTBUYPHASESTATE_UNKNOWN), 
	FREE("F", "Free", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERTBUYPHASESTATE_FREE), 
	COLD("C", "Cold", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERTBUYPHASESTATE_COLD), 
	WARM("W", "Warm", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERTBUYPHASESTATE_WARM), 
	HOT("H", "Hot", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERTBUYPHASESTATE_HOT); 
	/* @formatter:on */
	
	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerBuyPhaseState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerBuyPhaseState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerBuyPhaseState.values(), aItemCode);
	}

}
