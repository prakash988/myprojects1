package com.bcpraha.prj.psafs.bl.core.car;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCcCarSecurityResolver}
 * </p>
 * <p>
 * Description: Car security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 28. 2. 2014 8:08:27
 */

@Service
public class BCcCarSecurityResolver extends BCcCommonSecurityResolver<BCnCarSecurityAction> implements BCiCarSecurityResolver {

	@Override
	public Class<BCnCarSecurityAction> getSecurityActionClass() {
		return BCnCarSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnCarSecurityAction aSecurityAction) {
		if (BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_OVERVIEW.equals(aSecurityAction)) {
			return resolveCarBonusApplicationOverviewViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_LIST.equals(aSecurityAction)) {
			return resolveCarBonusApplicationListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.EXPORT_CAR_BONUS_APPLICATION_LIST.equals(aSecurityAction)) {
			return resolveCarBonusApplicationListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST.equals(aSecurityAction)) {
			return resolveCarBonusApplicationAdvertisingSubsidyListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.EXPORT_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST.equals(aSecurityAction)) {
			return resolveCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION.equals(aSecurityAction)) {
			return resolveCarBonusApplicationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.CREATE_CAR_BONUS_APPLICATION.equals(aSecurityAction)) {
			return resolveCarBonusApplicationCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.MODIFY_CAR_BONUS_APPLICATION.equals(aSecurityAction)) {
			return resolveCarBonusApplicationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.DELETE_CAR_BONUS_APPLICATION.equals(aSecurityAction)) {
			return resolveCarBonusApplicationDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCarSecurityAction.GENERATE_CAR_BONUS_APPLICATION_REPORT.equals(aSecurityAction)) {
			return resolveCarBonusApplicationReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnCarSecurityAction aSecurityAction) {

		if (BCnCarSecurityAction.VIEW_RETAIL_CAR_OVERVIEW.equals(aSecurityAction)) {
			return resolveRetailCarOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_OVERVIEW.equals(aSecurityAction)) {
			return resolveCarBonusApplicationOverviewViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_LIST.equals(aSecurityAction)) {
			return resolveCarBonusApplicationListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnCarSecurityAction.EXPORT_CAR_BONUS_APPLICATION_LIST.equals(aSecurityAction)) {
			return resolveCarBonusApplicationListExportPermissionLevel(aSessionUser, null);
		}
		else if (BCnCarSecurityAction.UPDATE_CAR_BONUS_APPLICATIONS.equals(aSecurityAction)) {
			return resolveCarBonusApplicationsUpdatePermissionLevel(aSessionUser);
		}
		else if (BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST.equals(aSecurityAction)) {
			return resolveCarBonusApplicationAdvertisingSubsidyListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnCarSecurityAction.EXPORT_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST.equals(aSecurityAction)) {
			return resolveCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel(aSessionUser, null);
		}
		else if (BCnCarSecurityAction.CREATE_CAR_BONUS_APPLICATION.equals(aSecurityAction)) {
			return resolveCarBonusApplicationCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnCarSecurityAction.VIEW_EXTERNAL_CAR_LIST.equals(aSecurityAction)) {
			return resolveExternalCarListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCarSecurityAction.EXPORT_EXTERNAL_CAR_LIST.equals(aSecurityAction)) {
			return resolveExternalCarListExportPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveRetailCarOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.VIEW_RETAIL_CAR_OVERVIEW);
		return permissionLevel;
	}

	/* Car bonus application */

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationOverviewViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_OVERVIEW);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aDealerId != null) {
			BCcDealerEO dealerEO = resolveDealer(aDealerId);
			permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCarBonusApplicationListActionPermissionLevel(
				aSessionUser,
				aCustomerId,
				BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCarBonusApplicationListActionPermissionLevel(
				aSessionUser,
				aCustomerId,
				BCnCarSecurityAction.EXPORT_CAR_BONUS_APPLICATION_LIST);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCarBonusApplicationListActionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCarSecurityAction aCarSecurityAction) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aCarSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBonusApplicationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCarBonusApplicationEO carBonusApplicationEO = resolveCarBonusApplication(aCarBonusApplicationId);
		permissionLevel = validateCarBonusApplicationAccess(aSessionUser, carBonusApplicationEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.CREATE_CAR_BONUS_APPLICATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBonusApplicationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.MODIFY_CAR_BONUS_APPLICATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCarBonusApplicationEO carBonusApplicationEO = resolveCarBonusApplication(aCarBonusApplicationId);
		permissionLevel = validateCarBonusApplicationAccess(aSessionUser, carBonusApplicationEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractConditionEO customerContractConditionEO = carBonusApplicationEO.getCustomerContractCarModelBonus().getCustomerContractPeriod().getCustomerContractCondition();
		if (customerContractConditionEO.getCarModelSet() == null) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnCarBonusApplicationState carBonusApplicationState = carBonusApplicationEO.getCarBonusApplicationState();
		if (!BCnCarBonusApplicationState.APPLIED.equals(carBonusApplicationState)
				&& !BCnCarBonusApplicationState.INCOMPLETE.equals(carBonusApplicationState)
				&& !BCnCarBonusApplicationState.FAULTY.equals(carBonusApplicationState)
				&& !BCnCarBonusApplicationState.PREPARED_FOR_ESSOR.equals(carBonusApplicationState)
				&& !BCnCarBonusApplicationState.PREPARED_FOR_PROFLEETS.equals(carBonusApplicationState)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBonusApplicationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.DELETE_CAR_BONUS_APPLICATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCarBonusApplicationEO carBonusApplicationEO = resolveCarBonusApplication(aCarBonusApplicationId);
		permissionLevel = validateCarBonusApplicationAccess(aSessionUser, carBonusApplicationEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		boolean adminUserRole =
				BCnUserRole.SUPERVISOR.equals(currentUserRole) || BCnUserRole.MANAGEMENT.equals(currentUserRole)
						|| BCnUserRole.BACK_OFFICE.equals(currentUserRole);

		BCnCarBonusApplicationState carBonusApplicationState = carBonusApplicationEO.getCarBonusApplicationState();
		if (!adminUserRole
				&& !BCnCarBonusApplicationState.APPLIED.equals(carBonusApplicationState)
				&& !BCnCarBonusApplicationState.INCOMPLETE.equals(carBonusApplicationState)
				&& !BCnCarBonusApplicationState.FAULTY.equals(carBonusApplicationState)
				&& !BCnCarBonusApplicationState.PREPARED_FOR_ESSOR.equals(carBonusApplicationState)
				&& !BCnCarBonusApplicationState.PREPARED_FOR_PROFLEETS.equals(carBonusApplicationState)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBonusApplicationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCarSecurityAction.GENERATE_CAR_BONUS_APPLICATION_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCarBonusApplicationId != null) {
			BCcCarBonusApplicationEO carBonusApplicationEO = resolveCarBonusApplication(aCarBonusApplicationId);
			permissionLevel = validateCarBonusApplicationAccess(aSessionUser, carBonusApplicationEO, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationsUpdatePermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.UPDATE_CAR_BONUS_APPLICATIONS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveIsChargedBackColumnDisplayPermissionLevel(BCiSessionUser aSessionUser) {

		if (BCsObjectUtils.objectsEqual(aSessionUser.getCurrentUserRole(), BCnUserRole.SUPERVISOR)
				|| BCsObjectUtils.objectsEqual(aSessionUser.getCurrentUserRole(), BCnUserRole.MANAGEMENT)
				|| BCsObjectUtils.objectsEqual(aSessionUser.getCurrentUserRole(), BCnUserRole.BACK_OFFICE)) {
			return BCnPermissionLevel.ENABLED;
		}
		return BCnPermissionLevel.HIDDEN;
	}

	@Override
	public BCnPermissionLevel resolveDealerNumberColumnDisplayPermissionLevel(BCiSessionUser aSessionUser) {

		if (aSessionUser.getCurrentUserRole().isDealerUserRole()) {
			return BCnPermissionLevel.HIDDEN;
		}
		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveDealerNameColumnDisplayPermissionLevel(BCiSessionUser aSessionUser) {

		if (aSessionUser.getCurrentUserRole().isDealerUserRole()) {
			return BCnPermissionLevel.HIDDEN;
		}
		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveExternalCustomerNameColumnDisplayPermissionLevel(BCiSessionUser aSessionUser) {

		if (aSessionUser.getCurrentUserRole().isDealerUserRole()) {
			return BCnPermissionLevel.HIDDEN;
		}
		return BCnPermissionLevel.ENABLED;
	}

	/* Car bonus application advertising subsidy */

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationAdvertisingSubsidyListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCarBonusApplicationListActionPermissionLevel(
				aSessionUser,
				aCustomerId,
				BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCarBonusApplicationListActionPermissionLevel(
				aSessionUser,
				aCustomerId,
				BCnCarSecurityAction.EXPORT_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST);
		return permissionLevel;
	}

	/* Car bonus application - common */

	@Override
	public BCiCarBonusApplicationSecurityCondition resolveCarBonusApplicationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		return resolveCarBonusApplicationSecurityCondition(aSessionUser, aSessionUser.getCurrentMandant(), aWriteableAccess);
	}

	@Override
	public BCiCarBonusApplicationSecurityCondition resolveCarBonusApplicationSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aWriteableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		BCiDaoManager daoManager = getDaoManager();

		BCcDataId[] availableDealers = BCsCommonSecurityUtils.resolveAvailableDealers(aSessionUser, daoManager, aMandant, aWriteableAccess);
		Boolean dealerBrokerFilter = BCsCommonSecurityUtils.resolveIsDealerBrokerFilter(aSessionUser, aMandant, aWriteableAccess);
		BCcDataId[] excludedCustomers = BCsCommonSecurityUtils.resolveExcludedCustomers(aSessionUser, daoManager, aMandant);
		BCiCustomerDealerCondition[] customerDealerConditions = BCsCommonSecurityUtils.resolveCustomerDealerConditions(
				aSessionUser,
				daoManager,
				aMandant,
				aWriteableAccess);
		BCcDataId[] createdByDealers;
		if (userRole.isDealerUserRole()) {
			createdByDealers = aSessionUser.getCurrentMainAndSubsidiaryDealerIds();
		}
		else {
			createdByDealers = null;
		}

		return new BCcCarBonusApplicationSecurityCondition(
				availableDealers,
				dealerBrokerFilter,
				excludedCustomers,
				customerDealerConditions,
				createdByDealers);
	}

	/* External car */

	@Override
	public BCnPermissionLevel resolveExternalCarListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.VIEW_EXTERNAL_CAR_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalCarListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCarSecurityAction.EXPORT_EXTERNAL_CAR_LIST);
		return permissionLevel;
	}


	/**
	 * Validates whether the dealer is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Tested dealer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateDealerAccess(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateDealerAccess(aSessionUser, aDealerEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates whether the customer is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Tested customer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerAccess(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCustomerAccess(aSessionUser, aCustomerEO);

		if (BCnSecurityAccessType.WRITABLE.equals(securityAccessType) || BCnSecurityAccessType.READ_ONLY.equals(securityAccessType)) {
			/* The writable access flag makes no sense in this context */

			BCnCustomerType customerType = aCustomerEO.getCustomerType();
			if (BCnCustomerType.CUSTOMER.equals(customerType) || BCnCustomerType.FORMER_CUSTOMER.equals(customerType)) {
				return BCnPermissionLevel.ENABLED;
			}
		}

		return BCnPermissionLevel.HIDDEN;
	}

	/**
	 * Validates whether the car bonus application is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCarBonusApplicationEO Tested car bonus application
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarBonusApplicationAccess(
			BCiSessionUser aSessionUser,
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			boolean aWritableAccess) {
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		if (currentUserRole.isDealerUserRole()) {
			BCcDataId[] currentMainAndSubsidiaryDealerIds = aSessionUser.getCurrentMainAndSubsidiaryDealerIds();

			boolean found = false;
			BCcDealerEO dealerEO = aCarBonusApplicationEO.getDealer();
			for (BCcDataId dealerId : currentMainAndSubsidiaryDealerIds) {
				if (BCsObjectUtils.objectsEqual(dealerId, dealerEO.getDealerId())) {
					found = true;
					break;
				}
			}

			if (!found) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCcCustomerEO customerEO = aCarBonusApplicationEO.getCustomer();
		BCnPermissionLevel permissionLevel = validateCustomerAccess(aSessionUser, customerEO, aWritableAccess);

		return permissionLevel;
	}

	/**
	 * Resolves dealer according to the dealer identifier
	 *
	 * @param aDealerId Dealer identifier
	 * @return dealer eo
	 */
	private BCcDealerEO resolveDealer(BCcDataId aDealerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		return dealerEO;
	}

	/**
	 * Resolves the customer according to the customers identifier
	 *
	 * @param aCustomerId Customer identifier
	 * @return customer eo
	 */
	private BCcCustomerEO resolveCustomer(BCcDataId aCustomerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		return customerEO;
	}

	/**
	 * Resolves car bonus application according to its identifier
	 *
	 * @param aCarBonusApplicationId Car bonus application identifier
	 * @return Car bonus application
	 */
	private BCcCarBonusApplicationEO resolveCarBonusApplication(BCcDataId aCarBonusApplicationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarBonusApplicationEO customerPersonEO = carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.NONE);

		return customerPersonEO;
	}

}
