package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractStateResolver}
 * </p>
 * <p>
 * Description: Customer contract state resolver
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
public class BCcCustomerContractStateResolver {

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	/**
	 * Resolves available customer contract states
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO dealer
	 * @param aCustomerContractEO customer contract
	 * @param aCustomerContractTypeEO Customer contract type
	 * @param aCustomerContractState Customer contract state
	 * @param aOverlappingCustomerContractExists Indicates whether any overlapping customer contract
	 * 		exists or not
	 * @param aCarBonusApplicationExists Indicates whether any car bonus application exists
	 * @param aAdvertisingSubsidySupported Indicates whether the advertising subsidy is supported or
	 * 		not
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return the list of available customer contract states
	 */
	public List<BCnCustomerContractState> resolveAvailableCustomerContractStateList(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCnCustomerContractState aCustomerContractState,
			boolean aOverlappingCustomerContractExists,
			boolean aCarBonusApplicationExists,
			boolean aAdvertisingSubsidySupported,
			Date aValidSince,
			Date aValidUntil) {

		Set<BCnUserRole> managerUserRoleSet = customerSecurityResolver.resolveCustomerContractManagerUserRoleSet(
				aCustomerContractEO != null ? aCustomerContractEO.getCustomerContractId() : null,
				null,
				aCustomerContractTypeEO.getCustomerContractTypeId());
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		boolean manager = managerUserRoleSet.contains(userRole);
		boolean customerResponsibleUser = !manager
				&& (BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(userRole)
				|| BCnUserRole.KEY_ACCOUNT_MANAGER.equals(userRole)
				|| BCnUserRole.B2B_SMALL_FLEET.equals(userRole)
				|| BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(userRole));
		boolean dealer = userRole.isDealerUserRole();
		boolean customer = userRole.isCustomerUserRole();

		boolean isCustomerContractInOneYear = resolveIsCustomerContractInOneYear(aSessionUser, aValidSince, aValidUntil);

		List<BCnCustomerContractState> availableCustomerContractStateList = new ArrayList<>();
		if (customer) {
			return availableCustomerContractStateList;
		}

		if ((aCustomerContractState == null) || (BCnCustomerContractState.CREATING.equals(aCustomerContractState))) {
			if (dealer) {
				appendDealerCustomerContractStates(
						availableCustomerContractStateList,
						aCustomerContractTypeEO,
						isCustomerContractInOneYear);
			}
			else if (customerResponsibleUser) {
				appendCustomerResponsibleUserCustomerContractStates(
						availableCustomerContractStateList,
						aCustomerContractTypeEO,
						aAdvertisingSubsidySupported,
						true,
						isCustomerContractInOneYear);
			}
			else if (manager) {
				appendManagerCustomerContractStates(availableCustomerContractStateList, true);
			}
			else {
				throw new IllegalArgumentException("Unsupported user role [" + userRole + "] !");
			}
		}
		else if (BCnCustomerContractState.APPLIED.equals(aCustomerContractState)) {
			if (dealer) {
				appendDealerCustomerContractStates(
						availableCustomerContractStateList,
						aCustomerContractTypeEO,
						isCustomerContractInOneYear);
			}
			else if (customerResponsibleUser) {
				appendCustomerResponsibleUserCustomerContractStates(
						availableCustomerContractStateList,
						aCustomerContractTypeEO,
						aAdvertisingSubsidySupported,
						false,
						isCustomerContractInOneYear);
			}
			else if (manager) {
				appendManagerCustomerContractStates(availableCustomerContractStateList, false);
			}
			else {
				throw new IllegalArgumentException("Unsupported user role [" + userRole + "] !");
			}

		}
		else if (BCnCustomerContractState.RECOMMENDED.equals(aCustomerContractState)) {
			if (dealer) {
				append(availableCustomerContractStateList, aCustomerContractState);
			}
			else if (customerResponsibleUser) {
				appendCustomerResponsibleUserCustomerContractStates(
						availableCustomerContractStateList,
						aCustomerContractTypeEO,
						aAdvertisingSubsidySupported,
						false,
						isCustomerContractInOneYear);
			}
			else if (manager) {
				appendManagerCustomerContractStates(availableCustomerContractStateList, false);
			}
			else {
				throw new IllegalArgumentException("Unsupported user role [" + userRole + "] !");
			}

		}
		else if (BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(aCustomerContractState)) {
			if (dealer || customerResponsibleUser) {
				append(availableCustomerContractStateList, aCustomerContractState);
			}
			else if (manager) {
				appendManagerCustomerContractStates(availableCustomerContractStateList, false);
			}
			else {
				throw new IllegalArgumentException("Unsupported user role [" + userRole + "] !");
			}

		}
		else if (BCnCustomerContractState.SENT_TO_KAM.equals(aCustomerContractState)) {
			if (dealer || customerResponsibleUser) {
				append(availableCustomerContractStateList, aCustomerContractState);
			}
			else if (manager) {
				appendManagerCustomerContractStates(availableCustomerContractStateList, false);
			}
			else {
				throw new IllegalArgumentException("Unsupported user role [" + userRole + "] !");
			}

		}
		else if (BCnCustomerContractState.SENT_TO_CUSTOMER.equals(aCustomerContractState)) {
			if (dealer || customerResponsibleUser) {
				append(availableCustomerContractStateList, aCustomerContractState);
			}
			else if (manager) {
				appendManagerCustomerContractStates(availableCustomerContractStateList, false);
			}
			else {
				throw new IllegalArgumentException("Unsupported user role [" + userRole + "] !");
			}

		}
		else if (BCnCustomerContractState.RELEASED.equals(aCustomerContractState)) {
			if (dealer || customerResponsibleUser) {
				append(availableCustomerContractStateList, aCustomerContractState);
			}
			else if (manager) {
				appendManagerCustomerContractStates(availableCustomerContractStateList, false);
			}
			else {
				throw new IllegalArgumentException("Unsupported user role [" + userRole + "] !");
			}

		}
		else if (BCnCustomerContractState.ACTIVE.equals(aCustomerContractState)) {
			if (manager) {
				if (aCarBonusApplicationExists) {
					append(availableCustomerContractStateList, BCnCustomerContractState.ACTIVE);
				}
				else {
					append(
							availableCustomerContractStateList,
							BCnCustomerContractState.BACK_OFFICE_PROCESSING,
							BCnCustomerContractState.SENT_TO_KAM,
							BCnCustomerContractState.SENT_TO_CUSTOMER,
							BCnCustomerContractState.ACTIVE,
							BCnCustomerContractState.REFUSED,
							BCnCustomerContractState.CANCELED);
				}
			}
		}
		else if (BCnCustomerContractState.EXPIRED.equals(aCustomerContractState)) {
			return availableCustomerContractStateList;
		}
		else if (BCnCustomerContractState.REFUSED.equals(aCustomerContractState)) {
			if (dealer || customerResponsibleUser) {
				append(availableCustomerContractStateList, aCustomerContractState);
			}
			else if (manager) {
				if (aOverlappingCustomerContractExists) {
					append(availableCustomerContractStateList, aCustomerContractState);
				}
				else {
					appendManagerCustomerContractStates(availableCustomerContractStateList, false);
				}
			}
			else {
				throw new IllegalArgumentException("Unsupported user role [" + userRole + "] !");
			}

		}
		else if (BCnCustomerContractState.CANCELED.equals(aCustomerContractState)) {
			if (dealer || customerResponsibleUser) {
				append(availableCustomerContractStateList, aCustomerContractState);
			}
			else if (manager) {
				if (aOverlappingCustomerContractExists) {
					append(availableCustomerContractStateList, aCustomerContractState);
				}
				else {
					appendManagerCustomerContractStates(availableCustomerContractStateList, false);
				}
			}
			else {
				throw new IllegalArgumentException("Unsupported user role [" + userRole + "] !");
			}

		}
		else {
			throw new IllegalArgumentException("Unknown customer contract state [" + aCustomerContractState + "]!");
		}

		return availableCustomerContractStateList;
	}

