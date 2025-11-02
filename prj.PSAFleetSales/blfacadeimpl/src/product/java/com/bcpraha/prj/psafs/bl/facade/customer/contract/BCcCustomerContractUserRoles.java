package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcCustomerContractUserRoles}
 * </p>
 * <p>
 * Description: Customer contract user role
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 6. 2. 2014 15:01:42
 * @version $Rev$
 */
public class BCcCustomerContractUserRoles {

	private final List<BCnUserRole> availableUserRoleList;
	private final BCnUserRole defaultUserRole;

	/**
	 * Constructs {@link BCcCustomerContractUserRoles}
	 * 
	 * @param aAvailableUserRoleList The list of available use roles
	 * @param aDefaultUserRole The default user role
	 */
	public BCcCustomerContractUserRoles(List<BCnUserRole> aAvailableUserRoleList, BCnUserRole aDefaultUserRole) {
		super();
		availableUserRoleList = aAvailableUserRoleList;
		defaultUserRole = aDefaultUserRole;
	}

	/**
	 * @return the availableUserRoleList
	 */
	public List<BCnUserRole> getAvailableUserRoleList() {
		return availableUserRoleList;
	}

	/**
	 * @return the defaultUserRole
	 */
	public BCnUserRole getDefaultUserRole() {
		return defaultUserRole;
	}

}
