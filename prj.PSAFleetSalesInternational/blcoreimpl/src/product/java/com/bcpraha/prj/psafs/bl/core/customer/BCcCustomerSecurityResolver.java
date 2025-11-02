package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerProtocolCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCcGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerReportDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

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

	@Autowired
	private BCiCustomerCoreService customerCoreService;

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
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER.equals(aSecurityAction)) {
			return resolveCustomerModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.DELETE_CUSTOMER.equals(aSecurityAction)) {
			return resolveCustomerDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.SCHEDULE_EXTERNAL_SYSTEM_CUSTOMER_DATA_EXPORT.equals(aSecurityAction)) {
			return resolveExternalSystemCustomerDataExportSchedulingPermissionLevel(aSessionUser, aDataId);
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
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_CARE_TYPE.equals(aSecurityAction)) {
			return resolveCustomerCareTypeModificationPermissionLevel(aSessionUser, aDataId);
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
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY_DATA.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_SUBSIDIARY_DATA.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY_LIST.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_SUBSIDIARY_LIST.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER_SUBSIDIARY.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_SUBSIDIARY.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.DELETE_CUSTOMER_SUBSIDIARY.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_SUBSIDIARY_DATA_IMPORT_TEMPLATE.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryDataImportTemplateGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.IMPORT_CUSTOMER_SUBSIDIARY_DATA.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryDataImportingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_REPORT.equals(aSecurityAction)) {
			return resolveCustomerReportViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_REPORT.equals(aSecurityAction)) {
			return resolveCustomerReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.GENERATE_CUSTOMER_LEASER_PROTOCOL_CAR_MODEL_VERSION_REPORT.equals(aSecurityAction)) {
			return resolveCustomerLeaserProtocolCarModelVersionReportGenerationPermissionLevel(aSessionUser, aDataId);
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
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_RRDI_NUMBER_RELATION_LIST.equals(aSecurityAction)) {
			return resolveCustomerRrdiNumberRelationListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_RRDI_NUMBER_RELATION_LIST.equals(aSecurityAction)) {
			return resolveCustomerRrdiNumberRelationListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_RRDI_NUMBER_RELATION.equals(aSecurityAction)) {
			return resolveCustomerRrdiNumberRelationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER_RRDI_NUMBER_RELATION.equals(aSecurityAction)) {
			return resolveCustomerRrdiNumberRelationCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.DEACTIVATE_CUSTOMER_RRDI_NUMBER_RELATION.equals(aSecurityAction)) {
			return resolveCustomerRrdiNumberRelationDeactivationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_LIST.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_PAYMENT_TERM_LIST.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.CREATE_CUSTOMER_PAYMENT_TERM.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_PAYMENT_TERM.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.RELEASE_CUSTOMER_PAYMENT_TERM.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermReleasingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.CANCEL_CUSTOMER_PAYMENT_TERM.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermCancellationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.TERMINATE_CUSTOMER_PAYMENT_TERM.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermTerminationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermApprovalListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermApprovalListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermApprovalAuthorizationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSecurityAction.MODIFY_CUSTOMER_PAYMENT_TERM_APPROVAL_AUTHORIZATION.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermApprovalAuthorizationModificationPermissionLevel(aSessionUser, aDataId);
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
			return resolveCustomerCreationPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.CREATE_SIMPLIFIED_CUSTOMER.equals(aSecurityAction)) {
			return resolveSimplifiedCustomerCreationPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.UPDATE_CUSTOMERS.equals(aSecurityAction)) {
			return resolveCustomersUpdatePermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.IMPORT_CUSTOMER_SUBSIDIARY_GLOBAL_DATA.equals(aSecurityAction)) {
			return resolveCustomerSubsidiaryGlobalDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.COPY_CUSTOMER_PROFILES_FOR_NEW_YEAR.equals(aSecurityAction)) {
			return resolveCustomerProfilesCopyForNewYearPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermApprovalListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnCustomerSecurityAction.EXPORT_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST.equals(aSecurityAction)) {
			return resolveCustomerPaymentTermApprovalListExportPermissionLevel(aSessionUser, null);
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
	public BCnPermissionLevel resolveCustomerCreationPermissionLevel(
			BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.CREATE_CUSTOMER);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSimplifiedCustomerCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.CREATE_SIMPLIFIED_CUSTOMER);

		/* HPTASK simon.kohout 22.06.2022 9:26 market restriction */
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

		Date createDate = customerEO.getCreateDate();
		if (createDate == null || System.currentTimeMillis() - createDate.getTime() > BCsDateTimeUtils.MILLISECONDS_PER_DAY * 60) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		boolean referenced = customerDAO.resolveIsCustomerReferenced(aCustomerId);
		if (referenced) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (!BCnUserRole.SUPERVISOR.equals(currentUserRole) && !BCnUserRole.NATIONAL_BACK_OFFICE.equals(currentUserRole)) {
			if (!BCsObjectUtils.objectsEqual(customerEO.getCreateUserId(), aSessionUser.getUserId())
					|| StringUtils.isNotEmpty(customerEO.getCustomerNationalIdent())) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		boolean isCustomerExported = BCsCommonDaoUtils.isDataExported(customerEO.getExternalCustomerCollection());
		if (isCustomerExported) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemCustomerDataExportSchedulingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.SCHEDULE_EXTERNAL_SYSTEM_CUSTOMER_DATA_EXPORT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.OVERVIEW_CUSTOMERS_OF_OTHER_USERS);
		return permissionLevel;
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
	public BCnPermissionLevel resolveCustomerCarePublicCompanyFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareCustomerBranchFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareCustomerActivityCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareCustomerBusinessClassificationFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareCustomerCategoryFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareCustomerBranchExperienceFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareCustomerBranchExperienceCommentFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareCustomerTrafficLightFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareCustomerTrafficLightCommentFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareExternalIfdbCustomerIdentificationFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		if (aCustomerId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveCustomerCareDataFieldPermissionLevel(aSessionUser, aCustomerId, null);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!BCnUserRole.SUPERVISOR.equals(aSessionUser.getCurrentUserRole())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerCareDataFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId,
			Boolean aIsC1stCustomerManagementSupported) {

		BCnPermissionLevel permissionLevel;
		BCcMarketEO marketEO;
		if (aCustomerId != null) {
			permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_CARE_DATA);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return BCnPermissionLevel.DISABLED;
			}

			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

			marketEO = customerEO.getMarket();
		}
		else {
			permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.CREATE_CUSTOMER);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return BCnPermissionLevel.DISABLED;
			}

			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			marketEO = systemDAO.getMarket(aSessionUser.getCurrentMarketId());
		}

		if (aIsC1stCustomerManagementSupported != null) {
			if (aIsC1stCustomerManagementSupported != marketEO.isC1stCustomerManagementSupported()) {
				return BCnPermissionLevel.DISABLED;
			}
		}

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
	public BCnPermissionLevel resolveCustomerProfileEmployeeCountFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerProfileFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerProfileIsPsaSupplierFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerProfileFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerProfileNationalTurnoverFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerProfileFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerProfileSupplierTurnoverFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerProfileFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerProfileFirstContactDateFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerProfileFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerProfileCurrencyFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveCustomerProfileFieldPermissionLevel(aSessionUser, aCustomerId, false);
	}

	private BCnPermissionLevel resolveCustomerProfileFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Boolean aIsC1stCustomerManagementSupported) {

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		if (aIsC1stCustomerManagementSupported != null) {
			if (aIsC1stCustomerManagementSupported != customerEO.getMarket().isC1stCustomerManagementSupported()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCnPermissionLevel permissionLevel = resolveCustomerProfileDataModificationPermissionLevel(aSessionUser, aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerScoringInfoViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCiMarketMandantCondition marketMandantCondition = BCsCommonSecurityUtils.resolveMarketMandantCondition(
				aSessionUser,
				getDaoManager(),
				null,
				true,
				null,
				null,
				true);

		List<BCcSystemConfigurationEO> systemConfigurationList = systemDAO.getSystemConfigurationList(
				marketMandantCondition,
				customerEO.getMarketId(),
				null,
				null,
				null,
				true);

		if (systemConfigurationList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveCustomerProfileFieldPermissionLevel(aSessionUser, aCustomerId, null);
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



	/* Customer subsidiary */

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
	public BCnPermissionLevel resolveExternalSlaveCustomerDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.DOWNLOAD_EXTERNAL_SLAVE_CUSTOMER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSubsidiaryPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY_LIST,
				aCustomerId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSubsidiaryPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.EXPORT_CUSTOMER_SUBSIDIARY_LIST,
				aCustomerId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerRelationId) {
		BCnPermissionLevel permissionLevel = resolveCustomerSubsidiaryPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_SUBSIDIARY,
				aCustomerRelationId,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSubsidiaryPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.CREATE_CUSTOMER_SUBSIDIARY,
				aCustomerId,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerRelationId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSubsidiaryPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_SUBSIDIARY,
				aCustomerRelationId,
				null,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerRelationId) {
		BCnPermissionLevel permissionLevel = resolveCustomerSubsidiaryPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.DELETE_CUSTOMER_SUBSIDIARY,
				aCustomerRelationId,
				true,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryDataImportTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSubsidiaryPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_SUBSIDIARY_DATA_IMPORT_TEMPLATE,
				aCustomerId,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryDataImportingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSubsidiaryPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.IMPORT_CUSTOMER_SUBSIDIARY_DATA,
				aCustomerId,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSubsidiaryGlobalDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.IMPORT_CUSTOMER_SUBSIDIARY_GLOBAL_DATA);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerSubsidiaryPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnCustomerSecurityAction aSecurityAction,
			BCcDataId aCustomerId,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, aWritableAccess);

		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			BCnCustomerRelationType customerRelationType = customerEO.getCustomerRelationType();

			if (BCnCustomerRelationType.SLAVE.equals(customerRelationType)) {
				permissionLevel = BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerSubsidiaryPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnCustomerSecurityAction aSecurityAction,
			BCcDataId aCustomerRelationId,
			Boolean aIsValidSinceInFuture,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerRelationEO customerRelationEO = resolveCustomerRelation(aCustomerRelationId);
		permissionLevel = validateCustomerSubsidiaryAccess(aSessionUser, customerRelationEO, aWritableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO masterCustomerEO = customerRelationEO.getMasterCustomer();
		BCnCustomerRelationType customerRelationType = masterCustomerEO.getCustomerRelationType();
		if (BCnCustomerRelationType.SLAVE.equals(customerRelationType)) {
			permissionLevel = BCnPermissionLevel.HIDDEN;
		}

		if (aIsValidSinceInFuture != null) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			if (aIsValidSinceInFuture) {
				return currentDate.before(customerRelationEO.getValidSince()) ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
			}
			else {
				return !currentDate.before(customerRelationEO.getValidSince()) ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	/**
	 * Validates whether the customer is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerRelationEO Tested customer relation
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerSubsidiaryAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerRelationEO aCustomerRelationEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCustomerSubsidiaryAccess(
				aSessionUser,
				getDaoManager(),
				aCustomerRelationEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	@Override
	public BCnPermissionLevel resolveCustomersUpdatePermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.UPDATE_CUSTOMERS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerProfilesCopyForNewYearPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.COPY_CUSTOMER_PROFILES_FOR_NEW_YEAR);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerReportViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.VIEW_CUSTOMER_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.GENERATE_CUSTOMER_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerLeaserProtocolCarModelVersionReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.GENERATE_CUSTOMER_LEASER_PROTOCOL_CAR_MODEL_VERSION_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		if (!customerEO.getMarket().isCapReferenceSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerReportDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerReportDocumentId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.DOWNLOAD_CUSTOMER_REPORT_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerReportDocumentEO customerReportDocumentEO = resolveCustomerReportDocument(aCustomerReportDocumentId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerReportDocumentEO.getCustomer(), false);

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
	public BCnPermissionLevel resolveCustomerProtocolStatisticsViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerFieldViewingPermissionLevel(aSessionUser, aCustomerId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (BCnUserRoleGroup.DEALER.equals(aSessionUser.getCurrentUserRoleGroup())) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		BCcCustomerEO masterCustomerEO = customerEO.getMasterCustomer();
		if (masterCustomerEO != null) {
			return BCnPermissionLevel.HIDDEN;
		}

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
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressCustomerNationalIdentFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressCustomerVatIdentFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressCustomerLegalNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressCustomerCommercialNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressDunsNumberFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressCustomerTypeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel customerAddressDataModificationPermissionLevel = resolveCustomerAddressDataModificationPermissionLevel(
				aSessionUser,
				aCustomerId);
		if (!BCnPermissionLevel.ENABLED.equals(customerAddressDataModificationPermissionLevel)) {
			return customerAddressDataModificationPermissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		BCcCustomerEO masterCustomerEO = customerEO.getMasterCustomer();
		if (masterCustomerEO != null) {
			return BCnPermissionLevel.DISABLED;
		}

		return customerEO.getCustomerProtocolStatisticsCollection().isEmpty() ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.MODIFY_CUSTOMER_CARE_TYPE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO masterCustomerEO = customerEO.getMasterCustomer();
		if (masterCustomerEO != null) {
			if (BCsObjectUtils.objectsEqual(masterCustomerEO.getCustomerCareType(), customerEO.getCustomerCareType())) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (customerEO.getMarket().isInternationalMarket()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressCustomerBusinessTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, null, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressIsLeaserFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, null, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressTcoFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, null, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressCcbFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, null, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressStreetFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressStreetNumberFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressCityFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressZipFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressProvinceFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressCountryFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddress1FieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddress2FieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressPhoneFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressFaxFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressEmailFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressWwwFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerAddressLanguageFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, null, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDvlaListFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerAddressFieldPermissionLevel(aSessionUser, aCustomerId, null, true);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerAddressFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Boolean aIsC1stCustomerManagementSupported,
			Boolean aIsDvlaSupported) {

		BCcMarketEO marketEO;
		if (aCustomerId != null) { // validate access for the market of the customer
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			marketEO = customerEO.getMarket();
		}
		else { // validate access for the market of the session user
			BCcDataId marketId = aSessionUser.getCurrentMarketId();
			marketEO = resolveMarket(marketId);
		}

		if (aIsDvlaSupported != null) {
			if (aIsDvlaSupported != marketEO.isDvlaSupported()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (aIsC1stCustomerManagementSupported != null) {
			if (aIsC1stCustomerManagementSupported != marketEO.isC1stCustomerManagementSupported()) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		BCnPermissionLevel permissionLevel;
		if (aCustomerId != null) {
			permissionLevel = resolveCustomerAddressDataModificationPermissionLevel(
					aSessionUser,
					aCustomerId);
		}
		else {
			permissionLevel = resolveCustomerCreationPermissionLevel(aSessionUser);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveCustomerCareKamDistrictFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCustomerCareType aCustomerCareType) {

		BCnPermissionLevel permissionLevel = resolveCustomerCareFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerId,
				aCustomerCareType,
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCareSalesAreaFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCustomerCareType aCustomerCareType) {

		BCnPermissionLevel permissionLevel = resolveCustomerCareFieldModificationPermissionLevel(
				aSessionUser,
				aCustomerId,
				aCustomerCareType,
				BCnCustomerCareType.DEALER);

		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerCareFieldModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCustomerCareType aCustomerCareType,
			BCnCustomerCareType aRequiredCustomerCareType) {

		if (aRequiredCustomerCareType != null) {
			BCnCustomerCareType customerCareType;
			if (aCustomerId != null) {
				BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
				customerCareType = customerEO.getCustomerCareType();

				if (aCustomerCareType != null && !BCsObjectUtils.objectsEqual(customerCareType, aCustomerCareType)) {
					throw new IllegalArgumentException("Invalid customer care type!");
				}
			}
			else {
				customerCareType = aCustomerCareType;
			}

			if (customerCareType != null && !BCsObjectUtils.objectsEqual(customerCareType, aRequiredCustomerCareType)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCnPermissionLevel permissionLevel = aCustomerId == null
				? resolveCustomerCreationPermissionLevel(aSessionUser)
				: resolveCustomerCareDataModificationPermissionLevel(aSessionUser, aCustomerId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSalesAreaModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSalesAreaId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSalesAreaPermissionLevel(aSessionUser, aCustomerSalesAreaId, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSalesAreaDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSalesAreaId) {
		BCnPermissionLevel permissionLevel = resolveCustomerSalesAreaPermissionLevel(aSessionUser, aCustomerSalesAreaId, true);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerSalesAreaPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSalesAreaId,
			boolean aCustomerSalesAreaIsNotUsed) {

		BCcCustomerSalesAreaEO customerSalesAreaEO;
		BCcDataId customerId = null;
		if (aCustomerSalesAreaId != null) {
			customerSalesAreaEO = resolveCustomerSalesArea(aCustomerSalesAreaId);
			customerId = customerSalesAreaEO.getCustomer().getCustomerId();
		}
		else {
			customerSalesAreaEO = null;
		}

		BCnPermissionLevel permissionLevel = resolveCustomerCareFieldModificationPermissionLevel(
				aSessionUser,
				customerId,
				null,
				BCnCustomerCareType.DEALER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel) || customerSalesAreaEO == null) {
			return permissionLevel;
		}

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				customerSalesAreaEO);

		permissionLevel = resolvePermissionLevel(securityAccessType, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerSalesAreaIsNotUsed) {
			BCcCustomerEO customerEO = customerSalesAreaEO.getCustomer();
			boolean protocolExist = customerEO.getProtocolCollection().stream().anyMatch(e -> {
				BCcProtocolTypeEO protocolTypeEO = e.getProtocolBaseCondition().getProtocolType();
				return BCsObjectUtils.objectsEqual(protocolTypeEO.getMarketMandant(), customerSalesAreaEO.getMarketMandant());
			});

			if (protocolExist) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveCustomerSalesAreaSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWritableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWritableAccess);
		return generalMarketMandantSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveCustomerDirectCareViewingPermissionLevel(BCiSessionUser aSessionUser) {

		if (BCnUserRoleGroup.DEALER.equals(aSessionUser.getCurrentUserRole().getUserRoleGroup())) {
			return BCnPermissionLevel.DISABLED;
		}
		else {
			return BCnPermissionLevel.ENABLED;
		}
	}

	@Override
	public BCnPermissionLevel resolveCustomerClassificationNameViewingPermissionLevel(BCiSessionUser aSessionUser) {

		if (BCnUserRoleGroup.DEALER.equals(aSessionUser.getCurrentUserRole().getUserRoleGroup())) {
			return BCnPermissionLevel.DISABLED;
		}
		else {
			return BCnPermissionLevel.ENABLED;
		}
	}

	@Override
	public BCnPermissionLevel resolveCustomerProfileFieldsViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.ENABLED;

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerProtocolStatisticsFieldsViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.ENABLED;

		BCnUserRoleGroup currentUserRoleGroup = aSessionUser.getCurrentUserRoleGroup();

		if (BCnUserRoleGroup.DEALER.equals(currentUserRoleGroup)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCarCountFieldViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.ENABLED;

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermFieldsViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.ENABLED;

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aCustomerId);
	}

	@Override
	public BCiCustomerSecurityCondition resolveCustomerSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		return resolveCustomerSecurityCondition(aSessionUser, true, aWriteableAccess);
	}

	@Override
	public BCiCustomerSecurityCondition resolveCustomerSecurityCondition(
			BCiSessionUser aSessionUser,
			Boolean aIsProtocolManagementSupported,
			boolean aWriteableAccess) {

		BCiMarketCondition marketCondition = BCsCommonSecurityUtils.resolveMarketCondition(
				aSessionUser,
				getDaoManager(),
				false,
				aIsProtocolManagementSupported,
				null);

		BCnCustomerCareType customerCareType = BCsCommonSecurityUtils.resolveAvailableCustomerCareType(aSessionUser, aWriteableAccess);
		List<BCnSalesAreaType> salesAreaTypeList = BCsCommonSecurityUtils.resolveAvailableSalesAreaTypeList(aSessionUser, aWriteableAccess);

		BCiCustomerProtocolCondition customerProtocolCondition = BCsCommonSecurityUtils.resolveCustomerProtocolCondition(
				aSessionUser,
				getDaoManager(),
				aWriteableAccess);

		return new BCcCustomerSecurityCondition(
				marketCondition,
				customerCareType,
				salesAreaTypeList,
				customerProtocolCondition);
	}

	@Override
	public BCiCustomerFieldSecurityCondition resolveCustomerFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aCustomerProtocolRequired) {

		List<BCnCustomerField> mandatoryFieldList = new ArrayList<>();
		List<BCnCustomerField> recommendedFieldList = new ArrayList<>();
		List<BCnCustomerField> optionalFieldList = new ArrayList<>();

		BCcMarketEO marketEO = resolveMarket(aSessionUser.getCurrentMarketId());
		boolean c1stCustomerManagementSupported = marketEO.isC1stCustomerManagementSupported();

		if (aCustomerProtocolRequired) {
			mandatoryFieldList.add(BCnCustomerField.CUSTOMER_NATIONAL_IDENT);
			mandatoryFieldList.add(BCnCustomerField.CUSTOMER_CATEGORY);
			mandatoryFieldList.add(BCnCustomerField.CUSTOMER_TRAFFIC_LIGHT);
		}
		else {
			recommendedFieldList.add(BCnCustomerField.CUSTOMER_NATIONAL_IDENT);
			recommendedFieldList.add(BCnCustomerField.CUSTOMER_CATEGORY);
			recommendedFieldList.add(BCnCustomerField.CUSTOMER_TRAFFIC_LIGHT);
		}

		mandatoryFieldList.add(BCnCustomerField.CUSTOMER_BUSINESS_TYPE);

		if (aCustomerProtocolRequired || !c1stCustomerManagementSupported) {
			mandatoryFieldList.add(BCnCustomerField.CUSTOMER_LEGAL_NAME);
			mandatoryFieldList.add(BCnCustomerField.CUSTOMER_COMMERCIAL_NAME);
			mandatoryFieldList.add(BCnCustomerField.STREET);
			mandatoryFieldList.add(BCnCustomerField.CITY);
			mandatoryFieldList.add(BCnCustomerField.ZIP);
			mandatoryFieldList.add(BCnCustomerField.COUNTRY);
		}
		else {
			recommendedFieldList.add(BCnCustomerField.CUSTOMER_LEGAL_NAME);
			recommendedFieldList.add(BCnCustomerField.CUSTOMER_COMMERCIAL_NAME);
			recommendedFieldList.add(BCnCustomerField.STREET);
			recommendedFieldList.add(BCnCustomerField.CITY);
			recommendedFieldList.add(BCnCustomerField.ZIP);
			recommendedFieldList.add(BCnCustomerField.COUNTRY);

		}
		recommendedFieldList.add(BCnCustomerField.PHONE);
		recommendedFieldList.add(BCnCustomerField.STREET_NUMBER);
		recommendedFieldList.add(BCnCustomerField.CUSTOMER_BRANCH);
		recommendedFieldList.add(BCnCustomerField.WWW);

		if (!c1stCustomerManagementSupported) {
			recommendedFieldList.add(BCnCustomerField.EMPLOYEE_COUNT);
		}

		return new BCcCustomerFieldSecurityCondition(mandatoryFieldList, recommendedFieldList, optionalFieldList);
	}

	@Override
	public boolean resolveAllCustomerMandatoryFieldsFilled(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			boolean aCustomerProtocolRequired) {

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);

		boolean mandatoryFieldsFilled = resolveAllCustomerMandatoryFieldsFilled(
				aSessionUser,
				customerEO,
				aCustomerProtocolRequired);
		return mandatoryFieldsFilled;
	}

	@Override
	public BCiCustomerMandatoryFieldsStatus resolveCustomerMandatoryFieldsStatus(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			boolean aCustomerProtocolRequired) {

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		return resolveCustomerMandatoryFieldsStatus(aSessionUser, customerEO, aCustomerProtocolRequired);
	}

	private BCiCustomerMandatoryFieldsStatus resolveCustomerMandatoryFieldsStatus(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			boolean aCustomerProtocolRequired) {

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = resolveCustomerFieldSecurityCondition(
				aSessionUser,
				aCustomerProtocolRequired);
		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = resolveCustomerPersonFieldSecurityCondition(
				aSessionUser,
				aCustomerProtocolRequired);

		List<BCnCustomerField> customerMandatoryFieldList = customerFieldSecurityCondition.getMandatoryFieldList();
		List<BCnCustomerPersonField> customerPersonMandatoryFieldList = customerPersonFieldSecurityCondition.getMandatoryFieldList();

		List<BCnCustomerField> missingCustomerFieldsList = customerMandatoryFieldList.stream()
				.filter(e -> !resolveCustomerFieldFilled(aCustomerEO, e))
				.collect(Collectors.toList());

		BCcCustomerPersonEO mainCustomerPersonEO = aCustomerEO.getMainCustomerPerson();

		List<BCnCustomerPersonField> missingCustomerPersonFieldsList;
		if (mainCustomerPersonEO != null) {
			missingCustomerPersonFieldsList = customerPersonMandatoryFieldList.stream()
					.filter(e -> !resolveCustomerPersonFieldFilled(mainCustomerPersonEO, e))
					.collect(Collectors.toList());
		}
		else {
			missingCustomerPersonFieldsList = Collections.emptyList();
		}

		return new BCcCustomerMandatoryFieldsStatus(
				missingCustomerFieldsList.isEmpty() && missingCustomerPersonFieldsList.isEmpty(),
				false,
				missingCustomerFieldsList,
				missingCustomerPersonFieldsList);
	}

	/**
	 * Resolves whether all customer mandatory fields have been filled
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer EO
	 * @param aCustomerProtocolRequired Indicates whether securities are calculated for the customer
	 * 		with customer protocols
	 * @return <code>true</code> if the fields are filled; otherwise <code>false</code>
	 */
	private boolean resolveAllCustomerMandatoryFieldsFilled(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			boolean aCustomerProtocolRequired) {

		BCiCustomerFieldSecurityCondition customerFieldSecurityCondition = resolveCustomerFieldSecurityCondition(
				aSessionUser,
				aCustomerProtocolRequired);

		List<BCnCustomerField> customerMandatoryFieldList = customerFieldSecurityCondition.getMandatoryFieldList();
		boolean missingCustomerFieldExist = customerMandatoryFieldList.stream()
				.anyMatch(customerField -> !resolveCustomerFieldFilled(aCustomerEO, customerField));
		if (missingCustomerFieldExist) {
			return false;
		}

		BCiCustomerPersonFieldSecurityCondition customerPersonFieldSecurityCondition = resolveCustomerPersonFieldSecurityCondition(
				aSessionUser,
				aCustomerProtocolRequired);

		List<BCnCustomerPersonField> customerPersonMandatoryFieldList = customerPersonFieldSecurityCondition.getMandatoryFieldList();
		BCcCustomerPersonEO mainCustomerPersonEO = aCustomerEO.getMainCustomerPerson();
		if (mainCustomerPersonEO == null) {
			return true;
		}

		boolean missingCustomerPersonFieldExist = customerPersonMandatoryFieldList.stream()
				.anyMatch(customerPersonField -> !resolveCustomerPersonFieldFilled(mainCustomerPersonEO, customerPersonField));

		return !missingCustomerPersonFieldExist;
	}

	/**
	 * Resolves whether the customer field is filled or not
	 *
	 * @param aCustomerEO Customer EO
	 * @param aCustomerField Customer field
	 * @return <code>true</code> if the customer field is filled; otherwise <code>false</code>
	 */
	private boolean resolveCustomerFieldFilled(BCcCustomerEO aCustomerEO, BCnCustomerField aCustomerField) {

		if (BCnCustomerField.CUSTOMER_NATIONAL_IDENT.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getCustomerNationalIdent());
		}
		else if (BCnCustomerField.CUSTOMER_LEGAL_NAME.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getCustomerLegalName());
		}
		else if (BCnCustomerField.CUSTOMER_COMMERCIAL_NAME.equals(aCustomerField)) {
			return !StringUtils.isEmpty(aCustomerEO.getCustomerCommercialName());
		}
		else if (BCnCustomerField.CUSTOMER_BUSINESS_TYPE.equals(aCustomerField)) {
			return aCustomerEO.getCustomerBusinessType() != null;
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
		else if (BCnCustomerField.COUNTRY.equals(aCustomerField)) {
			return aCustomerEO.getCountry() != null;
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
		else if (BCnCustomerField.CUSTOMER_BRANCH.equals(aCustomerField)) {
			return aCustomerEO.getCustomerBranch() != null;
		}
		else if (BCnCustomerField.CUSTOMER_CATEGORY.equals(aCustomerField)) {
			return aCustomerEO.getCustomerCategory() != null;
		}
		else if (BCnCustomerField.CUSTOMER_TRAFFIC_LIGHT.equals(aCustomerField)) {
			return aCustomerEO.getCustomerTrafficLight() != null;
		}
		else if (BCnCustomerField.EMPLOYEE_COUNT.equals(aCustomerField)) {
			return aCustomerEO.getEmployeeCount() != null;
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
		else if (BCnCustomerPersonField.BUSINESS_PHONE.equals(aCustomerPersonField)) {
			return !StringUtils.isEmpty(aCustomerPersonEO.getBusinessPhone());
		}
		else if (BCnCustomerPersonField.EMAIL.equals(aCustomerPersonField)) {
			return !StringUtils.isEmpty(aCustomerPersonEO.getEmail());
		}
		else {
			throw new IllegalArgumentException("Unknown customer person field [" + aCustomerPersonField + "]!");
		}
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
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCustomerAccess(aSessionUser, getDaoManager(), aCustomerEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerPersonPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON_LIST,
				null,
				aCustomerId,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerPersonPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.EXPORT_CUSTOMER_PERSON_LIST,
				null,
				aCustomerId,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonsViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveCustomerPersonPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON,
				null,
				aCustomerId,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPersonPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PERSON,
				aCustomerPersonId,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPersonPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.CREATE_CUSTOMER_PERSON,
				null,
				aCustomerId,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPersonPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_PERSON,
				null,
				aCustomerId,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPersonPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_PERSON,
				aCustomerPersonId,
				null,
				false,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerPersonEO customerPersonEO = resolveCustomerPerson(aCustomerPersonId);
		BCcConsentToPersonalDataProcessingEO consentToPersonalDataProcessingEO = customerPersonEO.getLastConsentToPersonalDataProcessing();
		if ((consentToPersonalDataProcessingEO != null) && Boolean.FALSE.equals(consentToPersonalDataProcessingEO.getConsentGiven())) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPersonDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPersonPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.DELETE_CUSTOMER_PERSON,
				aCustomerPersonId,
				null,
				false,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		boolean referenced = customerDAO.resolveIsCustomerPersonReferenced(aCustomerPersonId);
		if (referenced) {
			BCcCustomerPersonEO customerPersonEO = resolveCustomerPerson(aCustomerPersonId);

			if (!customerPersonEO.isActive()) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		Long masterCustomerPersonCount = customerDAO.countCustomerPersons(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aCustomerPersonId,
				null,
				null,
				null,
				null,
				null,
				null);

		if (masterCustomerPersonCount != null && masterCustomerPersonCount > 0) {
			return BCnPermissionLevel.DISABLED;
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
	public BCnPermissionLevel resolveSecretaryCustomerPersonModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPersonId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPersonModificationPermissionLevel(aSessionUser, aCustomerPersonId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		Long masterCustomerPersonCount = customerDAO.countCustomerPersons(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aCustomerPersonId,
				null,
				null,
				null,
				null,
				null,
				null);

		if (masterCustomerPersonCount != null && masterCustomerPersonCount > 0) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCiCustomerPersonFieldSecurityCondition resolveCustomerPersonFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aCustomerProtocolRequired) {
		return resolveCustomerPersonFieldSecurityCondition(aSessionUser, aSessionUser.getCurrentMandant(), aCustomerProtocolRequired);
	}

	private BCnPermissionLevel resolveCustomerPersonPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnCustomerSecurityAction aSecurityAction,
			BCcDataId aCustomerPersonId,
			BCcDataId aCustomerId,
			Boolean aIsC1stCustomerManagementSupported,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO;
		if (aCustomerPersonId != null) {
			BCcCustomerPersonEO customerPersonEO = resolveCustomerPerson(aCustomerPersonId);
			customerEO = customerPersonEO.getCustomer();
		}
		else if (aCustomerId != null) {
			customerEO = resolveCustomer(aCustomerId);
		}
		else {
			customerEO = null;
		}

		if (aIsC1stCustomerManagementSupported != null) {
			BCcMarketEO marketEO;
			if (customerEO == null) {
				marketEO = resolveMarket(aSessionUser.getCurrentMarketId());
			}
			else {
				marketEO = customerEO.getMarket();
			}

			if (marketEO.isC1stCustomerManagementSupported() != aIsC1stCustomerManagementSupported) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, aWriteableAccess);

		return permissionLevel;
	}

	@Override
	public BCiCustomerPersonFieldSecurityCondition resolveCustomerPersonFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aCustomerProtocolRequired) {

		List<BCnCustomerPersonField> mandatoryFieldList = new ArrayList<>();
		List<BCnCustomerPersonField> recommendedFieldList = new ArrayList<>();

		mandatoryFieldList.add(BCnCustomerPersonField.LAST_NAME);

		if (aCustomerProtocolRequired) {
			mandatoryFieldList.add(BCnCustomerPersonField.FIRST_NAME);
		}
		else {
			recommendedFieldList.add(BCnCustomerPersonField.FIRST_NAME);
		}
		recommendedFieldList.add(BCnCustomerPersonField.SALUTATION);
		recommendedFieldList.add(BCnCustomerPersonField.BUSINESS_PHONE);
		recommendedFieldList.add(BCnCustomerPersonField.EMAIL);

		return new BCcCustomerPersonFieldSecurityCondition(mandatoryFieldList, recommendedFieldList, Collections.emptyList());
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
	public BCnPermissionLevel resolveCustomerDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnCustomerSecurityAction.DOWNLOAD_CUSTOMER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerDocumentEO customerDocumentEO = resolveCustomerDocument(aCustomerDocumentId);
		permissionLevel = validateCustomerDocumentAccess(aSessionUser, null, customerDocumentEO, false);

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

		return new BCcCustomerDocumentSecurityCondition(null);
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
			if (BCnUserRoleGroup.DEALER.equals(userRole.getUserRoleGroup()) && (aCustomerDocumentEO.isInternal())) {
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

		return permissionLevel;
	}

	/* Customer RRDI number relation */

	@Override
	public BCnPermissionLevel resolveCustomerRrdiNumberRelationListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_RRDI_NUMBER_RELATION_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerRrdiNumberRelationAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerRrdiNumberRelationListExportPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.EXPORT_CUSTOMER_RRDI_NUMBER_RELATION_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerRrdiNumberRelationAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerRrdiNumberRelationViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerRrdiNumberId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_RRDI_NUMBER_RELATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = resolveCustomerRrdiNumber(aCustomerRrdiNumberId);

		BCcCustomerEO customerEO = customerRrdiNumberEO.getCustomer();
		permissionLevel = validateCustomerRrdiNumberRelationAccess(aSessionUser, customerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerRrdiNumberRelationCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.CREATE_CUSTOMER_RRDI_NUMBER_RELATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerRrdiNumberRelationAccess(aSessionUser, customerEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMarketEO marketEO = customerEO.getMarket();

		Set<BCcMandantEO> mandantSet = marketEO.getMarketMandantCollection().stream()
				.map(BCcMarketMandantEO::getMandant).collect(Collectors.toSet());

		customerEO.getCustomerRrdiNumberCollection().stream()
				.filter(BCcCustomerRrdiNumberEO::isActive)
				.forEach(customerRrdiNumber -> mandantSet.remove(customerRrdiNumber.getMandant()));

		if (mandantSet.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerRrdiNumberRelationDeactivationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerRrdiNumberId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.DEACTIVATE_CUSTOMER_RRDI_NUMBER_RELATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = resolveCustomerRrdiNumber(aCustomerRrdiNumberId);
		BCcCustomerEO customerEO = customerRrdiNumberEO.getCustomer();

		permissionLevel = validateCustomerRrdiNumberRelationAccess(aSessionUser, customerEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!customerRrdiNumberEO.isActive()) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcMarketMandantEO marketMandantEO = customerRrdiNumberEO.getMarketMandant();
		if (marketMandantEO.getMarket().isDsRrdiSharedWithCitroen() && BCnMandant.DS.equals(marketMandantEO.getMandant().getMandant())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerRrdiNumberMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerRrdiNumberId) {

		return BCnPermissionLevel.HIDDEN;
	}

	@Override
	public BCnPermissionLevel resolveCustomerRrdiNumberMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerRrdiNumberId) {

		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aCustomerRrdiNumberId);
	}

	@Override
	public BCnPermissionLevel resolveCustomerRrdiNumberFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_RRDI_NUMBER_RELATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerId != null) {
			BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
			permissionLevel = validateCustomerRrdiNumberRelationAccess(aSessionUser, customerEO, false);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
			if (BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	private BCnPermissionLevel validateCustomerRrdiNumberRelationAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			boolean aWritableAccess) {

		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		if (!BCnUserRoleGroup.ADMIN.equals(currentUserRole.getUserRoleGroup())
				&& !BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = validateCustomerAccess(aSessionUser, aCustomerEO, aWritableAccess);

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveCustomerRrdiNumberRelationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		BCiMarketMandantCondition marketMandantCondition = BCsCommonSecurityUtils.resolveMarketMandantCondition(
				aSessionUser,
				getDaoManager(),
				BCnMandantType.PSA,
				true,
				null,
				null,
				true);

		if (aWriteableAccess) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

			Map<BCcDataId, Set<BCcDataId>> marketMandantIdMap = marketMandantCondition.getMarketMandantIdMap();
			marketMandantIdMap.entrySet().stream().filter(e -> {
				BCcDataId marketId = e.getKey();
				Set<BCcDataId> mandantIdSet = e.getValue();

				if (mandantIdSet == null || mandantIdSet.isEmpty()) {
					return false;
				}

				BCcMarketEO marketEO = systemDAO.getMarket(marketId);
				return marketEO.isDsRrdiSharedWithCitroen();
			}).forEach(e -> {
				Set<BCcDataId> mandantIdSet = e.getValue();
				BCcMandantEO dsMandantEO = systemDAO.getMandant(BCnMandant.DS);

				if (!mandantIdSet.contains(dsMandantEO.getMandantId())) {
					BCcMandantEO citroenMandantEO = systemDAO.getMandant(BCnMandant.CITROEN);
					mandantIdSet.remove(citroenMandantEO.getMandantId());
				}
			});

		}

		return new BCcGeneralMarketMandantSecurityCondition(marketMandantCondition);
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.EXPORT_CUSTOMER_PAYMENT_TERM_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerPaymentTermEO customerPaymentTermEO = resolveCustomerPaymentTerm(aCustomerPaymentTermId);
		permissionLevel = validateCustomerPaymentTermAccess(aSessionUser, customerPaymentTermEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.CREATE_CUSTOMER_PAYMENT_TERM);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerEO customerEO = resolveCustomer(aCustomerId);
		permissionLevel = validateCustomerAccess(aSessionUser, customerEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (StringUtils.isEmpty(customerEO.getCustomerVatIdent())) {
			return BCnPermissionLevel.DISABLED;
		}

		boolean openPaymentTermExists = customerEO.getCustomerPaymentTermCollection().stream()
				.filter(e -> !e.getPaymentTermLeadTimeType().isDefault())
				.map(e -> customerCoreService.resolveEffectiveCustomerPaymentTermState(e.getCustomerPaymentTermId()))
				.anyMatch(e -> BCnCustomerPaymentTermState.IN_PROCESS.equals(e) || BCnCustomerPaymentTermState.RUNNING.equals(e));

		if (openPaymentTermExists) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPaymentTermPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.MODIFY_CUSTOMER_PAYMENT_TERM,
				aCustomerPaymentTermId,
				Set.of(BCnCustomerPaymentTermState.IN_PROCESS),
				true);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermReleasingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPaymentTermPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.RELEASE_CUSTOMER_PAYMENT_TERM,
				aCustomerPaymentTermId,
				Set.of(BCnCustomerPaymentTermState.IN_PROCESS),
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermTerminationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermId) {
		BCnPermissionLevel permissionLevel = resolveCustomerPaymentTermPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.TERMINATE_CUSTOMER_PAYMENT_TERM,
				aCustomerPaymentTermId,
				Set.of(BCnCustomerPaymentTermState.ACTIVE),
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermCancellationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermId) {

		BCnPermissionLevel permissionLevel = resolveCustomerPaymentTermPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.CANCEL_CUSTOMER_PAYMENT_TERM,
				aCustomerPaymentTermId,
				Set.of(BCnCustomerPaymentTermState.IN_PROCESS, BCnCustomerPaymentTermState.RUNNING, BCnCustomerPaymentTermState.RELEASED),
				true);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerPaymentTermPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnCustomerSecurityAction aSecurityAction,
			BCcDataId aCustomerPaymentTermId,
			Set<BCnCustomerPaymentTermState> aSupportedStateSet,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerPaymentTermEO customerPaymentTermEO = resolveCustomerPaymentTerm(aCustomerPaymentTermId);
		permissionLevel = validateCustomerPaymentTermAccess(aSessionUser, customerPaymentTermEO, aWritableAccess);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSupportedStateSet != null) {
			boolean isStateSupported = aSupportedStateSet.contains(customerPaymentTermEO.getState());
			if (!isStateSupported && BCnCustomerPaymentTermState.HOLD.equals(customerPaymentTermEO.getState())) {
				BCnCustomerPaymentTermState effectiveState = customerCoreService.resolveEffectiveCustomerPaymentTermState(customerPaymentTermEO.getCustomerPaymentTermId());
				isStateSupported = aSupportedStateSet.contains(effectiveState);
			}
			if (!isStateSupported) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		return permissionLevel;
	}

	/* Customer payment term approval */

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermApprovalListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean isCustomerPaymentTermApprovalAccessible = BCsCommonSecurityUtils.resolveIsCustomerPaymentTermApprovalAccessible(
				aSessionUser,
				getDaoManager());
		if (!isCustomerPaymentTermApprovalAccessible) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (aCustomerPaymentTermApprovalId != null) {
			BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO = resolveCustomerPaymentTermApproval(aCustomerPaymentTermApprovalId);
			permissionLevel = validateCustomerPaymentTermApprovalAccess(aSessionUser, customerPaymentTermApprovalEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermApprovalListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.EXPORT_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerPaymentTermApprovalId != null) {
			BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO = resolveCustomerPaymentTermApproval(aCustomerPaymentTermApprovalId);
			permissionLevel = validateCustomerPaymentTermApprovalAccess(aSessionUser, customerPaymentTermApprovalEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketSecurityCondition resolveCustomerPaymentTermApprovalSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketSecurityCondition generalMarketSecurityCondition = resolveGeneralMarketSecurityCondition(
				aSessionUser,
				true,
				null,
				true,
				aWriteableAccess);
		return generalMarketSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermApprovalAuthorizationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerPaymentTermApprovalAuthorizationEO customerPaymentTermApprovalAuthorizationEO = resolveCustomerPaymentTermApprovalAuthorization(
				aCustomerPaymentTermApprovalAuthorizationId);

		BCnCustomerPaymentTermApprovalAuthorizationState authorizationState = customerPaymentTermApprovalAuthorizationEO.getAuthorizationState();
		if (!BCnCustomerPaymentTermApprovalAuthorizationState.ACCEPTED.equals(authorizationState)
				&& !BCnCustomerPaymentTermApprovalAuthorizationState.REFUSED.equals(authorizationState)) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateCustomerPaymentTermApprovalAuthorizationAccess(
				aSessionUser,
				customerPaymentTermApprovalAuthorizationEO,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerPaymentTermApprovalAuthorizationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSecurityAction.VIEW_CUSTOMER_PAYMENT_TERM_APPROVAL_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerPaymentTermApprovalAuthorizationEO customerPaymentTermApprovalAuthorizationEO = resolveCustomerPaymentTermApprovalAuthorization(
				aCustomerPaymentTermApprovalAuthorizationId);
		permissionLevel = validateCustomerPaymentTermApprovalAuthorizationAccess(
				aSessionUser,
				customerPaymentTermApprovalAuthorizationEO,
				true);

		return permissionLevel;
	}

	/**
	 * Resolves customers according to the customer relations identifier
	 *
	 * @param aCustomerRelationId Customer relation identifier
	 * @return customer relation eo
	 */
	private BCcCustomerRelationEO resolveCustomerRelation(BCcDataId aCustomerRelationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerRelationEO customerRelationEO = customerDAO.getCustomerRelation(aCustomerRelationId, LockMode.NONE);

		return customerRelationEO;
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
	 * Resolves customers report document according to the customers report document identifier
	 *
	 * @param aCustomerReportDocumentId Customer report document identifier
	 * @return customer report document eo
	 */
	private BCcCustomerReportDocumentEO resolveCustomerReportDocument(BCcDataId aCustomerReportDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerReportDocumentEO customerReportDocumentEO = customerDAO.getCustomerReportDocument(aCustomerReportDocumentId, LockMode.NONE);

		return customerReportDocumentEO;
	}

	/**
	 * Resolves customer salesArea according to its identifier
	 *
	 * @param aCustomerSalesAreaId Customer salesArea identifier
	 * @return Customer salesArea
	 */
	private BCcCustomerSalesAreaEO resolveCustomerSalesArea(BCcDataId aCustomerSalesAreaId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerSalesAreaEO customerSalesAreaEO = customerDAO.getCustomerSalesArea(aCustomerSalesAreaId, LockMode.NONE);

		return customerSalesAreaEO;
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
	 * Resolves customer rrdi number according to the customer rrdi numbers identifier
	 *
	 * @param aCustomerRrdiNumberId Customer rrdi number identifier
	 * @return customer rrdi number eo
	 */
	private BCcCustomerRrdiNumberEO resolveCustomerRrdiNumber(BCcDataId aCustomerRrdiNumberId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = customerDAO.getCustomerRrdiNumber(aCustomerRrdiNumberId, LockMode.NONE);

		return customerRrdiNumberEO;
	}

	/**
	 * Resolves customer payment term according to its identifier
	 *
	 * @param aCustomerPaymentTermId Customer payment term identifier
	 * @return Customer payment term
	 */
	private BCcCustomerPaymentTermEO resolveCustomerPaymentTerm(BCcDataId aCustomerPaymentTermId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(aCustomerPaymentTermId, LockMode.NONE);

		return customerPaymentTermEO;
	}

	/**
	 * Validates customer payment term access
	 *
	 * @param aSessionUser session user
	 * @param aCustomerPaymentTermEO customer payment term EO
	 * @param aWritableAccess is writable access
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerPaymentTermAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerPaymentTermEO aCustomerPaymentTermEO,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = validateCustomerAccess(aSessionUser, aCustomerPaymentTermEO.getCustomer(), aWritableAccess);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aWritableAccess && aCustomerPaymentTermEO.getPaymentTermLeadTimeType().isDefault()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	/**
	 * Resolves customer payment term approval according to its identifier
	 *
	 * @param aCustomerPaymentTermApprovalId Customer payment term approval identifier
	 * @return Customer payment term approval
	 */
	private BCcCustomerPaymentTermApprovalEO resolveCustomerPaymentTermApproval(BCcDataId aCustomerPaymentTermApprovalId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO = customerDAO.getCustomerPaymentTermApproval(
				aCustomerPaymentTermApprovalId,
				LockMode.NONE);

		return customerPaymentTermApprovalEO;
	}

	/**
	 * Validates customer payment term approval access
	 *
	 * @param aSessionUser session user
	 * @param aCustomerPaymentTermApprovalEO customer payment term approval EO
	 * @param aWritableAccess is writable access
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerPaymentTermApprovalAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerPaymentTermApprovalEO aCustomerPaymentTermApprovalEO,
			boolean aWritableAccess) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerDAO.getCustomerPaymentTermApprovalMainItem(
				aCustomerPaymentTermApprovalEO.getCustomerPaymentTermApprovalId());

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				customerPaymentTermApprovalItemEO.getCustomerPaymentTerm());

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves customer payment term approval authorization according to its identifier
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationId Customer payment term approval authorization identifier
	 * @return Customer payment term approval authorization
	 */
	private BCcCustomerPaymentTermApprovalAuthorizationEO resolveCustomerPaymentTermApprovalAuthorization(BCcDataId aCustomerPaymentTermApprovalAuthorizationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPaymentTermApprovalAuthorizationEO customerPaymentTermApprovalAuthorizationEO = customerDAO.getCustomerPaymentTermApprovalAuthorization(
				aCustomerPaymentTermApprovalAuthorizationId,
				LockMode.NONE);

		return customerPaymentTermApprovalAuthorizationEO;
	}

	/**
	 * Validates customer payment term approval authorization access
	 *
	 * @param aSessionUser session user
	 * @param aCustomerPaymentTermApprovalAuthorizationEO customer payment term approval authorization EO
	 * @param aWritableAccess is writable access
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerPaymentTermApprovalAuthorizationAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerPaymentTermApprovalAuthorizationEO aCustomerPaymentTermApprovalAuthorizationEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCustomerPaymentTermApprovalAuthorizationAccess(
				aSessionUser,
				aCustomerPaymentTermApprovalAuthorizationEO,
				getDaoManager());

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves market according to its identifier
	 *
	 * @param aMarketId Market identifier
	 * @return Market
	 */
	private BCcMarketEO resolveMarket(BCcDataId aMarketId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		return marketEO;
	}

	private static final class BCcCustomerMandatoryFieldsStatus implements BCiCustomerMandatoryFieldsStatus {

		private final boolean isValid;
		private final boolean isMainCustomerPersonMissing;
		private final List<BCnCustomerField> missingCustomerFieldList;
		private final List<BCnCustomerPersonField> missingCustomerPersonFieldList;

		private BCcCustomerMandatoryFieldsStatus(
				boolean aIsValid,
				boolean aIsMainCustomerPersonMissing,
				List<BCnCustomerField> aMissingCustomerFieldList,
				List<BCnCustomerPersonField> aMissingCustomerPersonFieldList) {
			isValid = aIsValid;
			isMainCustomerPersonMissing = aIsMainCustomerPersonMissing;
			missingCustomerFieldList = aMissingCustomerFieldList;
			missingCustomerPersonFieldList = aMissingCustomerPersonFieldList;
		}

		@Override
		public boolean isValid() {
			return isValid;
		}

		@Override
		public boolean isMainCustomerPersonMissing() {
			return isMainCustomerPersonMissing;
		}

		@Override
		public List<BCnCustomerField> getMissingCustomerFieldList() {
			return missingCustomerFieldList;
		}

		@Override
		public List<BCnCustomerPersonField> getMissingCustomerPersonFieldList() {
			return missingCustomerPersonFieldList;
		}
	}

}
