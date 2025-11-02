package com.bcpraha.prj.sdsc.bl.core.common;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;

/**
 * <p>
 * Title: {@link BCsCommonSecurityUtils}
 * </p>
 * <p>
 * Description: Common security utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 3. 10. 2016 16:42:41
 */
public final class BCsCommonSecurityUtils {

	private static final Set<BCnUserRole> NO_DEALER_LIMITATION_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.ADMINISTRATOR,
			BCnUserRole.ANALYST,
			BCnUserRole.SERVICE_PROVIDER,
			BCnUserRole.SALES_COMPETITION_STAFF,
			BCnUserRole.AFTER_SALES_COMMUNITY_STAFF,
			BCnUserRole.AFTER_SALES_MODERATOR,
			BCnUserRole.REGIONAL_REPRESENTATIVE,
			BCnUserRole.DISTRICT_MANAGER));

	private static final Set<BCnUserRole> ONLY_OWN_DEALER_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.PRIVATE_SALESMAN,
			BCnUserRole.BUSINESS_SALESMAN,
			BCnUserRole.USED_CARS_SALESMAN,
			BCnUserRole.DEALER_MANAGER,
			BCnUserRole.DEALER_MANAGING_DIRECTOR,
			BCnUserRole.SERVICE_CLERK,
			BCnUserRole.SERVICE_MANAGER,
			BCnUserRole.SERVICE_ADVISOR,
			BCnUserRole.SPARE_PARTS,
			BCnUserRole.SPARE_PARTS_MANAGER));

	/**
	 * Validates access to the given department dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDepartmentDependentEO Tested department dependent data
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateDepartmentDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiDepartmentDependentEO aDepartmentDependentEO) {
		BCnSecurityAccessType securityAccessType = validateDepartmentDependentDataAccess(aSessionUser, aDepartmentDependentEO, false);
		checkSecurityAccessType(securityAccessType);
		return securityAccessType;
	}

	/**
	 * Validates access to the given department dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDepartmentDependentEO Tested department dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateDepartmentDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiDepartmentDependentEO aDepartmentDependentEO,
			boolean aIsParent) {
		BCnSecurityAccessType accessType = resolveDepartmentDependentDataAccessType(aSessionUser, aDepartmentDependentEO, aIsParent);
		return accessType;
	}

	/**
	 * Resolves whether the department dependent object is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aDepartmentDependentEO Tested department dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveDepartmentDependentDataAccessType(
			BCiSessionUser aSessionUser,
			BCiDepartmentDependentEO aDepartmentDependentEO,
			boolean aIsParent) {

		if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentDepartmentId(), aDepartmentDependentEO.getDepartmentId())) {
			return BCnSecurityAccessType.NONE;
		}
		else {
			return BCnSecurityAccessType.WRITABLE;
		}
	}

	/**
	 * Resolves available dealers for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager Dao manager
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the identifier of the available dealers
	 */
	public static BCcDataId[] resolveAvailableDealers(BCiSessionUser aSessionUser, BCiDaoManager aDaoManager, boolean aWriteableAccess) {
		return resolveAvailableDealers(aSessionUser, aDaoManager, aSessionUser.getCurrentMandant(), aWriteableAccess);
	}

	/**
	 * Resolves available dealers for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager Dao manager
	 * @param aMandant Mandant
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the identifier of the available dealers
	 */
	public static BCcDataId[] resolveAvailableDealers(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			BCnMandant aMandant,
			boolean aWriteableAccess) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			Set<BCcDataId> dealerIdSet = new HashSet<>();

			BCcDataId currentDealerId = aSessionUser.getCurrentDealerId();
			dealerIdSet.add(currentDealerId);

			return dealerIdSet.toArray(new BCcDataId[0]);
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Tested dealer
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateDealerAccess(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO) {
		BCnSecurityAccessType dealerAccessType = validateDealerAccess(aSessionUser, aDealerEO, false);
		checkSecurityAccessType(dealerAccessType);
		return dealerAccessType;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Tested dealer
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateDealerAccess(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO, boolean aIsParent) {
		BCnSecurityAccessType dealerAccessType = resolveDealerAccessType(aSessionUser, aDealerEO, aIsParent);
		dealerAccessType = resolveSecurityAccessType(dealerAccessType);
		return dealerAccessType;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aSalesmanEO Tested salesman
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateSalesmanAccess(BCiSessionUser aSessionUser, BCcSalesmanEO aSalesmanEO) {
		BCnSecurityAccessType dealerAccessType = validateDealerAccess(aSessionUser, aSalesmanEO.getDealer(), true);
		BCnSecurityAccessType salesmanAccessType = resolveSalesmanAccessType(aSessionUser, aSalesmanEO);

		salesmanAccessType = resolveSecurityAccessType(dealerAccessType, salesmanAccessType);
		checkSecurityAccessType(salesmanAccessType);
		return salesmanAccessType;
	}

	private static BCnSecurityAccessType resolveSalesmanAccessType(BCiSessionUser aSessionUser, BCcSalesmanEO aSalesmanEO) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		if (currentUserRole.isSalesmanUserRole()) {
			if (BCsObjectUtils.objectsEqual(aSalesmanEO.getSalesmanId(), aSessionUser.getCurrentSalesmanId())) {
				return BCnSecurityAccessType.WRITABLE;
			}
			else {
				return BCnSecurityAccessType.NONE;
			}
		}

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(currentUserRole)) {
			return BCnUserRole.ANALYST.equals(currentUserRole) ? BCnSecurityAccessType.READ_ONLY : BCnSecurityAccessType.WRITABLE;
		}
		else {
			return BCnSecurityAccessType.NONE;
		}
	}

	/**
	 * Resolves whether the dealer is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Tested dealer
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveDealerAccessType(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO, boolean aIsParent) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {
			if (BCnUserRole.DISTRICT_MANAGER.equals(userRole)) {
				Set<BCcDataId> managedDistrictIdSet = aSessionUser.getManagedDistrictIdSet();
				return managedDistrictIdSet.contains(aDealerEO.getDistrictId()) ? BCnSecurityAccessType.WRITABLE : BCnSecurityAccessType.READ_ONLY;
			}
			else if (BCnUserRole.REGIONAL_REPRESENTATIVE.equals(userRole)) {
				Set<BCcDataId> managedRegionIdSet = aSessionUser.getManagedRegionIdSet();
				BCcDistrictEO districtEO = aDealerEO.getDistrict();
				return managedRegionIdSet.contains(districtEO.getRegion().getRegionId())
						? BCnSecurityAccessType.WRITABLE
						: BCnSecurityAccessType.READ_ONLY;
			}
			else {
				return BCnSecurityAccessType.WRITABLE;
			}
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			BCcDataId currentDealerId = aSessionUser.getCurrentDealerId();

			if (BCsObjectUtils.objectsEqual(aDealerEO.getDealerId(), currentDealerId)) {
				return BCnSecurityAccessType.WRITABLE;
			}
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}

		return BCnSecurityAccessType.NONE;
	}

	/**
	 * Resolve the final security access type from all given types
	 *
	 * @param aSecurityAccessTypes Array of security access types
	 * @return the final security access type
	 */
	public static BCnSecurityAccessType resolveSecurityAccessType(BCnSecurityAccessType... aSecurityAccessTypes) {
		if ((aSecurityAccessTypes == null) || (aSecurityAccessTypes.length == 0)) {
			return BCnSecurityAccessType.NONE;
		}

		BCnSecurityAccessType result = BCnSecurityAccessType.IGNORE;
		for (BCnSecurityAccessType securityAccessType : aSecurityAccessTypes) {
			if (securityAccessType.compareTo(result) < 0) {
				result = securityAccessType;
			}
		}

		return result;
	}

	/**
	 * Checks the security access type
	 *
	 * @param aSecurityAccessType the security access type
	 */
	public static void checkSecurityAccessType(BCnSecurityAccessType aSecurityAccessType) {
		if (BCnSecurityAccessType.IGNORE.equals(aSecurityAccessType)) {
			throw new IllegalStateException("Invalid evaluation of the security access type!");
		}
	}

}
