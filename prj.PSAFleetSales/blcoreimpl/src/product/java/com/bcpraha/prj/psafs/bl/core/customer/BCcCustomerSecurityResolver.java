package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEmployeeCertificateEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeReportEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcCustomerSecurityResolver}
 * </p>
 * <p>
 * Description: Customer security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 13.9.2013 9:41:53
 */
@Service
public class BCcCustomerSecurityResolver extends BCcCommonSecurityResolver<BCnCustomerSecurityAction> implements
		BCiCustomerSecurityResolver {

	private static final BCcCustomerContractStateAndResponsibleRoles[] DEFAULT_AVAILABLE_CUSTOMER_CONTRACT_STATES;
	private static final BCcCustomerContractStateAndResponsibleRoles[] DEFAULT_AVAILABLE_CUSTOMER_CONTRACT_BONUS_STATES;

	private static final Set<BCnUserRole> DEFAULT_CUSTOMER_CONTRACT_MANAGER_USER_ROLE_SET;

	static {

		DEFAULT_CUSTOMER_CONTRACT_MANAGER_USER_ROLE_SET = Stream.of(
				BCnUserRole.SUPERVISOR,
				BCnUserRole.MANAGEMENT,
				BCnUserRole.BACK_OFFICE).collect(Collectors.collectingAndThen(Collectors.toSet(), Collections::unmodifiableSet));

		List<BCcCustomerContractStateAndResponsibleRoles> defaultAvailableCustomerContractBonusStateList = createDefaultAvailableCustomerContractBonusStateList(
				DEFAULT_CUSTOMER_CONTRACT_MANAGER_USER_ROLE_SET);
		DEFAULT_AVAILABLE_CUSTOMER_CONTRACT_BONUS_STATES = defaultAvailableCustomerContractBonusStateList.toArray(new BCcCustomerContractStateAndResponsibleRoles[0]);

		List<BCcCustomerContractStateAndResponsibleRoles> defaultAvailableCustomerContractStateList = createDefaultAvailableCustomerContractStates(
				DEFAULT_CUSTOMER_CONTRACT_MANAGER_USER_ROLE_SET);
		DEFAULT_AVAILABLE_CUSTOMER_CONTRACT_STATES = defaultAvailableCustomerContractStateList.toArray(new BCcCustomerContractStateAndResponsibleRoles[defaultAvailableCustomerContractBonusStateList.size()]);
	}

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	private final ThreadLocal<Boolean> customerContractResponsibleUsersValidationExcluded = new ThreadLocal<>();

	@Override
	public Class<BCnCustomerSecurityAction> getSecurityActionClass() {
		return BCnCustomerSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnCustomerSecurityAction aSecurityAction) {
		if (BCnCustomerSecurityAction.VIEW_CUSTOMER.equals(aSecurityAction)) {
			return resolveCustomerViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER.equals(aSecurityAction)) {
			return resolveCustomerCreationPermissionLevel(aSessionUser, aDataId, false);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER.equals(aSecurityAction)) {
			return resolveCustomerModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.DELETE_CUSTOMER.equals(aSecurityAction)) {
			return resolveCustomerDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.LINK_CUSTOMER_WITH_OTHER_MANDANT.equals(aSecurityAction)) {
			return resolveCustomerOtherMandantLinkingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.UNLINK_CUSTOMER_FROM_OTHER_MANDANT.equals(aSecurityAction)) {
			return resolveCustomerOtherMandantUnlinkingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.COPY_AND_LINK_CUSTOMER_WITH_OTHER_MANDANT.equals(aSecurityAction)) {
			return resolveCustomerOtherMandantCopyingAndLinkingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_ADDRESS_DATA.equals(aSecurityAction)) {
			return resolveCustomerAddressDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_ADDRESS_DATA.equals(aSecurityAction)) {
			return resolveCustomerAddressDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_CARE_DATA.equals(aSecurityAction)) {
			return resolveCustomerCareDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_CARE_DATA.equals(aSecurityAction)) {
			return resolveCustomerCareDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PROFILE_DATA.equals(aSecurityAction)) {
			return resolveCustomerProfileDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_PROFILE_DATA.equals(aSecurityAction)) {
			return resolveCustomerProfileDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_INTEREST_DATA.equals(aSecurityAction)) {
			return resolveCustomerInterestDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_INTEREST_DATA.equals(aSecurityAction)) {
			return resolveCustomerInterestDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_DEALER_ACCESS_DATA.equals(aSecurityAction)) {
			return resolveCustomerDealerAccessDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_DEALER_ACCESS_DATA.equals(aSecurityAction)) {
			return resolveCustomerDealerAccessDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY_DATA.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_SUBSIDIARY_DATA.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_MANAGEMENT_DATA.equals(aSecurityAction)) {
			return resolveCustomerUserManagementDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_DATA.equals(aSecurityAction)) {
			return resolveCustomerUserDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_USER_DATA.equals(aSecurityAction)) {
			return resolveCustomerUserDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON_LIST.equals(aSecurityAction)) {
			return resolveCustomerPersonListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_PERSON_LIST.equals(aSecurityAction)) {
			return resolveCustomerPersonListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON.equals(aSecurityAction)) {
			return resolveCustomerPersonViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER_PERSON.equals(aSecurityAction)) {
			return resolveCustomerPersonCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_PERSON.equals(aSecurityAction)) {
			return resolveCustomerPersonModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.DELETE_CUSTOMER_PERSON.equals(aSecurityAction)) {
			return resolveCustomerPersonDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.COPY_AND_LINK_CUSTOMER_PERSON_WITH_OTHER_MANDANT.equals(aSecurityAction)) {
			return resolveCustomerPersonOtherMandantCopyingAndLinkingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_DOCUMENT_LIST.equals(aSecurityAction)) {
			return resolveCustomerDocumentListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_DOCUMENT_LIST.equals(aSecurityAction)) {
			return resolveCustomerDocumentListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_DOCUMENT.equals(aSecurityAction)) {
			return resolveCustomerDocumentViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER_DOCUMENT.equals(aSecurityAction)) {
			return resolveCustomerDocumentCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_DOCUMENT.equals(aSecurityAction)) {
			return resolveCustomerDocumentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.DELETE_CUSTOMER_DOCUMENT.equals(aSecurityAction)) {
			return resolveCustomerDocumentDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_LIST.equals(aSecurityAction)) {
			return resolveCustomerUserListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_USER_LIST.equals(aSecurityAction)) {
			return resolveCustomerUserListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_USER.equals(aSecurityAction)) {
			return resolveCustomerUserViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER_USER.equals(aSecurityAction)) {
			return resolveCustomerUserCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_USER.equals(aSecurityAction)) {
			return resolveCustomerUserModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.DELETE_CUSTOMER_USER.equals(aSecurityAction)) {
			return resolveCustomerUserDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.SEND_CUSTOMER_USER_PASSWORD.equals(aSecurityAction)) {
			return resolveCustomerUserPasswordSendingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_DATA.equals(aSecurityAction)) {
			return resolveCustomerContractDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT.equals(aSecurityAction)) {
			return resolveCustomerContractViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER_CONTRACT.equals(aSecurityAction)) {
			return resolveCustomerContractCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_CONTRACT.equals(aSecurityAction)) {
			return resolveCustomerContractModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.DELETE_CUSTOMER_CONTRACT.equals(aSecurityAction)) {
			return resolveCustomerContractDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_REPORT.equals(aSecurityAction)) {
			return resolveCustomerContractReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_BONUS_REPORT.equals(aSecurityAction)) {
			return resolveCustomerContractBonusReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_APPENDIX_1_REPORT.equals(aSecurityAction)) {
			return resolveCustomerContractAppendix1ReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_APPENDIX_A_REPORT.equals(aSecurityAction)) {
			return resolveCustomerContractAppendixAReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_APPENDIX_B_REPORT.equals(aSecurityAction)) {
			return resolveCustomerContractAppendixBReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_FLEET_CERTIFICATE_REPORT.equals(aSecurityAction)) {
			return resolveCustomerContractFleetCertificateReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE.equals(aSecurityAction)) {
			return resolveCustomerContractEmployeeCertificateViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE.equals(aSecurityAction)) {
			return resolveCustomerContractEmployeeCertificateModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.DELETE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE.equals(aSecurityAction)) {
			return resolveCustomerContractEmployeeCertificateDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_REPORT.equals(aSecurityAction)) {
			return resolveCustomerContractEmployeeCertificateReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_SALES_TARGET.equals(aSecurityAction)) {
			return resolveCustomerSalesTargetViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_SALES_TARGET.equals(aSecurityAction)) {
			return resolveCustomerSalesTargetModificationPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnCustomerSecurityAction aSecurityAction) {
		if (BCnCustomerSecurityAction.VIEW_CUSTOMER_OVERVIEW.equals(aSecurityAction)) {
			return resolveCustomerOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_LIST.equals(aSecurityAction)) {
			return resolveCustomerListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_LIST.equals(aSecurityAction)) {
			return resolveCustomerListExportPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER.equals(aSecurityAction)) {
			return resolveCustomerCreationPermissionLevel(aSessionUser, null, false);
		}
		else if (BCnCustomerSecurityAction.UPDATE_CUSTOMERS.equals(aSecurityAction)) {
			return resolveCustomersUpdatePermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_OVERVIEW.equals(aSecurityAction)) {
			return resolveCustomerUserOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_LIST.equals(aSecurityAction)) {
			return resolveCustomerUserListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_USER_LIST.equals(aSecurityAction)) {
			return resolveCustomerUserListExportPermissionLevel(aSessionUser, null);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER_USER.equals(aSecurityAction)) {
			return resolveCustomerUserCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnCustomerSecurityAction.DELETE_CURRENT_CUSTOMER_USER.equals(aSecurityAction)) {
			return resolveCurrentCustomerUserDeletionPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.DEACTIVATE_CUSTOMER_USERS.equals(aSecurityAction)) {
			return resolveCustomersUsersDeactivationPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_OVERVIEW.equals(aSecurityAction)) {
			return resolveCustomerContractOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_LIST.equals(aSecurityAction)) {
			return resolveCustomerContractListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_CONTRACT_LIST.equals(aSecurityAction)) {
			return resolveCustomerContractListExportPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CURRENT_CUSTOMER_CONTRACT.equals(aSecurityAction)) {
			return resolveCurrentCustomerContractViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CURRENT_CUSTOMER_CONTRACT_APPENDIX_A_REPORT.equals(aSecurityAction)) {
			return resolveCurrentCustomerContractAppendixAReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST.equals(aSecurityAction)) {
			return resolveCustomerContractEmployeeCertificateListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST.equals(aSecurityAction)) {
			return resolveCustomerContractEmployeeCertificateListExportPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE.equals(aSecurityAction)) {
			return resolveCustomerContractEmployeeCertificateCreationPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PERFORMANCE_OVERVIEW.equals(aSecurityAction)) {
			return resolveCustomerPerformanceOverviewPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PERFORMANCE_LIST.equals(aSecurityAction)) {
			return resolveCustomerPerformanceListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_PERFORMANCE_LIST.equals(aSecurityAction)) {
			return resolveCustomerPerformanceListExportPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_PERFORMANCE_REPORT.equals(aSecurityAction)) {
			return resolveCustomerPerformanceReportGenerationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveCustomerOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.EXPORT_CUSTOMER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveCustomerOtherMandantViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_OF_OTHER_MANDANT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);

		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(aCustomerId);
		if (linkedCustomerList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCnMandant> linkedMandantList = linkedCustomerList.stream().map(e -> e.getMandant().getMandant()).collect(Collectors.toList());

		boolean userCanChangeContext = resolveUserCanChangeContext(aSessionUser, linkedMandantList);
		if (!userCanChangeContext) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDealerId,
			boolean aIncludingCustomerContract) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.CREATE_CUSTOMER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aDealerId != null) {
			BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
			BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

			permissionLevel = validateDealerAccess(aSessionUser, dealerEO, true);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		if (aIncludingCustomerContract && (BCnPermissionLevel.ENABLED.equals(permissionLevel))) {
			permissionLevel = resolveCustomerContractCreationPermissionLevel(aSessionUser, null);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.DELETE_CUSTOMER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		boolean referenced = customerDAO.resolveIsCustomerReferenced(aCustomerId);
		if (referenced) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (!BCnUserRole.SUPERVISOR.equals(currentUserRole) && !BCnUserRole.BACK_OFFICE.equals(currentUserRole)) {
			if (!BCsObjectUtils.objectsEqual(customerEO.getCreateUserId(), aSessionUser.getUserId())
					|| StringUtils.isNotEmpty(customerEO.getBusinessCustomerNumber())) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		Date createDate = customerEO.getCreateDate();
		if (createDate == null || System.currentTimeMillis() - createDate.getTime() > BCsDateTimeUtils.MILLISECONDS_PER_DAY * 60) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.OVERVIEW_CUSTOMERS_OF_OTHER_USERS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOtherMandantLinkingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.LINK_CUSTOMER_WITH_OTHER_MANDANT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(aCustomerId);
		if (!linkedCustomerList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		boolean userCanChangeContext = resolveUserCanChangeContext(aSessionUser, null);
		if (!userCanChangeContext) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOtherMandantUnlinkingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.UNLINK_CUSTOMER_FROM_OTHER_MANDANT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(aCustomerId);
		if (linkedCustomerList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCnMandant> linkedMandantList = linkedCustomerList.stream().map(e -> e.getMandant().getMandant()).collect(Collectors.toList());

		boolean userCanChangeContext = resolveUserCanChangeContext(aSessionUser, linkedMandantList);
		if (!userCanChangeContext) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOtherMandantCopyingAndLinkingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.COPY_AND_LINK_CUSTOMER_WITH_OTHER_MANDANT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcDealerEO dealerEO = customerEO.getDealer();
		if (!dealerEO.isMandantDealer()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(aCustomerId);
		if (!linkedCustomerList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		boolean userCanChangeContext = resolveUserCanChangeContext(aSessionUser, null);
		if (!userCanChangeContext) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_ADDRESS_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_ADDRESS_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_CARE_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareB2bDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_CARE_B2B_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_CARE_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerProfileDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_PROFILE_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerProfileDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_PROFILE_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_INTEREST_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_INTEREST_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDealerAccessDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_DEALER_ACCESS_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		if (!customerEO.getDealer().isMandantDealer()) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDealerAccessDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_DEALER_ACCESS_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		if (!customerEO.getDealer().isMandantDealer()) {
			return BCnPermissionLevel.DISABLED;
		}

		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			BCnCustomerRelationType customerRelationType = customerEO.getCustomerRelationType();

			if (BCnCustomerRelationType.NONE.equals(customerRelationType)) {
				permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_SUBSIDIARY_DATA);
			}
			else if (BCnCustomerRelationType.SLAVE.equals(customerRelationType)) {
				permissionLevel = BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_SUBSIDIARY_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			BCnCustomerRelationType customerRelationType = customerEO.getCustomerRelationType();

			if (BCnCustomerRelationType.SLAVE.equals(customerRelationType)) {
				permissionLevel = BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserManagementDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_MANAGEMENT_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerUserAccess(aSessionUser, customerEO, null, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerUserAccess(aSessionUser, customerEO, null, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_USER_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerUserAccess(aSessionUser, customerEO, null, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomersUpdatePermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.UPDATE_CUSTOMERS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerMainCustomerPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerFieldViewingPermissionLevel(aSessionUser, aCustomerId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPhoneViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerFieldViewingPermissionLevel(aSessionUser, aCustomerId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerFaxViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerFieldViewingPermissionLevel(aSessionUser, aCustomerId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerEmailViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerFieldViewingPermissionLevel(aSessionUser, aCustomerId);
		return permissionLevel;
	}

	/**
	 * Resolves customer field viewing permission level
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId The identifier of the customer
	 * @return customer field viewing permission level
	 */
	private BCnPermissionLevel resolveCustomerFieldViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerViewingPermissionLevel(aSessionUser, aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		if (userRole.isDealerUserRole()) {

			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			BCcDealerEO dealerEO = customerEO.getDealer();

			if (dealerEO.isMandantDealer()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel customerAddressDataModificationPermissionLevel = resolveCustomerAddressDataModificationPermissionLevel(
				aSessionUser,
				aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(customerAddressDataModificationPermissionLevel)) {
			return customerAddressDataModificationPermissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);

		String businessCustomerNumber = customerEO.getBusinessCustomerNumber();
		BCcCustomerContractEO lastCustomerContract = customerEO.getLastCustomerContract();
		if ((businessCustomerNumber == null) || (lastCustomerContract == null)) {
			return BCnPermissionLevel.ENABLED;
		}
		else {
			return BCnPermissionLevel.DISABLED;
		}
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginGroupModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel customerOriginModificationPermissionLevel = resolveCustomerOriginModificationPermissionLevel(
				aSessionUser,
				aCustomerId);
		return customerOriginModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel customerAddressDataModificationPermissionLevel = resolveCustomerAddressDataModificationPermissionLevel(
				aSessionUser,
				aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(customerAddressDataModificationPermissionLevel)) {
			return customerAddressDataModificationPermissionLevel;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);

			BCcCustomerOriginEO customerOriginEO = customerEO.getCustomerOrigin();
			if (customerOriginEO != null) {
				BCcCustomerOriginGroupEO customerOriginGroupEO = customerOriginEO.getCustomerOriginGroup();
				if (!customerOriginGroupEO.isDealerGroup()) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveMainDealerModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareFieldModificationPermissionLevel(aSessionUser, aCustomerId);
	}

	@Override
	public BCnPermissionLevel resolvePreferredKamSalesAreaModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareFieldModificationPermissionLevel(aSessionUser, aCustomerId);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareFieldModificationPermissionLevel(aSessionUser, aCustomerId);
	}

	@Override
	public BCnPermissionLevel resolveCustomerClassificationModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareFieldModificationPermissionLevel(aSessionUser, aCustomerId);
	}

	private BCnPermissionLevel resolveCustomerCareFieldModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel customerCareDataModificationPermissionLevel;
		if (aCustomerId == null) {
			customerCareDataModificationPermissionLevel = resolveCustomerCreationPermissionLevel(aSessionUser, null, false);
		}
		else {
			customerCareDataModificationPermissionLevel = resolveCustomerCareDataModificationPermissionLevel(aSessionUser, aCustomerId);
		}

		if (!BCnPermissionLevel.ENABLED.equals(customerCareDataModificationPermissionLevel)) {
			return customerCareDataModificationPermissionLevel;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		if (currentUserRole.isDealerUserRole()) {
			return BCnPermissionLevel.DISABLED;
		}
		else {
			return BCnPermissionLevel.ENABLED;
		}

	}

	@Override
	public BCnPermissionLevel resolveCustomerDirectCareViewingPermissionLevel(BCiSessionUser aSessionUser) {

		if (aSessionUser.getCurrentUserRole().isDealerUserRole()) {
			return BCnPermissionLevel.DISABLED;
		}
		else {
			return BCnPermissionLevel.ENABLED;
		}
	}

	@Override
	public BCnPermissionLevel resolveCustomerClassificationNameViewingPermissionLevel(BCiSessionUser aSessionUser) {

		if (aSessionUser.getCurrentUserRole().isDealerUserRole()) {
			return BCnPermissionLevel.DISABLED;
		}
		else {
			return BCnPermissionLevel.ENABLED;
		}
	}

	@Override
	public BCiCustomerSecurityCondition resolveCustomerSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		return resolveCustomerSecurityCondition(aSessionUser, aSessionUser.getCurrentMandant(), aWriteableAccess);
	}

	@Override
	public BCiCustomerSecurityCondition resolveCustomerSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCcDataId[] availableDealers = BCsCommonSecurityUtils.resolveAvailableDealers(aSessionUser, daoManager, aMandant, aWriteableAccess);
		Boolean dealerBrokerFilter = BCsCommonSecurityUtils.resolveIsDealerBrokerFilter(aSessionUser, aMandant, aWriteableAccess);
		BCcDataId[] excludedCustomers = BCsCommonSecurityUtils.resolveExcludedCustomers(aSessionUser, daoManager, aMandant);
		BCiCustomerDealerCondition[] customerDealerConditions = BCsCommonSecurityUtils.resolveCustomerDealerConditions(
				aSessionUser,
				daoManager,
				aMandant,
				aWriteableAccess);

		return new BCcCustomerSecurityCondition(availableDealers, dealerBrokerFilter, excludedCustomers, customerDealerConditions);
	}

	@Override
	public BCiCustomerFieldSecurityCondition resolveCustomerFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aCustomerContractRequired) {
		return resolveCustomerFieldSecurityCondition(aSessionUser, aSessionUser.getCurrentMandant(), aCustomerContractRequired);
	}

	@Override
	public BCiCustomerFieldSecurityCondition resolveCustomerFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aCustomerContractRequired) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		boolean manager = BCnUserRole.SUPERVISOR.equals(userRole) || BCnUserRole.MANAGEMENT.equals(userRole)
				|| BCnUserRole.BACK_OFFICE.equals(userRole);
		boolean kam = BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(userRole) || BCnUserRole.KEY_ACCOUNT_MANAGER.equals(userRole);

		List<BCnCustomerField> mandatoryFieldList = new ArrayList<>();
		List<BCnCustomerField> recommendedFieldList = new ArrayList<>();
		List<BCnCustomerField> optionalFieldList = new ArrayList<>();

		mandatoryFieldList.add(BCnCustomerField.CUSTOMER_NAME);
		recommendedFieldList.add(BCnCustomerField.CUSTOMER_NATIONAL_IDENT);
		mandatoryFieldList.add(BCnCustomerField.STREET);
		mandatoryFieldList.add(BCnCustomerField.STREET_NUMBER);
		mandatoryFieldList.add(BCnCustomerField.CITY);
		mandatoryFieldList.add(BCnCustomerField.ZIP);
		mandatoryFieldList.add(BCnCustomerField.PHONE);
		mandatoryFieldList.add(BCnCustomerField.CUSTOMER_ORIGIN);
		mandatoryFieldList.add(BCnCustomerField.DEALER);
		if (!manager || aCustomerContractRequired) {
			mandatoryFieldList.add(BCnCustomerField.RESPONSIBLE_DEALER_PERSON);
		}
		else {
			recommendedFieldList.add(BCnCustomerField.RESPONSIBLE_DEALER_PERSON);
		}
		if (!manager && !kam && aCustomerContractRequired) {
			mandatoryFieldList.add(BCnCustomerField.WWW);
			mandatoryFieldList.add(BCnCustomerField.EMPLOYEE_COUNT);
		}
		else {
			recommendedFieldList.add(BCnCustomerField.WWW);
			recommendedFieldList.add(BCnCustomerField.EMPLOYEE_COUNT);
		}

		mandatoryFieldList.add(BCnCustomerField.CUSTOMER_BRANCH);
		if (!manager) {
			mandatoryFieldList.add(BCnCustomerField.VEHICLE_ANNUAL_DEMAND);
			mandatoryFieldList.add(BCnCustomerField.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT);
			mandatoryFieldList.add(BCnCustomerField.CUSTOMER_VEHICLE_SEGMENT);
		}
		else {
			optionalFieldList.add(BCnCustomerField.VEHICLE_ANNUAL_DEMAND);
			optionalFieldList.add(BCnCustomerField.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT);
			optionalFieldList.add(BCnCustomerField.CUSTOMER_VEHICLE_SEGMENT);
		}

		return new BCcCustomerFieldSecurityCondition(mandatoryFieldList, recommendedFieldList, optionalFieldList);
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

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerPersonAccess(aSessionUser, customerEO, null, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.EXPORT_CUSTOMER_PERSON_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerPersonAccess(aSessionUser, customerEO, null, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerPersonEO customerPersonEO = resolveCustomerPerson(aCustomerPersonId);
		permissionLevel = validateCustomerPersonAccess(aSessionUser, null, customerPersonEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.CREATE_CUSTOMER_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerPersonAccess(aSessionUser, customerEO, null, true);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerPersonAccess(aSessionUser, customerEO, null, true);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerPersonEO customerPersonEO = resolveCustomerPerson(aCustomerPersonId);
		permissionLevel = validateCustomerPersonAccess(aSessionUser, null, customerPersonEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcConsentToPersonalDataProcessingEO consentToPersonalDataProcessingEO = customerPersonEO.getLastConsentToPersonalDataProcessing();
		if ((consentToPersonalDataProcessingEO != null) && Boolean.FALSE.equals(consentToPersonalDataProcessingEO.getConsentGiven())) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.DELETE_CUSTOMER_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerPersonEO customerPersonEO = resolveCustomerPerson(aCustomerPersonId);
		permissionLevel = validateCustomerPersonAccess(aSessionUser, null, customerPersonEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		boolean referenced = customerDAO.resolveIsCustomerPersonReferenced(aCustomerPersonId);
		if (referenced) {
			if (!customerPersonEO.isActive()) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonOtherMandantCopyingAndLinkingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPersonId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.COPY_AND_LINK_CUSTOMER_PERSON_WITH_OTHER_MANDANT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerPersonEO customerPersonEO = resolveCustomerPerson(aCustomerPersonId);
		permissionLevel = validateCustomerPersonAccess(aSessionUser, null, customerPersonEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = customerPersonEO.getCustomer();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(customerEO.getCustomerId());
		if (linkedCustomerList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCnMandant> linkedMandantList = linkedCustomerList.stream().map(e -> e.getMandant().getMandant()).collect(Collectors.toList());

		boolean userCanChangeContext = resolveUserCanChangeContext(aSessionUser, linkedMandantList);
		if (!userCanChangeContext) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveIsActiveCustomerPersonModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPersonId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPersonModificationPermissionLevel(aSessionUser, aCustomerPersonId);
		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			BCcCustomerPersonEO customerPersonEO = resolveCustomerPerson(aCustomerPersonId);
			if (customerPersonEO.isMain() && customerPersonEO.isActive()) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveIsMainCustomerPersonModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPersonId) {
		BCnPermissionLevel permissionLevel = resolveCustomerPersonModificationPermissionLevel(aSessionUser, aCustomerPersonId);
		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			BCcCustomerPersonEO customerPersonEO = resolveCustomerPerson(aCustomerPersonId);
			if (customerPersonEO.isMain()) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCiCustomerPersonFieldSecurityCondition resolveCustomerPersonFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aCustomerContractRequired) {
		return resolveCustomerPersonFieldSecurityCondition(aSessionUser, aSessionUser.getCurrentMandant(), aCustomerContractRequired);
	}

	@Override
	public BCiCustomerPersonFieldSecurityCondition resolveCustomerPersonFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aCustomerContractRequired) {

		List<BCnCustomerPersonField> mandatoryFieldList = new ArrayList<>();
		List<BCnCustomerPersonField> recommendedFieldList = Collections.emptyList();
		List<BCnCustomerPersonField> optionalFieldList = Collections.emptyList();

		mandatoryFieldList.add(BCnCustomerPersonField.SALUTATION);
		mandatoryFieldList.add(BCnCustomerPersonField.FIRST_NAME);
		mandatoryFieldList.add(BCnCustomerPersonField.LAST_NAME);
		mandatoryFieldList.add(BCnCustomerPersonField.STREET);
		mandatoryFieldList.add(BCnCustomerPersonField.STREET_NUMBER);
		mandatoryFieldList.add(BCnCustomerPersonField.CITY);
		mandatoryFieldList.add(BCnCustomerPersonField.ZIP);

		return new BCcCustomerPersonFieldSecurityCondition(mandatoryFieldList, recommendedFieldList, optionalFieldList);
	}

	/**
	 * Validates whether the customer person is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Associated customer
	 * @param aCustomerPersonEO Tested customer person
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerPersonAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcCustomerPersonEO aCustomerPersonEO,
			boolean aWritableAccess) {

		BCcCustomerEO customerEO;
		if (aCustomerPersonEO != null) {
			customerEO = aCustomerPersonEO.getCustomer();
		}
		else {
			customerEO = aCustomerEO;
		}

		if (customerEO == null) {
			throw new IllegalArgumentException("Customer hasn't been specified!");
		}

		BCnPermissionLevel permissionLevel = validateCustomerAccess(aSessionUser, customerEO, aWritableAccess);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		if (userRole.isDealerUserRole()) {

			BCcDealerEO dealerEO = customerEO.getDealer();

			if (dealerEO.isMandantDealer()) {
				permissionLevel = BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDocumentListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_DOCUMENT_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerDocumentAccess(aSessionUser, customerEO, null, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDocumentListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.EXPORT_CUSTOMER_DOCUMENT_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerDocumentAccess(aSessionUser, customerEO, null, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDocumentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerDocumentEO customerDocumentEO = resolveCustomerDocument(aCustomerDocumentId);
		permissionLevel = validateCustomerDocumentAccess(aSessionUser, null, customerDocumentEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDocumentCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.CREATE_CUSTOMER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerDocumentAccess(aSessionUser, customerEO, null, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDocumentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerDocumentEO customerDocumentEO = resolveCustomerDocument(aCustomerDocumentId);
		permissionLevel = validateCustomerDocumentAccess(aSessionUser, null, customerDocumentEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDocumentDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.DELETE_CUSTOMER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerDocumentEO customerDocumentEO = resolveCustomerDocument(aCustomerDocumentId);
		permissionLevel = validateCustomerDocumentAccess(aSessionUser, null, customerDocumentEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDocumentInternalityModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_DOCUMENT_INTERNALITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerDocumentId != null) {
			BCcCustomerDocumentEO customerDocumentEO = resolveCustomerDocument(aCustomerDocumentId);
			return validateCustomerDocumentAccess(aSessionUser, null, customerDocumentEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDocumentInternalityColumnDisplayPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_DOCUMENT_INTERNALITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			return validateCustomerDocumentAccess(aSessionUser, customerEO, null, false);
		}

		return permissionLevel;
	}

	@Override
	public BCiCustomerDocumentSecurityCondition resolveCustomerDocumentSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		return resolveCustomerDocumentSecurityCondition(aSessionUser, aSessionUser.getCurrentMandant(), aWriteableAccess);
	}

	@Override
	public BCiCustomerDocumentSecurityCondition resolveCustomerDocumentSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aWriteableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		Boolean isInternal = userRole.isDealerUserRole() ? false : null;

		return new BCcCustomerDocumentSecurityCondition(isInternal);
	}

	/**
	 * Validates whether the customer document is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Associated customer
	 * @param aCustomerDocumentEO Tested customer document
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerDocumentAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcCustomerDocumentEO aCustomerDocumentEO,
			boolean aWritableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		BCcCustomerEO customerEO;
		if (aCustomerDocumentEO != null) {
			if (userRole.isDealerUserRole() && (aCustomerDocumentEO.isInternal())) {
				return BCnPermissionLevel.HIDDEN;
			}

			customerEO = aCustomerDocumentEO.getCustomer();
		}
		else {
			customerEO = aCustomerEO;
		}

		if (customerEO == null) {
			throw new IllegalArgumentException("Customer hasn't been specified!");
		}

		BCnPermissionLevel permissionLevel = validateCustomerAccess(aSessionUser, customerEO, aWritableAccess);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		return permissionLevel;
	}

	/* The customer users */

	@Override
	public BCnPermissionLevel resolveCustomerUserOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerUserListPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_USER_LIST, aCustomerId);
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerUserListPermissionLevel(aSessionUser, BCnCustomerSecurityAction.EXPORT_CUSTOMER_USER_LIST, aCustomerId);
	}

	/**
	 * Resolves the permission level for the customer user list action
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerSecurityAction the customer security action
	 * @param aCustomerId the customer identifier
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveCustomerUserListPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnCustomerSecurityAction aCustomerSecurityAction,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aCustomerSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcDataId customerId = aCustomerId;
		if (customerId == null) {
			customerId = aSessionUser.getCurrentCustomerId();
		}

		if (customerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(customerId);
			permissionLevel = validateCustomerUserAccess(aSessionUser, customerEO, null, false);
		}
		else {
			BCnUserRole userRole = aSessionUser.getCurrentUserRole();
			permissionLevel = userRole.isCustomerUserRole() ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerUserId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_USER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerUserEO customerUserEO = resolveCustomerUser(aCustomerUserId);
		permissionLevel = validateCustomerUserAccess(aSessionUser, null, customerUserEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.CREATE_CUSTOMER_USER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcDataId customerId = aCustomerId;
		if (customerId == null) {
			customerId = aSessionUser.getCurrentCustomerId();
		}

		if (customerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(customerId);
			permissionLevel = validateCustomerUserAccess(aSessionUser, customerEO, null, true);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			BCnUserRole customerUserRole = customerCoreService.resolveDefaultCustomerUserRole(aSessionUser);

			Integer currentCustomerUserCount = customerCoreService.resolveCustomerUserCount(customerId, customerUserRole, true);
			Integer maximalCustomerUserCount = customerCoreService.resolveMaximalCustomerUserCount(customerId, customerUserRole);

			if (maximalCustomerUserCount <= currentCustomerUserCount) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		else {
			permissionLevel = BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerUserId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_USER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerUserEO customerUserEO = resolveCustomerUser(aCustomerUserId);
		permissionLevel = validateCustomerUserAccess(aSessionUser, null, customerUserEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerUserId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.DELETE_CUSTOMER_USER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerUserEO customerUserEO = resolveCustomerUser(aCustomerUserId);
		permissionLevel = validateCustomerUserAccess(aSessionUser, null, customerUserEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		if (systemDAO.resolveIsUserReferenced(customerUserEO.getUserId(), false)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCurrentCustomerUserDeletionPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.DELETE_CURRENT_CUSTOMER_USER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcDataId currentCustomerId = aSessionUser.getCurrentCustomerId();
		if (currentCustomerId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerUserEO customerUserEO = customerDAO.findCustomerUser(aSessionUser.getCurrentCustomerId(), aSessionUser.getUserId());

		if (customerUserEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserPasswordSendingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerUserId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.SEND_CUSTOMER_USER_PASSWORD);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerUserEO customerUserEO = resolveCustomerUser(aCustomerUserId);
		permissionLevel = validateCustomerUserAccess(aSessionUser, null, customerUserEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcUserEO userEO = customerUserEO.getUser();
		if (StringUtils.isEmpty(userEO.getEmail())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerUserIsActiveModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerUserId,
			boolean aIsAdmin) {

		BCnPermissionLevel permissionLevel;
		if (aIsAdmin) {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}
		else {
			permissionLevel = resolveCustomerUserModificationPermissionLevel(aSessionUser, aCustomerUserId);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		BCcCustomerUserEO customerUserEO = resolveCustomerUser(aCustomerUserId);
		BCcUserEO userEO = customerUserEO.getUser();

		if (!userEO.isActive()) {
			BCcCustomerEO customerEO = customerUserEO.getCustomer();

			BCnUserRole customerUserRole = systemCoreService.resolveUserRole(customerEO.getMandantId(), userEO.getUserId());

			Integer currentCustomerUserCount = customerCoreService.resolveCustomerUserCount(customerEO.getCustomerId(), customerUserRole, true);
			Integer maximalCustomerUserCount = customerCoreService.resolveMaximalCustomerUserCount(customerEO.getCustomerId(), customerUserRole);

			if (maximalCustomerUserCount <= currentCustomerUserCount) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomersUsersDeactivationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.DEACTIVATE_CUSTOMER_USERS);
		return permissionLevel;
	}

	/**
	 * Validates whether the customer user is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Associated customer
	 * @param aCustomerUserEO Tested customer used
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerUserAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcCustomerUserEO aCustomerUserEO,
			boolean aWritableAccess) {

		BCcCustomerEO customerEO;
		if (aCustomerUserEO != null) {
			customerEO = aCustomerUserEO.getCustomer();
		}
		else {
			customerEO = aCustomerEO;
		}

		if (customerEO == null) {
			throw new IllegalArgumentException("Customer hasn't been specified!");
		}

		if (StringUtils.isEmpty(customerEO.getBusinessCustomerNumber())) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcDealerEO dealerEO = customerEO.getDealer();
		if (!dealerEO.isMandantDealer()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = validateCustomerAccess(aSessionUser, customerEO, aWritableAccess);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if ((aCustomerUserEO != null) && aWritableAccess) {
			BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
			if (!BCnUserRole.SUPERVISOR.equals(currentUserRole)) {

				BCnUserRole defaultCustomerUserRole = customerCoreService.resolveDefaultCustomerUserRole(aSessionUser);
				BCnUserRole customerUserRole = systemCoreService.resolveUserRole(customerEO.getMandantId(), aCustomerUserEO.getUserId());

				if (!BCsObjectUtils.objectsEqual(defaultCustomerUserRole, customerUserRole)) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.EXPORT_CUSTOMER_CONTRACT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
		permissionLevel = validateCustomerContractAccess(aSessionUser, customerContractEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCurrentCustomerContractViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CURRENT_CUSTOMER_CONTRACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aSessionUser.getCurrentCustomerId());
		BCcCustomerContractEO currentCustomerContractEO = customerEO.getLastCustomerContract();
		if (currentCustomerContractEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateCustomerContractAccess(aSessionUser, currentCustomerContractEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerContractCreationPermissionLevel(aSessionUser, aCustomerId, false, true, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractCreationIncludingCustomerModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerContractCreationPermissionLevel(aSessionUser, aCustomerId, true, true, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractCreationWithMoreContractPeriodsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerContractCreationPermissionLevel(aSessionUser, aCustomerId, false, false, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.CREATE_CUSTOMER_CONTRACT_WITH_MORE_CONTRACT_PERIODS);
		return permissionLevel;
	}

	/**
	 * Resolves permission level for customer contract creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aIncludingCustomerModification Indicates whether the customer modification will be
	 * 		included because of some required fields are still missing
	 * @param aIncludingCustomerMandatoryFields Indicates whether the customer mandatory fields
	 * 		validation is included
	 * @param aFieldModification Indicates whether the method is used for resolving field modification
	 * @return permission level for customer contract creation
	 */
	private BCnPermissionLevel resolveCustomerContractCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			boolean aIncludingCustomerModification,
			boolean aIncludingCustomerMandatoryFields,
			boolean aFieldModification) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.CREATE_CUSTOMER_CONTRACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return aFieldModification ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.HIDDEN;
		}
		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

			if (customerEO.getMasterCustomer() != null) {
				return BCnPermissionLevel.HIDDEN;
			}

			if (aIncludingCustomerModification) {
				BCnPermissionLevel customerModificationPermissionLevel = resolveCustomerModificationPermissionLevel(aSessionUser, aCustomerId);
				if (!BCnPermissionLevel.ENABLED.equals(customerModificationPermissionLevel)) {
					return BCnPermissionLevel.HIDDEN;
				}
			}

			if (aIncludingCustomerMandatoryFields) {
				boolean allCustomerMandatoryFieldsFilled = resolveAllCustomerMandatoryFieldsFilled(aSessionUser, customerEO, true);
				if ((aIncludingCustomerModification && allCustomerMandatoryFieldsFilled)
						|| (!aIncludingCustomerModification && !allCustomerMandatoryFieldsFilled)) {
					return BCnPermissionLevel.HIDDEN;
				}
			}

			BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
			if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(currentUserRole)) {
				boolean isValidUser = resolveIsValidResponsibleUserForCustomerContractModification(
						aSessionUser,
						customerEO,
						BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER);
				if (!isValidUser) {
					return BCnPermissionLevel.DISABLED;
				}
			}
			else if (BCnUserRole.B2B_SMALL_FLEET.equals(currentUserRole)) {
				boolean isValidUser = resolveIsValidResponsibleUserForCustomerContractModification(
						aSessionUser,
						customerEO,
						BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET);
				if (!isValidUser) {
					return BCnPermissionLevel.DISABLED;
				}
			}
			else if (BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(currentUserRole)) {
				if (!Boolean.TRUE.equals(customerContractResponsibleUsersValidationExcluded.get()) && customerEO.getDealer().isMandantDealer()) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	/**
	 * Resolves whether all customer mandatory fields have been filled
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerContractRequired Indicates whether securities are calculated for the customer
	 * 		with customer contracts
	 * @return <code>true</code> if the fields are filled; otherwise <code>false</code>
	 */
	private boolean resolveAllCustomerMandatoryFieldsFilled(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			boolean aCustomerContractRequired) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = resolveCustomerFieldSecurityCondition(
				aSessionUser,
				aCustomerContractRequired);
		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = resolveCustomerPersonFieldSecurityCondition(
				aSessionUser,
				aCustomerContractRequired);

		List<BCnCustomerField> customerMandatoryFieldList = customerFieldSecurityCondition.getMandatoryFieldList();
		List<BCnCustomerPersonField> customerPersonMandatoryFieldList = customerPersonFieldSecurityCondition.getMandatoryFieldList();

		for (BCnCustomerField customerField : customerMandatoryFieldList) {
			boolean customerFieldFilled = resolveCustomerFieldFilled(aSessionUser, aCustomerEO, customerField, aCustomerContractRequired);
			if (!customerFieldFilled) {
				return false;
			}
		}

		BCcCustomerPersonEO mainCustomerPersonEO = customerDAO.findMainCustomerPerson(aCustomerEO.getCustomerId());
		if ((mainCustomerPersonEO == null) && (!customerPersonMandatoryFieldList.isEmpty())) {
			return false;
		}

		for (BCnCustomerPersonField customerPersonField : customerPersonMandatoryFieldList) {
			boolean customerPersonFieldFilled = resolveCustomerPersonFieldFilled(mainCustomerPersonEO, customerPersonField);
			if (!customerPersonFieldFilled) {
				return false;
			}
		}

		return true;
	}

	/**
	 * Resolves whether the customer field is filled or not
	 *
	 * @param aSessionUser session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerField Customer field
	 * @param aCustomerContractRequired Indicates whether securities are calculated for the customer
	 * 		with customer contracts
	 * @return <code>true</code> if the customer field is filled; otherwise <code>false</code>
	 */
	private boolean resolveCustomerFieldFilled(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCnCustomerField aCustomerField,
			boolean aCustomerContractRequired) {

		if (BCnCustomerField.CUSTOMER_NAME.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getCustomerName());
		}
		if (BCnCustomerField.CUSTOMER_NATIONAL_IDENT.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getCustomerNationalIdent());
		}
		else if (BCnCustomerField.STREET.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getStreet());
		}
		else if (BCnCustomerField.STREET_NUMBER.equals(aCustomerField)) {
			return aCustomerEO.getStreetNumber() != null;
		}
		else if (BCnCustomerField.CITY.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getCity());
		}
		else if (BCnCustomerField.ZIP.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getZip());
		}
		else if (BCnCustomerField.PHONE.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getPhone());
		}
		else if (BCnCustomerField.EMAIL.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getEmail());
		}
		else if (BCnCustomerField.WWW.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getWww());
		}
		else if (BCnCustomerField.CUSTOMER_ORIGIN.equals(aCustomerField)) {
			return aCustomerEO.getCustomerOrigin() != null;
		}
		else if (BCnCustomerField.DEALER.equals(aCustomerField)) {
			return aCustomerEO.getDealer() != null;
		}
		else if (BCnCustomerField.RESPONSIBLE_DEALER_PERSON.equals(aCustomerField)) {
			BCcDealerEO dealerEO = aCustomerEO.getDealer();
			return dealerEO.isMandantDealer() || aCustomerEO.getResponsibleDealerPerson() != null;
		}
		else if (BCnCustomerField.CUSTOMER_BRANCH.equals(aCustomerField)) {
			return aCustomerEO.getCustomerBranch() != null;
		}
		else if (BCnCustomerField.PRIVATE_VEHICLE_LIFETIME.equals(aCustomerField)) {
			return aCustomerEO.getPrivateVehicleLifetime() != null;
		}
		else if (BCnCustomerField.ANNUAL_PRIVATE_VEHICLE_MILEAGE.equals(aCustomerField)) {
			return aCustomerEO.getAnnualPrivateVehicleMileage() != null;
		}
		else if (BCnCustomerField.COMMERCIAL_VEHICLE_LIFETIME.equals(aCustomerField)) {
			return aCustomerEO.getCommercialVehicleLifetime() != null;
		}
		else if (BCnCustomerField.ANNUAL_COMMERCIAL_VEHICLE_MILEAGE.equals(aCustomerField)) {
			return aCustomerEO.getAnnualCommercialVehicleMileage() != null;
		}
		else if (BCnCustomerField.VEHICLE_ANNUAL_DEMAND.equals(aCustomerField)) {
			return aCustomerEO.getVehicleAnnualDemand() != null;
		}
		else if (BCnCustomerField.VEHICLE_ANNUAL_DEMAND_FOR_MANDANT.equals(aCustomerField)) {
			return aCustomerEO.getVehicleAnnualDemandForMandant() != null;
		}
		else if (BCnCustomerField.EMPLOYEE_COUNT.equals(aCustomerField)) {
			return aCustomerEO.getEmployeeCount() != null;
		}
		else if (BCnCustomerField.CUSTOMER_VEHICLE_SEGMENT.equals(aCustomerField)) {
			Collection<BCcCustomerVehicleSegmentEO> customerVehicleSegmentCollection = aCustomerEO.getCustomerVehicleSegmentCollection();
			BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

			for (BCcCustomerVehicleSegmentEO customerVehicleSegmentEO : customerVehicleSegmentCollection) {
				if (customerVehicleSegmentEO.getTotalVehicleCount() != null
						&& (!aCustomerContractRequired || !currentUserRole.isDealerUserRole()
						|| !customerVehicleSegmentEO.getVehicleSegment().isEstimatedTotal())) {
					return true;
				}
			}

			return false;
		}
		else {
			throw new IllegalArgumentException("Unknown customer field [" + aCustomerField + "]!");
		}
	}

	/**
	 * Resolves whether the customer person field is filled or not
	 *
	 * @param aCustomerPersonEO Customer person EO
	 * @param aCustomerPersonField Customer person field
	 * @return <code>true</code> if the customer person field is filled; otherwise <code>false</code>
	 */
	private boolean resolveCustomerPersonFieldFilled(BCcCustomerPersonEO aCustomerPersonEO, BCnCustomerPersonField aCustomerPersonField) {

		if (BCnCustomerPersonField.SALUTATION.equals(aCustomerPersonField)) {
			return aCustomerPersonEO.getSalutation() != null;
		}
		else if (BCnCustomerPersonField.FIRST_NAME.equals(aCustomerPersonField)) {
			return !StringUtils.isEmpty(aCustomerPersonEO.getFirstName());
		}
		else if (BCnCustomerPersonField.LAST_NAME.equals(aCustomerPersonField)) {
			return !StringUtils.isEmpty(aCustomerPersonEO.getLastName());
		}
		else if (BCnCustomerPersonField.STREET.equals(aCustomerPersonField)) {
			return !StringUtils.isEmpty(aCustomerPersonEO.getStreet());
		}
		else if (BCnCustomerPersonField.STREET_NUMBER.equals(aCustomerPersonField)) {
			return aCustomerPersonEO.getStreetNumber() != null;
		}
		else if (BCnCustomerPersonField.CITY.equals(aCustomerPersonField)) {
			return !StringUtils.isEmpty(aCustomerPersonEO.getCity());
		}
		else if (BCnCustomerPersonField.ZIP.equals(aCustomerPersonField)) {
			return !StringUtils.isEmpty(aCustomerPersonEO.getZip());
		}
		else if (BCnCustomerPersonField.EMAIL.equals(aCustomerPersonField)) {
			return !StringUtils.isEmpty(aCustomerPersonEO.getEmail());
		}
		else {
			throw new IllegalArgumentException("Unknown customer person field [" + aCustomerPersonField + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {
		BCnPermissionLevel customerContractModificationPermissionLevel = resolveCustomerContractModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				false,
				false);
		return customerContractModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.DELETE_CUSTOMER_CONTRACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
		permissionLevel = validateCustomerContractAccess(aSessionUser, customerContractEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		boolean isValidUser = resolveIsValidUserForCustomerContractModification(aSessionUser, customerContractEO, true);
		if (!isValidUser) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractHistoryEO customerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCnCustomerContractState contractState = customerContractHistoryEO.getContractState();

		boolean isValidContractState = resolveIsValidCustomerContractState(contractState, BCnCustomerContractState.APPLIED);
		if (!isValidContractState) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser) {
		BCiSecurityManager securityManager = aSessionUser.getCurrentSecurityManager();
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		boolean possibleToOverviewCustomerContractsOfOtherUsers = securityManager.isPossibleTo(BCnCustomerSecurityAction.OVERVIEW_CUSTOMER_CONTRACTS_OF_OTHER_USERS);

		return possibleToOverviewCustomerContractsOfOtherUsers ? BCnPermissionLevel.ENABLED
				: (currentUserRole.isDealerUserRole() ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.DISABLED);
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
		permissionLevel = validateCustomerContractAccess(aSessionUser, customerContractEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO contractTypeEO = lastCustomerContractHistoryEO.getContractType();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		boolean reportTypeSupported = resolveIsCustomerContractReportTypeSupported(
				aSessionUser,
				contractTypeEO,
				BCnCustomerContractReportType.GENERAL);
		if (!reportTypeSupported) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(contractState)
				&& !BCnCustomerContractState.SENT_TO_KAM.equals(contractState) && !BCnCustomerContractState.SENT_TO_CUSTOMER.equals(contractState)
				&& !BCnCustomerContractState.RELEASED.equals(contractState) && !BCnCustomerContractState.ACTIVE.equals(contractState)
				&& !BCnCustomerContractState.EXPIRED.equals(contractState)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractBonusReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_BONUS_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
		permissionLevel = validateCustomerContractAccess(aSessionUser, customerContractEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO contractTypeEO = lastCustomerContractHistoryEO.getContractType();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		boolean reportTypeSupported = resolveIsCustomerContractReportTypeSupported(
				aSessionUser,
				contractTypeEO,
				BCnCustomerContractReportType.BONUS);
		if (!reportTypeSupported) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(contractState)
				&& !BCnCustomerContractState.SENT_TO_KAM.equals(contractState) && !BCnCustomerContractState.SENT_TO_CUSTOMER.equals(contractState)
				&& !BCnCustomerContractState.RELEASED.equals(contractState) && !BCnCustomerContractState.ACTIVE.equals(contractState)
				&& !BCnCustomerContractState.EXPIRED.equals(contractState)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractAppendix1ReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_APPENDIX_1_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
		/*
		 * The dealers can generate the report also for mandant customers. That's why the "read access"
		 * is used.
		 */
		permissionLevel = validateCustomerContractAccess(aSessionUser, customerContractEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO contractTypeEO = lastCustomerContractHistoryEO.getContractType();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		boolean specialCustomerContractType = resolveIsCustomerContractReportTypeSupported(
				aSessionUser,
				contractTypeEO,
				BCnCustomerContractReportType.APPENDIX_1);

		if (!BCnCustomerContractState.RELEASED.equals(contractState)
				&& !BCnCustomerContractState.ACTIVE.equals(contractState)
				&& !BCnCustomerContractState.EXPIRED.equals(contractState)
				&& !(specialCustomerContractType && (BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(contractState)
				|| BCnCustomerContractState.SENT_TO_KAM.equals(contractState)
				|| BCnCustomerContractState.SENT_TO_CUSTOMER.equals(contractState)))) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractAppendixAReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_APPENDIX_A_REPORT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO contractTypeEO = lastCustomerContractHistoryEO.getContractType();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		boolean reportTypeSupported = resolveIsCustomerContractReportTypeSupported(
				aSessionUser,
				contractTypeEO,
				BCnCustomerContractReportType.APPENDIX_A);
		if (!reportTypeSupported) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(contractState)
				&& !BCnCustomerContractState.SENT_TO_KAM.equals(contractState) && !BCnCustomerContractState.SENT_TO_CUSTOMER.equals(contractState)
				&& !BCnCustomerContractState.RELEASED.equals(contractState) && !BCnCustomerContractState.ACTIVE.equals(contractState)
				&& !BCnCustomerContractState.EXPIRED.equals(contractState)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCurrentCustomerContractAppendixAReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CURRENT_CUSTOMER_CONTRACT_APPENDIX_A_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aSessionUser.getCurrentCustomerId());
		BCcCustomerContractEO currentCustomerContractEO = customerEO.getLastCustomerContract();

		permissionLevel = validateCustomerContractAccess(aSessionUser, currentCustomerContractEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = currentCustomerContractEO.getLastCustomerContractHistory();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		if (!BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(contractState)
				&& !BCnCustomerContractState.SENT_TO_KAM.equals(contractState) && !BCnCustomerContractState.SENT_TO_CUSTOMER.equals(contractState)
				&& !BCnCustomerContractState.RELEASED.equals(contractState) && !BCnCustomerContractState.ACTIVE.equals(contractState)
				&& !BCnCustomerContractState.EXPIRED.equals(contractState)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveCustomerContractAppendixBReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_APPENDIX_B_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
		permissionLevel = validateCustomerContractAccess(aSessionUser, customerContractEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyCollection = customerContractEO.getCustomerContractAdvertisingSubsidyCollection();
		if (!customerContractEO.isAdvertisingSubsidySupported() || customerContractAdvertisingSubsidyCollection.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO contractTypeEO = lastCustomerContractHistoryEO.getContractType();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		boolean specialCustomerContractType = resolveIsCustomerContractReportTypeSupported(
				aSessionUser,
				contractTypeEO,
				BCnCustomerContractReportType.APPENDIX_B);

		if (!BCnCustomerContractState.RELEASED.equals(contractState)
				&& !BCnCustomerContractState.ACTIVE.equals(contractState)
				&& !BCnCustomerContractState.EXPIRED.equals(contractState)
				&& !(specialCustomerContractType && (BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(contractState)
				|| BCnCustomerContractState.SENT_TO_KAM.equals(contractState)
				|| BCnCustomerContractState.SENT_TO_CUSTOMER.equals(contractState)))) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractFleetCertificateReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_FLEET_CERTIFICATE_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
		permissionLevel = validateCustomerContractAccess(aSessionUser, customerContractEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO contractTypeEO = lastCustomerContractHistoryEO.getContractType();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		boolean reportTypeSupported = resolveIsCustomerContractReportTypeSupported(
				aSessionUser,
				contractTypeEO,
				BCnCustomerContractReportType.FLEET_CERTIFICATE);
		if (!reportTypeSupported) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(contractState)
				&& !BCnCustomerContractState.SENT_TO_KAM.equals(contractState) && !BCnCustomerContractState.SENT_TO_CUSTOMER.equals(contractState)
				&& !BCnCustomerContractState.RELEASED.equals(contractState) && !BCnCustomerContractState.ACTIVE.equals(contractState)
				&& !BCnCustomerContractState.EXPIRED.equals(contractState)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	/**
	 * Resolves whether the customer contract report type is supported
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerContractTypeEO the customer contract type EO
	 * @param aCustomerContractReportType the tested report type
	 * @return true if the report type is supported
	 */
	private boolean resolveIsCustomerContractReportTypeSupported(
			BCiSessionUser aSessionUser,
			BCcCustomerContractTypeEO aCustomerContractTypeEO,
			BCnCustomerContractReportType aCustomerContractReportType) {

		BCcCustomerContractTypeReportEO customerContractTypeReportEO = aCustomerContractTypeEO.getCustomerContractTypeReportCollection().stream().filter(
				e -> BCsObjectUtils.objectsEqual(
						e.getReportType(),
						aCustomerContractReportType)).findFirst().orElse(null);

		if (customerContractTypeReportEO == null) {
			return false;
		}

		if (!customerContractTypeReportEO.isInternal()) {
			return true;
		}

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		return !userRole.isDealerUserRole();
	}

	@Override
	public BCnPermissionLevel resolveValidSinceModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {
		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				true,
				true,
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.CREATING),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.APPLIED),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.RECOMMENDED));

		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveValidUntilModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {
		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, null, null);

		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				true,
				false,
				resolveAvailableCustomerContractStates(managerUserRoleSet));

		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContractTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {
		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				true,
				true,
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.CREATING),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.APPLIED),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.RECOMMENDED));
		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContractStateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, null, null);
		final BCnUserRole[] managerUserRoles = managerUserRoleSet.toArray(new BCnUserRole[0]);

		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				true,
				false,
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.CREATING),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.APPLIED),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.RECOMMENDED),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.BACK_OFFICE_PROCESSING, managerUserRoles),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.SENT_TO_KAM, managerUserRoles),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.SENT_TO_CUSTOMER, managerUserRoles),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.RELEASED, managerUserRoles),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.ACTIVE, managerUserRoles),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.REFUSED),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.CANCELED));
		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContractExtensionTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				false,
				false,
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.ACTIVE),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.EXPIRED));
		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveResponsibleUserRoleModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, null, null);
		final BCnUserRole[] managerUserRoles = managerUserRoleSet.toArray(new BCnUserRole[0]);

		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				false,
				false,
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.CREATING),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.APPLIED),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.RECOMMENDED),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.BACK_OFFICE_PROCESSING),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.SENT_TO_KAM),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.SENT_TO_CUSTOMER),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.RELEASED),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.ACTIVE, managerUserRoles),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.REFUSED),
				BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.CANCELED));
		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCommentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {
		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				false,
				false);
		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveInternalCommentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				false,
				false);
		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCertificateSubsidiariesFlagModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, null, null);

		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				true,
				false,
				resolveAvailableCustomerContractStates(managerUserRoleSet));

		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCertificateEmployeeFlagModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		return resolveCertificateSubsidiariesFlagModificationPermissionLevel(aSessionUser, aCustomerContractId);
	}

	@Override
	public BCnPermissionLevel resolveAppendixAFlagModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId) {

		if (BCnMandant.CITROEN.equals(aSessionUser.getCurrentMandant()) || BCnMandant.DS.equals(aSessionUser.getCurrentMandant())) {
			return BCnPermissionLevel.HIDDEN;
		}
		return resolveCertificateSubsidiariesFlagModificationPermissionLevel(aSessionUser, aCustomerContractId);
	}

	@Override
	public BCnPermissionLevel resolveMaximalEmployeeCertificateCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		if (aCustomerContractId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_MAXIMAL_EMPLOYEE_CERTIFICATE_COUNT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
		BCcCustomerEO customerEO = customerContractEO.getCustomer();
		BCcDealerEO dealerEO = customerEO.getDealer();

		if (!dealerEO.isMandantDealer()) {
			return BCnPermissionLevel.HIDDEN;
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, null, null);

		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				true,
				false,
				resolveAvailableCustomerContractStates(managerUserRoleSet));

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(userRole) || BCnUserRole.HEAD_OF_KEY_ACCOUNT_MANAGER.equals(userRole)) {
			if (BCnPermissionLevel.ENABLED.equals(customerContractFieldModificationPermissionLevel)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return customerContractFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAdvertisingSubsidyDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			return BCnPermissionLevel.HIDDEN;
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, null, null);

		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				true,
				false,
				resolveAvailableCustomerContractStates(managerUserRoleSet));
		if (!BCnPermissionLevel.ENABLED.equals(customerContractFieldModificationPermissionLevel)) {
			return customerContractFieldModificationPermissionLevel;
		}

		// we have to again check this role (it is "responsible user role" - aOnlyResponsibleUser=true)
		if (BCnUserRole.B2B_SMALL_FLEET.equals(currentUserRole)) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractPeriodModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractPeriodId) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		boolean onlyResponsibleUsers = currentUserRole.isDealerUserRole();

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(null, aCustomerContractPeriodId, null);

		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractPeriodId,
				onlyResponsibleUsers,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));

		return customerContractPeriodFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractPeriodSplittingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractPeriodId) {

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(null, aCustomerContractPeriodId, null);

		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractPeriodId,
				true,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));

		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodFieldModificationPermissionLevel)) {
			return customerContractPeriodFieldModificationPermissionLevel;
		}

		if (aCustomerContractPeriodId != null) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(
					aCustomerContractPeriodId,
					LockMode.NONE);

			Date validSince = customerContractPeriodEO.getValidSince();
			Date validUntil = customerContractPeriodEO.getValidUntil();

			Long diff = BCsDateTimeUtils.dateDifference(validUntil, validSince);
			if (diff <= BCsDateTimeUtils.MILLISECONDS_PER_DAY) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractPeriodCarModelAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.ADD_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractConditionEO customerContractConditionEO = resolveCustomerContractCondition(
				aCustomerContractPeriodId,
				aCustomerContractConditionId);

		if (customerContractConditionEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (customerContractConditionEO.isNotUsedCarModelsAllowed()) {
			/* Only the "Sonderzusage" contracts can contain customer car models */
			return BCnPermissionLevel.HIDDEN;
		}

		if (customerContractConditionEO.getCarModelSet() == null) {
			/* Just for sure, but all "Sonderzusage" should have connected the car model set */
			return BCnPermissionLevel.HIDDEN;
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);

		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				false,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));

		return customerContractPeriodFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractPeriodCarModelModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionCarModelId) {

		return resolveCustomerContractPeriodCarModelHandlingPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL,
				aCustomerContractId,
				aCustomerContractPeriodId,
				null,
				aCustomerContractConditionCarModelId,
				BCnCarModelType.CUSTOM,
				false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractPeriodCarModelDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractConditionCarModelId) {

		return resolveCustomerContractPeriodCarModelHandlingPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.DELETE_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL,
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionId,
				aCustomerContractConditionCarModelId,
				null,
				false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractConditionCarModelId) {

		return resolveCustomerContractPeriodCarModelHandlingPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL_AFFECTED_LCDV_CODES_REPORT,
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionId,
				aCustomerContractConditionCarModelId,
				null,
				true);
	}

	private BCnPermissionLevel resolveCustomerContractPeriodCarModelHandlingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnCustomerSecurityAction aCustomerSecurityAction,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractConditionCarModelId,
			BCnCarModelType aRequiredCarModelType,
			boolean aIsNotUsedCarModelsAllowedConditionUsed) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aCustomerSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId customerContractId = aCustomerContractId;
		BCcDataId customerContractPeriodId = aCustomerContractPeriodId;
		BCcDataId customerContractConditionId = aCustomerContractConditionId;
		BCcDataId carModelId = null;

		if (aCustomerContractConditionCarModelId != null) {
			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerDAO.getCustomerContractConditionCarModel(
					aCustomerContractConditionCarModelId);
			BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractConditionCarModelEO.getCustomerContractPeriod();

			if (customerContractPeriodEO == null) {
				return BCnPermissionLevel.HIDDEN;
			}

			BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();
			if (aRequiredCarModelType != null) {
				if (!BCsObjectUtils.objectsEqual(aRequiredCarModelType, carModelEO.getCarModelType())) {
					return BCnPermissionLevel.HIDDEN;
				}
			}

			customerContractPeriodId = customerContractPeriodEO.getCustomerContractPeriodId();
			customerContractId = customerContractPeriodEO.getCustomerContractId();
			carModelId = carModelEO.getCarModelId();
		}

		if (customerContractPeriodId != null) {
			BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(
					customerContractPeriodId,
					LockMode.NONE);

			BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();
			customerContractConditionId = customerContractConditionEO.getCustomerContractConditionId();
		}

		if (customerContractConditionId != null) {
			BCcCustomerContractConditionEO customerContractConditionEO = customerDAO.getCustomerContractCondition(
					customerContractConditionId,
					LockMode.NONE);

			if (aIsNotUsedCarModelsAllowedConditionUsed && customerContractConditionEO.isNotUsedCarModelsAllowed()) {
				/* Only the "Sonderzusage" contracts can contain customer car models */
				return BCnPermissionLevel.HIDDEN;
			}

			if (customerContractConditionEO.getCarModelSet() == null) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(customerContractId, customerContractPeriodId, null);

		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				customerContractPeriodId,
				false,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));

		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodFieldModificationPermissionLevel)) {
			return customerContractPeriodFieldModificationPermissionLevel;
		}

		if (aCustomerContractConditionCarModelId != null) {
			Integer carBonusApplicationCount;
			if (BCnCustomerSecurityAction.DELETE_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL.equals(aCustomerSecurityAction)) {
				carBonusApplicationCount = customerDAO.resolveCustomerContractCarBonusApplicationCount(
						null,
						null,
						aCustomerContractConditionCarModelId,
						null);
			}
			else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL.equals(aCustomerSecurityAction)) {
				carBonusApplicationCount = 0;
			}
			else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL_AFFECTED_LCDV_CODES_REPORT.equals(
					aCustomerSecurityAction)) {
				carBonusApplicationCount = 0;
			}
			else {
				throw new IllegalStateException("Unsupported security action [" + aCustomerSecurityAction + "]!");
			}

			if (carBonusApplicationCount != null && carBonusApplicationCount > 0) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return customerContractPeriodFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractPeriodCarModelAssigningPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.ASSIGN_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		permissionLevel = resolveCustomerContractCarModelAssignOperationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionId);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAssignedCustomerContractPeriodCarModelRemovalPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractConditionCarModelId,
			BCcDataId aCustomerContractCarModelBonusId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.REMOVE_ASSIGNED_CUSTOMER_CONTRACT_PERIOD_CAR_MODEL);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId customerContractConditionId = aCustomerContractConditionId;
		if ((aCustomerContractConditionId == null && aCustomerContractPeriodId == null) && aCustomerContractConditionCarModelId != null) {

			BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = customerDAO.getCustomerContractConditionCarModel(
					aCustomerContractConditionCarModelId);
			BCcCustomerContractConditionEO customerContractConditionEO = customerContractConditionCarModelEO.getCustomerContractCondition();
			customerContractConditionId = customerContractConditionEO.getCustomerContractConditionId();
		}

		permissionLevel = resolveCustomerContractCarModelAssignOperationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				customerContractConditionId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerContractCarModelBonusId != null) {
			Integer carBonusApplicationCount = customerDAO.resolveCustomerContractCarBonusApplicationCount(
					null,
					aCustomerContractCarModelBonusId,
					null,
					null);

			if (carBonusApplicationCount != null && carBonusApplicationCount > 0) {
				return BCnPermissionLevel.DISABLED;
			}

		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerContractCarModelAssignOperationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		BCcCustomerContractConditionEO customerContractConditionEO = resolveCustomerContractCondition(
				aCustomerContractPeriodId,
				aCustomerContractConditionId);

		if (customerContractConditionEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (customerContractConditionEO.isNotUsedCarModelsAllowed()) {
			return BCnPermissionLevel.HIDDEN;
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);

		BCnPermissionLevel permissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				false,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId) {

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);

		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				false,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodFieldModificationPermissionLevel)) {
			return customerContractPeriodFieldModificationPermissionLevel;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCarCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId) {

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);
		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				true,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));

		return customerContractPeriodFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId) {

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);
		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				true,
				true,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));

		return customerContractPeriodFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBonusModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);
		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				true,
				true,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodFieldModificationPermissionLevel)) {
			return customerContractPeriodFieldModificationPermissionLevel;
		}

		BCcCustomerContractConditionEO customerContractConditionEO = resolveCustomerContractCondition(
				aCustomerContractPeriodId,
				aCustomerContractConditionId);
		if (customerContractConditionEO != null) {
			BCcCustomerContractTypeEO customerContractTypeEO = customerContractConditionEO.getCustomerContractType();
			if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractTypeEO.getCustomerContractBonusType())) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveVolumeBonusModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		BCcCustomerContractConditionEO customerContractConditionEO = resolveCustomerContractCondition(
				aCustomerContractPeriodId,
				aCustomerContractConditionId);
		if (customerContractConditionEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractTypeEO customerContractTypeEO = customerContractConditionEO.getCustomerContractType();
		if (!BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractTypeEO.getCustomerContractBonusType())) {
			return BCnPermissionLevel.HIDDEN;
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);
		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				true,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodFieldModificationPermissionLevel)) {
			return customerContractPeriodFieldModificationPermissionLevel;
		}

		return BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveActionBonusModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		BCcCustomerContractConditionEO customerContractConditionEO = resolveCustomerContractCondition(
				aCustomerContractPeriodId,
				aCustomerContractConditionId);
		if (customerContractConditionEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractTypeEO customerContractType = customerContractConditionEO.getCustomerContractType();
		if (!customerContractType.isActionBonusSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(
				aCustomerContractId,
				aCustomerContractPeriodId,
				null);
		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				true,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodFieldModificationPermissionLevel)) {
			return customerContractPeriodFieldModificationPermissionLevel;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveBonusCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId) {
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			return BCnPermissionLevel.DISABLED;
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);
		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				false,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));
		return customerContractPeriodFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAdvertisingSubsidyModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			Boolean aAdvertisingSubsidySupported) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerContractEO customerContractEO;
		if (aCustomerContractPeriodId != null) {
			BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(
					aCustomerContractPeriodId,
					LockMode.NONE);
			customerContractEO = customerContractPeriodEO.getCustomerContract();
		}
		else if (aCustomerContractId != null) {
			customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);
		}
		else {
			customerContractEO = null;
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(
				aCustomerContractId,
				aCustomerContractPeriodId, null);
		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				true,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));

		if (aAdvertisingSubsidySupported != null) {
			BCnPermissionLevel advertisingSubsidyDataModificationPermissionLevel = resolveAdvertisingSubsidyDataModificationPermissionLevel(
					aSessionUser,
					customerContractEO == null ? null : customerContractEO.getCustomerContractId());

			if (!BCnPermissionLevel.ENABLED.equals(advertisingSubsidyDataModificationPermissionLevel)
					|| (Boolean.FALSE.equals(aAdvertisingSubsidySupported))) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			if ((customerContractEO == null) || (!customerContractEO.isAdvertisingSubsidySupported())) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return customerContractPeriodFieldModificationPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveActionCodeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		BCcCustomerContractConditionEO customerContractConditionEO = resolveCustomerContractCondition(
				aCustomerContractPeriodId,
				aCustomerContractConditionId);
		if (customerContractConditionEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerContractTypeEO customerContractType = customerContractConditionEO.getCustomerContractType();
		if (!customerContractType.isActionCodeSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);

		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				true,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));
		if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodFieldModificationPermissionLevel)) {
			return customerContractPeriodFieldModificationPermissionLevel;
		}

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		if (managerUserRoleSet.contains(userRole)) {
			return BCnPermissionLevel.ENABLED;
		}
		else {
			return BCnPermissionLevel.DISABLED;
		}
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractSpecialBonusListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		BCcCustomerContractConditionEO customerContractConditionEO = resolveCustomerContractCondition(
				aCustomerContractPeriodId,
				aCustomerContractConditionId);
		if (customerContractConditionEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCcCustomerContractConditionSpecialBonusEO> customerContractConditionSpecialBonusCollection = customerContractConditionEO.getCustomerContractConditionSpecialBonusCollection();
		if (customerContractConditionSpecialBonusCollection.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractSpecialBonusModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		BCnPermissionLevel customerContractSpecialBonusListViewingPermissionLevel = resolveCustomerContractSpecialBonusListViewingPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionId);

		if (!BCnPermissionLevel.ENABLED.equals(customerContractSpecialBonusListViewingPermissionLevel)) {
			return customerContractSpecialBonusListViewingPermissionLevel;
		}

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(aCustomerContractId, aCustomerContractPeriodId, null);
		if (!managerUserRoleSet.contains(userRole)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerContractId,
				aCustomerContractPeriodId,
				true,
				false,
				managerUserRoleSet,
				resolveAvailableCustomerContractBonusStateList(managerUserRoleSet));

		return customerContractPeriodFieldModificationPermissionLevel;
	}

	/**
	 * Resolves permission level for the customer contract modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aOnlyResponsibleUsers Indicates whether only responsible users can modify the field
	 * @param aFieldModification Indicates whether the method is used for resolving field modification
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveCustomerContractModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			boolean aOnlyResponsibleUsers,
			boolean aFieldModification) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_CONTRACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return aFieldModification ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.HIDDEN;
		}
		if (aCustomerContractId != null) {
			BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
			permissionLevel = validateCustomerContractAccess(aSessionUser, customerContractEO, true);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			boolean isValidUser = resolveIsValidUserForCustomerContractModification(aSessionUser, customerContractEO, aOnlyResponsibleUsers);
			if (!isValidUser) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	/**
	 * Resolves general permission level for modification of any customer contract field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId The identifier of the customer contract
	 * @param aOnlyResponsibleUsers Indicates whether only responsible users can modify the field
	 * @param aOnlyOneCustomerContractPeriod Indicates whether only customer contract with only one
	 * 		period is allowed
	 * @param aValidCustomerContractStates Array of valid customer contract states including valid
	 * 		user roles
	 * @return the general permission level for modification of any customer contract field
	 */
	private BCnPermissionLevel resolveCustomerContractFieldModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			boolean aOnlyResponsibleUsers,
			boolean aOnlyOneCustomerContractPeriod,
			BCcCustomerContractStateAndResponsibleRoles... aValidCustomerContractStates) {

		BCnPermissionLevel permissionLevel;
		if (aCustomerContractId == null) {
			permissionLevel = resolveCustomerContractCreationPermissionLevel(aSessionUser, null, false, true, true);
		}
		else {
			permissionLevel = resolveCustomerContractModificationPermissionLevel(aSessionUser, aCustomerContractId, aOnlyResponsibleUsers, true);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if ((aValidCustomerContractStates != null) && (aValidCustomerContractStates.length > 0)) {

			BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

			BCnCustomerContractState currentContractState;
			if (aCustomerContractId == null) {
				currentContractState = BCnCustomerContractState.CREATING;
			}
			else {
				BCcCustomerContractEO customerContractEO = resolveCustomerContract(aCustomerContractId);
				BCcCustomerContractHistoryEO customerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
				currentContractState = customerContractHistoryEO.getContractState();

				if (aOnlyOneCustomerContractPeriod) {
					List<BCcCustomerContractPeriodEO> customerContractPeriodCollection = customerContractEO.getCustomerContractPeriodCollection();
					if (customerContractPeriodCollection.size() > 1) {
						return BCnPermissionLevel.DISABLED;
					}
				}
			}

			boolean isValidContractState = false;
			for (BCcCustomerContractStateAndResponsibleRoles customerContractStateAndResponsibleRoles : aValidCustomerContractStates) {
				BCnCustomerContractState contractState = customerContractStateAndResponsibleRoles.getCustomerContractState();
				if (BCsObjectUtils.objectsEqual(currentContractState, contractState)) {
					BCnUserRole[] responsibleUserRoles = customerContractStateAndResponsibleRoles.getResponsibleUserRoles();
					if ((responsibleUserRoles != null) && (responsibleUserRoles.length > 0)) {
						for (BCnUserRole userRole : responsibleUserRoles) {
							if (BCsObjectUtils.objectsEqual(userRole, currentUserRole)
									|| BCsObjectUtils.objectsEqual(userRole, currentUserRole.getMasterUserRole())) {
								isValidContractState = true;
								break;
							}
						}
					}
					else {
						isValidContractState = true;
					}

					break;
				}
			}

			if (!isValidContractState) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	/**
	 * Resolves general permission level for modification of any customer contract period field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractPeriodId The identifier of the customer contract period
	 * @param aOnlyResponsibleUsers Indicates whether only responsible users can modify the field
	 * @param aManagerUserRoleSet Set of the manager user roles
	 * @param aValidCustomerContractStates Array of valid customer contract states
	 * @return the general permission level for modification of any customer contract period field
	 */
	private BCnPermissionLevel resolveCustomerContractPeriodFieldModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractPeriodId,
			boolean aOnlyResponsibleUsers,
			Set<BCnUserRole> aManagerUserRoleSet,
			BCcCustomerContractStateAndResponsibleRoles... aValidCustomerContractStates) {

		BCnPermissionLevel customerContractPeriodFieldModificationPermissionLevel = resolveCustomerContractPeriodFieldModificationPermissionLevel(
				aSessionUser,
				null,
				aCustomerContractPeriodId,
				aOnlyResponsibleUsers,
				false,
				aManagerUserRoleSet,
				aValidCustomerContractStates);

		return customerContractPeriodFieldModificationPermissionLevel;
	}

	/**
	 * Resolves general permission level for modification of any customer contract period field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId The identifier of the customer contract
	 * @param aCustomerContractPeriodId The identifier of the customer contract period
	 * @param aOnlyResponsibleUsers Indicates whether only responsible users can modify the field
	 * @param aCensoreContentForDealers Indicates whether dealers can see field content
	 * @param aManagerUserRoleSet The set of the manager user roles
	 * @param aValidCustomerContractStates Array of valid customer contract states
	 * @return the general permission level for modification of any customer contract period field
	 */
	private BCnPermissionLevel resolveCustomerContractPeriodFieldModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			boolean aOnlyResponsibleUsers,
			boolean aCensoreContentForDealers,
			Set<BCnUserRole> aManagerUserRoleSet,
			BCcCustomerContractStateAndResponsibleRoles... aValidCustomerContractStates) {

		BCcDataId customerContractId;
		if (aCustomerContractPeriodId == null) {
			customerContractId = aCustomerContractId;
		}
		else {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(
					aCustomerContractPeriodId,
					LockMode.NONE);

			BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
			customerContractId = customerContractEO.getCustomerContractId();
		}

		BCnPermissionLevel customerContractFieldModificationPermissionLevel = resolveCustomerContractFieldModificationPermissionLevel(
				aSessionUser,
				customerContractId,
				aOnlyResponsibleUsers,
				false,
				aValidCustomerContractStates);

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		if (BCnPermissionLevel.ENABLED.equals(customerContractFieldModificationPermissionLevel)
				&& !(BCnMandant.CITROEN.equals(aSessionUser.getCurrentMandant()) || BCnMandant.DS.equals(aSessionUser.getCurrentMandant()))
				&& (BCnUserRole.HEAD_OF_B2B_SMALL_FLEET.equals(currentUserRole) && !aManagerUserRoleSet.contains(currentUserRole))) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aCensoreContentForDealers && currentUserRole.isDealerUserRole()
				&& BCnPermissionLevel.DISABLED.equals(customerContractFieldModificationPermissionLevel)) {

			BCcCustomerContractEO customerContractEO = resolveCustomerContract(customerContractId);
			BCcCustomerEO customerEO = customerContractEO.getCustomer();
			BCcDealerEO dealerEO = customerEO.getDealer();
			BCcCustomerContractHistoryEO customerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
			BCnCustomerContractState contractState = customerContractHistoryEO.getContractState();

			if (!BCnCustomerContractState.ACTIVE.equals(contractState) && !BCnCustomerContractState.EXPIRED.equals(contractState)
					&& dealerEO.isMandantDealer()) {
				return BCnPermissionLevel.CENSORED;
			}
		}

		return customerContractFieldModificationPermissionLevel;

	}

	/**
	 * Resolves whether the current customer contract state is valid or not
	 *
	 * @param aCurrentCustomerContractState Current customer contract state
	 * @param aValidCustomerContractStates Array of valid contract states
	 * @return <code>true</code> if the current customer contract state is valid; otherwise
	 * 		<code>false</code>
	 */
	private boolean resolveIsValidCustomerContractState(
			BCnCustomerContractState aCurrentCustomerContractState,
			BCnCustomerContractState... aValidCustomerContractStates) {
		if (aValidCustomerContractStates == null) {
			return false;
		}

		for (BCnCustomerContractState contractState : aValidCustomerContractStates) {
			if (BCsObjectUtils.objectsEqual(aCurrentCustomerContractState, contractState)) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Resolves whether the current user is valid for the customer contract modification operation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Customer contract EO
	 * @param aOnlyResponsibleUsers Indicates whether only responsible users can modify the field
	 * @return <code>true</code> if the current user can modify the contract
	 */
	private boolean resolveIsValidUserForCustomerContractModification(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			boolean aOnlyResponsibleUsers) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		Set<BCnUserRole> managerUserRoleSet = resolveCustomerContractManagerUserRoleSet(
				aCustomerContractEO.getCustomerContractId(),
				null,
				null);

		if (managerUserRoleSet.contains(aSessionUser.getCurrentUserRole())) {
			return true;
		}

		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();
		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		if (!aOnlyResponsibleUsers) {
			if (BCnCustomerContractState.ACTIVE.equals(contractState) || BCnCustomerContractState.EXPIRED.equals(contractState)) {
				return true;
			}
		}

		BCcUserRoleDefinitionEO responsibleUserRoleDefinitionEO = lastCustomerContractHistoryEO.getResponsibleUserRoleDefinition();
		if (responsibleUserRoleDefinitionEO == null) {
			return false;
		}

		BCnUserRole responsibleUserRole = currentUserRole.getMasterUserRole() == null ? currentUserRole : currentUserRole.getMasterUserRole();
		boolean validUserRole = BCsObjectUtils.objectsEqual(responsibleUserRole, responsibleUserRoleDefinitionEO.getUserRole());
		if (!validUserRole) {
			return false;
		}

		if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(currentUserRole)) {
			boolean validUser = resolveIsValidResponsibleUserForCustomerContractModification(
					aSessionUser,
					customerEO,
					BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER);
			if (!validUser) {
				return false;
			}
		}
		else if (BCnUserRole.B2B_SMALL_FLEET.equals(currentUserRole)) {
			boolean validUser = resolveIsValidResponsibleUserForCustomerContractModification(
					aSessionUser,
					customerEO,
					BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET);
			if (!validUser) {
				return false;
			}
		}

		return true;
	}

	/**
	 * Resolves whether the current user (KAM or B2B) is responsible for the customer
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aResponsibilityType the type of responsibility
	 * @return <code>true</code> if the current user is responsible for the customer; otherwise
	 * 		<code>false</code>
	 */
	private boolean resolveIsValidResponsibleUserForCustomerContractModification(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCnSalesAreaResponsibilityType aResponsibilityType) {

		return Boolean.TRUE.equals(customerContractResponsibleUsersValidationExcluded.get())
				|| resolveIsValidResponsibleUserForCustomerDataModification(aSessionUser, aCustomerEO, aResponsibilityType);

	}

	/**
	 * Resolves whether the current user (KAM or B2B) is responsible for the customer
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aResponsibilityType the type of responsibility
	 * @return <code>true</code> if the current user is responsible for the customer; otherwise
	 * 		<code>false</code>
	 */
	private boolean resolveIsValidResponsibleUserForCustomerDataModification(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCnSalesAreaResponsibilityType aResponsibilityType) {

		if (BCsCommonConsts.NOT_LIMITED_ACCESS_FOR_PEUGEOT_B2B_SMALL_FLEET_USERS
				&& BCnMandant.PEUGEOT.equals(aCustomerEO.getMandant().getMandant())
				&& BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET.equals(aResponsibilityType)) {
			return true;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO responsibleUserEO = systemDAO.findResponsibleUserForSalesArea(
				aCustomerEO.getMandantId(),
				BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET.equals(aResponsibilityType) ? aCustomerEO.getDealerSalesAreaId()
						: aCustomerEO.getFinalKamSalesAreaId(),
				aResponsibilityType);
		if (responsibleUserEO == null) {
			return false;
		}

		if (!BCsObjectUtils.objectsEqual(responsibleUserEO.getUserId(), aSessionUser.getUserId())) {
			return false;
		}

		return true;
	}

	@Override
	public BCiCustomerContractSecurityCondition resolveCustomerContractSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		return resolveCustomerContractSecurityCondition(aSessionUser, aSessionUser.getCurrentMandant(), aWriteableAccess);
	}

	@Override
	public BCiCustomerContractSecurityCondition resolveCustomerContractSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aWriteableAccess) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		BCiDaoManager daoManager = getDaoManager();
		BCcDataId[] availableDealers = BCsCommonSecurityUtils.resolveAvailableDealers(aSessionUser, daoManager, aMandant, aWriteableAccess);
		if (userRole.isDealerUserRole()) {
			if (availableDealers == null) {
				availableDealers = aSessionUser.getCurrentMainAndSubsidiaryDealerIds();
			}
			else {
				List<BCcDataId> dealerIdList = new ArrayList<>(Arrays.asList(availableDealers));
				dealerIdList.retainAll(Arrays.asList(aSessionUser.getCurrentMainAndSubsidiaryDealerIds()));
				availableDealers = dealerIdList.toArray(new BCcDataId[0]);
			}
		}
		BCcDataId[] excludedCustomers = BCsCommonSecurityUtils.resolveExcludedCustomers(aSessionUser, daoManager, aMandant);
		BCiCustomerDealerCondition[] customerDealerConditions = BCsCommonSecurityUtils.resolveCustomerDealerConditions(
				aSessionUser,
				daoManager,
				aMandant,
				aWriteableAccess);

		return new BCcCustomerContractSecurityCondition(availableDealers, excludedCustomers, customerDealerConditions);
	}

	@Override
	public void excludeCustomerContractResponsibleUsersValidation() {
		customerContractResponsibleUsersValidationExcluded.set(true);
	}

	@Override
	public void resetCustomerContractResponsibleUsersValidation() {
		customerContractResponsibleUsersValidationExcluded.remove();
	}

	@Override
	public Set<BCnUserRole> resolveCustomerContractManagerUserRoleSet(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractTypeId) {

		Set<BCnUserRole> userRoleSet = new HashSet<>(DEFAULT_CUSTOMER_CONTRACT_MANAGER_USER_ROLE_SET);

		if (aCustomerContractId != null || aCustomerContractPeriodId != null || aCustomerContractTypeId != null) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			if (aCustomerContractId != null || aCustomerContractPeriodId != null) {
				BCcCustomerContractEO customerContractEO;

				if (aCustomerContractId != null) {
					customerContractEO = resolveCustomerContract(aCustomerContractId);
				}
				else {
					BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(
							aCustomerContractPeriodId,
							LockMode.NONE);

					customerContractEO = customerContractPeriodEO.getCustomerContract();
				}

				BCcCustomerEO customerEO = customerContractEO.getCustomer();

				BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
				BCcCustomerContractTypeEO contractTypeEO = lastCustomerContractHistoryEO.getContractType();

				if (contractTypeEO.isForNonMandantCustomer() && !customerEO.getDealer().isMandantDealer()) {
					userRoleSet.add(BCnUserRole.HEAD_OF_B2B_SMALL_FLEET);
				}
				addBusinessManager(contractTypeEO, userRoleSet);
			}
			else {
				BCcCustomerContractTypeEO contractTypeEO = customerDAO.getCustomerContractType(aCustomerContractTypeId);

				if (contractTypeEO.isForNonMandantCustomer()) {
					userRoleSet.add(BCnUserRole.HEAD_OF_B2B_SMALL_FLEET);
				}
				addBusinessManager(contractTypeEO, userRoleSet);
			}
		}
		else {
			userRoleSet.add(BCnUserRole.HEAD_OF_B2B_SMALL_FLEET);
		}

		return userRoleSet;
	}

	private void addBusinessManager(BCcCustomerContractTypeEO aContractTypeEO, Set<BCnUserRole> aUserRoleSet) {
		String customerContractTypeCode = aContractTypeEO.getCustomerContractTypeCode();
		BCnMandant mandant = aContractTypeEO.getCustomerContractTypeGroup().getMandant().getMandant();
		if (BCnMandant.PEUGEOT.equals(mandant)
				&& (BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_CAR_RENTAL_REGIONALLY_CODE.equals(customerContractTypeCode)
				|| BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_PEU_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode))) {
			aUserRoleSet.add(BCnUserRole.B2B_SMALL_FLEET);
		}
		else if (BCnMandant.CITROEN.equals(mandant)
				&& BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_CIT_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)) {
			aUserRoleSet.add(BCnUserRole.B2B_SMALL_FLEET);
		}
		else if (BCnMandant.DS.equals(mandant)
				&& BCsCommonDaoConsts.CUSTOMER_CONTRACT_TYPE_DS_SUPPLY_AGREEMENT_TYPE_G_CODE.equals(customerContractTypeCode)) {
			aUserRoleSet.add(BCnUserRole.B2B_SMALL_FLEET);
		}
	}

	/**
	 * Validates whether the customer contract is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Tested customer contract
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerContractAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			boolean aWritableAccess) {
		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();

		return validateCustomerAccess(aSessionUser, customerEO, aWritableAccess);
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractEmployeeCertificateListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aSessionUser.getCurrentCustomerId());

		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractEmployeeCertificateListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.EXPORT_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aSessionUser.getCurrentCustomerId());

		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractEmployeeCertificateViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractEmployeeCertificateId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = resolveCustomerContractEmployeeCertificate(
				aCustomerContractEmployeeCertificateId);

		permissionLevel = validateCustomerContractEmployeeCertificateAccess(
				aSessionUser,
				customerContractEmployeeCertificateEO,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractEmployeeCertificateCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.CREATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aSessionUser.getCurrentCustomerId());

		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractEO customerContractEO = customerEO.getLastCustomerContract();
		if (customerContractEO == null) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();
		if (!BCnCustomerContractState.ACTIVE.equals(contractState)) {
			return BCnPermissionLevel.DISABLED;
		}

		Integer maxEmployeeCertificates = customerContractEO.getMaxEmployeeCertificates();
		if (maxEmployeeCertificates == null) {
			maxEmployeeCertificates = 0;
		}

		int employeeCertificateCount = customerContractEO.getCustomerContractEmployeeCertificateCollection().size();
		if (maxEmployeeCertificates <= employeeCertificateCount) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractEmployeeCertificateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractEmployeeCertificateId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = resolveCustomerContractEmployeeCertificate(
				aCustomerContractEmployeeCertificateId);

		permissionLevel = validateCustomerContractEmployeeCertificateAccess(
				aSessionUser,
				customerContractEmployeeCertificateEO,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractEmployeeCertificateDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractEmployeeCertificateId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.DELETE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = resolveCustomerContractEmployeeCertificate(
				aCustomerContractEmployeeCertificateId);

		permissionLevel = validateCustomerContractEmployeeCertificateAccess(
				aSessionUser,
				customerContractEmployeeCertificateEO,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractEmployeeCertificateReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractEmployeeCertificateId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = resolveCustomerContractEmployeeCertificate(
				aCustomerContractEmployeeCertificateId);

		permissionLevel = validateCustomerContractEmployeeCertificateAccess(
				aSessionUser,
				customerContractEmployeeCertificateEO,
				false);

		return permissionLevel;
	}

	/**
	 * Validates whether the customer contract employee certificate is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEmployeeCertificateEO Tested customer contract employee certificate
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerContractEmployeeCertificateAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerContractEmployeeCertificateEO aCustomerContractEmployeeCertificateEO,
			boolean aWritableAccess) {
		BCcCustomerContractEO customerContractEO = aCustomerContractEmployeeCertificateEO.getCustomerContract();

		return validateCustomerContractAccess(aSessionUser, customerContractEO, aWritableAccess);
	}

	@Override
	public BCnPermissionLevel resolveCustomerPerformanceOverviewPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PERFORMANCE_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPerformanceListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PERFORMANCE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPerformanceListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.EXPORT_CUSTOMER_PERFORMANCE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSalesTargetViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_SALES_TARGET);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSalesTargetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_SALES_TARGET);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		if (BCnUserRole.KEY_ACCOUNT_MANAGER.equals(currentUserRole)) {
			boolean validUser = resolveIsValidResponsibleUserForCustomerDataModification(
					aSessionUser,
					customerEO,
					BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER);
			if (!validUser) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPerformanceReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_PERFORMANCE_REPORT);
		return permissionLevel;
	}

	/**
	 * Resolves customers according to the customers identifier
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
	 * Resolves customer person according to its identifier
	 *
	 * @param aCustomerPersonId Customer person identifier
	 * @return Customer person
	 */
	private BCcCustomerPersonEO resolveCustomerPerson(BCcDataId aCustomerPersonId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.NONE);

		return customerPersonEO;
	}

	/**
	 * Resolves customer document according to its identifier
	 *
	 * @param aCustomerDocumentId Customer document identifier
	 * @return Customer document
	 */
	private BCcCustomerDocumentEO resolveCustomerDocument(BCcDataId aCustomerDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerDocumentEO customerDocumentEO = customerDAO.getCustomerDocument(aCustomerDocumentId, LockMode.NONE);

		return customerDocumentEO;
	}

	/**
	 * Resolves customer user according to its identifier
	 *
	 * @param aCustomerUserId Customer user identifier
	 * @return Customer user
	 */
	private BCcCustomerUserEO resolveCustomerUser(BCcDataId aCustomerUserId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerUserEO customerUserEO = customerDAO.getCustomerUser(aCustomerUserId, LockMode.NONE);

		return customerUserEO;
	}

	/**
	 * Resolves customer person according to its identifier
	 *
	 * @param aCustomerContractId Customer person identifier
	 * @return Customer person
	 */
	private BCcCustomerContractEO resolveCustomerContract(BCcDataId aCustomerContractId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEO customerContractEO = customerDAO.getCustomerContract(aCustomerContractId, LockMode.NONE);

		return customerContractEO;
	}

	/**
	 * Resolves customer contract condition
	 *
	 * @param aCustomerContractPeriodId The identifier of the customer contract period
	 * @param aCustomerContractConditionId The identifier of the customer contract condition
	 * @return the customer contract condition or <code>null</code>
	 */
	private BCcCustomerContractConditionEO resolveCustomerContractCondition(
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		if (aCustomerContractConditionId != null) {
			BCcCustomerContractConditionEO customerContractConditionEO = customerDAO.getCustomerContractCondition(
					aCustomerContractConditionId,
					LockMode.NONE);
			return customerContractConditionEO;
		}
		else if (aCustomerContractPeriodId != null) {
			BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.getCustomerContractPeriod(
					aCustomerContractPeriodId,
					LockMode.NONE);
			BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();
			return customerContractConditionEO;
		}
		else {
			return null;
		}
	}

	/**
	 * Resolves customer contract employee certificate according to its identifier
	 *
	 * @param aCustomerContractEmployeeCertificateId Customer contract employee certificate identifier
	 * @return the customer contract employee certificate
	 */
	private BCcCustomerContractEmployeeCertificateEO resolveCustomerContractEmployeeCertificate(
			BCcDataId aCustomerContractEmployeeCertificateId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractEmployeeCertificateEO customerContractEmployeeCertificateEO = customerDAO.getCustomerContractEmployeeCertificate(
				aCustomerContractEmployeeCertificateId,
				LockMode.NONE);

		return customerContractEmployeeCertificateEO;
	}

	private BCcCustomerContractStateAndResponsibleRoles[] resolveAvailableCustomerContractBonusStateList(Set<BCnUserRole> aManagerUserRoleSet) {

		if (DEFAULT_CUSTOMER_CONTRACT_MANAGER_USER_ROLE_SET.equals(aManagerUserRoleSet)) {
			return DEFAULT_AVAILABLE_CUSTOMER_CONTRACT_BONUS_STATES;
		}

		List<BCcCustomerContractStateAndResponsibleRoles> customerContractStateList = createDefaultAvailableCustomerContractBonusStateList(
				aManagerUserRoleSet);

		return customerContractStateList.toArray(new BCcCustomerContractStateAndResponsibleRoles[0]);

	}

	private BCcCustomerContractStateAndResponsibleRoles[] resolveAvailableCustomerContractStates(Set<BCnUserRole> aManagerUserRoleSet) {

		if (DEFAULT_CUSTOMER_CONTRACT_MANAGER_USER_ROLE_SET.equals(aManagerUserRoleSet)) {
			return DEFAULT_AVAILABLE_CUSTOMER_CONTRACT_STATES;
		}

		List<BCcCustomerContractStateAndResponsibleRoles> customerContractStateList = createDefaultAvailableCustomerContractStates(
				aManagerUserRoleSet);

		return customerContractStateList.toArray(new BCcCustomerContractStateAndResponsibleRoles[0]);

	}

	private static List<BCcCustomerContractStateAndResponsibleRoles> createDefaultAvailableCustomerContractBonusStateList(Set<BCnUserRole> aManagerUserRoleSet) {

		BCnUserRole[] managerUserRoles = aManagerUserRoleSet.toArray(new BCnUserRole[0]);

		List<BCcCustomerContractStateAndResponsibleRoles> contractStateList = new ArrayList<>();
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.CREATING));
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.APPLIED));
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.RECOMMENDED));
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(
				BCnCustomerContractState.BACK_OFFICE_PROCESSING,
				managerUserRoles));
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(
				BCnCustomerContractState.SENT_TO_KAM,
				managerUserRoles));
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(
				BCnCustomerContractState.SENT_TO_CUSTOMER,
				managerUserRoles));
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(
				BCnCustomerContractState.RELEASED,
				managerUserRoles));
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.ACTIVE));
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.EXPIRED));

		return contractStateList;
	}

	private static List<BCcCustomerContractStateAndResponsibleRoles> createDefaultAvailableCustomerContractStates(Set<BCnUserRole> aManagerUserRoleSet) {

		List<BCcCustomerContractStateAndResponsibleRoles> contractStateList = createDefaultAvailableCustomerContractBonusStateList(
				aManagerUserRoleSet);

		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.REFUSED));
		contractStateList.add(BCcCustomerContractStateAndResponsibleRoles.create(BCnCustomerContractState.CANCELED));
		return contractStateList;
	}

	private static final class BCcCustomerContractStateAndResponsibleRoles {

		private final BCnCustomerContractState customerContractState;
		private final BCnUserRole[] responsibleUserRoles;

		/**
		 * Creates {@link BCcCustomerContractStateAndResponsibleRoles}
		 *
		 * @param aCustomerContractState The customer contract state
		 * @param aResponsibleUserRoles Array of the responsible user roles
		 * @return Instance of {@link BCcCustomerContractStateAndResponsibleRoles}
		 */
		public static BCcCustomerContractStateAndResponsibleRoles create(
				BCnCustomerContractState aCustomerContractState,
				BCnUserRole... aResponsibleUserRoles) {
			return new BCcCustomerContractStateAndResponsibleRoles(aCustomerContractState, aResponsibleUserRoles);
		}

		/**
		 * Constructs {@link BCcCustomerContractStateAndResponsibleRoles}
		 *
		 * @param aCustomerContractState The customer contract state
		 * @param aResponsibleUserRoles Array of the responsible user roles
		 */
		private BCcCustomerContractStateAndResponsibleRoles(
				BCnCustomerContractState aCustomerContractState,
				BCnUserRole... aResponsibleUserRoles) {
			super();
			if (aCustomerContractState == null) {
				throw new IllegalArgumentException("The customer contract state is missing");
			}

			customerContractState = aCustomerContractState;
			responsibleUserRoles = aResponsibleUserRoles;
		}

		/**
		 * @return the customerContractState
		 */
		public BCnCustomerContractState getCustomerContractState() {
			return customerContractState;
		}

		/**
		 * @return the responsibleUserRoles
		 */
		public BCnUserRole[] getResponsibleUserRoles() {
			return responsibleUserRoles;
		}

	}

}
