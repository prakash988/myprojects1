package com.bcpraha.prj.sdsc.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.lib.customer.seatde.sso.user.BCiSeatdeSsoUserRole;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnUserRole}
 * </p>
 * <p>
 * Description: User role type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 675 $
 * @date 16.2.2016 12:20:06
 */
@PlEnum(generateConstants = true)
public enum BCnUserRole implements BCiPersistentItem<String>, BCiLocalizedEnumItem, BCiSeatdeSsoUserRole {

	/* @formatter:off */
	ADMINISTRATOR("P2062R100", "ADMINISTRATOR", BCrgSDSCBundle.ENUM_USER_ROLE_ADMINISTRATOR, false, false,true, BCnDepartment.NEW_CARS,BCnDepartment.AFTER_SALES),
	ANALYST("P2062R110", "ANALYST", BCrgSDSCBundle.ENUM_USER_ROLE_ANALYST, false, false,true, BCnDepartment.NEW_CARS,BCnDepartment.AFTER_SALES),
	SALES_COMPETITION_STAFF("P2062R200", "SALES_COMPETITION_STAFF", BCrgSDSCBundle.ENUM_USER_ROLE_SALESCOMPETITIONSTAFF, false, false,true, BCnDepartment.NEW_CARS),
	REGIONAL_REPRESENTATIVE("P2062R210", "REGIONAL_REPRESENTATIVE", BCrgSDSCBundle.ENUM_USER_ROLE_REGIONALREPRESENTATIVE, false, false,true, BCnDepartment.NEW_CARS),
	DISTRICT_MANAGER("P2062R220", "DISTRICT_MANAGER", BCrgSDSCBundle.ENUM_USER_ROLE_DISTRICTMANAGER, false, false,true, BCnDepartment.NEW_CARS),
	SERVICE_PROVIDER("P2062R240", "SERVICE_PROVIDER", BCrgSDSCBundle.ENUM_USER_ROLE_SERVICEPROVIDER, false, false, true, BCnDepartment.NEW_CARS),
	PRIVATE_SALESMAN("P2062R300", "PRIVATE_SALESMAN", BCrgSDSCBundle.ENUM_USER_ROLE_PRIVATESALESMAN, true, true,true, BCnDepartment.NEW_CARS),
	BUSINESS_SALESMAN("P2062R310", "BUSINESS_SALESMAN", BCrgSDSCBundle.ENUM_USER_ROLE_BUSINESSSALESMAN, true, true,true, BCnDepartment.NEW_CARS),
	USED_CARS_SALESMAN("P2062R320", "USED_CARS_SALESMAN", BCrgSDSCBundle.ENUM_USER_ROLE_USEDCARSSALESMAN, true, true,true, BCnDepartment.NEW_CARS),
	DEALER_MANAGER("P2062R330", "DEALER_MANAGEMENT", BCrgSDSCBundle.ENUM_USER_ROLE_DEALERMANAGER, true, false,true, BCnDepartment.NEW_CARS),

	DEALER_MANAGING_DIRECTOR("P2062R331", "DEALER_MANAGING_DIRECTOR", BCsResourceManagementUtils.createDummyResourceKey("$$enum.user.role.dealermanagingdirector|||Geschäftsführer##"), true, false,true, BCnDepartment.NEW_CARS),
	SERVICE_CLERK("P2062R350", "SERVICE_CLERK", BCrgSDSCBundle.ENUM_USER_ROLE_SERVICECLERK, true, false,true, BCnDepartment.NEW_CARS),
	AFTER_SALES_COMMUNITY_STAFF("P2062R241", "AFTER_SALES_COMMUNITY_STAFF", BCrgSDSCBundle.SYSTEM_ENUM_USERROLE_AFTERSALESCOMMUNUTYSTAFF, false, false, true, BCnDepartment.AFTER_SALES),
	AFTER_SALES_MODERATOR("P2062R230", "AFTER_SALES_MODERATOR", BCrgSDSCBundle.SYSTEM_ENUM_USERROLE_AFTERSALESMODERATOR, false, false, true, BCnDepartment.AFTER_SALES),
	SERVICE_ADVISOR("P2062R410", "SERVICE_ADVISOR", BCrgSDSCBundle.SYSTEM_ENUM_USERROLE_SERVICEADVISOR, false, false, true, BCnDepartment.AFTER_SALES),
	SPARE_PARTS_MANAGER("P2062R420", "SPARE_PARTS_MANAGER", BCrgSDSCBundle.SYSTEM_ENUM_USERROLE_SPAREPARTSMANAGER, false, false, true, BCnDepartment.AFTER_SALES),
	SERVICE_MANAGER("P2062R400", "SERVICE_MANAGER", BCrgSDSCBundle.SYSTEM_ENUM_USERROLE_SERVICEMANAGER, false, false, true, BCnDepartment.AFTER_SALES),
	SPARE_PARTS("P2062R421", "SPARE_PARTS", BCrgSDSCBundle.SYSTEM_ENUM_USERROLE_SPAREPARTS, false, false, true, BCnDepartment.AFTER_SALES);

	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final boolean dealerUserRole;
	private final boolean salesmanUserRole;
	private final boolean availableUserRole;
	private final BCnDepartment[] departments;

	BCnUserRole(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			boolean aIsDealerUserRole,
			boolean aIsSalesmanUserRole, boolean aAvailableUserRole,
			BCnDepartment... aDepartments) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		dealerUserRole = aIsDealerUserRole;
		salesmanUserRole = aIsSalesmanUserRole;
		availableUserRole = aAvailableUserRole;
		departments = aDepartments;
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

	@Override
	public String getUserRoleCode() {
		return itemCode;
	}

	/**
	 * @return the dealerUserRole
	 */
	public boolean isDealerUserRole() {
		return dealerUserRole;
	}

	/**
	 * @return the salesmanUserRole
	 */
	public boolean isSalesmanUserRole() {
		return salesmanUserRole;
	}

	/**
	 * @return is available user role
	 */
	public boolean isAvailableUserRole() {
		return availableUserRole;
	}

	/**
	 * Checks whether this user role supports the given department
	 *
	 * @param aDepartment department to check for
	 * @return <code>true</code> if the department is supported, <code>false</code> otherwise
	 */
	public boolean isDepartmentSupported(BCnDepartment aDepartment) {
		for (BCnDepartment department : departments) {
			if (department.equals(aDepartment)) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean containsUserRole(BCiSeatdeSsoUserRole[] aUserRoles) {
		for (BCiSeatdeSsoUserRole userRole : aUserRoles) {
			if (this.getUserRoleCode().equals(userRole.getUserRoleCode())) {
				return true;
			}
		}
		return false;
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
