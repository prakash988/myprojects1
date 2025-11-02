package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.eo.BCsEntityUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.customer.BCcCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;

/**
 * <p>
 * Title: {@link BCsCommonSecurityUtils}
 * </p>
 * <p>
 * Description: Common security utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 21. 11. 2013 11:17:41
 */
public final class BCsCommonSecurityUtils {

	private static final Set<BCnUserRole> NO_DEALER_LIMITATION_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.SUPERVISOR,
			BCnUserRole.MANAGEMENT,
			BCnUserRole.BACK_OFFICE,
			BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER,
			BCnUserRole.KEY_ACCOUNT_MANAGER,
			BCnUserRole.HEAD_OF_B2B_SMALL_FLEET,
			BCnUserRole.B2B_SMALL_FLEET,
			BCnUserRole.READ_ONLY,
			BCnUserRole.CALL_CENTER));

	private static final Set<BCnUserRole> ONLY_OWN_DEALER_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.SALES_MANAGER,
			BCnUserRole.SALESMAN,
			BCnUserRole.MANAGING_CLERK));

	private static final Set<BCnUserRole> ONLY_OWN_CUSTOMER_USER_ROLE_SET = new HashSet<>(Arrays.asList(
			BCnUserRole.MAIN_CUSTOMER_USER,
			BCnUserRole.CUSTOMER_USER));

	/**
	 * Validates access to the given mandant dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aMandantDependentEO Tested mandant dependent data
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateMandantDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiMandantDependentEO aMandantDependentEO) {
		BCnSecurityAccessType securityAccessType = validateMandantDependentDataAccess(aSessionUser, aMandantDependentEO, false);
		checkSecurityAccessType(securityAccessType);
		return securityAccessType;
	}

	/**
	 * Validates access to the given mandant dependent entity for the user
	 *
	 * @param aSessionUser Session user
	 * @param aMandantDependentEO Tested mandant dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateMandantDependentDataAccess(
			BCiSessionUser aSessionUser,
			BCiMandantDependentEO aMandantDependentEO,
			boolean aIsParent) {
		BCnSecurityAccessType accessType = resolveMandantDependentDataAccessType(aSessionUser, aMandantDependentEO, aIsParent);
		return accessType;
	}

	/**
	 * Resolves whether the mandant dependent object is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aMandantDependentEO Tested mandant dependent data
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveMandantDependentDataAccessType(
			BCiSessionUser aSessionUser,
			BCiMandantDependentEO aMandantDependentEO,
			boolean aIsParent) {

		if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentMandantId(), aMandantDependentEO.getMandantId())) {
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

			/*
			 * The dealer user can see the data of all dealers in its group (main dealer and its
			 * subsidiaries)
			 */
			BCcDataId[] mainAndSubsidiaryDealerIds = aSessionUser.getCurrentMainAndSubsidiaryDealerIds();
			Set<BCcDataId> dealerIdSet = new HashSet<>(Arrays.asList(mainAndSubsidiaryDealerIds));

			/*
			 * The dealer user can see also the data of all mandant dealers in its group (main dealer and
			 * its subsidiaries)
			 */
			if (!aWriteableAccess) {
				appendDealers(aDaoManager, aSessionUser.getCurrentMandantId(), true, null, dealerIdSet);
			}

			BCcDataId[] availableDealerIds = dealerIdSet.toArray(new BCcDataId[0]);

			if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentMandant(), aMandant)) {
				BCiDealerDAO dealerDAO = aDaoManager.getDealerDAO();

				List<BCcDealerEO> linkedDealerList = dealerDAO.getLinkedDealerList(availableDealerIds, aMandant);
				availableDealerIds = BCsEntityUtils.resolveBusinessKeyValues(linkedDealerList, BCcDataId.class);
			}

			return availableDealerIds;
		}
		else if (BCnUserRole.HEAD_OF_MANDANT_DEALERS.equals(userRole)) {
			Set<BCcDataId> dealerIdSet = new HashSet<>();

			/* The "head of mandant dealer " users can see the data of the mandant dealers and all dealers owned by the mandant */
			if (!aWriteableAccess) {
				appendDealers(aDaoManager, aSessionUser.getCurrentMandantId(), true, null, dealerIdSet);
			}
			appendDealers(aDaoManager, aSessionUser.getCurrentMandantId(), null, true, dealerIdSet);

			BCcDataId[] availableDealerIds = dealerIdSet.toArray(new BCcDataId[0]);

			if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentMandant(), aMandant)) {
				BCiDealerDAO dealerDAO = aDaoManager.getDealerDAO();

				List<BCcDealerEO> linkedDealerList = dealerDAO.getLinkedDealerList(availableDealerIds, aMandant);
				availableDealerIds = BCsEntityUtils.resolveBusinessKeyValues(linkedDealerList, BCcDataId.class);
			}

			return availableDealerIds;
		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			return new BCcDataId[0];
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolves the filter for "dealer broker" flag
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the filter for "dealer broker" flag
	 */
	public static Boolean resolveIsDealerBrokerFilter(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		return resolveIsDealerBrokerFilter(aSessionUser, aSessionUser.getCurrentMandant(), aWriteableAccess);
	}

	/**
	 * Resolves the filter for "dealer broker" flag
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the filter for "dealer broker" flag
	 */
	public static Boolean resolveIsDealerBrokerFilter(BCiSessionUser aSessionUser, BCnMandant aMandant, boolean aWriteableAccess) {

		if (BCnMandant.CITROEN.equals(aMandant) || BCnMandant.DS.equals(aMandant)) {
			return false;
		}

		return null;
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
		BCnSecurityAccessType mandantDependentDataAccessType = validateMandantDependentDataAccess(aSessionUser, aDealerEO, true);
		BCnSecurityAccessType dealerAccessType = resolveDealerAccessType(aSessionUser, aDealerEO, aIsParent);

		dealerAccessType = resolveSecurityAccessType(dealerAccessType, mandantDependentDataAccessType);

		return dealerAccessType;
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

		BCnMandant currentMandant = aSessionUser.getCurrentMandant();
		if (BCnMandant.CITROEN.equals(currentMandant) || BCnMandant.DS.equals(currentMandant)) {

			if (aDealerEO.getBrokerForDealer() != null) {
				return BCnSecurityAccessType.NONE;
			}
		}

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {
			return BCnUserRole.READ_ONLY.equals(userRole) ? BCnSecurityAccessType.READ_ONLY : BCnSecurityAccessType.WRITABLE;
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			BCcDataId[] currentMainAndSubsidiaryDealerIds = aSessionUser.getCurrentMainAndSubsidiaryDealerIds();

			for (BCcDataId dealerId : currentMainAndSubsidiaryDealerIds) {
				if (BCsObjectUtils.objectsEqual(aDealerEO.getDealerId(), dealerId)) {
					return BCnSecurityAccessType.WRITABLE;
				}
			}

			if (aDealerEO.isMandantDealer()) {
				return BCnSecurityAccessType.READ_ONLY;
			}

			BCcDealerEO mainDealerEO = aDealerEO.getMainDealer();
			if (mainDealerEO != null) {
				if (mainDealerEO.isMandantDealer()) {
					return BCnSecurityAccessType.READ_ONLY;
				}
			}

		}
		else if (BCnUserRole.HEAD_OF_MANDANT_DEALERS.equals(userRole)) {
			if (aDealerEO.isOwnedByMandant()) {
				return BCnSecurityAccessType.WRITABLE;
			}
			if (aDealerEO.isMandantDealer()) {
				return BCnSecurityAccessType.READ_ONLY;
			}

			BCcDealerEO mainDealerEO = aDealerEO.getMainDealer();
			if (mainDealerEO != null) {
				if (mainDealerEO.isOwnedByMandant()) {
					return BCnSecurityAccessType.WRITABLE;
				}
				if (mainDealerEO.isMandantDealer()) {
					return BCnSecurityAccessType.READ_ONLY;
				}
			}
		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			return aIsParent ? BCnSecurityAccessType.IGNORE : BCnSecurityAccessType.NONE;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}

		return BCnSecurityAccessType.NONE;
	}

	/**
	 * Resolves excluded customers for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager Dao manager
	 * @return the array of identifiers of the excluded
	 */
	public static BCcDataId[] resolveExcludedCustomers(BCiSessionUser aSessionUser, BCiDaoManager aDaoManager) {
		return resolveExcludedCustomers(aSessionUser, aDaoManager, aSessionUser.getCurrentMandant());
	}

	/**
	 * Resolves excluded customers for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager Dao manager
	 * @param aMandant Mandant
	 * @return the array of identifiers of the excluded
	 */
	public static BCcDataId[] resolveExcludedCustomers(BCiSessionUser aSessionUser, BCiDaoManager aDaoManager, BCnMandant aMandant) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			BCiCustomerDAO customerDAO = aDaoManager.getCustomerDAO();

			BCcDataId[] mainAndSubsidiaryDealerIds = aSessionUser.getCurrentMainAndSubsidiaryDealerIds();

			Set<BCcDataId> mandantDealerIdSet = new HashSet<>();
			appendDealers(aDaoManager, aSessionUser.getCurrentMandantId(), true, null, mandantDealerIdSet);
			BCcDataId[] mandantDealerIds = mandantDealerIdSet.toArray(new BCcDataId[0]);

			List<BCcCustomerEO> hiddenCustomerList = customerDAO.resolveHiddenCustomerList(
					aSessionUser.getCurrentMandantId(),
					mandantDealerIds,
					mainAndSubsidiaryDealerIds);
			BCcDataId[] excludedCustomerIds = BCsEntityUtils.resolveBusinessKeyValues(hiddenCustomerList, BCcDataId.class);

			if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentMandant(), aMandant)) {
				List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(excludedCustomerIds, aMandant);
				excludedCustomerIds = BCsEntityUtils.resolveBusinessKeyValues(linkedCustomerList, BCcDataId.class);
			}

			return excludedCustomerIds.length == 0 ? null : excludedCustomerIds;
		}
		else if (BCnUserRole.HEAD_OF_MANDANT_DEALERS.equals(userRole)) {
			return null;
		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			return null;
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Resolves customer dealer conditions for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager Dao manager
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the array of customer dealer conditions
	 */
	public static BCiCustomerDealerCondition[] resolveCustomerDealerConditions(
			BCiSessionUser aSessionUser,
			BCiDaoManager aDaoManager,
			boolean aWriteableAccess) {
		return resolveCustomerDealerConditions(aSessionUser, aDaoManager, aSessionUser.getCurrentMandant(), aWriteableAccess);
	}

	/**
	 * Resolves customer dealer conditions for the user
	 *
	 * @param aSessionUser Session user
	 * @param aDaoManager Dao manager
	 * @param aMandant Mandant
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the array of customer dealer conditions
	 */
	public static BCiCustomerDealerCondition[] resolveCustomerDealerConditions(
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

			appendDealers(aDaoManager, aSessionUser.getCurrentMandantId(), true, null, dealerIdSet);

			BCcDataId[] dealerIds = dealerIdSet.toArray(new BCcDataId[0]);

			if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentMandant(), aMandant)) {
				BCiDealerDAO dealerDAO = aDaoManager.getDealerDAO();

				List<BCcDealerEO> linkedDealerList = dealerDAO.getLinkedDealerList(dealerIds, aMandant);
				dealerIds = BCsEntityUtils.resolveBusinessKeyValues(linkedDealerList, BCcDataId.class);
			}

			if (dealerIds.length > 0) {
				return new BCiCustomerDealerCondition[] {
						new BCcCustomerDealerCondition(dealerIds, new BCnCustomerType[] {
								BCnCustomerType.CUSTOMER, BCnCustomerType.FORMER_CUSTOMER
						})
				};
			}
			else {
				return null;
			}
		}
		else if (BCnUserRole.HEAD_OF_MANDANT_DEALERS.equals(userRole)) {
			return null;
		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			return new BCiCustomerDealerCondition[0];
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Tested dealer
	 * @return security access type
	 */
	public static BCnSecurityAccessType validateCustomerAccess(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {
		BCnSecurityAccessType customerAccessType = validateCustomerAccess(aSessionUser, aCustomerEO, false);
		checkSecurityAccessType(customerAccessType);
		return customerAccessType;
	}

	/**
	 * Validates access to the given dealer for the user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Tested dealer
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType validateCustomerAccess(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO, boolean aIsParent) {
		BCnSecurityAccessType dealerAccessType = validateDealerAccess(aSessionUser, aCustomerEO.getDealer(), true);
		BCnSecurityAccessType customerAccessType = resolveCustomerAccessType(aSessionUser, aCustomerEO, aIsParent);

		customerAccessType = resolveSecurityAccessType(dealerAccessType, customerAccessType);
		return customerAccessType;
	}

	/**
	 * Resolves whether the customer is accessible
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Tested customer
	 * @param aIsParent Indicates whether the access type is resolved for the leaf or for the parents
	 * @return security access type
	 */
	private static BCnSecurityAccessType resolveCustomerAccessType(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			boolean aIsParent) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (NO_DEALER_LIMITATION_USER_ROLE_SET.contains(userRole)) {
			return BCnUserRole.READ_ONLY.equals(userRole) ? BCnSecurityAccessType.READ_ONLY : BCnSecurityAccessType.WRITABLE;
		}
		else if (ONLY_OWN_DEALER_USER_ROLE_SET.contains(userRole)) {
			/* All customers from non mandant dealers are accessible for modification */
			BCnCustomerType customerType = aCustomerEO.getCustomerType();

			BCcDealerEO customerDealerEO = aCustomerEO.getDealer();
			if (!customerDealerEO.isMandantDealer()) {
				return BCnSecurityAccessType.WRITABLE;
			}
			else {
				if (!customerType.isCustomer()) {
					/* The prospects of mandant dealers are not visible */
					return BCnSecurityAccessType.NONE;
				}
			}

			BCcDealerEO mainDealerEO = customerDealerEO.getMainDealer();
			if (mainDealerEO != null) {
				if (!mainDealerEO.isMandantDealer()) {
					return BCnSecurityAccessType.WRITABLE;
				}
				/*
				The same condition as above - optimization
				else {
					if (!customerType.isCustomer()) {
						// The prospects of mandant dealers are not visible
						return BCnSecurityAccessType.NONE;
					}
				}
				*/
			}

			/* Check the customer dealer access type for the mandant customers */
			BCnCustomerDealerAccessType customerDealerAccessType = aCustomerEO.getCustomerDealerAccessType();
			if (BCnCustomerDealerAccessType.NOT_ACCESSIBLE.equals(customerDealerAccessType)) {
				return BCnSecurityAccessType.NONE;
			}
			else if (BCnCustomerDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS.equals(customerDealerAccessType)) {
				BCcDataId[] mainAndSubsidiaryDealerIds = aSessionUser.getCurrentMainAndSubsidiaryDealerIds();

				Collection<BCcCustomerDealerAccessEO> customerDealerAccessCollection = aCustomerEO.getCustomerDealerAccessCollection();
				for (BCcCustomerDealerAccessEO customerDealerAccessEO : customerDealerAccessCollection) {
					BCcDealerEO accessibleDealerEO = customerDealerAccessEO.getDealer();
					for (BCcDataId dealerId : mainAndSubsidiaryDealerIds) {
						if (BCsObjectUtils.objectsEqual(dealerId, accessibleDealerEO.getDealerId())) {
							return BCnSecurityAccessType.READ_ONLY;
						}
					}
				}
				return BCnSecurityAccessType.NONE;
			}
			else {
				return BCnSecurityAccessType.READ_ONLY;
			}
		}
		else if (BCnUserRole.HEAD_OF_MANDANT_DEALERS.equals(userRole)) {
			BCcDealerEO customerDealerEO = aCustomerEO.getDealer();
			if (customerDealerEO.isMandantDealer()) {
				return BCnSecurityAccessType.READ_ONLY;
			}
			return BCnSecurityAccessType.WRITABLE;
		}
		else if (ONLY_OWN_CUSTOMER_USER_ROLE_SET.contains(userRole)) {
			if (BCsObjectUtils.objectsEqual(aCustomerEO.getCustomerId(), aSessionUser.getCurrentCustomerId())) {
				return BCnSecurityAccessType.WRITABLE;
			}
			else {
				return BCnSecurityAccessType.NONE;
			}
		}
		else {
			throw new IllegalArgumentException("Unsupported user role [" + userRole + "]!");
		}
	}

	/**
	 * Appends dealer identifiers to the list
	 *
	 * @param aDaoManager Dao manager
	 * @param aMandantId Identifier of the mandant
	 * @param aIsMandantDealer Indicates whether the dealer is a mandant dealer
	 * @param aIsOwnedByMandant Indicates whether the dealer is owned by the mandant
	 * @param aDealerIdSet The set of dealer identifiers
	 */
	private static void appendDealers(
			BCiDaoManager aDaoManager,
			BCcDataId aMandantId,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Set<BCcDataId> aDealerIdSet) {
		BCiDealerDAO dealerDAO = aDaoManager.getDealerDAO();

		List<BCcDealerEO> dealerList = dealerDAO.resolveDealerList(
				aMandantId,
				null,
				null,
				null,
				aIsMandantDealer,
				aIsOwnedByMandant,
				null,
				null,
				null);
		for (BCcDealerEO dealerEO : dealerList) {
			aDealerIdSet.add(dealerEO.getDealerId());

			Collection<BCcDealerEO> dealerSubsidiaryCollection = dealerEO.getDealerSubsidiaryCollection();
			for (BCcDealerEO subsidiaryDealerEO : dealerSubsidiaryCollection) {
				aDealerIdSet.add(subsidiaryDealerEO.getDealerId());
			}
		}
	}

	/**
	 * Resolve the final security access type from all given types
	 *
	 * @param aSecurityAccessTypes Array of security access types
	 * @return the final security access type
	 */
	private static BCnSecurityAccessType resolveSecurityAccessType(BCnSecurityAccessType... aSecurityAccessTypes) {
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
	private static void checkSecurityAccessType(BCnSecurityAccessType aSecurityAccessType) {
		if (BCnSecurityAccessType.IGNORE.equals(aSecurityAccessType)) {
			throw new IllegalStateException("Invalid evaluation of the security access type!");
		}
	}

}