	/**
	 * Appends customer contract states for the dealer
	 *
	 * @param aAvailableCustomerContractStateList The list of available customer contract states
	 * @param aCustomerContractTypeEO Customer contract type
	 * @param aIsCustomerContractInOneYear Indicates whether the contract is one year
	 */
	private void appendDealerCustomerContractStates(
			List<BCnCustomerContractState> aAvailableCustomerContractStateList,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			boolean aIsCustomerContractInOneYear) {

		BCnMandant mandant = aCustomerContractTypeEO.getCustomerContractTypeGroup().getMandant().getMandant();
		String customerContractTypeCode = aCustomerContractTypeEO.getCustomerContractTypeCode();

		boolean isReleasedState;
		if (BCnMandant.PEUGEOT.equals(mandant)) {
			isReleasedState =
					(aIsCustomerContractInOneYear && BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(
							customerContractTypeCode));
		}
		else if (BCnMandant.CITROEN.equals(mandant)) {
			isReleasedState =
					(BCsObjectUtils.objectsEqual(customerContractTypeCode, BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_CUSTOMER_GROUP_G1_CODE)
							|| BCsObjectUtils.objectsEqual(
							customerContractTypeCode,
							BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_CUSTOMER_GROUP_G2_CODE))
							|| aIsCustomerContractInOneYear
							&& BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode);
		}
		else if (BCnMandant.DS.equals(mandant)) {
			isReleasedState =
					BCsObjectUtils.objectsEqual(customerContractTypeCode, BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_CUSTOMER_GROUP_G1_CODE)
							|| BCsObjectUtils.objectsEqual(customerContractTypeCode, BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_CUSTOMER_GROUP_G2_CODE);
		}
		else {
			throw new IllegalStateException("Unknown mandant [" + mandant + "]");
		}

		if (isReleasedState) {
			append(aAvailableCustomerContractStateList, BCnCustomerContractState.RELEASED);
		}

