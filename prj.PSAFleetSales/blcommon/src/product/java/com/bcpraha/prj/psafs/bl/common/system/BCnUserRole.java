package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnUserRole}
 * </p>
 * <p>
 * Description: User role type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 16:06:06
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnUserRole implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	SUPERVISOR("SUPERVISOR", "Supervisor", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_SUPERVISOR, false, false, null),
	MANAGEMENT("MANAGEMENT", "Direktion", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_MANAGEMENT, false, false, null),
	BACK_OFFICE("BACK_OFFICE", "Innendienst", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_BACKOFFICE, false, false, null),
	HEAD_OF_KEY_ACCOUNT_MANAGER("HEAD_OF_KEY_ACCOUNT_MANAGER", "Head of KAM", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_HEADOFKAM, false, false, null),
	KEY_ACCOUNT_MANAGER("KEY_ACCOUNT_MANAGER", "KAM", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_KAM, false, false, null),
	B2B_SMALL_FLEET("B2B_SMALL_FLEET", "Distrikt Manager B2B", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_B2BSMALLFLEET, false, false, null),
	HEAD_OF_B2B_SMALL_FLEET("HEAD_OF_B2B_SMALL_FLEET", "Leitung BM", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_HEADOFB2BSMALLFLEET, false, false, null),
	READ_ONLY("READ_ONLY", "Lesezugriff", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_READONLY, false, false, null),
	HEAD_OF_MANDANT_DEALERS("HEAD_OF_MANDANT_DEALERS", "Head of Niederlassungen", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_HEADOFMANDANTDEALERS, false, false, null),
	CALL_CENTER("CALL_CENTER", "Call Center", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_CALLCENTER, false, false, null),
	DEALER("DEALER", "Dealer", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_DEALER, true, false, null),
	SALES_MANAGER("SALES_MANAGER", "Verkaufsleiter", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_SALESMANAGER, true, false, DEALER),
	SALESMAN("SALESMAN", "Verkäufer", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_SALESMAN, true, false, DEALER),
	MANAGING_CLERK("MANAGING_CLERK", "Disponent", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_MANAGINGCLERK, true, false, DEALER),
	CUSTOMER("CUSTOMER", "Customer", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_CUSTOMER, false, true, null),
	MAIN_CUSTOMER_USER("MAIN_CUSTOMER_USER", "Main customer user", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_MAINCUSTOMERUSER1, false, true, CUSTOMER),
	CUSTOMER_USER("CUSTOMER_USER", "Customer user", BCrgPSAFSBundle.SYSTEM_ENUM_USERROLE_MAINCUSTOMERUSER, false, true, CUSTOMER);
	
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean dealerUserRole;
	private final boolean customerUserRole;
	private final BCnUserRole masterUserRole;

	BCnUserRole(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			boolean aIsDealerUserRole,
			boolean aIsCustomerUserRole,
			BCnUserRole aMasterUserRole) {

		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		dealerUserRole = aIsDealerUserRole;
		customerUserRole = aIsCustomerUserRole;
		masterUserRole = aMasterUserRole;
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
	 * @return the dealerUserRole
	 */
	public boolean isDealerUserRole() {
		return dealerUserRole;
	}

	/**
	 * @return the customerUserRole
	 */
	public boolean isCustomerUserRole() {
		return customerUserRole;
	}

	/**
	 * @return the masterUserRole
	 */
	public BCnUserRole getMasterUserRole() {
		return masterUserRole;
	}

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnUserRole findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnUserRole.values(), aItemCode);
	}

}
