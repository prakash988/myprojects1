package com.bcpraha.prj.psafs.bl.core.system;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.collections4.map.DefaultedMap;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.lib.quartz.bl.common.job.BCnQuartzSecurityAction;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.core.admin.BCnAdminSecurityAction;
import com.bcpraha.prj.psafs.bl.core.bonus.BCnBonusSecurityAction;
import com.bcpraha.prj.psafs.bl.core.contact.BCnContactSecurityAction;
import com.bcpraha.prj.psafs.bl.core.customer.BCnCustomerSecurityAction;
import com.bcpraha.prj.psafs.bl.core.dealer.BCnDealerSecurityAction;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemSecurityAction;
import com.bcpraha.prj.psafs.bl.core.finance.BCnFinanceSecurityAction;
import com.bcpraha.prj.psafs.bl.core.protocol.BCnProtocolSecurityAction;
import com.bcpraha.prj.psafs.bl.core.sales.BCnSalesSecurityAction;

/**
 * <p>
 * Title: {@link BCcSecurityManager}
 * </p>
 * <p>
 * Description: Security manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 4.2.2013 18:29:04
 */
public class BCcSecurityManager implements BCiSecurityManager, Serializable {

	private Map<BCiSecurityAction, Boolean> securityActionMap;

	/**
	 * Constructs {@link BCcSecurityManager}
	 *
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aIsConsentToPersonalDataProcessingGiven the consent flag
	 * @param aIsC1stCustomerManagementSupported is c1st customer management supported
	 * @param aIsProtocolManagementSupported is protocol management supported
	 * @param aIsFinancialApprovalSupported is financial approval supported
	 */
	public BCcSecurityManager(
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			boolean aIsConsentToPersonalDataProcessingGiven,
			boolean aIsC1stCustomerManagementSupported,
			boolean aIsProtocolManagementSupported,
			boolean aIsFinancialApprovalSupported) {
		super();

		initializeSecurityActions(
				aUserRole,
				aMandant,
				aIsConsentToPersonalDataProcessingGiven,
				aIsC1stCustomerManagementSupported,
				aIsProtocolManagementSupported, aIsFinancialApprovalSupported);
	}

	@Override
	public final boolean isPossibleTo(BCiSecurityAction... aSecurityActions) {
		if (aSecurityActions == null) {
			throw new IllegalArgumentException("Security actions must be specified [null]!");
		}
		if (aSecurityActions.length == 0) {
			throw new IllegalArgumentException("Security actions must be specified [empty array]!");
		}

		for (BCiSecurityAction securityAction : aSecurityActions) {
			Boolean value = securityActionMap.get(securityAction);
			if (value == null) {
				throw new IllegalStateException("Unknown security action [" + securityAction + "]!");
			}
			if (!value) {
				return false;
			}
		}

		return true;
	}

	/**
	 * Initializes security actions
	 *
	 * @param aUserRole the user role
	 * @param aMandant the mandant
	 * @param aIsConsentToPersonalDataProcessingGiven the consent flag
	 * @param aIsC1stCustomerManagementSupported is c1st customer management supported
	 * @param aIsProtocolManagementSupported is protocol management supported
	 * @param aIsFinancialApprovalSupported is financial approval supported
	 */
	private void initializeSecurityActions(
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			boolean aIsConsentToPersonalDataProcessingGiven,
			boolean aIsC1stCustomerManagementSupported,
			boolean aIsProtocolManagementSupported,
			boolean aIsFinancialApprovalSupported) {

		if (aUserRole.equals(BCnUserRole.AUTHORIZED_USER)) {
			securityActionMap = new DefaultedMap<>(false);
			return;
		}

		securityActionMap = new HashMap<>();

		initializeDealerSecurityActions(securityActionMap, aUserRole, aIsProtocolManagementSupported);
		initializeCustomerSecurityActions(
				securityActionMap,
				aUserRole,
				aIsC1stCustomerManagementSupported,
				aIsProtocolManagementSupported,
				aIsFinancialApprovalSupported);
		initializeProtocolSecurityActions(securityActionMap, aUserRole, aIsProtocolManagementSupported);
		initializeProtocolAdminSecurityActions(securityActionMap, aUserRole, aIsProtocolManagementSupported);
		initializeContactSecurityActions(securityActionMap, aUserRole, aIsProtocolManagementSupported, aIsC1stCustomerManagementSupported);

		initializeSalesSecurityActions(securityActionMap, aUserRole, aIsProtocolManagementSupported);

		initializeAdminActions(securityActionMap, aUserRole, aIsProtocolManagementSupported, aIsFinancialApprovalSupported);

		initializeBonusActions(securityActionMap, aUserRole, aIsProtocolManagementSupported);

		initializeFinanceSecurityActions(securityActionMap, aUserRole, aIsFinancialApprovalSupported);

		initializeSystemSecurityActions(securityActionMap, aUserRole, aIsConsentToPersonalDataProcessingGiven);
		initializeExternalSystemSecurityActions(securityActionMap, aUserRole, aIsProtocolManagementSupported, aIsFinancialApprovalSupported);
		initializeQuartzSecurityActions(securityActionMap, aUserRole);
	}

