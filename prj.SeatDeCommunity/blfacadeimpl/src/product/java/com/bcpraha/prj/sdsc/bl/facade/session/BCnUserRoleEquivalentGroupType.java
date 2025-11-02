package com.bcpraha.prj.sdsc.bl.facade.session;

import java.util.Set;

import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCnUserRoleEquivalentGroupType}
 * </p>
 * <p>
 * Description: User role equivalent group type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.01.2020 8:52
 */
public enum BCnUserRoleEquivalentGroupType {

	NEW_CAR_COMMUNITY(Set.of(
			BCnUserRole.REGIONAL_REPRESENTATIVE,
			BCnUserRole.DISTRICT_MANAGER,
			BCnUserRole.PRIVATE_SALESMAN,
			BCnUserRole.BUSINESS_SALESMAN,
			BCnUserRole.USED_CARS_SALESMAN,
			BCnUserRole.DEALER_MANAGER,
			BCnUserRole.SERVICE_CLERK)),
	AFTER_SALES_COMMUNITY(Set.of(
			BCnUserRole.SERVICE_MANAGER,
			BCnUserRole.SERVICE_ADVISOR,
			BCnUserRole.SPARE_PARTS,
			BCnUserRole.SPARE_PARTS_MANAGER)),
	SLOT_MACHINE_ADMIN_MANAGEMENT(Set.of(
			BCnUserRole.ADMINISTRATOR,
			BCnUserRole.SALES_COMPETITION_STAFF)),
	SLOT_MACHINE_ADMIN_READ_ONLY(Set.of(
			BCnUserRole.ANALYST,
			BCnUserRole.REGIONAL_REPRESENTATIVE,
			BCnUserRole.DISTRICT_MANAGER,
			BCnUserRole.DEALER_MANAGER,
			BCnUserRole.SERVICE_CLERK)),
	SLOT_MACHINE_SALESMAN(Set.of(
			BCnUserRole.PRIVATE_SALESMAN,
			BCnUserRole.BUSINESS_SALESMAN,
			BCnUserRole.USED_CARS_SALESMAN)),
	NONE(null);

	private final Set<BCnUserRole> userRoleSet;

	/**
	 * @param aUserRoleSet user role set
	 */
	BCnUserRoleEquivalentGroupType(Set<BCnUserRole> aUserRoleSet) {
		userRoleSet = aUserRoleSet;
	}

	/**
	 * @return the userRoleSet
	 */
	public Set<BCnUserRole> getUserRoleSet() {
		return userRoleSet;
	}

	/**
	 * Checks whether the user role belongs to this equivalent group
	 *
	 * @param aUserRole user role
	 * @return true if the role is part of the group
	 */
	public boolean isPartOfEquivalentGroup(BCnUserRole aUserRole) {
		if (userRoleSet == null) {
			return true;
		}
		else {
			return userRoleSet.contains(aUserRole);
		}

	}
}
