package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerContractState}
 * </p>
 * <p>
 * Description: Customer contract state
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
public enum BCnCustomerContractState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	CREATING("X", "Creating", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_CREATE), 
	CURRENTLY_APPLIED("Y", "Currently applied", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_CURRENTLYAPPLIED), 
	APPLIED("P", "Applied", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_APPLIED), 
	RECOMMENDED("R", "Recommended", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_RECOMMENDED),
	BACK_OFFICE_PROCESSING("B", "Back office processing", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_BACKOFFICEPROCESSING),
	SENT_TO_KAM("K", "Sent to KAM", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_SENTTOAD),
	SENT_TO_CUSTOMER("U", "Sent to customer", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_SENTTOCUSTOMER),
	RELEASED("L", "Released", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_RELEASED),
	ACTIVE("A", "Active", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_ACTIVE),
	EXPIRED("E", "Expired", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_EXPIRED),
	REFUSED("F", "Refused", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_REFUSED),
	CANCELED("C", "Canceled", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERCONTRACSTATE_CANCELED);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerContractState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerContractState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerContractState.values(), aItemCode);
	}

}