	private void initializeDealerSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsProtocolManagementSupported) {

		// ----DEALER----

		boolean viewDealer =
				(BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| (BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole())
						|| (BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole()))
						&& !BCnUserRole.NATIONAL_F2M_LEASER.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
						&& !aUserRole.isPaymentTermUserRole()
						&& aIsProtocolManagementSupported;
		boolean manageDealer = viewDealer && !aUserRole.isReadOnlyUserRole();

		aSecurityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_LIST, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.EXPORT_DEALER_LIST, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_INFO, aIsProtocolManagementSupported);

		aSecurityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_CARE_DATA, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.MODIFY_DEALER_CARE_DATA, manageDealer);

		// ----DEALER PERSON----

		aSecurityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_PERSON_LIST, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.EXPORT_DEALER_PERSON_LIST, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_PERSON, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.MODIFY_DEALER_PERSON, manageDealer);

		// ----DEALER DOCUMENT ----

		aSecurityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_DOCUMENT_LIST, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.EXPORT_DEALER_DOCUMENT_LIST, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_DOCUMENT, viewDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.CREATE_DEALER_DOCUMENT, manageDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.MODIFY_DEALER_DOCUMENT, manageDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.DELETE_DEALER_DOCUMENT, manageDealer);
		aSecurityActionMap.put(BCnDealerSecurityAction.DOWNLOAD_DEALER_DOCUMENT, viewDealer);
	}

	private void initializeCustomerSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsC1stCustomerManagementSupported,
			boolean aIsProtocolManagementSupported,
			boolean aIsFinancialApprovalSupported) {

		boolean viewCustomer =
				(BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| (BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole())
						|| (BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup()) && (!aUserRole.isFinancialApprovalUserRole()
						|| BCnUserRole.NATIONAL_FA_POA.equals(aUserRole)))
						|| BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup()))
						&& !aUserRole.isPaymentTermUserRole()
						&& aIsProtocolManagementSupported;
		boolean viewCustomerInternalData = viewCustomer
				&& !BCnUserRole.DEALER.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
				&& !aUserRole.isFinancialApprovalUserRole();
		boolean manageCustomer =
				viewCustomerInternalData
						&& !BCnUserRole.INTERNATIONAL_MARKETING.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_MARKETING.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
						&& !aUserRole.isReadOnlyUserRole();

		boolean createSimplifiedCustomer =
				(BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| (BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()) && (BCnUserRole.NATIONAL_FA_POA.equals(aUserRole)
						|| !aUserRole.isFinancialApprovalUserRole()))
						|| (BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup()) && (BCnUserRole.NATIONAL_FA_POA.equals(aUserRole)
						|| !aUserRole.isFinancialApprovalUserRole())))
						&& !BCnUserRole.INTERNATIONAL_MARKETING.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_MARKETING.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
						&& !aUserRole.isPaymentTermUserRole()
						&& !aUserRole.isReadOnlyUserRole()
						&& !aIsProtocolManagementSupported
						&& aIsFinancialApprovalSupported;
		boolean importCustomerSubsidiaryGlobalData =
				BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) && aIsProtocolManagementSupported;

		boolean createCustomer = manageCustomer && !aIsC1stCustomerManagementSupported;
		boolean generateCustomerReport = manageCustomer && !BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup());

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_LIST, viewCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_LIST, viewCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER, viewCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER, createCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.CREATE_SIMPLIFIED_CUSTOMER, createSimplifiedCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.SCHEDULE_EXTERNAL_SYSTEM_CUSTOMER_DATA_EXPORT, manageCustomer);

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_ADDRESS_DATA, viewCustomerInternalData);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_ADDRESS_DATA, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_CARE_DATA, viewCustomerInternalData);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_CARE_DATA, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_CARE_TYPE, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PROFILE_DATA, viewCustomerInternalData);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_PROFILE_DATA, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_INTEREST_DATA, false);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_INTEREST_DATA, false);

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY_DATA, false);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_SUBSIDIARY_DATA, false);
		aSecurityActionMap.put(BCnCustomerSecurityAction.DOWNLOAD_EXTERNAL_SLAVE_CUSTOMER_DOCUMENT, false);

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY_LIST, viewCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_SUBSIDIARY_LIST, viewCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY, viewCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_SUBSIDIARY, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_SUBSIDIARY, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER_SUBSIDIARY, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.GENERATE_CUSTOMER_SUBSIDIARY_DATA_IMPORT_TEMPLATE, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.IMPORT_CUSTOMER_SUBSIDIARY_DATA, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.IMPORT_CUSTOMER_SUBSIDIARY_GLOBAL_DATA, importCustomerSubsidiaryGlobalData);

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_REPORT, generateCustomerReport);
		aSecurityActionMap.put(BCnCustomerSecurityAction.GENERATE_CUSTOMER_REPORT, generateCustomerReport);
		aSecurityActionMap.put(BCnCustomerSecurityAction.GENERATE_CUSTOMER_LEASER_PROTOCOL_CAR_MODEL_VERSION_REPORT, generateCustomerReport);
		aSecurityActionMap.put(BCnCustomerSecurityAction.DOWNLOAD_CUSTOMER_REPORT_DOCUMENT, generateCustomerReport);

		boolean viewCustomerOverview = viewCustomer && !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole);
		boolean overviewCustomersOfOtherUsers = viewCustomerOverview
				&& !BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER.equals(aUserRole)
				&& !BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup());

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_OVERVIEW, viewCustomerOverview);
		aSecurityActionMap.put(BCnCustomerSecurityAction.OVERVIEW_CUSTOMERS_OF_OTHER_USERS, overviewCustomersOfOtherUsers);

		// ----CUSTOMER PERSON----

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON_LIST, viewCustomerInternalData);
		aSecurityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_PERSON_LIST, viewCustomerInternalData);
		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON, viewCustomerInternalData);
		aSecurityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_PERSON, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_PERSON, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER_PERSON, manageCustomer);

		// ----CUSTOMER DOCUMENT ----

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_DOCUMENT_LIST, viewCustomerInternalData);
		aSecurityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_DOCUMENT_LIST, viewCustomerInternalData);
		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_DOCUMENT, viewCustomerInternalData);
		aSecurityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_DOCUMENT, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_DOCUMENT, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_DOCUMENT_INTERNALITY, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER_DOCUMENT, manageCustomer);
		aSecurityActionMap.put(BCnCustomerSecurityAction.DOWNLOAD_CUSTOMER_DOCUMENT, viewCustomerInternalData);

		// ----CUSTOMER RRDI NUMBER RELATION

		boolean viewCustomerRrdiNumberRelation = viewCustomerInternalData && !aUserRole.isFinancialApprovalUserRole();
		boolean manageCustomerRrdiNumberRelation =
				viewCustomerRrdiNumberRelation
						&& manageCustomer
						&& !BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_ZONE_MANAGER.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_F2M_LEASER.equals(aUserRole);
		boolean deactivateCustomerRrdiNumberRelation =
				manageCustomerRrdiNumberRelation && BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup());

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_RRDI_NUMBER_RELATION_LIST, viewCustomerRrdiNumberRelation);
		aSecurityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_RRDI_NUMBER_RELATION_LIST, viewCustomerRrdiNumberRelation);
		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_RRDI_NUMBER_RELATION, viewCustomerRrdiNumberRelation);
		aSecurityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_RRDI_NUMBER_RELATION, manageCustomerRrdiNumberRelation);
		aSecurityActionMap.put(BCnCustomerSecurityAction.DEACTIVATE_CUSTOMER_RRDI_NUMBER_RELATION, deactivateCustomerRrdiNumberRelation);

		// ----CUSTOMER PAYMENT TERM
		boolean viewCustomerPaymentTerms = viewCustomerInternalData && BCsCommonConsts.IS_PAYMENT_TERM_ENABLED;
		boolean manageCustomerPaymentTerms = viewCustomerPaymentTerms && manageCustomer && !aUserRole.isFinancialApprovalUserRole()
				&& !BCnUserRole.NATIONAL_F2M_LEASER.equals(aUserRole);

		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_LIST, viewCustomerPaymentTerms);
		aSecurityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_PAYMENT_TERM_LIST, viewCustomerPaymentTerms);
		aSecurityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM, viewCustomerPaymentTerms);
		aSecurityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_PAYMENT_TERM, manageCustomerPaymentTerms);
		aSecurityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_PAYMENT_TERM, manageCustomerPaymentTerms);
		aSecurityActionMap.put(BCnCustomerSecurityAction.RELEASE_CUSTOMER_PAYMENT_TERM, manageCustomerPaymentTerms);
		aSecurityActionMap.put(BCnCustomerSecurityAction.CANCEL_CUSTOMER_PAYMENT_TERM, manageCustomerPaymentTerms);
		aSecurityActionMap.put(BCnCustomerSecurityAction.TERMINATE_CUSTOMER_PAYMENT_TERM, manageCustomerPaymentTerms);

		/* More restrictions are defined in BCsCommonSecurityUtils */
		boolean viewCustomerPaymentTermsApprovals = aIsProtocolManagementSupported && BCsCommonConsts.IS_PAYMENT_TERM_ENABLED;
		boolean manageCustomerPaymentTermsApprovals = viewCustomerPaymentTermsApprovals && !aUserRole.isReadOnlyUserRole();

		aSecurityActionMap.put(
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST,
				viewCustomerPaymentTermsApprovals);
		aSecurityActionMap.put(
				BCnCustomerSecurityAction.EXPORT_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST,
				viewCustomerPaymentTermsApprovals);
		aSecurityActionMap.put(
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION,
				viewCustomerPaymentTermsApprovals);
		aSecurityActionMap.put(
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION,
				manageCustomerPaymentTermsApprovals);
	}

	private void initializeProtocolAdminSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsProtocolManagementSupported) {

		boolean viewProtocolBaseConditionData =
				(BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| (BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole())
						|| (BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup()) && (!aUserRole.isFinancialApprovalUserRole()
						|| BCnUserRole.NATIONAL_FA_POA.equals(aUserRole))))
						&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
						&& !aUserRole.isPaymentTermUserRole()
						&& aIsProtocolManagementSupported;
		boolean manageProtocolBaseConditionData =
				viewProtocolBaseConditionData
						&& !aUserRole.isReadOnlyUserRole()
						&& (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) || BCnUserRole.INTERNATIONAL_POA.equals(aUserRole)
						|| BCnUserRole.NATIONAL_POA.equals(aUserRole))
						&& !aUserRole.isFinancialApprovalUserRole();
		boolean viewProtocolMasterData = viewProtocolBaseConditionData && !aUserRole.isFinancialApprovalUserRole();
		boolean manageProtocolMasterData = viewProtocolMasterData && manageProtocolBaseConditionData;

		boolean splitProtocolBaseCondition = manageProtocolBaseConditionData
				&& (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) || BCnUserRole.NATIONAL_POA.equals(aUserRole));

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROMO_CODE_GROUP_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROMO_CODE_GROUP_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROMO_CODE_GROUP, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROMO_CODE_GROUP, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROMO_CODE_GROUP, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_PROMO_CODE_GROUP, manageProtocolMasterData);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROMO_CODE_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROMO_CODE_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROMO_CODE, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROMO_CODE, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROMO_CODE, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_PROMO_CODE, manageProtocolMasterData);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SUB_SUB_CHANNEL_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_SUB_SUB_CHANNEL_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SUB_SUB_CHANNEL, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_SUB_SUB_CHANNEL, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_SUB_SUB_CHANNEL, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_SUB_SUB_CHANNEL, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.TERMINATE_SUB_SUB_CHANNEL, manageProtocolMasterData);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_ACCOUNTING_DEFINITION_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_ACCOUNTING_DEFINITION_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_ACCOUNTING_DEFINITION, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_ACCOUNTING_DEFINITION, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_ACCOUNTING_DEFINITION, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_PROTOCOL_ACCOUNTING_DEFINITION, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.SPLIT_PROTOCOL_ACCOUNTING_DEFINITION, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.TERMINATE_PROTOCOL_ACCOUNTING_DEFINITION, manageProtocolMasterData);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.GENERATE_PROTOCOL_ACCOUNTING_DEFINITION_DATA_IMPORT_TEMPLATE,
				manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.IMPORT_PROTOCOL_ACCOUNTING_DEFINITION_DATA, manageProtocolMasterData);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_TYPE_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_TYPE_LIST, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_TYPE, viewProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_TYPE, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_TYPE, manageProtocolMasterData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_PROTOCOL_TYPE, manageProtocolMasterData);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_LIST, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_LIST, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_BASE_CONDITION, manageProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_PROTOCOL_BASE_CONDITION, manageProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.SPLIT_PROTOCOL_BASE_CONDITION, splitProtocolBaseCondition);
		aSecurityActionMap.put(BCnProtocolSecurityAction.UPLOAD_PROTOCOL_BASE_CONDITION_DATA, manageProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.GENERATE_PROTOCOL_BASE_CONDITION_TEMPLATE, manageProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_STATE, manageProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_DATA, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_BASE_DATA, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_BASE_DATA, manageProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DOWNLOAD_PROTOCOL_BASE_CONDITION_BASE_DOCUMENT, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_CAR_MODEL_VERSION_LIST, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_CAR_MODEL_VERSION_LIST, viewProtocolBaseConditionData);

		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DATA, manageProtocolBaseConditionData);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DEFAULT_DISCOUNT,
				manageProtocolBaseConditionData);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DEFAULT_DEALER_REST_MARGIN,
				manageProtocolBaseConditionData);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_CAR_MODEL_DEFAULT_DEALER_REST_MARGIN_AMOUNT,
				manageProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.ADD_PROTOCOL_BASE_CONDITION_CAR_MODEL, manageProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.REMOVE_PROTOCOL_BASE_CONDITION_CAR_MODEL, manageProtocolBaseConditionData);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.MODIFY_DEFAULT_PROTOCOL_BASE_CONDITION_CAR_MODEL_VERSION,
				manageProtocolBaseConditionData);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_OPTION_LIST, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_BASE_CONDITION_OPTION_LIST, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_CONDITION_OPTION, viewProtocolBaseConditionData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_CONDITION_OPTION, manageProtocolBaseConditionData);

		boolean viewProtocolMassOperations = viewProtocolBaseConditionData;
		boolean manageProtocolMassOperations = viewProtocolMassOperations
				&& (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				|| BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER.equals(aUserRole)
				|| BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER.equals(aUserRole)
				|| BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER.equals(aUserRole)
				|| BCnUserRole.NATIONAL_ZONE_MANAGER.equals(aUserRole)
				|| BCnUserRole.NATIONAL_POA.equals(aUserRole));
		boolean manageProtocolMassOperationExecution = manageProtocolMassOperations || BCnUserRole.NATIONAL_FA_POA.equals(aUserRole);
		boolean rejectOrReopenMassOperation = manageProtocolMassOperationExecution;

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_CREATION_DESCRIPTOR_LIST, viewProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_CREATION_DESCRIPTOR_LIST, viewProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.GENERATE_PROTOCOL_MASS_CREATION_DATA_IMPORT_TEMPLATE, manageProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.IMPORT_PROTOCOL_MASS_CREATION_DATA, manageProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CALCULATE_PROTOCOL_MASS_CREATION_DATA_CONSISTENCY_STATE, manageProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_CREATION, manageProtocolMassOperationExecution);

		/* HPTASK simon.kohout 17.09.2024 17:34 compare with protocol creation action... */
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_MASS_CREATION_FOR_CUSTOMER, manageProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION, manageProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_CREATION_FOR_CUSTOMER_DEFINITION, manageProtocolMassOperations);

		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_PROTOCOL_MASS_OPERATION, manageProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.REJECT_PROTOCOL_MASS_OPERATION, rejectOrReopenMassOperation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_OPERATION, manageProtocolMassOperationExecution);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DOWNLOAD_PROTOCOL_MASS_OPERATION_DOCUMENT, viewProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_OPERATION_LIST, viewProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_MASS_OPERATION_LIST, viewProtocolMassOperations);

		aSecurityActionMap.put(
				BCnProtocolSecurityAction.MARK_PROTOCOL_MASS_OPERATION_AS_READY_FOR_EXECUTION,
				manageProtocolMassOperations);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.UNMARK_PROTOCOL_MASS_OPERATION_AS_READY_FOR_EXECUTION,
				rejectOrReopenMassOperation);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_OPERATION_DESCRIPTOR_LIST, viewProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_OPERATION_DESCRIPTOR_LIST, viewProtocolMassOperations);

		aSecurityActionMap.put(
				BCnProtocolSecurityAction.CANCEL_SCHEDULED_PROTOCOL_MASS_OPERATION_EXECUTION,
				manageProtocolMassOperationExecution);

		boolean viewProtocolMassModification = viewProtocolMassOperations && BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED;
		boolean manageProtocolMassModification =
				viewProtocolMassModification && manageProtocolMassOperations && BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED;

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_OPERATION, viewProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_MASS_MODIFICATION, manageProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_OPERATION, manageProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_INTERNAL_COMMENT, viewProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_INTERNAL_COMMENT, manageProtocolMassModification);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.CALCULATE_PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE,
				manageProtocolMassModification);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_MODIFICATION,
				manageProtocolMassOperationExecution);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST, viewProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_MODIFICATION_DESCRIPTOR_LIST, viewProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_MODIFICATION_DESCRIPTORS, manageProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_PROTOCOL_MODIFICATION_DESCRIPTORS, manageProtocolMassModification);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.PROTOCOL_MODIFICATION_DESCRIPTOR_SELECTION_MODIFICATION,
				manageProtocolMassModification);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_LIST, viewProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_LIST, viewProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL, manageProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_UPDATE_RULE, manageProtocolMassOperations);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_BASIS_TYPE,
				manageProtocolMassOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT, manageProtocolMassOperations);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_DATA,
				viewProtocolMassModification);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_DATA,
				manageProtocolMassOperations);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.VIEW_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_LIST,
				viewProtocolMassModification);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.EXPORT_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT_REFERENCE_LIST,
				viewProtocolMassModification);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_LIST, viewProtocolMassModification);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_LIST, viewProtocolMassModification);

		boolean viewScoringGroupOperations = viewProtocolMasterData && BCsCommonConsts.IS_SCORING_TOOL_ENABLED;
		boolean manageScoringGroupOperations = viewScoringGroupOperations && manageProtocolMasterData;

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SCORING_GROUP_LIST, viewScoringGroupOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_SCORING_GROUP_LIST, viewScoringGroupOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SCORING_GROUP, viewScoringGroupOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_SCORING_GROUP, manageScoringGroupOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_SCORING_GROUP, manageScoringGroupOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_SCORING_GROUP_STATE, manageScoringGroupOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SCORING_GROUP_BASE_DATA, viewScoringGroupOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_SCORING_GROUP_BASE_DATA, viewScoringGroupOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SCORING_GROUP_HISTORY_DATA, viewScoringGroupOperations);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SCORING_GROUP_CAR_MODEL_LIST, viewScoringGroupOperations);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_SCORING_GROUP_CAR_MODEL_LIST, viewScoringGroupOperations);

		boolean viewProtocolSolicitationAnalysis = viewProtocolMasterData && BCsCommonConsts.IS_SCORING_TOOL_ENABLED;

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_DATA, viewProtocolSolicitationAnalysis);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_LIST, viewProtocolSolicitationAnalysis);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_SOLICITATION_ANALYSIS_LIST, viewProtocolSolicitationAnalysis);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_SOLICITATION_ANALYSIS_TREE_DATA, viewProtocolSolicitationAnalysis);

		boolean viewScoringGroupChangeRequestData = viewProtocolSolicitationAnalysis && BCsCommonConsts.IS_SCORING_GROUP_CHANGE_REQUEST_ENABLED;
		boolean manageScoringGroupChangeRequestData = viewScoringGroupChangeRequestData && manageProtocolMasterData;

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SCORING_GROUP_CHANGE_REQUEST, viewScoringGroupChangeRequestData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_SCORING_GROUP_CHANGE_REQUEST, manageScoringGroupChangeRequestData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXECUTE_SCORING_GROUP_CHANGE_REQUEST, manageScoringGroupChangeRequestData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CANCEL_SCORING_GROUP_CHANGE_REQUEST, manageScoringGroupChangeRequestData);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.MODIFY_SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_DISCOUNT,
				manageScoringGroupChangeRequestData);

		boolean viewProtocolAuthorizationData =
				(BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup())
						|| BCnUserRole.NATIONAL_POA.equals(aUserRole)
						|| BCnUserRole.NATIONAL_FA_POA.equals(aUserRole)
						|| BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER.equals(aUserRole)
						|| BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER.equals(aUserRole) || BCnUserRole.NATIONAL_BACK_OFFICE.equals(aUserRole)
						|| BCnUserRole.NATIONAL_READ_ONLY.equals(aUserRole))
						&& !BCnUserRole.INTERNATIONAL_MARKETING.equals(aUserRole)
						&& (BCnUserRole.NATIONAL_FA_POA.equals(aUserRole) || !aUserRole.isFinancialApprovalUserRole())
						&& !aUserRole.isPaymentTermUserRole()
						&& aIsProtocolManagementSupported;
		boolean manageProtocolAuthorizationData =
				viewProtocolAuthorizationData && !aUserRole.isReadOnlyUserRole() && (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| BCnUserRole.NATIONAL_FA_POA.equals(aUserRole));

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_DATA, viewProtocolAuthorizationData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_DATA, manageProtocolAuthorizationData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.IMPORT_PROTOCOL_AUTHORIZATION_DATA, manageProtocolAuthorizationData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_CAR_MODEL_LIST, viewProtocolAuthorizationData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_CAR_MODEL_LIST, viewProtocolAuthorizationData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION, viewProtocolAuthorizationData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_AUTHORIZATION_RESTRICTION, manageProtocolAuthorizationData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_LIST, viewProtocolAuthorizationData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_LIST, viewProtocolAuthorizationData);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_AUTHORIZATION_INCONSISTENCY_LIST, viewProtocolAuthorizationData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_AUTHORIZATION_INCONSISTENCY_LIST, viewProtocolAuthorizationData);

		boolean viewScoringKpiData = viewProtocolMasterData && BCsCommonConsts.IS_SCORING_TOOL_ENABLED;
		boolean manageScoringKpiData = viewScoringKpiData && manageProtocolMasterData;

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SCORING_KPI_VALUE_LIST, viewScoringKpiData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_SCORING_KPI_VALUE_LIST, viewScoringKpiData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_SCORING_KPI_VALUE, viewScoringKpiData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_SCORING_KPI_VALUE, manageScoringKpiData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_SCORING_KPI_VALUE, manageScoringKpiData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_SCORING_KPI_VALUE, manageScoringKpiData);

	}

	private void initializeProtocolSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsProtocolManagementSupported) {

		boolean viewProtocol =
				(BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| (BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole())
						|| (BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup()) && (!aUserRole.isFinancialApprovalUserRole()
						|| BCnUserRole.NATIONAL_FA_POA.equals(aUserRole)))
						|| BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup()))
						&& !aUserRole.isPaymentTermUserRole()
						&& aIsProtocolManagementSupported;

		boolean viewProtocolOverview = viewProtocol && !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
				&& !BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup());
		boolean manageProtocol = viewProtocol
				&& !BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup())
				&& !BCnUserRole.NATIONAL_MARKETING.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
				&& !aUserRole.isFinancialApprovalUserRole()
				&& !aUserRole.isReadOnlyUserRole();

		boolean viewProtocolDealerAccessData = viewProtocol && !BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup());
		boolean manageProtocolDealerAccessData = viewProtocolDealerAccessData && manageProtocol;

		boolean viewProtocolLeaserData = viewProtocol && !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole);
		boolean manageProtocolLeaserData = viewProtocolLeaserData && manageProtocol;

		boolean viewProtocolHistory = viewProtocol && !BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup());

		boolean manageProtocolRequestSolicitation =
				(BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.WS_SDH.equals(aUserRole)) && aIsProtocolManagementSupported;

		boolean omniProtocolCarModelVersionList =
				(BCnUserRole.SUPERVISOR.equals(aUserRole)
						|| BCnUserRole.WS_OMNI_PROTOCOL_CAR_MODEL_VERSION_LIST.equals(aUserRole))
						&& aIsProtocolManagementSupported;

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_LIST, viewProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_LIST, viewProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_RECENTLY_CHANGED_PROTOCOL_LIST, manageProtocolRequestSolicitation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_OVERVIEW, viewProtocolOverview);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL, viewProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_PROTOCOL, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_BASE_DATA, viewProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_BASE_DATA, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_STATE, manageProtocol);

		aSecurityActionMap.put(BCnProtocolSecurityAction.SCHEDULE_EXTERNAL_SYSTEM_PROTOCOL_DATA_EXPORT, manageProtocol);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_DISCOUNT_DATA, viewProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_DISCOUNT_DATA, manageProtocol);

		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_CAR_COUNT, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_DISCOUNT, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_DEALER_REST_MARGIN, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_DEALER_REST_MARGIN_AMOUNT, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_DISCOUNT_TYPE, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_CAR_MODEL_COMMENT, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_PREMIUM_COMMENT, manageProtocol);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_DATA, viewProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT, manageProtocol);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_VERSION_LIST, omniProtocolCarModelVersionList);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_DATA, viewProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT, manageProtocol);

		aSecurityActionMap.put(BCnProtocolSecurityAction.ADD_PROTOCOL_CAR_MODEL, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.ADD_PROTOCOL_CAR_MODEL_LIST, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL, viewProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_CAR_MODEL, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_CAR_MODEL, manageProtocol);
		aSecurityActionMap.put(BCnProtocolSecurityAction.REMOVE_PROTOCOL_CAR_MODEL, manageProtocol);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_DEALER_ACCESS_DATA, viewProtocolDealerAccessData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_DEALER_ACCESS_DATA, manageProtocolDealerAccessData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_LEASER_DATA, viewProtocolLeaserData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_LEASER_DATA, manageProtocolLeaserData);
		aSecurityActionMap.put(BCnProtocolSecurityAction.ADD_PROTOCOL_LEASER, manageProtocolLeaserData);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_HISTORY_LIST, viewProtocolHistory);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_HISTORY_LIST, viewProtocolHistory);

		boolean manageProtocolInconsistencies = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) && aIsProtocolManagementSupported
				&& !aUserRole.isFinancialApprovalUserRole();

		aSecurityActionMap.put(
				BCnProtocolSecurityAction.FIX_OVERLAPPING_PROTOCOLS,
				manageProtocolInconsistencies);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.GENERATE_PROTOCOL_CAR_MODEL_OVERLAPPING_REPORT,
				manageProtocolInconsistencies);
		aSecurityActionMap.put(BCnProtocolSecurityAction.BULK_SCHEDULE_EXTERNAL_SYSTEM_PROTOCOL_DATA_EXPORT, manageProtocolInconsistencies);

		boolean viewProtocolRequestSolicitationList =
				manageProtocolRequestSolicitation || (BCnUserRole.WS_C1ST_CONSULT_SOLICITATION.equals(aUserRole) && aIsProtocolManagementSupported);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_SOLICITATION_LIST, viewProtocolRequestSolicitationList);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_REQUEST_SOLICITATION, manageProtocolRequestSolicitation);

		boolean createProtocolSolicitation =
				viewProtocol && BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isReadOnlyUserRole()
						&& BCsCommonConsts.IS_C1ST_SOLICITATION_CREATION_ENABLED;

		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_SOLICITATION, createProtocolSolicitation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_CAR_POOL, createProtocolSolicitation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_CAR_POOL_CAR_COUNT, createProtocolSolicitation);
		aSecurityActionMap.put(
				BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_REQUESTED_CAR_MODEL_CAR_COUNT,
				createProtocolSolicitation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_REQUESTED_CAR_MODEL_DISCOUNT, createProtocolSolicitation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_SOLICITATION_REQUESTED_CAR_MODEL_COMMENT, createProtocolSolicitation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.APPLY_PROTOCOL_SOLICITATION_SELECTION, createProtocolSolicitation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.APPLY_PROTOCOL_SOLICITATION_CAR_POOL, createProtocolSolicitation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.APPLY_PROTOCOL_SOLICITATION_CAR_MODEL_DATA, createProtocolSolicitation);
		aSecurityActionMap.put(BCnProtocolSecurityAction.SUBMIT_PROTOCOL_SOLICITATION, createProtocolSolicitation);

		boolean viewProtocolRequest = viewProtocol
				&& !BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup())
				&& !BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup())
				&& !BCnUserRole.NATIONAL_MARKETING.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
				&& (!aUserRole.isFinancialApprovalUserRole() || BCnUserRole.NATIONAL_FA_POA.equals(aUserRole));
		boolean manageProtocolRequestState = viewProtocolRequest && (manageProtocol || BCnUserRole.NATIONAL_FA_POA.equals(aUserRole));
		boolean manageProtocolRequest = viewProtocolRequest && manageProtocol;
		boolean manageProtocolRequestAnomalies = manageProtocolRequest
				&& (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) || BCnUserRole.NATIONAL_POA.equals(aUserRole));
		boolean viewProtocolRequestOverview = viewProtocolRequest && !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_LIST, viewProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXPORT_PROTOCOL_REQUEST_LIST, viewProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_OVERVIEW, viewProtocolRequestOverview);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_RESPONSIBILITY_OVERVIEW, viewProtocolRequestOverview);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_REQUEST, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_CANCELLATION_REQUEST, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DELETE_PROTOCOL_REQUEST, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_DATA, viewProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_VALID_SINCE, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_STATE, manageProtocolRequestState);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_RESPONSIBLE_USER_GROUP, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_FINANCING_TYPE, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_ASSIGNMENT, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.ADOPT_PROTOCOL_REQUEST_SOLICITATION_SCORING, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_SOLICITATION_CAR_POOL_TOTAL_COUNT, manageProtocolRequest);

		aSecurityActionMap.put(BCnProtocolSecurityAction.INITIALIZE_PROTOCOL_REQUEST, manageProtocolRequest);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_PROTOCOL_DATA, viewProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_PROTOCOL_DATA, manageProtocolRequest);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_LIST, viewProtocolRequest);

		aSecurityActionMap.put(BCnProtocolSecurityAction.BULK_APPROVAL_PROTOCOL_REQUEST_CAR_MODEL, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.BULK_REJECTION_PROTOCOL_REQUEST_CAR_MODEL, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_DATA, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_VALID_SINCE, manageProtocolRequestAnomalies);
		aSecurityActionMap.put(BCnProtocolSecurityAction.SWITCH_PROTOCOL_REQUEST_CAR_MODEL_STATE, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_DATA, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_DATA, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.ADD_PROTOCOL_REQUEST_CAR_MODEL, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.ADD_PROTOCOL_REQUEST_CAR_MODEL_LIST, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL, viewProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROTOCOL_REQUEST_CAR_MODEL, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.REPLACE_PROTOCOL_REQUEST_CAR_MODEL, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROTOCOL_REQUEST_CAR_MODEL, manageProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.RESET_PROTOCOL_REQUEST_CAR_MODEL, manageProtocolRequest);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_SOLICITATION_DATA, viewProtocolRequest);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DOWNLOAD_PROTOCOL_REQUEST_SOLICITATION_DOCUMENT, viewProtocolRequest);

		boolean viewProfitabilityStudy = viewProtocol
				&& !BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup())
				&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole);
		boolean manageProfitabilityStudy = viewProfitabilityStudy && manageProtocol;

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_DATA, viewProfitabilityStudy);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_PROFITABILITY_STUDY, manageProfitabilityStudy);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_MANUAL_PROFITABILITY_STUDY, manageProfitabilityStudy);
		aSecurityActionMap.put(BCnProtocolSecurityAction.CREATE_AUTOMATIC_PROFITABILITY_STUDY, false);
		aSecurityActionMap.put(BCnProtocolSecurityAction.SCHEDULE_PROFITABILITY_STUDY_DATA_UPDATE, manageProfitabilityStudy);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_EXTERNAL_PROFITABILITY_STUDY, viewProfitabilityStudy);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_MESSAGE_LIST, viewProfitabilityStudy);
		aSecurityActionMap.put(BCnProtocolSecurityAction.DOWNLOAD_PROFITABILITY_STUDY_DEAL_SHEET, viewProfitabilityStudy);

		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_CAR_MODEL_PROFITABILITY_STUDY_DATA, viewProfitabilityStudy);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROTOCOL_REQUEST_CAR_MODEL_PROFITABILITY_STUDY_DATA, viewProfitabilityStudy);

		boolean externalProfitabilityStudyDataManagement =
				(BCnUserRole.SUPERVISOR.equals(aUserRole)
						|| BCnUserRole.WS_CONTRIB_RENTABILITY.equals(aUserRole)
						|| BCnUserRole.WS_CONTRIB_PROTOCOL_INFO.equals(aUserRole)
						|| BCnUserRole.WS_CONTRIB_COMMERCIAL.equals(aUserRole))
						&& aIsProtocolManagementSupported;

		aSecurityActionMap.put(BCnProtocolSecurityAction.MODIFY_PROFITABILITY_STUDY, externalProfitabilityStudyDataManagement);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_PROTOCOL_DATA, externalProfitabilityStudyDataManagement);
		aSecurityActionMap.put(BCnProtocolSecurityAction.VIEW_PROFITABILITY_STUDY_CAR_MODEL_DATA, externalProfitabilityStudyDataManagement);

	}

	private void initializeContactSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsProtocolManagementSupported,
			boolean aIsC1stCustomerManagementSupported) {

		boolean viewContact =
				(BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup())
						|| BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup())
						|| BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup()))
						&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
						&& !aUserRole.isPaymentTermUserRole()
						&& aIsProtocolManagementSupported
						&& !aIsC1stCustomerManagementSupported;
		boolean manageContact =
				viewContact && !BCnUserRole.INTERNATIONAL_MARKETING.equals(aUserRole) && !BCnUserRole.NATIONAL_MARKETING.equals(
						aUserRole) && !aUserRole.isReadOnlyUserRole();

		boolean deleteClosedContact = manageContact && (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				|| BCnUserRole.NATIONAL_POA.equals(aUserRole) || BCnUserRole.INTERNATIONAL_POA.equals(aUserRole));

		aSecurityActionMap.put(BCnContactSecurityAction.VIEW_CONTACT_LIST, viewContact);
		aSecurityActionMap.put(BCnContactSecurityAction.EXPORT_CONTACT_LIST, viewContact);
		aSecurityActionMap.put(BCnContactSecurityAction.VIEW_CONTACT, viewContact);
		aSecurityActionMap.put(BCnContactSecurityAction.CREATE_CONTACT, manageContact);
		aSecurityActionMap.put(BCnContactSecurityAction.MODIFY_CONTACT, manageContact);
		aSecurityActionMap.put(BCnContactSecurityAction.DELETE_CONTACT, manageContact);
		aSecurityActionMap.put(BCnContactSecurityAction.DELETE_CLOSED_CONTACT, deleteClosedContact);
		aSecurityActionMap.put(BCnContactSecurityAction.VIEW_CONTACT_PERSON, manageContact);
		aSecurityActionMap.put(BCnContactSecurityAction.CREATE_CONTACT_PERSON, manageContact);
		aSecurityActionMap.put(BCnContactSecurityAction.MODIFY_CONTACT_PERSON, manageContact);

		aSecurityActionMap.put(BCnContactSecurityAction.DOWNLOAD_CONTACT_DOCUMENT, viewContact);
	}

	private void initializeSalesSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsProtocolManagementSupported) {
		boolean viewSalesData =
				(BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup())
						|| (BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup()) && !BCnUserRole.NATIONAL_F2M_LEASER.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)) && !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(
						aUserRole))
						&& !aUserRole.isFinancialApprovalUserRole()
						&& !aUserRole.isPaymentTermUserRole()
						&& aIsProtocolManagementSupported;

		aSecurityActionMap.put(BCnSalesSecurityAction.UPDATE_SALES, viewSalesData);

		aSecurityActionMap.put(BCnSalesSecurityAction.VIEW_SALES_ANALYSIS_LIST, viewSalesData);
		aSecurityActionMap.put(BCnSalesSecurityAction.EXPORT_SALES_ANALYSIS_LIST, viewSalesData);
		aSecurityActionMap.put(BCnSalesSecurityAction.UPDATE_SELECTED_SALES_DATA, viewSalesData);
		aSecurityActionMap.put(BCnSalesSecurityAction.VIEW_SALES, viewSalesData);
	}

	private void initializeAdminActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsProtocolManagementSupported,
			boolean aIsFinancialApprovalSupported) {

		boolean viewUserData = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				|| (BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole())
				|| (BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup())
				&& !BCnUserRole.NATIONAL_F2M_LEASER.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
				&& !aUserRole.isFinancialApprovalUserRole())
				&& !aUserRole.isPaymentTermUserRole();
		boolean manageUserData =
				viewUserData
						&& !aUserRole.isReadOnlyUserRole()
						&& (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) || BCnUserRole.NATIONAL_POA.equals(aUserRole)
						|| BCnUserRole.INTERNATIONAL_POA.equals(aUserRole));

		boolean viewFinancialData = (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				|| (BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole())
				|| BCnUserRole.NATIONAL_POA.equals(aUserRole)
				|| BCnUserRole.NATIONAL_FA_POA.equals(aUserRole))
				&& !BCnUserRole.INTERNATIONAL_MARKETING.equals(aUserRole)
				&& aIsFinancialApprovalSupported;
		boolean manageFinancialData =
				viewFinancialData && (BCnUserRole.SUPERVISOR_FA.equals(aUserRole) || BCnUserRole.SUPERVISOR_CONFIDENTIAL.equals(aUserRole));

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_USER_LIST, viewUserData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_USER_LIST, viewUserData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_USER, viewUserData || viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_USER, manageUserData);

		boolean viewKamDistrictData = viewUserData && aIsProtocolManagementSupported;
		boolean manageKamDistrictData = manageUserData && aIsProtocolManagementSupported;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_KAM_DISTRICT_LIST, viewKamDistrictData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_KAM_DISTRICT_LIST, viewKamDistrictData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_KAM_DISTRICT, viewKamDistrictData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_KAM_DISTRICT, manageKamDistrictData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_KAM_DISTRICT, manageKamDistrictData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_KAM_DISTRICT, manageKamDistrictData);

		boolean viewSalesAreaData = (viewUserData || BCnUserRole.NATIONAL_F2M_LEASER.equals(aUserRole)) && aIsProtocolManagementSupported;
		boolean manageSalesAreaData = manageUserData && aIsProtocolManagementSupported;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_SALES_AREA_LIST, viewSalesAreaData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_SALES_AREA_LIST, viewSalesAreaData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_SALES_AREA, viewSalesAreaData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_SALES_AREA, manageSalesAreaData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_SALES_AREA, manageSalesAreaData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_SALES_AREA, manageSalesAreaData);

		boolean viewAdminData = viewUserData && !aUserRole.isFinancialApprovalUserRole() && aIsProtocolManagementSupported;
		boolean manageAdminData = manageUserData && !aUserRole.isFinancialApprovalUserRole() && aIsProtocolManagementSupported;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_BENEFIT_LIST, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_BENEFIT_LIST, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_BENEFIT, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_BENEFIT, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_BENEFIT, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_BENEFIT, manageAdminData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST_LIST, false); //viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CUSTOMER_INTEREST_LIST, false); //viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST, false); //viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CUSTOMER_INTEREST, false); //manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CUSTOMER_INTEREST, false); //manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CUSTOMER_INTEREST, false); //manageAdminData);

		boolean viewCustomerBranchData = viewUserData && aIsProtocolManagementSupported;
		boolean manageCustomerBranchData = manageUserData && aIsProtocolManagementSupported;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_BRANCH_LIST, viewCustomerBranchData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CUSTOMER_BRANCH_LIST, viewCustomerBranchData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_BRANCH, viewCustomerBranchData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CUSTOMER_BRANCH, manageCustomerBranchData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CUSTOMER_BRANCH, manageCustomerBranchData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CUSTOMER_BRANCH, manageCustomerBranchData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_ORIGIN_LIST, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CUSTOMER_ORIGIN_LIST, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_ORIGIN, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CUSTOMER_ORIGIN, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CUSTOMER_ORIGIN, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CUSTOMER_ORIGIN, manageAdminData);

		boolean viewPaymentTermData = viewAdminData && BCsCommonConsts.IS_PAYMENT_TERM_ENABLED;
		boolean managePaymentTermData = manageAdminData && viewPaymentTermData;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME_LIST, viewPaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_PAYMENT_TERM_LEAD_TIME_LIST, viewPaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME, viewPaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_PAYMENT_TERM_LEAD_TIME, managePaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_PAYMENT_TERM_LEAD_TIME, managePaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_PAYMENT_TERM_LEAD_TIME, managePaymentTermData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME_TYPE_LIST, viewPaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_PAYMENT_TERM_LEAD_TIME_TYPE_LIST, viewPaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME_TYPE, viewPaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_PAYMENT_TERM_LEAD_TIME_TYPE, managePaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_PAYMENT_TERM_LEAD_TIME_TYPE, managePaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_PAYMENT_TERM_LEAD_TIME_TYPE, managePaymentTermData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_PAYMENT_TERM_APPROVAL_TYPE_DETAIL, viewPaymentTermData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_PAYMENT_TERM_APPROVAL_TYPE, managePaymentTermData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_SEGMENT_CONFIGURATION_LIST, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_SEGMENT_CONFIGURATION, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_SEGMENT_CONFIGURATION, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_SEGMENT_CONFIGURATION, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.COPY_CAR_SEGMENT_CONFIGURATION, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_SEGMENT, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_SEGMENT, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_SEGMENT, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_SEGMENT, manageAdminData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_BRAND_CONFIGURATION_LIST, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_BRAND_CONFIGURATION, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_BRAND_CONFIGURATION, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_BRAND_CONFIGURATION, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.COPY_CAR_BRAND_CONFIGURATION, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_BRAND, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_BRAND, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_BRAND, manageAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_BRAND, manageAdminData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_EXTERNAL_CAR_BRAND_DATA, viewAdminData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_EXTERNAL_CAR_BRAND_DATA, manageAdminData);

		boolean viewCarModelData =
				(BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
						|| (BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole())
						|| (BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup())
						&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
						&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole))
						&& !aUserRole.isFinancialApprovalUserRole()
						&& !aUserRole.isPaymentTermUserRole())
						&& aIsProtocolManagementSupported;
		boolean manageCarModelData =
				viewCarModelData
						&& !aUserRole.isReadOnlyUserRole()
						&& !aUserRole.isFinancialApprovalUserRole()
						&& (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) || BCnUserRole.INTERNATIONAL_POA.equals(aUserRole)
						|| BCnUserRole.NATIONAL_POA.equals(aUserRole));

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_SET_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CAR_MODEL_SET_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_SET, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_MODEL_SET, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_MODEL_SET, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_MODEL_SET, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.PUBLISH_CAR_MODEL_SET, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CAR_MODEL_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_MODEL, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_MODEL, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_MODEL, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_VERSION_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CAR_MODEL_VERSION_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_DEFAULT_CAR_MODEL_VERSION, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.GENERATE_AFFECTED_CAR_MODEL_VERSION_CODES_REPORT, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_HISTORY_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CAR_MODEL_HISTORY_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAP_REFERENCE_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CAP_REFERENCE_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAP_REFERENCE, viewCarModelData);

		aSecurityActionMap.put(BCnAdminSecurityAction.GENERATE_USER_LOGIN_STATISTICS_REPORT, false);

		boolean protocolCommercialPolicyBackup = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) && aIsProtocolManagementSupported;

		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_PROTOCOL_COMMERCIAL_POLICY_DATA, protocolCommercialPolicyBackup);
		aSecurityActionMap.put(BCnAdminSecurityAction.IMPORT_PROTOCOL_COMMERCIAL_POLICY_DATA, protocolCommercialPolicyBackup);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_DOCUMENT_TYPE, manageFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_DOCUMENT_TYPE, manageFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_DOCUMENT_TYPE, manageFinancialData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_REQUEST_TYPE, manageFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_REQUEST_TYPE, manageFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_REQUEST_TYPE, manageFinancialData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_USER_LIST, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_USER_LIST, viewFinancialData);

		boolean manageFinancialApprovalEmailNotificationData =
				viewFinancialData && (BCnUserRole.SUPERVISOR_FA.equals(aUserRole) || BCnUserRole.SUPERVISOR_CONFIDENTIAL.equals(aUserRole)
						|| BCnUserRole.NATIONAL_FA_POA.equals(aUserRole));

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION, viewFinancialData);
		aSecurityActionMap.put(
				BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION,
				manageFinancialApprovalEmailNotificationData);
		aSecurityActionMap.put(
				BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION,
				manageFinancialApprovalEmailNotificationData);
		aSecurityActionMap.put(
				BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION,
				manageFinancialApprovalEmailNotificationData);

		boolean viewEmailTemplateConfigurationData = viewFinancialData || viewAdminData;
		boolean manageEmailTemplateConfigurationData =
				viewEmailTemplateConfigurationData && (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.NATIONAL_POA.equals(aUserRole)
						|| BCnUserRole.SUPERVISOR_FA.equals(aUserRole) || BCnUserRole.SUPERVISOR_CONFIDENTIAL.equals(aUserRole)
						|| BCnUserRole.NATIONAL_FA_POA.equals(aUserRole));

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_EMAIL_TEMPLATE_CONFIGURATION_LIST, viewEmailTemplateConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_EMAIL_TEMPLATE_CONFIGURATION_LIST, viewEmailTemplateConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_EMAIL_TEMPLATE_CONFIGURATION, viewEmailTemplateConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_EMAIL_TEMPLATE_CONFIGURATION, manageEmailTemplateConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_EMAIL_TEMPLATE_CONFIGURATION, manageEmailTemplateConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_EMAIL_TEMPLATE_CONFIGURATION, manageEmailTemplateConfigurationData);

		boolean viewEmailNotificationConfigurationData = viewAdminData && BCsCommonConsts.IS_EMAIL_NOTIFICATION_CONFIGURATION_ENABLED;
		boolean manageEmailNotificationConfigurationData = viewEmailNotificationConfigurationData && manageAdminData;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_EMAIL_NOTIFICATION_CONFIGURATION_LIST, viewEmailNotificationConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_EMAIL_NOTIFICATION_CONFIGURATION_LIST, viewEmailNotificationConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_EMAIL_NOTIFICATION_CONFIGURATION, viewEmailNotificationConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_EMAIL_NOTIFICATION_CONFIGURATION, manageEmailNotificationConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_EMAIL_NOTIFICATION_CONFIGURATION, manageEmailNotificationConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_EMAIL_NOTIFICATION_CONFIGURATION, manageEmailNotificationConfigurationData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_TOOLTIP_LIST, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_TOOLTIP_LIST, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_TOOLTIP, viewFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_TOOLTIP, manageFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_TOOLTIP, manageFinancialData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_TOOLTIP, manageFinancialData);

		boolean viewSystemConfigurationData = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup());
		boolean manageSystemConfigurationData = viewSystemConfigurationData && !aUserRole.isReadOnlyUserRole();

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_MARKET_SYSTEM_CONFIGURATION_LIST, viewSystemConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_MARKET_SYSTEM_CONFIGURATION_LIST, viewSystemConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_MARKET_SYSTEM_CONFIGURATION, viewSystemConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_MARKET_SYSTEM_CONFIGURATION_BASE_DATA, viewSystemConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_MARKET_SYSTEM_CONFIGURATION, manageSystemConfigurationData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_MARKET_MANDANT_SYSTEM_CONFIGURATION_LIST, viewSystemConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_MARKET_MANDANT_SYSTEM_CONFIGURATION_LIST, viewSystemConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_MARKET_MANDANT_SYSTEM_CONFIGURATION, viewSystemConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_MARKET_MANDANT_SYSTEM_CONFIGURATION, manageSystemConfigurationData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_EXTERNAL_SYSTEM_CONFIGURATION_LIST, viewSystemConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_EXTERNAL_SYSTEM_CONFIGURATION_LIST, viewSystemConfigurationData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_EXTERNAL_SYSTEM_CONFIGURATION, viewSystemConfigurationData);

		boolean viewCentralAccountData = viewAdminData && BCsCommonConsts.IS_CENTRAL_ACCOUNT_ENABLED;
		boolean manageCentralAccountData = viewCentralAccountData && manageAdminData;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CENTRAL_ACCOUNT_LIST, viewCentralAccountData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CENTRAL_ACCOUNT_LIST, viewCentralAccountData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CENTRAL_ACCOUNT, viewCentralAccountData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CENTRAL_ACCOUNT, manageCentralAccountData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CENTRAL_ACCOUNT, manageCentralAccountData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CENTRAL_ACCOUNT, manageCentralAccountData);
	}

	private void initializeBonusActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsProtocolManagementSupported) {

		boolean viewBonus = (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				|| (BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole())
				|| (BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole()))
				&& !BCnUserRole.NATIONAL_F2M_LEASER.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
				&& !aUserRole.isPaymentTermUserRole()
				&& aIsProtocolManagementSupported;
		boolean manageBonus = viewBonus && !aUserRole.isReadOnlyUserRole()
				&& !BCnUserRole.INTERNATIONAL_MARKETING.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_MARKETING.equals(aUserRole)
				&& !aUserRole.isFinancialApprovalUserRole();

		aSecurityActionMap.put(BCnBonusSecurityAction.VIEW_BONUS_LIST, viewBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.EXPORT_BONUS_LIST, viewBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.VIEW_BONUS, viewBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.CREATE_BONUS, manageBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.DELETE_BONUS, manageBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.VIEW_BONUS_BASE_DATA, viewBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.MODIFY_BONUS_BASE_DATA, manageBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.VIEW_BONUS_CUSTOMER_RECIPIENT_DATA, viewBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.MODIFY_BONUS_CUSTOMER_RECIPIENT_DATA, manageBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.VIEW_BONUS_CONFIGURATION_DATA, viewBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.MODIFY_BONUS_CONFIGURATION_DATA, manageBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.VIEW_BONUS_EXCLUSIONS_DATA, viewBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.MODIFY_BONUS_EXCLUSIONS_DATA, manageBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.VIEW_BONUS_PAYMENT_DATA, viewBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.MODIFY_BONUS_PAYMENT_DATA, manageBonus);

		boolean manageBonusPayment = manageBonus
				&& !BCnUserRole.INTERNATIONAL_BACK_OFFICE.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_BACK_OFFICE.equals(aUserRole);

		aSecurityActionMap.put(BCnBonusSecurityAction.VIEW_BONUS_PAYMENT_LIST, viewBonus);
		aSecurityActionMap.put(BCnBonusSecurityAction.EXPORT_BONUS_PAYMENT_LIST, manageBonusPayment);
		aSecurityActionMap.put(BCnBonusSecurityAction.MARK_BONUS_PAYMENT_AS_PAID, manageBonusPayment);
		aSecurityActionMap.put(BCnBonusSecurityAction.MARK_BONUS_PAYMENT_AS_UNPAID, manageBonusPayment);
		aSecurityActionMap.put(BCnBonusSecurityAction.PREPARE_BONUS_PAYMENT_EXPORT_SELECTION, manageBonusPayment);
		aSecurityActionMap.put(BCnBonusSecurityAction.VIEW_BONUS_PAYMENT_EXPORT_SELECTION_LIST, manageBonusPayment);
		aSecurityActionMap.put(BCnBonusSecurityAction.EXPORT_BONUS_PAYMENT_EXPORT_SELECTION_LIST, manageBonusPayment);
		aSecurityActionMap.put(BCnBonusSecurityAction.GENERATE_BONUS_PAYMENT_EXPORT, manageBonusPayment);
	}

	private void initializeFinanceSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsFinancialApprovalSupported) {

		boolean viewFinancialApproval = (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				|| BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup())
				|| BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup()))
				&& !BCnUserRole.NATIONAL_MARKETING.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
				&& !aUserRole.isPaymentTermUserRole()
				&& aIsFinancialApprovalSupported;

		boolean manageFinancialApproval = viewFinancialApproval
				&& !BCnUserRole.INTERNATIONAL_MARKETING.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_POA.equals(aUserRole)
				&& !(aUserRole.isFinancialApprovalUserRole() && !BCnUserRole.SUPERVISOR_FA.equals(aUserRole)
				&& !BCnUserRole.SUPERVISOR_CONFIDENTIAL.equals(aUserRole) && !BCnUserRole.NATIONAL_FA_POA.equals(aUserRole))
				&& !aUserRole.isReadOnlyUserRole();

		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_LIST, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_LIST, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_OVERVIEW, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.GENERATE_FINANCIAL_APPROVAL_REPORT, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_FOR_CUSTOMER, manageFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL, manageFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL, manageFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_BASE_DATA, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_BASE_DATA, manageFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_STATE, manageFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.DOWNLOAD_FINANCIAL_APPROVAL_DOCUMENT, viewFinancialApproval);

		boolean manageFinancialApprovalAuthorization =
				viewFinancialApproval /*&& aUserRole.isFinancialApprovalUserRole()*/ && !aUserRole.isReadOnlyUserRole();

		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_LIST, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_AUTHORIZATION_LIST, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION, manageFinancialApprovalAuthorization);

		aSecurityActionMap.put(
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST_SUMMARY_LIST,
				viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST_LIST, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_REQUEST, viewFinancialApproval);

		boolean manageFinancialApprovalRequest =
				viewFinancialApproval /*&& aUserRole.isFinancialApprovalUserRole()*/ && !aUserRole.isReadOnlyUserRole();

		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST_LIST, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_REQUEST_LIST, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST, viewFinancialApproval);
		aSecurityActionMap.put(BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_REQUEST, manageFinancialApprovalRequest);
		aSecurityActionMap.put(BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_REQUEST_MESSAGE, manageFinancialApprovalRequest);
		aSecurityActionMap.put(BCnFinanceSecurityAction.DOWNLOAD_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT, viewFinancialApproval);

		boolean viewFinancialApprovalAdministration = (BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				|| BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup())
				|| BCnUserRoleGroup.NATIONAL.equals(aUserRole.getUserRoleGroup()))
				&& !BCnUserRole.INTERNATIONAL_MARKETING.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_MARKETING.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER.equals(aUserRole)
				&& !BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(aUserRole)
				&& !(aUserRole.isFinancialApprovalUserRole() && BCnUserRoleGroup.INTERNATIONAL.equals(aUserRole.getUserRoleGroup()))
				&& !aUserRole.isPaymentTermUserRole()
				&& aIsFinancialApprovalSupported;

		boolean manageFinancialApprovalType = viewFinancialApprovalAdministration
				&& (BCnUserRole.SUPERVISOR_FA.equals(aUserRole) || BCnUserRole.SUPERVISOR_CONFIDENTIAL.equals(aUserRole)
				|| BCnUserRole.NATIONAL_FA_POA.equals(aUserRole));

		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_LIST, viewFinancialApprovalAdministration);
		aSecurityActionMap.put(BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_TYPE_LIST, viewFinancialApprovalAdministration);
		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE, viewFinancialApprovalAdministration);
		aSecurityActionMap.put(BCnFinanceSecurityAction.CREATE_INTERNATIONAL_FINANCIAL_APPROVAL_TYPE, manageFinancialApprovalType);
		aSecurityActionMap.put(BCnFinanceSecurityAction.CREATE_NATIONAL_FINANCIAL_APPROVAL_TYPE, manageFinancialApprovalType);
		aSecurityActionMap.put(BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_TYPE, manageFinancialApprovalType);
		aSecurityActionMap.put(BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL_TYPE, manageFinancialApprovalType);

		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_LIST, viewFinancialApprovalAdministration);
		aSecurityActionMap.put(BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_LIST, viewFinancialApprovalAdministration);
		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION, viewFinancialApprovalAdministration);
		aSecurityActionMap.put(BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION, manageFinancialApprovalType);
		aSecurityActionMap.put(BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION, manageFinancialApprovalType);
		aSecurityActionMap.put(BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION, manageFinancialApprovalType);

		aSecurityActionMap.put(
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_LIST,
				viewFinancialApprovalAdministration);
		aSecurityActionMap.put(
				BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_LIST,
				viewFinancialApprovalAdministration);

		boolean manageFinancialApprovalAuthorizationRule = viewFinancialApprovalAdministration
				&& (BCnUserRole.SUPERVISOR_FA.equals(aUserRole) || BCnUserRole.SUPERVISOR_CONFIDENTIAL.equals(aUserRole));

		aSecurityActionMap.put(
				BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_LIST,
				viewFinancialApprovalAdministration);
		aSecurityActionMap.put(
				BCnFinanceSecurityAction.EXPORT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_LIST,
				viewFinancialApprovalAdministration);
		aSecurityActionMap.put(BCnFinanceSecurityAction.VIEW_FINANCIAL_APPROVAL_AUTHORIZATION_RULE, viewFinancialApprovalAdministration);
		aSecurityActionMap.put(BCnFinanceSecurityAction.CREATE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE, manageFinancialApprovalAuthorizationRule);
		aSecurityActionMap.put(BCnFinanceSecurityAction.MODIFY_FINANCIAL_APPROVAL_AUTHORIZATION_RULE, manageFinancialApprovalAuthorizationRule);
		aSecurityActionMap.put(BCnFinanceSecurityAction.DELETE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE, manageFinancialApprovalAuthorizationRule);
	}

	private void initializeSystemSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsConsentToPersonalDataProcessingGiven) {

		boolean viewSecurityActions =
				BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) && BCsCommonConsts.IS_SECURITY_ACTION_LIST_ENABLED;

		aSecurityActionMap.put(BCnSystemSecurityAction.CHANGE_USER_LANGUAGE, true);
		aSecurityActionMap.put(BCnSystemSecurityAction.GENERATE_KAM_SALES_AREA_REPORT, false);

		aSecurityActionMap.put(BCnSystemSecurityAction.VIEW_SECURITY_ACTION_LIST, viewSecurityActions);
		aSecurityActionMap.put(BCnSystemSecurityAction.EXPORT_SECURITY_ACTION_LIST, viewSecurityActions);
	}

	private void initializeExternalSystemSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsProtocolManagementSupported, boolean aIsFinancialApprovalSupported) {

		boolean runJob = BCnUserRole.SUPERVISOR.equals(aUserRole);
		boolean scheduleExport = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				&& !aUserRole.isFinancialApprovalUserRole()
				&& aIsProtocolManagementSupported;
		/* HPTASK simon.kohout 13.10.2022 13:20  */
		boolean c1stExport = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				&& !aUserRole.isFinancialApprovalUserRole()
				&& aIsProtocolManagementSupported;
		boolean viewExportLog = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				&& !aUserRole.isFinancialApprovalUserRole()
				&& aIsProtocolManagementSupported;
		boolean scheduleFadExport = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				&& !aUserRole.isFinancialApprovalUserRole()
				&& aIsFinancialApprovalSupported;
		boolean fadDataImport = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup())
				&& !aUserRole.isFinancialApprovalUserRole()
				&& aIsFinancialApprovalSupported
				&& BCsCommonConsts.IS_EXTERNAL_FAD_IMPORT_ENABLED;

		aSecurityActionMap.put(BCnSystemSecurityAction.CLEAN_DATABASE, runJob);
		aSecurityActionMap.put(BCnSystemSecurityAction.CLEAN_HISTORY_DATA, runJob);
		aSecurityActionMap.put(BCnCustomerSecurityAction.UPDATE_CUSTOMERS, runJob);
		aSecurityActionMap.put(BCnDealerSecurityAction.UPDATE_DEALERS, runJob);
		aSecurityActionMap.put(BCnProtocolSecurityAction.UPDATE_PROTOCOL_BASE_CONDITIONS, runJob);
		aSecurityActionMap.put(BCnProtocolSecurityAction.EXECUTE_PROTOCOL_MASS_OPERATIONS, runJob);
		aSecurityActionMap.put(BCnProtocolSecurityAction.UPDATE_PROTOCOL_MASS_OPERATIONS, runJob);
		aSecurityActionMap.put(BCnProtocolSecurityAction.UPDATE_SCORING_GROUPS, runJob);
		aSecurityActionMap.put(BCnProtocolSecurityAction.FIX_INVALID_PROTOCOL_CAR_MODELS, runJob);
		aSecurityActionMap.put(BCnBonusSecurityAction.UPDATE_BONUSES, runJob);
		aSecurityActionMap.put(BCnSalesSecurityAction.UPDATE_SALES, runJob);
		aSecurityActionMap.put(BCnProtocolSecurityAction.UPDATE_PROTOCOL_SOLICITATION_ANALYSIS_DATA, runJob);
		aSecurityActionMap.put(BCnCustomerSecurityAction.COPY_CUSTOMER_PROFILES_FOR_NEW_YEAR, runJob);
		aSecurityActionMap.put(BCnFinanceSecurityAction.UPDATE_FINANCIAL_APPROVAL_AUTHORIZATIONS, runJob);
		aSecurityActionMap.put(BCnSystemSecurityAction.TASK_UPDATE, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.SCHEDULE_EXTERNAL_SYSTEM_DATA_EXPORT, scheduleExport);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.SCHEDULE_EXTERNAL_FAD_INIT_DATA_EXPORT, scheduleFadExport);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_C1ST_INIT_DATA, c1stExport);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.VIEW_EXTERNAL_SYSTEM_LOG_LIST, viewExportLog);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_SYSTEM_LOG_LIST, viewExportLog);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.DOWNLOAD_EXTERNAL_SYSTEM_LOG_DOCUMENT, viewExportLog);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_IFDB_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_FT_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_FAD_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_FAD_DATA, fadDataImport);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_C1ST_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.UPDATE_EXTERNAL_ARCAD_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ARCAD_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_GEOS_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_FPC_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_CRONOS_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ISIS_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_RECLID_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.EXPORT_EXTERNAL_DIALOG_DATA, runJob);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.SCHEDULE_EXTERNAL_IFDB_INIT_DATA_EXPORT, runJob);

		aSecurityActionMap.put(BCnFinanceSecurityAction.NOTIFY_FINANCIAL_APPROVAL_PENDING_AUTHORIZATIONS, runJob);
	}

	private void initializeQuartzSecurityActions(Map<BCiSecurityAction, Boolean> aSecurityActionMap, BCnUserRole aUserRole) {

		boolean manageQuartzJob = BCnUserRoleGroup.ADMIN.equals(aUserRole.getUserRoleGroup()) && !aUserRole.isFinancialApprovalUserRole();

		aSecurityActionMap.put(BCnQuartzSecurityAction.VIEW_QUARTZ_JOB_LIST, manageQuartzJob);
		aSecurityActionMap.put(BCnQuartzSecurityAction.VIEW_QUARTZ_JOB, manageQuartzJob);
		aSecurityActionMap.put(BCnQuartzSecurityAction.MODIFY_QUARTZ_JOB, manageQuartzJob);
		aSecurityActionMap.put(BCnQuartzSecurityAction.EXECUTE_QUARTZ_JOB, manageQuartzJob);

	}

	private static final long serialVersionUID = 1L;

}
