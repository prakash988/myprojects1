package com.bcpraha.prj.psafs.bl.core.system;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.admin.BCnAdminSecurityAction;
import com.bcpraha.prj.psafs.bl.core.car.BCnCarSecurityAction;
import com.bcpraha.prj.psafs.bl.core.contact.BCnContactSecurityAction;
import com.bcpraha.prj.psafs.bl.core.customer.BCnCustomerSecurityAction;
import com.bcpraha.prj.psafs.bl.core.customer.BCnCustomerSelectionSecurityAction;
import com.bcpraha.prj.psafs.bl.core.dealer.BCnDealerSecurityAction;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemSecurityAction;
import com.bcpraha.prj.psafs.bl.core.news.BCnNewsSecurityAction;
import com.bcpraha.prj.psafs.bl.core.task.BCnTaskSecurityAction;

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
	 */
	public BCcSecurityManager(
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			boolean aIsConsentToPersonalDataProcessingGiven) {
		super();

		initializeSecurityActions(aUserRole, aMandant, aIsConsentToPersonalDataProcessingGiven);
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
	 */
	private void initializeSecurityActions(
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			boolean aIsConsentToPersonalDataProcessingGiven) {

		securityActionMap = new HashMap<>();

		boolean citroenB2bSmallFleet = (aUserRole.equals(BCnUserRole.HEAD_OF_B2B_SMALL_FLEET) || aUserRole.equals(BCnUserRole.B2B_SMALL_FLEET))
				&& (BCnMandant.CITROEN.equals(aMandant) || BCnMandant.DS.equals(aMandant));

		// ----DEALER----

		boolean viewDealer = aIsConsentToPersonalDataProcessingGiven && !aUserRole.isDealerUserRole() && !aUserRole.isCustomerUserRole();
		boolean exportDealerList = viewDealer;
		boolean manageDealer = viewDealer && !BCnUserRole.READ_ONLY.equals(aUserRole);
		boolean viewDealerOfOtherMandant = false;

		securityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_LIST, viewDealer);
		securityActionMap.put(BCnDealerSecurityAction.EXPORT_DEALER_LIST, exportDealerList);
		securityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER, viewDealer);
		securityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_INFO, true);

		securityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_OF_OTHER_MANDANT, viewDealerOfOtherMandant);
		securityActionMap.put(BCnDealerSecurityAction.MODIFY_DEALER, manageDealer);

		securityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_CARE_DATA, viewDealer);
		securityActionMap.put(BCnDealerSecurityAction.MODIFY_DEALER_CARE_DATA, manageDealer);

		// ----DEALER PERSON----

		boolean viewDealerPerson = viewDealer;
		boolean exportDealerPersonList = viewDealerPerson;
		boolean manageDealerPerson = viewDealerPerson && manageDealer;

		securityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_PERSON_LIST, viewDealerPerson);
		securityActionMap.put(BCnDealerSecurityAction.EXPORT_DEALER_PERSON_LIST, exportDealerPersonList);
		securityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_PERSON, viewDealerPerson);
		securityActionMap.put(BCnDealerSecurityAction.MODIFY_DEALER_PERSON, manageDealerPerson);

		// ----DEALER DOCUMENT ----

		boolean viewDealerDocument = viewDealer;
		boolean exportDealerDocumentList = viewDealerDocument;
		boolean manageDealerDocument = viewDealerDocument && manageDealer;

		securityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_DOCUMENT_LIST, viewDealerDocument);
		securityActionMap.put(BCnDealerSecurityAction.EXPORT_DEALER_DOCUMENT_LIST, exportDealerDocumentList);
		securityActionMap.put(BCnDealerSecurityAction.VIEW_DEALER_DOCUMENT, viewDealerDocument);
		securityActionMap.put(BCnDealerSecurityAction.CREATE_DEALER_DOCUMENT, manageDealerDocument);
		securityActionMap.put(BCnDealerSecurityAction.MODIFY_DEALER_DOCUMENT, manageDealerDocument);
		securityActionMap.put(BCnDealerSecurityAction.DELETE_DEALER_DOCUMENT, manageDealerDocument);

		// ----CAR----

		boolean viewCarBonusApplicationOverview = aIsConsentToPersonalDataProcessingGiven && !aUserRole.isCustomerUserRole() && !(aUserRole.isDealerUserRole() && !BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED);
		boolean viewCarBonusApplicationList = aIsConsentToPersonalDataProcessingGiven && !aUserRole.isCustomerUserRole() && !(aUserRole.isDealerUserRole() && !BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED);
		boolean viewCarBonusApplication = viewCarBonusApplicationList;
		boolean exportCarBonusApplicationList = viewCarBonusApplicationList && !aUserRole.isDealerUserRole();
		boolean createCarBonusApplication =
				viewCarBonusApplication && !aUserRole.equals(BCnUserRole.HEAD_OF_B2B_SMALL_FLEET) && !aUserRole.equals(BCnUserRole.B2B_SMALL_FLEET)
						&& !aUserRole.equals(BCnUserRole.READ_ONLY);
		boolean modifyCarBonusApplication = createCarBonusApplication;
		boolean deleteCarBonusApplication = createCarBonusApplication;

		boolean viewCarBonusApplicationAdvertisingSubsidyList =
				aIsConsentToPersonalDataProcessingGiven && (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
						|| BCnUserRole.BACK_OFFICE.equals(aUserRole));

		securityActionMap.put(BCnCarSecurityAction.VIEW_RETAIL_CAR_OVERVIEW, false);

		securityActionMap.put(BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_OVERVIEW, viewCarBonusApplicationOverview);

		securityActionMap.put(BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_LIST, viewCarBonusApplicationList);
		securityActionMap.put(BCnCarSecurityAction.EXPORT_CAR_BONUS_APPLICATION_LIST, exportCarBonusApplicationList);
		securityActionMap.put(BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION, viewCarBonusApplication);
		securityActionMap.put(BCnCarSecurityAction.CREATE_CAR_BONUS_APPLICATION, createCarBonusApplication);
		securityActionMap.put(BCnCarSecurityAction.MODIFY_CAR_BONUS_APPLICATION, modifyCarBonusApplication);
		securityActionMap.put(BCnCarSecurityAction.DELETE_CAR_BONUS_APPLICATION, deleteCarBonusApplication);
		securityActionMap.put(BCnCarSecurityAction.GENERATE_CAR_BONUS_APPLICATION_REPORT, viewCarBonusApplication);

		securityActionMap.put(
				BCnCarSecurityAction.VIEW_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST,
				viewCarBonusApplicationAdvertisingSubsidyList);
		securityActionMap.put(
				BCnCarSecurityAction.EXPORT_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST,
				viewCarBonusApplicationAdvertisingSubsidyList);

		securityActionMap.put(BCnCarSecurityAction.VIEW_EXTERNAL_CAR_LIST, BCnUserRole.SUPERVISOR.equals(aUserRole));
		securityActionMap.put(BCnCarSecurityAction.EXPORT_EXTERNAL_CAR_LIST, BCnUserRole.SUPERVISOR.equals(aUserRole));

		// ----CUSTOMER----

		boolean viewCustomer = aIsConsentToPersonalDataProcessingGiven && !aUserRole.isCustomerUserRole() && !(aUserRole.isDealerUserRole() && !BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED);
		boolean exportCustomerList = viewCustomer && !aUserRole.isDealerUserRole();
		boolean viewCustomerOfOtherMandant = viewCustomer && !aUserRole.isDealerUserRole();
		boolean manageCustomer = viewCustomer && !aUserRole.equals(BCnUserRole.READ_ONLY) && !(aUserRole.isDealerUserRole()
				&& BCsCommonConsts.IS_DEALER_READONLY_ACCESS);
		boolean createCustomer = manageCustomer;
		boolean linkCustomerWithOtherMandant = viewCustomerOfOtherMandant && manageCustomer
				&& !aUserRole.equals(BCnUserRole.HEAD_OF_MANDANT_DEALERS);
		boolean unlinkCustomerFromOtherMandant = linkCustomerWithOtherMandant;
		boolean copyCustomerToOtherMandant = linkCustomerWithOtherMandant;
		boolean viewCustomerDealerAccessData = viewCustomer && !aUserRole.isDealerUserRole();
		boolean manageCustomerDealerAccessData = viewCustomerDealerAccessData
				&& !BCnUserRole.READ_ONLY.equals(aUserRole);
		boolean viewCustomerSubsidiaryData = viewCustomer;
		boolean manageCustomerSubsidiaryData = viewCustomerSubsidiaryData
				&& (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.BACK_OFFICE.equals(aUserRole) || BCnUserRole.KEY_ACCOUNT_MANAGER.equals(
				aUserRole) || BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(aUserRole));
		boolean viewCustomerUserManagementData = viewCustomer
				&& (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
				|| BCnUserRole.BACK_OFFICE.equals(aUserRole));
		boolean viewCustomerUserData = viewCustomerUserManagementData;
		boolean manageCustomerUserData = viewCustomerUserData;

		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_LIST, viewCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_LIST, exportCustomerList);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER, viewCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_OF_OTHER_MANDANT, viewCustomerOfOtherMandant);
		securityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER, createCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER, manageCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER, manageCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.LINK_CUSTOMER_WITH_OTHER_MANDANT, linkCustomerWithOtherMandant);
		securityActionMap.put(BCnCustomerSecurityAction.UNLINK_CUSTOMER_FROM_OTHER_MANDANT, unlinkCustomerFromOtherMandant);
		securityActionMap.put(BCnCustomerSecurityAction.COPY_AND_LINK_CUSTOMER_WITH_OTHER_MANDANT, copyCustomerToOtherMandant);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_ADDRESS_DATA, viewCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_ADDRESS_DATA, manageCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_CARE_DATA, viewCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_CARE_B2B_DATA, viewCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_CARE_DATA, manageCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PROFILE_DATA, viewCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_PROFILE_DATA, manageCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_INTEREST_DATA, viewCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_INTEREST_DATA, manageCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_DEALER_ACCESS_DATA, viewCustomerDealerAccessData);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_DEALER_ACCESS_DATA, manageCustomerDealerAccessData);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY_DATA, viewCustomerSubsidiaryData);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_SUBSIDIARY_DATA, manageCustomerSubsidiaryData);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_MANAGEMENT_DATA, viewCustomerUserManagementData);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_DATA, viewCustomerUserData);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_USER_DATA, manageCustomerUserData);

		boolean overviewCustomersOfOtherUsers = viewCustomer && !BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aUserRole)
				&& !aUserRole.isDealerUserRole();

		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_OVERVIEW, viewCustomer);
		securityActionMap.put(BCnCustomerSecurityAction.OVERVIEW_CUSTOMERS_OF_OTHER_USERS, overviewCustomersOfOtherUsers);

		// ----CUSTOMER PERSON----

		boolean viewCustomerPerson = viewCustomer;
		boolean manageCustomerPerson = viewCustomerPerson && manageCustomer;
		boolean exportCustomerPersonList = viewCustomerPerson && !aUserRole.isDealerUserRole();
		boolean copyCustomerPersonToOtherMandant = linkCustomerWithOtherMandant && manageCustomerPerson;

		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON_LIST, viewCustomerPerson);
		securityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_PERSON_LIST, exportCustomerPersonList);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON, viewCustomerPerson);
		securityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_PERSON, manageCustomerPerson);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_PERSON, manageCustomerPerson);
		securityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER_PERSON, manageCustomerPerson);
		securityActionMap.put(BCnCustomerSecurityAction.COPY_AND_LINK_CUSTOMER_PERSON_WITH_OTHER_MANDANT, copyCustomerPersonToOtherMandant);

		// ----CUSTOMER DOCUMENT ----

		boolean viewCustomerDocument = viewCustomer;
		boolean manageCustomerDocument = viewCustomerDocument && manageCustomer;
		boolean modifyCustomerDocumentInternality = manageCustomerDocument && !aUserRole.isDealerUserRole();
		boolean exportCustomerDocumentList = viewCustomerDocument && !aUserRole.isDealerUserRole();

		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_DOCUMENT_LIST, viewCustomerDocument);
		securityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_DOCUMENT_LIST, exportCustomerDocumentList);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_DOCUMENT, viewCustomerDocument);
		securityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_DOCUMENT, manageCustomerDocument);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_DOCUMENT, manageCustomerDocument);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_DOCUMENT_INTERNALITY, modifyCustomerDocumentInternality);
		securityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER_DOCUMENT, manageCustomerDocument);

		// ----CUSTOMER USER ----

		boolean viewCustomerUserOverview = aIsConsentToPersonalDataProcessingGiven && BCnUserRole.MAIN_CUSTOMER_USER.equals(aUserRole);
		boolean viewCustomerUser = (viewCustomer && (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
				|| BCnUserRole.BACK_OFFICE.equals(aUserRole)))
				|| BCnUserRole.MAIN_CUSTOMER_USER.equals(aUserRole);

		boolean manageCustomerUser = viewCustomerUser;
		boolean deleteCurrentCustomerUser = aIsConsentToPersonalDataProcessingGiven && aUserRole.isCustomerUserRole();
		boolean exportCustomerUserList = viewCustomerUser;

		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_OVERVIEW, viewCustomerUserOverview);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_LIST, viewCustomerUser);
		securityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_USER_LIST, exportCustomerUserList);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_USER, viewCustomerUser);
		securityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_USER, manageCustomerUser);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_USER, manageCustomerUser);
		securityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER_USER, manageCustomerUser);
		securityActionMap.put(BCnCustomerSecurityAction.DELETE_CURRENT_CUSTOMER_USER, deleteCurrentCustomerUser);
		securityActionMap.put(BCnCustomerSecurityAction.SEND_CUSTOMER_USER_PASSWORD, manageCustomerUser);

		// ----CUSTOMER CONTRACT----

		boolean viewCustomerContract = viewCustomer;
		boolean viewCurrentCustomerContract = aIsConsentToPersonalDataProcessingGiven && aUserRole.isCustomerUserRole();
		boolean manageCustomerContract = viewCustomerContract
				&& (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
				|| BCnUserRole.BACK_OFFICE.equals(aUserRole) || BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(aUserRole)
				|| BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aUserRole) || BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(aUserRole)
				|| BCnUserRole.B2B_SMALL_FLEET.equals(aUserRole) || aUserRole.isDealerUserRole());

		boolean maximalEmployeeCertificateCount = manageCustomerContract && (
				BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole) || BCnUserRole.BACK_OFFICE.equals(aUserRole)
						|| BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(aUserRole) || BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aUserRole));
		boolean createCustomerContract = manageCustomerContract;

		boolean createCustomerContractWithMoreContractPeriods = manageCustomerContract && !aUserRole.isDealerUserRole();
		boolean exportCustomerContractList = viewCustomerContract && !aUserRole.isDealerUserRole();
		boolean generateCustomerContractReport = manageCustomerContract;
		boolean generateCustomerContractBonusReport = viewCustomerContract;
		boolean generateCustomerContractAppendix1Report = false;
		boolean generateCurrentCustomerContractAppendixAReport = viewCurrentCustomerContract;
		boolean generateCustomerContractAppendixAReport = manageCustomerContract;
		boolean generateCustomerContractAppendixBReport = generateCustomerContractReport && !aUserRole.isDealerUserRole();
		boolean generateCustomerContractFleetCertificateReport = viewCustomerContract;
		boolean manageCustomerContractPeriodCarModels = manageCustomerContract
				&& (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
				|| BCnUserRole.BACK_OFFICE.equals(aUserRole) || BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(aUserRole)
				|| BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aUserRole) || BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(aUserRole));
		boolean assignCustomerContractPeriodCarModels = manageCustomerContract
				&& (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
				|| BCnUserRole.BACK_OFFICE.equals(aUserRole) || BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(aUserRole)
				|| BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aUserRole) || BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(aUserRole)
				|| (BCnUserRole.B2B_SMALL_FLEET.equals(aUserRole) && (BCnMandant.CITROEN.equals(aMandant)
				|| BCnMandant.DS.equals(aMandant))));
		boolean removeAssignedCustomerContractPeriodCarModels = assignCustomerContractPeriodCarModels;

		boolean overviewCustomerContractsOfOtherUsers =
				aIsConsentToPersonalDataProcessingGiven && !(BCnMandant.PEUGEOT.equals(aMandant) && BCnUserRole.B2B_SMALL_FLEET.equals(aUserRole))
						&& !BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aUserRole) && !aUserRole.isDealerUserRole() && !aUserRole.isCustomerUserRole();

		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_OVERVIEW, viewCustomerContract);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_LIST, viewCustomerContract);
		securityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_CONTRACT_LIST, exportCustomerContractList);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_DATA, viewCustomerContract);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT, viewCustomerContract);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CURRENT_CUSTOMER_CONTRACT, viewCurrentCustomerContract);
		securityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_CONTRACT, createCustomerContract);
		securityActionMap.put(
				BCnCustomerSecurityAction.CREATE_CUSTOMER_CONTRACT_WITH_MORE_CONTRACT_PERIODS,
				createCustomerContractWithMoreContractPeriods);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_CONTRACT, manageCustomerContract);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_MAXIMAL_EMPLOYEE_CERTIFICATE_COUNT, maximalEmployeeCertificateCount);
		securityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER_CONTRACT, manageCustomerContract);
		securityActionMap.put(BCnCustomerSecurityAction.OVERVIEW_CUSTOMER_CONTRACTS_OF_OTHER_USERS, overviewCustomerContractsOfOtherUsers);
		securityActionMap.put(BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_REPORT, generateCustomerContractReport);
		securityActionMap.put(BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_BONUS_REPORT, generateCustomerContractBonusReport);
		securityActionMap.put(BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_APPENDIX_1_REPORT, generateCustomerContractAppendix1Report);
		securityActionMap.put(BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_APPENDIX_A_REPORT, generateCustomerContractAppendixAReport);
		securityActionMap.put(
				BCnCustomerSecurityAction.GENERATE_CURRENT_CUSTOMER_CONTRACT_APPENDIX_A_REPORT,
				generateCurrentCustomerContractAppendixAReport);
		securityActionMap.put(BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_APPENDIX_B_REPORT, generateCustomerContractAppendixBReport);
		securityActionMap.put(
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_FLEET_CERTIFICATE_REPORT,
				generateCustomerContractFleetCertificateReport);
		securityActionMap.put(BCnCustomerSecurityAction.ADD_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL, manageCustomerContractPeriodCarModels);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL, manageCustomerContractPeriodCarModels);
		securityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL, manageCustomerContractPeriodCarModels);
		securityActionMap.put(
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL_AFFECTED_LCDV_CODES_REPORT,
				manageCustomerContractPeriodCarModels);
		securityActionMap.put(BCnCustomerSecurityAction.ASSIGN_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL, assignCustomerContractPeriodCarModels);
		securityActionMap.put(
				BCnCustomerSecurityAction.REMOVE_ASSIGNED_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL,
				removeAssignedCustomerContractPeriodCarModels);

		// ----CUSTOMER CONTRACT EMPLOYEE CERTIFICATE----

		boolean viewCustomerContractEmployeeCertificate = aIsConsentToPersonalDataProcessingGiven && aUserRole.isCustomerUserRole();

		securityActionMap.put(
				BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST,
				viewCustomerContractEmployeeCertificate);
		securityActionMap.put(
				BCnCustomerSecurityAction.EXPORT_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST,
				viewCustomerContractEmployeeCertificate);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE, viewCustomerContractEmployeeCertificate);
		securityActionMap.put(BCnCustomerSecurityAction.CREATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE, viewCustomerContractEmployeeCertificate);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE, viewCustomerContractEmployeeCertificate);
		securityActionMap.put(BCnCustomerSecurityAction.DELETE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE, viewCustomerContractEmployeeCertificate);
		securityActionMap.put(
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_REPORT,
				viewCustomerContractEmployeeCertificate);

		// ----CUSTOMER PERFORMANCE----

		boolean viewCustomerPerformance =
				aIsConsentToPersonalDataProcessingGiven
						&& !aUserRole.isDealerUserRole() && !aUserRole.isCustomerUserRole()
						&& !BCnUserRole.B2B_SMALL_FLEET.equals(aUserRole);
		boolean modifyCustomerPerformance = viewCustomerPerformance
				&& (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.BACK_OFFICE.equals(aUserRole)
				|| BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(aUserRole) || BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aUserRole));
		boolean generateCustomerPerformanceReport =
				aIsConsentToPersonalDataProcessingGiven && (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.BACK_OFFICE.equals(aUserRole)
						|| BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(aUserRole));

		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PERFORMANCE_OVERVIEW, viewCustomerPerformance);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_PERFORMANCE_LIST, viewCustomerPerformance);
		securityActionMap.put(BCnCustomerSecurityAction.EXPORT_CUSTOMER_PERFORMANCE_LIST, viewCustomerPerformance);
		securityActionMap.put(BCnCustomerSecurityAction.VIEW_CUSTOMER_SALES_TARGET, viewCustomerPerformance);
		securityActionMap.put(BCnCustomerSecurityAction.MODIFY_CUSTOMER_SALES_TARGET, modifyCustomerPerformance);
		securityActionMap.put(BCnCustomerSecurityAction.GENERATE_CUSTOMER_PERFORMANCE_REPORT, generateCustomerPerformanceReport);

		// ----CUSTOMER SELECTION----

		boolean manageCustomerSelection =
				aIsConsentToPersonalDataProcessingGiven && !aUserRole.isDealerUserRole() && !aUserRole.isCustomerUserRole();

		securityActionMap.put(BCnCustomerSelectionSecurityAction.VIEW_CUSTOMER_SELECTION_LIST, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.EXPORT_CUSTOMER_SELECTION_LIST, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.VIEW_CUSTOMER_SELECTION, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.CREATE_CUSTOMER_SELECTION, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.MODIFY_CUSTOMER_SELECTION, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.DELETE_CUSTOMER_SELECTION, manageCustomerSelection);

		securityActionMap.put(BCnCustomerSelectionSecurityAction.VIEW_CUSTOMER_SELECTION_MEMBER_LIST, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.EXPORT_CUSTOMER_SELECTION_MEMBER_LIST, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.ADD_CUSTOMER_SELECTION_MEMBER, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.ADD_CUSTOMER_SELECTION_MEMBERS, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.REMOVE_CUSTOMER_SELECTION_MEMBER, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.REMOVE_CUSTOMER_SELECTION_MEMBERS, manageCustomerSelection);
		securityActionMap.put(BCnCustomerSelectionSecurityAction.REMOVE_ALL_CUSTOMER_SELECTION_MEMBERS, manageCustomerSelection);

		securityActionMap.put(BCnCustomerSelectionSecurityAction.MODIFY_CUSTOMER_INTERESTS, manageCustomerSelection);

		// ----CONTACT----

		boolean overviewContact =
				aIsConsentToPersonalDataProcessingGiven && !citroenB2bSmallFleet && !aUserRole.equals(BCnUserRole.MANAGING_CLERK)
						&& !aUserRole.isCustomerUserRole() && !(aUserRole.isDealerUserRole() && !BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED);
		boolean viewContact = overviewContact;
		boolean viewContactOfOtherMandant = viewContact && !aUserRole.isDealerUserRole();
		boolean exportContactList = viewContact && !aUserRole.isDealerUserRole();
		boolean createContact = viewContact && !aUserRole.equals(BCnUserRole.READ_ONLY) && !(aUserRole.isDealerUserRole()
				&& BCsCommonConsts.IS_DEALER_READONLY_ACCESS);
		boolean modifyContact = createContact;
		boolean deleteContact = createContact;
		boolean deleteClosedContact = deleteContact && (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.BACK_OFFICE.equals(aUserRole));

		boolean viewContactPerson = viewContact;
		boolean createContactPerson = createContact || modifyContact;
		boolean modifyContactPerson = createContact || modifyContact;

		securityActionMap.put(BCnContactSecurityAction.VIEW_CONTACT_OVERVIEW, overviewContact);
		securityActionMap.put(BCnContactSecurityAction.OVERVIEW_CONTACTS_OF_OTHER_USERS, overviewContact);
		securityActionMap.put(BCnContactSecurityAction.VIEW_CONTACT_LIST, viewContact);
		securityActionMap.put(BCnContactSecurityAction.EXPORT_CONTACT_LIST, exportContactList);
		securityActionMap.put(BCnContactSecurityAction.VIEW_CONTACT, viewContact);
		securityActionMap.put(BCnContactSecurityAction.VIEW_CONTACT_OF_OTHER_MANDANT, viewContactOfOtherMandant);
		securityActionMap.put(BCnContactSecurityAction.CREATE_CONTACT, createContact);
		securityActionMap.put(BCnContactSecurityAction.MODIFY_CONTACT, modifyContact);
		securityActionMap.put(BCnContactSecurityAction.DELETE_CONTACT, deleteContact);
		securityActionMap.put(BCnContactSecurityAction.DELETE_CLOSED_CONTACT, deleteClosedContact);
		securityActionMap.put(BCnContactSecurityAction.GENERATE_CONTACT_REPORT, viewContact);
		securityActionMap.put(BCnContactSecurityAction.VIEW_CONTACT_PERSON, viewContactPerson);
		securityActionMap.put(BCnContactSecurityAction.CREATE_CONTACT_PERSON, createContactPerson);
		securityActionMap.put(BCnContactSecurityAction.MODIFY_CONTACT_PERSON, modifyContactPerson);

		boolean linkContactWithOtherMandant = linkCustomerWithOtherMandant
				&& (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(aUserRole)
				|| BCnUserRole.KEY_ACCOUNT_MANAGER.equals(aUserRole)
				|| BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(aUserRole) || BCnUserRole.B2B_SMALL_FLEET.equals(aUserRole)
				|| BCnUserRole.CALL_CENTER.equals(aUserRole));

		securityActionMap.put(BCnContactSecurityAction.LINK_CONTACT_WITH_OTHER_MANDANT, linkContactWithOtherMandant);
		securityActionMap.put(BCnContactSecurityAction.COPY_AND_LINK_CONTACT_DATA_WITH_OTHER_MANDANT, linkContactWithOtherMandant);

		boolean generateContactReports =
				aIsConsentToPersonalDataProcessingGiven && !aUserRole.isDealerUserRole() && !aUserRole.isCustomerUserRole()
						&& !BCnUserRole.B2B_SMALL_FLEET.equals(aUserRole);

		securityActionMap.put(BCnContactSecurityAction.GENERATE_CUSTOMER_CONTACT_LIST_REPORT, generateContactReports);
		securityActionMap.put(BCnContactSecurityAction.GENERATE_CONTACT_FREQUENCY_REPORT, generateContactReports);
		securityActionMap.put(BCnContactSecurityAction.GENERATE_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT, generateContactReports);

		// ----NEWS----

		boolean viewNewsList = aIsConsentToPersonalDataProcessingGiven && !aUserRole.isCustomerUserRole();
		boolean exportNewsList = aIsConsentToPersonalDataProcessingGiven && !aUserRole.isDealerUserRole() && !aUserRole.isCustomerUserRole();
		boolean manageNews =
				aIsConsentToPersonalDataProcessingGiven && (aUserRole.equals(BCnUserRole.SUPERVISOR) || aUserRole.equals(BCnUserRole.MANAGEMENT)
						|| aUserRole.equals(BCnUserRole.BACK_OFFICE) || aUserRole.equals(BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER)
						|| aUserRole.equals(BCnUserRole.HEAD_OF_B2B_SMALL_FLEET));

		securityActionMap.put(BCnNewsSecurityAction.VIEW_NEWS_OVERVIEW, aIsConsentToPersonalDataProcessingGiven);
		securityActionMap.put(BCnNewsSecurityAction.VIEW_NEWS_LIST, viewNewsList);
		securityActionMap.put(BCnNewsSecurityAction.EXPORT_NEWS_LIST, exportNewsList);
		securityActionMap.put(BCnNewsSecurityAction.VIEW_NEWS, manageNews);
		securityActionMap.put(BCnNewsSecurityAction.VIEW_NEWS_DOCUMENT, aIsConsentToPersonalDataProcessingGiven);
		securityActionMap.put(BCnNewsSecurityAction.CREATE_NEWS, manageNews);
		securityActionMap.put(BCnNewsSecurityAction.MODIFY_NEWS, manageNews);
		securityActionMap.put(BCnNewsSecurityAction.DELETE_NEWS, manageNews);

		securityActionMap.put(BCnNewsSecurityAction.VIEW_ALL_NEWS, aUserRole.equals(BCnUserRole.SUPERVISOR));

		// ----TASK----

		securityActionMap.put(BCnTaskSecurityAction.VIEW_TASK_OVERVIEW, false);
		securityActionMap.put(BCnTaskSecurityAction.VIEW_TASK_LIST, false);
		securityActionMap.put(BCnTaskSecurityAction.EXPORT_TASK_LIST, false);
		securityActionMap.put(BCnTaskSecurityAction.VIEW_TASK, false);
		securityActionMap.put(BCnTaskSecurityAction.CREATE_TASK, false);
		securityActionMap.put(BCnTaskSecurityAction.MODIFY_TASK, false);
		securityActionMap.put(BCnTaskSecurityAction.DELETE_TASK, false);
		securityActionMap.put(BCnTaskSecurityAction.OVERVIEW_TASKS_OF_OTHER_USERS, false);

		// ----ADMIN----

		boolean manageUser = BCnUserRole.SUPERVISOR.equals(aUserRole)
				|| (BCnUserRole.BACK_OFFICE.equals(aUserRole) && (BCnMandant.CITROEN.equals(aMandant) || BCnMandant.DS.equals(aMandant)));
		boolean mergeUsers = BCnUserRole.SUPERVISOR.equals(aUserRole);

		boolean manageCustomerInterest = BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
				|| BCnUserRole.BACK_OFFICE.equals(aUserRole);
		boolean exportCustomerInterestList = manageCustomerInterest && !aUserRole.isDealerUserRole();

		boolean manageCarModelSet = BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
				|| BCnUserRole.BACK_OFFICE.equals(aUserRole);

		boolean manageCarModel = BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
				|| BCnUserRole.BACK_OFFICE.equals(aUserRole);

		boolean runImport = BCnUserRole.SUPERVISOR.equals(aUserRole);
		boolean runBkoExport = BCnMandant.PEUGEOT.equals(aMandant)
				&& (BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.MANAGEMENT.equals(aUserRole)
				|| BCnUserRole.BACK_OFFICE.equals(aUserRole));

		boolean viewEssorExportLog = BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.BACK_OFFICE.equals(aUserRole);
		boolean runEssorExport = BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.BACK_OFFICE.equals(aUserRole);
		boolean runEssorImport = runImport;

		boolean generateReports = BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.BACK_OFFICE.equals(aUserRole)
				|| BCnUserRole.MANAGEMENT.equals(aUserRole);
		boolean manageCustomerContractConditions = BCnUserRole.SUPERVISOR.equals(aUserRole);

		securityActionMap.put(BCnAdminSecurityAction.VIEW_USER_LIST, manageUser);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_USER_LIST, manageUser);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_USER, manageUser);
		securityActionMap.put(BCnAdminSecurityAction.CREATE_USER, manageUser);
		securityActionMap.put(BCnAdminSecurityAction.MODIFY_USER, manageUser);
		securityActionMap.put(BCnAdminSecurityAction.DELETE_USER, manageUser);
		securityActionMap.put(BCnAdminSecurityAction.MERGE_USERS, mergeUsers);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST_LIST, manageCustomerInterest);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_CUSTOMER_INTEREST_LIST, exportCustomerInterestList);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST, manageCustomerInterest);
		securityActionMap.put(BCnAdminSecurityAction.CREATE_CUSTOMER_INTEREST, manageCustomerInterest);
		securityActionMap.put(BCnAdminSecurityAction.MODIFY_CUSTOMER_INTEREST, manageCustomerInterest);
		securityActionMap.put(BCnAdminSecurityAction.DELETE_CUSTOMER_INTEREST, manageCustomerInterest);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_SET_LIST, manageCarModelSet);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_CAR_MODEL_SET_LIST, manageCarModelSet);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_SET, manageCarModelSet);
		securityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_MODEL_SET, manageCarModelSet);
		securityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_MODEL_SET, manageCarModelSet);
		securityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_MODEL_SET, manageCarModelSet);
		securityActionMap.put(BCnAdminSecurityAction.GENERATE_CAR_MODEL_SET_CONDITION_TEMPLATE, manageCarModelSet);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_LIST, manageCarModel);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_CAR_MODEL_LIST, manageCarModel);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL, manageCarModel);
		securityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_MODEL, manageCarModel);
		securityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_MODEL, manageCarModel);
		securityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_MODEL, manageCarModel);
		securityActionMap.put(BCnAdminSecurityAction.GENERATE_AFFECTED_LCDV_CODES_REPORT, manageCarModel);
		securityActionMap.put(BCnAdminSecurityAction.IMPORT_ARCAD_DATA, runImport);
		securityActionMap.put(BCnAdminSecurityAction.IMPORT_SSO_DATA, runImport);
		securityActionMap.put(BCnAdminSecurityAction.IMPORT_DIALOG_DATA, runImport);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_BKO_DATA, runBkoExport);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_ESSOR_DATA, runEssorExport);
		securityActionMap.put(BCnAdminSecurityAction.IMPORT_ESSOR_DATA, runEssorImport);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_ESSOR_EXPORT_LOG_LIST, viewEssorExportLog);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_ESSOR_EXPORT_LOG_LIST, viewEssorExportLog);
		securityActionMap.put(BCnAdminSecurityAction.GENERATE_USER_LOGIN_STATISTICS_REPORT, generateReports);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_CONTRACT_CONDITION_LIST, manageCustomerContractConditions);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_CUSTOMER_CONTRACT_CONDITION_LIST, manageCustomerContractConditions);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_CUSTOMER_CONTRACT_CONDITION_DATA, manageCustomerContractConditions);
		securityActionMap.put(BCnAdminSecurityAction.VALIDATE_CUSTOMER_CONTRACT_CONDITION_DATA, manageCustomerContractConditions);
		securityActionMap.put(BCnAdminSecurityAction.IMPORT_CUSTOMER_CONTRACT_CONDITION_DATA, manageCustomerContractConditions);
		securityActionMap.put(BCnAdminSecurityAction.SPLIT_CUSTOMER_CONTRACT_PERIODS, manageCustomerContractConditions);

		// ---SYSTEM---

		boolean changeUserPassword = aIsConsentToPersonalDataProcessingGiven && !aUserRole.isDealerUserRole();
		boolean viewSystemContactPersonList = aIsConsentToPersonalDataProcessingGiven && aUserRole.isCustomerUserRole();
		boolean generateKamSalesAreaReport =
				aIsConsentToPersonalDataProcessingGiven && !aUserRole.isDealerUserRole() && !aUserRole.isCustomerUserRole();
		boolean manageConsentToPersonalDataProcessing = aUserRole.isCustomerUserRole();
		boolean viewExternalBankProductList = BCnUserRole.SUPERVISOR.equals(aUserRole) || BCnUserRole.BACK_OFFICE.equals(aUserRole);

		securityActionMap.put(BCnSystemSecurityAction.CHANGE_USER_PASSWORD, changeUserPassword);
		securityActionMap.put(BCnSystemSecurityAction.VIEW_SYSTEM_CONTACT_PERSON_LIST, viewSystemContactPersonList);
		securityActionMap.put(BCnSystemSecurityAction.GENERATE_KAM_SALES_AREA_REPORT, generateKamSalesAreaReport);
		securityActionMap.put(BCnSystemSecurityAction.GIVE_CONSENT_TO_PERSONAL_DATA_PROCESSING, manageConsentToPersonalDataProcessing);
		securityActionMap.put(BCnSystemSecurityAction.WITHDRAW_CONSENT_TO_PERSONAL_DATA_PROCESSING, manageConsentToPersonalDataProcessing);
		securityActionMap.put(BCnSystemSecurityAction.VIEW_EXTERNAL_BANK_PRODUCT_LIST, viewExternalBankProductList);
		securityActionMap.put(BCnSystemSecurityAction.EXPORT_EXTERNAL_BANK_PRODUCT_LIST, viewExternalBankProductList);

		// ---- JOB ----
		boolean runJob = BCnUserRole.SUPERVISOR.equals(aUserRole);

		securityActionMap.put(BCnSystemSecurityAction.CLEAN_DATABASE, runJob);
		securityActionMap.put(BCnCustomerSecurityAction.UPDATE_CUSTOMERS, runJob);
		securityActionMap.put(BCnCustomerSecurityAction.DEACTIVATE_CUSTOMER_USERS, runJob);
		securityActionMap.put(BCnCarSecurityAction.UPDATE_CAR_BONUS_APPLICATIONS, runJob);
		securityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PSA_SSO_DATA, runJob);
		securityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PSA_BANK_DATA, runJob);
		securityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PROFLEETS_DATA, runJob);
		securityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ESSOR_DATA, runJob);
		securityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_DIALOG_DATA, runJob);
		securityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ARCAD_DATA, runJob);
		securityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_AO_DATA, runJob);
		securityActionMap.put(BCnExternalSystemSecurityAction.CHECK_EXTERNAL_IMPORT_DATA_RECEPTION, runJob);
		securityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PV_DATA, runJob);

	}

	private static final long serialVersionUID = 1L;

}
