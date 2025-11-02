package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.eo.BCsEntityUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractUserRoleResolver}
 * </p>
 * <p>
 * Description: Customer contract user role resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 18. 1. 2014 19:37:35
 */
@Component
public class BCcCustomerContractUserRoleResolver {

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiDaoManager daoManager;

	/**
	 * Resolves available customer contract user roles
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Dealer EO
	 * @param aCustomerContractEO customer contract EO
	 * @param aCustomerKamSaleAreaEO Customer KAM sales area
	 * @param aCustomerCareType The customer care type
	 * @param aCustomerContractTypeEO customer contact type EO
	 * @param aCustomerContractState Customer contract state
	 * @return the list of available customer contract user roles
	 */
	public BCcCustomerContractUserRoles resolveAvailableCustomerContractUserRoles(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcSalesAreaEO aCustomerKamSaleAreaEO,
			BCnCustomerCareType aCustomerCareType,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCnCustomerContractState aCustomerContractState) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		Set<BCnUserRole> managerUserRoleSet = customerSecurityResolver.resolveCustomerContractManagerUserRoleSet(
				aCustomerContractEO != null ? aCustomerContractEO.getCustomerContractId() : null,
				null,
				aCustomerContractTypeEO.getCustomerContractTypeId());

		boolean manager = managerUserRoleSet.contains(userRole);
		boolean keyAccountManager = BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(userRole)
				|| BCnUserRole.KEY_ACCOUNT_MANAGER.equals(userRole);
		boolean b2b = BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(userRole) || BCnUserRole.B2B_SMALL_FLEET.equals(userRole);
		boolean dealer = userRole.isDealerUserRole();

		List<BCnUserRole> availableUserRoleList = new ArrayList<>();
		BCnUserRole defaultUserRole;

		if ((aCustomerContractState == null)
				|| (BCnCustomerContractState.CREATING.equals(aCustomerContractState) || BCnCustomerContractState.APPLIED.equals(
				aCustomerContractState))) {
			if (dealer) {
				append(availableUserRoleList, aDealerEO, aCustomerKamSaleAreaEO, BCnUserRole.DEALER);
			}

			defaultUserRole = resolveCustomerResponsibleUserRole(aDealerEO, aCustomerCareType);

			if (BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(defaultUserRole) || BCnUserRole.B2B_SMALL_FLEET.equals(defaultUserRole)) {
				append(
						availableUserRoleList,
						aDealerEO,
						aCustomerKamSaleAreaEO,
						BCnUserRole.HEAD_OF_B2B_SMALL_FLEET,
						BCnUserRole.B2B_SMALL_FLEET);
			}
			else {
				append(
						availableUserRoleList,
						aDealerEO,
						aCustomerKamSaleAreaEO,
						BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER,
						BCnUserRole.KEY_ACCOUNT_MANAGER);
			}
		}
		else if (BCnCustomerContractState.RECOMMENDED.equals(aCustomerContractState)) {
			if (keyAccountManager) {
				append(
						availableUserRoleList,
						aDealerEO,
						aCustomerKamSaleAreaEO,
						BCnUserRole.BACK_OFFICE,
						BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER,
						BCnUserRole.KEY_ACCOUNT_MANAGER);
			}
			else if (b2b) {
				append(
						availableUserRoleList,
						aDealerEO,
						aCustomerKamSaleAreaEO,
						BCnUserRole.BACK_OFFICE,
						BCnUserRole.HEAD_OF_B2B_SMALL_FLEET,
						BCnUserRole.B2B_SMALL_FLEET);
			}
			else {
				append(availableUserRoleList, aDealerEO, aCustomerKamSaleAreaEO, BCnUserRole.BACK_OFFICE);
			}
			defaultUserRole = BCnUserRole.BACK_OFFICE;
		}
		else if (BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(aCustomerContractState)
				|| BCnCustomerContractState.SENT_TO_KAM.equals(aCustomerContractState)
				|| BCnCustomerContractState.SENT_TO_CUSTOMER.equals(aCustomerContractState)) {
			append(availableUserRoleList, aDealerEO, aCustomerKamSaleAreaEO, BCnUserRole.BACK_OFFICE);
			if (manager) {
				append(
						availableUserRoleList,
						aDealerEO,
						aCustomerKamSaleAreaEO,
						BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER,
						BCnUserRole.KEY_ACCOUNT_MANAGER,
						BCnUserRole.HEAD_OF_B2B_SMALL_FLEET,
						BCnUserRole.B2B_SMALL_FLEET,
						BCnUserRole.DEALER);
			}
			defaultUserRole = BCnUserRole.BACK_OFFICE;
		}
		else if (BCnCustomerContractState.RELEASED.equals(aCustomerContractState)
				|| BCnCustomerContractState.ACTIVE.equals(aCustomerContractState)
				|| BCnCustomerContractState.EXPIRED.equals(aCustomerContractState)
				|| BCnCustomerContractState.REFUSED.equals(aCustomerContractState)
				|| BCnCustomerContractState.CANCELED.equals(aCustomerContractState)) {
			defaultUserRole = null;
		}
		else {
			throw new IllegalArgumentException("Unknown customer contract state [" + aCustomerContractState + "]!");
		}