		append(aAvailableCustomerContractStateList, BCnCustomerContractState.APPLIED);
	}

	/**
	 * Appends customer contract states for the customer responsible users
	 *
	 * @param aAvailableCustomerContractStateList The list of available customer contract states
	 * @param aCustomerContractTypeEO Customer contract type
	 * @param aAdvertisingSubsidySupported Indicates whether the advertising subsidy is supported or
	 * 		not
	 * @param aNewContract Indicates whether the contract is new
	 * @param aIsCustomerContractInOneYear Indicates whether the contract is one year
	 */
	private void appendCustomerResponsibleUserCustomerContractStates(
			List<BCnCustomerContractState> aAvailableCustomerContractStateList,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			boolean aAdvertisingSubsidySupported,
			boolean aNewContract,
			boolean aIsCustomerContractInOneYear) {

		BCnMandant mandant = aCustomerContractTypeEO.getCustomerContractTypeGroup().getMandant().getMandant();

		append(aAvailableCustomerContractStateList, BCnCustomerContractState.RECOMMENDED);

		String customerContractTypeCode = aCustomerContractTypeEO.getCustomerContractTypeCode();

		boolean isReleasedState;
		if (BCnMandant.PEUGEOT.equals(mandant)) {
			isReleasedState = aIsCustomerContractInOneYear
					&& (BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
					|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G1_CODE.equals(customerContractTypeCode)
					|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_BK_WITH_SUPPLY_AGREEMENT_TYPE_G2_CODE.equals(customerContractTypeCode)
					|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode));
		}
		else if (BCnMandant.CITROEN.equals(mandant)) {
			isReleasedState = (BCsObjectUtils.objectsEqual(
					customerContractTypeCode,
					BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_CUSTOMER_GROUP_G1_CODE)
					|| BCsObjectUtils.objectsEqual(customerContractTypeCode, BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_CUSTOMER_GROUP_G2_CODE))
					|| aIsCustomerContractInOneYear
					&& (BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)
					|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G1_CODE.equals(customerContractTypeCode)
					|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_BK_WITH_SUPPLY_AGREEMENT_TYPE_G2_CODE.equals(customerContractTypeCode)
					|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_SPECIAL_CUSTOMER_GROUP_K_CODE.equals(customerContractTypeCode)
					|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode));

		}
		else if (BCnMandant.DS.equals(mandant)) {
			isReleasedState = (BCsObjectUtils.objectsEqual(
					customerContractTypeCode,
					BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_CUSTOMER_GROUP_G1_CODE)
					|| BCsObjectUtils.objectsEqual(customerContractTypeCode, BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_CUSTOMER_GROUP_G2_CODE))
					|| aIsCustomerContractInOneYear
					&& (BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_SPECIAL_CUSTOMER_GROUP_K_CODE.equals(customerContractTypeCode)
					|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode));

		}
		else {
			throw new IllegalStateException("Unknown mandant [" + mandant + "]");
		}

		isReleasedState = isReleasedState && !aAdvertisingSubsidySupported;

		if (isReleasedState) {
			append(aAvailableCustomerContractStateList, BCnCustomerContractState.RELEASED);
		}

		if (!aNewContract) {
			append(aAvailableCustomerContractStateList, BCnCustomerContractState.REFUSED);
		}
	}

	/**
	 * Appends customer contract states for the managers
	 *
	 * @param aAvailableCustomerContractStateList The list of available customer contract states
	 * @param aNewContract Indicates whether the contract is new
	 */
	private void appendManagerCustomerContractStates(
			List<BCnCustomerContractState> aAvailableCustomerContractStateList,
			boolean aNewContract) {

		append(
				aAvailableCustomerContractStateList,
				BCnCustomerContractState.BACK_OFFICE_PROCESSING,
				BCnCustomerContractState.SENT_TO_KAM,
				BCnCustomerContractState.SENT_TO_CUSTOMER,
				BCnCustomerContractState.RELEASED);
		if (!aNewContract) {
			append(aAvailableCustomerContractStateList, BCnCustomerContractState.REFUSED, BCnCustomerContractState.CANCELED);
		}
	}

	/**
	 * Appends customer contract states
	 *
	 * @param aAvailableCustomerContractStateList The list of available customer contract states
	 * @param aCustomerContractStates Array of customer contract states
	 */
	private static void append(
			List<BCnCustomerContractState> aAvailableCustomerContractStateList,
			BCnCustomerContractState... aCustomerContractStates) {

		if (aCustomerContractStates == null) {
			return;
		}

		Collections.addAll(aAvailableCustomerContractStateList, aCustomerContractStates);
	}

	private boolean resolveIsCustomerContractInOneYear(
			BCiSessionUser aSessionUser,
			Date aValidSince,
			Date aValidUntil) {

		boolean yearEquals = BCsCommonUtils.resolveDatePartEquals(
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale(),
				Calendar.YEAR,
				aValidSince,
				aValidUntil);

		return yearEquals;
	}
}