		if (!availableUserRoleList.contains(defaultUserRole)) {
			defaultUserRole = null;
		}

		return new BCcCustomerContractUserRoles(availableUserRoleList, defaultUserRole);
	}

	/**
	 * Appends user roles
	 *
	 * @param aAvailableUserRoleList The list of available user roles
	 * @param aDealerEO Dealer EO
	 * @param aCustomerKamSalesAreaEO Customer KAM sales area EO
	 * @param aUserRoles Array of user roles
	 */
	private void append(
			List<BCnUserRole> aAvailableUserRoleList,
			BCcDealerEO aDealerEO,
			BCcSalesAreaEO aCustomerKamSalesAreaEO,
			BCnUserRole... aUserRoles) {

		if (aUserRoles == null) {
			return;
		}

		for (BCnUserRole userRole : aUserRoles) {
			boolean validUserRole;

			if (userRole.isDealerUserRole()) {
				validUserRole = resolveDealerUserExists(aDealerEO);
			}
			else if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(userRole)) {
				validUserRole = resolveKeyAccountManagerUserExists(aDealerEO, aCustomerKamSalesAreaEO);
			}
			else if (BCnUserRole.B2B_SMALL_FLEET.equals(userRole)) {
				validUserRole = resolveB2bSmallFleetUserExists(aDealerEO);
			}
			else {
				validUserRole = true;
			}

			if (validUserRole) {
				aAvailableUserRoleList.add(userRole);
			}
		}
	}

	/**
	 * Resolves whether exists any dealer user for the dealer
	 *
	 * @param aDealerEO Dealer EO
	 * @return <code>true</code> if a dealer user exists; <code>false</code> otherwise
	 */
	private boolean resolveDealerUserExists(BCcDealerEO aDealerEO) {

		if (aDealerEO == null) {
			return false;
		}

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcDealerEO> dealerGroupList = BCsCommonDaoUtils.resolveMainAndSubsidiaryDealerList(aDealerEO);
		BCcDataId[] dealerIds = BCsEntityUtils.resolveBusinessKeyValues(dealerGroupList, BCcDataId.class);

		List<BCcUserEO> userList = systemDAO.resolveUserList(aDealerEO.getMandantId(), dealerIds, new BCnUserRole[] {
				BCnUserRole.SALES_MANAGER, BCnUserRole.SALESMAN, BCnUserRole.MANAGING_CLERK
		}, true, null, null, null, null, null);

		return !userList.isEmpty();
	}

	/**
	 * Resolves the responsible user role for given customer care type
	 *
	 * @param aDealerEO the dealer EO
	 * @param aCustomerCareType the customer care type
	 * @return the user role
	 */
	private BCnUserRole resolveCustomerResponsibleUserRole(
			BCcDealerEO aDealerEO,
			BCnCustomerCareType aCustomerCareType) {

		if (BCnCustomerCareType.DEALER.equals(aCustomerCareType)) {

			boolean b2bSmallFleetUserExists = resolveB2bSmallFleetUserExists(aDealerEO);
			if (b2bSmallFleetUserExists) {
				return BCnUserRole.B2B_SMALL_FLEET;
			}
		}

		return BCnUserRole.KEY_ACCOUNT_MANAGER;
	}

	/**
	 * Resolves whether exists any KAM for the customer
	 *
	 * @param aDealerEO Dealer EO
	 * @param aCustomerKamSalesAreaEO The KAM sales area which is connected to the customer
	 * @return <code>true</code> if a KAM user exists; <code>false</code> otherwise
	 */
	private boolean resolveKeyAccountManagerUserExists(BCcDealerEO aDealerEO, BCcSalesAreaEO aCustomerKamSalesAreaEO) {
		if (aDealerEO == null) {
			return true;
		}

		if (aCustomerKamSalesAreaEO == null) {
			return false;
		}

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO responsibleUserEO = systemDAO.findResponsibleUserForSalesArea(
				aDealerEO.getMandantId(),
				aCustomerKamSalesAreaEO.getSalesAreaId(),
				BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER);
		return responsibleUserEO != null;
	}

	/**
	 * Resolves whether exists any B2B Small Fleet user for the customer
	 *
	 * @param aDealerEO Dealer EO
	 * @return <code>true</code> if a B2B user exists; <code>false</code> otherwise
	 */
	private boolean resolveB2bSmallFleetUserExists(BCcDealerEO aDealerEO) {
		if (aDealerEO == null) {
			return true;
		}

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO responsibleUserEO = systemDAO.findResponsibleUserForSalesArea(
				aDealerEO.getMandantId(),
				aDealerEO.getFinalSalesAreaId(),
				BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET);
		return responsibleUserEO != null;
	}

}
