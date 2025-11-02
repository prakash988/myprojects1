package com.bcpraha.prj.psafs.bl.core.admin;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalProviderManager;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCiExternalCarPoolProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCiExternalIfdbProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEmailNotificationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailTemplateConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

/**
 * <p>
 * Title: {@link BCcAdminSecurityResolver}
 * </p>
 * <p>
 * Description: Security resolver for administration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.10.2013 13:34:51
 */

@Service
public class BCcAdminSecurityResolver extends BCcCommonSecurityResolver<BCnAdminSecurityAction> implements BCiAdminSecurityResolver {

	@Autowired
	private BCiExternalProviderManager externalProviderManager;

	@Override
	public Class<BCnAdminSecurityAction> getSecurityActionClass() {
		return BCnAdminSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnAdminSecurityAction aSecurityAction) {

		if (BCnAdminSecurityAction.VIEW_MARKET_SYSTEM_CONFIGURATION.equals(aSecurityAction)) {
			return resolveMarketSystemConfigurationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_MARKET_SYSTEM_CONFIGURATION_BASE_DATA.equals(aSecurityAction)) {
			return resolveMarketSystemConfigurationBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_MARKET_SYSTEM_CONFIGURATION.equals(aSecurityAction)) {
			return resolveMarketSystemConfigurationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_MARKET_MANDANT_SYSTEM_CONFIGURATION.equals(aSecurityAction)) {
			return resolveMarketMandantSystemConfigurationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_MARKET_MANDANT_SYSTEM_CONFIGURATION.equals(aSecurityAction)) {
			return resolveMarketMandantSystemConfigurationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_EXTERNAL_SYSTEM_CONFIGURATION.equals(aSecurityAction)) {
			return resolveExternalSystemConfigurationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_EMAIL_TEMPLATE_CONFIGURATION.equals(aSecurityAction)) {
			return resolveEmailTemplateConfigurationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_EMAIL_TEMPLATE_CONFIGURATION.equals(aSecurityAction)) {
			return resolveEmailTemplateConfigurationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_EMAIL_TEMPLATE_CONFIGURATION.equals(aSecurityAction)) {
			return resolveEmailTemplateConfigurationDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_USER.equals(aSecurityAction)) {
			return resolveUserViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_USER.equals(aSecurityAction)) {
			return resolveUserModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_KAM_DISTRICT.equals(aSecurityAction)) {
			return resolveKamDistrictViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_KAM_DISTRICT.equals(aSecurityAction)) {
			return resolveKamDistrictModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_KAM_DISTRICT.equals(aSecurityAction)) {
			return resolveKamDistrictDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_SALES_AREA.equals(aSecurityAction)) {
			return resolveSalesAreaViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_SALES_AREA.equals(aSecurityAction)) {
			return resolveSalesAreaModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_SALES_AREA.equals(aSecurityAction)) {
			return resolveSalesAreaDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_BENEFIT.equals(aSecurityAction)) {
			return resolveBenefitViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_BENEFIT.equals(aSecurityAction)) {
			return resolveBenefitModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_BENEFIT.equals(aSecurityAction)) {
			return resolveBenefitDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_BRANCH.equals(aSecurityAction)) {
			return resolveCustomerBranchViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CUSTOMER_BRANCH.equals(aSecurityAction)) {
			return resolveCustomerBranchModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CUSTOMER_BRANCH.equals(aSecurityAction)) {
			return resolveCustomerBranchDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST.equals(aSecurityAction)) {
			return resolveCustomerInterestViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CUSTOMER_INTEREST.equals(aSecurityAction)) {
			return resolveCustomerInterestModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CUSTOMER_INTEREST.equals(aSecurityAction)) {
			return resolveCustomerInterestDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_ORIGIN.equals(aSecurityAction)) {
			return resolveCustomerOriginViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CUSTOMER_ORIGIN.equals(aSecurityAction)) {
			return resolveCustomerOriginModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CUSTOMER_ORIGIN.equals(aSecurityAction)) {
			return resolveCustomerOriginDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_PAYMENT_TERM_LEAD_TIME.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_PAYMENT_TERM_LEAD_TIME.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME_TYPE.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeTypeViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_PAYMENT_TERM_LEAD_TIME_TYPE.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeTypeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_PAYMENT_TERM_LEAD_TIME_TYPE.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeTypeDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_PAYMENT_TERM_APPROVAL_TYPE.equals(aSecurityAction)) {
			return resolvePaymentTermApprovalTypeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.PUBLISH_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetPublishingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_VERSION_LIST.equals(aSecurityAction)) {
			return resolveCarModelVersionListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.EXPORT_CAR_MODEL_VERSION_LIST.equals(aSecurityAction)) {
			return resolveCarModelVersionListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_DEFAULT_CAR_MODEL_VERSION.equals(aSecurityAction)) {
			return resolveDefaultCarModelVersionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.GENERATE_AFFECTED_CAR_MODEL_VERSION_CODES_REPORT.equals(aSecurityAction)) {
			return resolveAffectedCarModelVersionCodesReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_HISTORY_LIST.equals(aSecurityAction)) {
			return resolveCarModelHistoryListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.EXPORT_CAR_MODEL_HISTORY_LIST.equals(aSecurityAction)) {
			return resolveCarModelHistoryListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAP_REFERENCE.equals(aSecurityAction)) {
			return resolveCapReferenceViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_BRAND_CONFIGURATION.equals(aSecurityAction)) {
			return resolveCarBrandConfigurationCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_BRAND_CONFIGURATION.equals(aSecurityAction)) {
			return resolveCarBrandConfigurationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_BRAND_CONFIGURATION.equals(aSecurityAction)) {
			return resolveCarBrandConfigurationDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.COPY_CAR_BRAND_CONFIGURATION.equals(aSecurityAction)) {
			return resolveCarBrandConfigurationCopyingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_BRAND.equals(aSecurityAction)) {
			return resolveCarBrandViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_BRAND.equals(aSecurityAction)) {
			return resolveCarBrandModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_BRAND.equals(aSecurityAction)) {
			return resolveCarBrandDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_SEGMENT_CONFIGURATION.equals(aSecurityAction)) {
			return resolveCarSegmentConfigurationCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_SEGMENT_CONFIGURATION.equals(aSecurityAction)) {
			return resolveCarSegmentConfigurationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_SEGMENT_CONFIGURATION.equals(aSecurityAction)) {
			return resolveCarSegmentConfigurationDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_SEGMENT.equals(aSecurityAction)) {
			return resolveCarSegmentViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_SEGMENT.equals(aSecurityAction)) {
			return resolveCarSegmentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_SEGMENT.equals(aSecurityAction)) {
			return resolveCarSegmentDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalDocumentTypeViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_DOCUMENT_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalDocumentTypeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_DOCUMENT_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalDocumentTypeDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestTypeViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_REQUEST_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestTypeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_REQUEST_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestTypeDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION.equals(aSecurityAction)) {
			return resolveFinancialApprovalEmailNotificationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION.equals(aSecurityAction)) {
			return resolveFinancialApprovalEmailNotificationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION.equals(aSecurityAction)) {
			return resolveFinancialApprovalEmailNotificationDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_TOOLTIP.equals(aSecurityAction)) {
			return resolveFinancialApprovalTooltipViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_TOOLTIP.equals(aSecurityAction)) {
			return resolveFinancialApprovalTooltipModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_TOOLTIP.equals(aSecurityAction)) {
			return resolveFinancialApprovalTooltipDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_EMAIL_NOTIFICATION_CONFIGURATION.equals(aSecurityAction)) {
			return resolveEmailNotificationConfigurationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_EMAIL_NOTIFICATION_CONFIGURATION.equals(aSecurityAction)) {
			return resolveEmailNotificationConfigurationModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_EMAIL_NOTIFICATION_CONFIGURATION.equals(aSecurityAction)) {
			return resolveEmailNotificationConfigurationDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CENTRAL_ACCOUNT.equals(aSecurityAction)) {
			return resolveCentralAccountViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CENTRAL_ACCOUNT.equals(aSecurityAction)) {
			return resolveCentralAccountModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CENTRAL_ACCOUNT.equals(aSecurityAction)) {
			return resolveCentralAccountDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}

	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnAdminSecurityAction aSecurityAction) {
		if (BCnAdminSecurityAction.VIEW_MARKET_SYSTEM_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveMarketSystemConfigurationListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_MARKET_SYSTEM_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveMarketSystemConfigurationListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_MARKET_MANDANT_SYSTEM_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveMarketMandantSystemConfigurationListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_MARKET_MANDANT_SYSTEM_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveMarketMandantSystemConfigurationListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_EXTERNAL_SYSTEM_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveExternalSystemConfigurationListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_EXTERNAL_SYSTEM_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveExternalSystemConfigurationListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_USER_LIST.equals(aSecurityAction)) {
			return resolveUserListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_USER_LIST.equals(aSecurityAction)) {
			return resolveUserListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_KAM_DISTRICT_LIST.equals(aSecurityAction)) {
			return resolveKamDistrictListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_KAM_DISTRICT_LIST.equals(aSecurityAction)) {
			return resolveKamDistrictListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_KAM_DISTRICT.equals(aSecurityAction)) {
			return resolveKamDistrictCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_BENEFIT_LIST.equals(aSecurityAction)) {
			return resolveBenefitListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_BENEFIT_LIST.equals(aSecurityAction)) {
			return resolveBenefitListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_BENEFIT.equals(aSecurityAction)) {
			return resolveBenefitCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_BRANCH_LIST.equals(aSecurityAction)) {
			return resolveCustomerBranchListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CUSTOMER_BRANCH_LIST.equals(aSecurityAction)) {
			return resolveCustomerBranchListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CUSTOMER_BRANCH.equals(aSecurityAction)) {
			return resolveCustomerBranchCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST_LIST.equals(aSecurityAction)) {
			return resolveCustomerInterestListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CUSTOMER_INTEREST_LIST.equals(aSecurityAction)) {
			return resolveCustomerInterestListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CUSTOMER_INTEREST.equals(aSecurityAction)) {
			return resolveCustomerInterestCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_ORIGIN_LIST.equals(aSecurityAction)) {
			return resolveCustomerOriginListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CUSTOMER_ORIGIN_LIST.equals(aSecurityAction)) {
			return resolveCustomerOriginListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CUSTOMER_ORIGIN.equals(aSecurityAction)) {
			return resolveCustomerOriginCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME_LIST.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_PAYMENT_TERM_LEAD_TIME_LIST.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_PAYMENT_TERM_LEAD_TIME.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME_TYPE_LIST.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeTypeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_PAYMENT_TERM_LEAD_TIME_TYPE_LIST.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeTypeListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_PAYMENT_TERM_LEAD_TIME_TYPE.equals(aSecurityAction)) {
			return resolvePaymentTermLeadTimeTypeCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_PAYMENT_TERM_APPROVAL_TYPE_DETAIL.equals(aSecurityAction)) {
			return resolvePaymentTermApprovalTypeViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_SET_LIST.equals(aSecurityAction)) {
			return resolveCarModelSetListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CAR_MODEL_SET_LIST.equals(aSecurityAction)) {
			return resolveCarModelSetListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveCarModelListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveCarModelListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.VIEW_CAP_REFERENCE_LIST.equals(aSecurityAction)) {
			return resolveCapReferenceListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CAP_REFERENCE_LIST.equals(aSecurityAction)) {
			return resolveCapReferenceListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_BRAND_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveCarBrandConfigurationListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.COPY_CAR_BRAND_CONFIGURATION.equals(aSecurityAction)) {
			return resolveCarBrandConfigurationCopyingPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_BRAND.equals(aSecurityAction)) {
			return resolveCarBrandCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_SEGMENT_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveCarSegmentConfigurationListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.COPY_CAR_SEGMENT_CONFIGURATION.equals(aSecurityAction)) {
			return resolveCarSegmentConfigurationCopyingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_SEGMENT.equals(aSecurityAction)) {
			return resolveCarSegmentCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.GENERATE_USER_LOGIN_STATISTICS_REPORT.equals(aSecurityAction)) {
			return resolveUserLoginStatisticsReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_PROTOCOL_COMMERCIAL_POLICY_DATA.equals(aSecurityAction)) {
			return resolveProtocolCommercialPolicyDataExportingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.IMPORT_PROTOCOL_COMMERCIAL_POLICY_DATA.equals(aSecurityAction)) {
			return resolveProtocolCommercialPolicyDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalDocumentTypeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalDocumentTypeListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_DOCUMENT_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalDocumentTypeCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestTypeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestTypeListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_REQUEST_TYPE.equals(aSecurityAction)) {
			return resolveFinancialApprovalRequestTypeCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_USER_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalUserListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_USER_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalUserListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalEmailNotificationListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalEmailNotificationListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION.equals(aSecurityAction)) {
			return resolveFinancialApprovalEmailNotificationCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_EMAIL_TEMPLATE_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveEmailTemplateConfigurationListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_EMAIL_TEMPLATE_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveEmailTemplateConfigurationListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_EMAIL_NOTIFICATION_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveEmailNotificationConfigurationListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_EMAIL_NOTIFICATION_CONFIGURATION_LIST.equals(aSecurityAction)) {
			return resolveEmailNotificationConfigurationListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_EMAIL_TEMPLATE_CONFIGURATION.equals(aSecurityAction)) {
			return resolveEmailTemplateConfigurationCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_EMAIL_NOTIFICATION_CONFIGURATION.equals(aSecurityAction)) {
			return resolveEmailNotificationConfigurationCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_TOOLTIP_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalTooltipListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_TOOLTIP_LIST.equals(aSecurityAction)) {
			return resolveFinancialApprovalTooltipListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_TOOLTIP.equals(aSecurityAction)) {
			return resolveFinancialApprovalTooltipCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CENTRAL_ACCOUNT_LIST.equals(aSecurityAction)) {
			return resolveCentralAccountListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CENTRAL_ACCOUNT_LIST.equals(aSecurityAction)) {
			return resolveCentralAccountListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CENTRAL_ACCOUNT.equals(aSecurityAction)) {
			return resolveCentralAccountCreationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	/* Market System Configuration*/

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_MARKET_SYSTEM_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_MARKET_SYSTEM_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_MARKET_SYSTEM_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMarketEO marketEO = resolveMarket(aMarketId);
		permissionLevel = validateMarketAccess(aSessionUser, marketEO, false);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_MARKET_SYSTEM_CONFIGURATION_BASE_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMarketEO marketEO = resolveMarket(aMarketId);
		permissionLevel = validateMarketAccess(aSessionUser, marketEO, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_MARKET_SYSTEM_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMarketEO marketEO = resolveMarket(aMarketId);
		permissionLevel = validateMarketAccess(aSessionUser, marketEO, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return aMarketId == null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationPreferredLanguageFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationDistanceUnitTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {

		BCnPermissionLevel permissionLevel = resolveMarketSystemConfigurationFieldPermissionLevel(
				aSessionUser,
				aMarketId,
				false,
				null,
				null);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiExternalIfdbProvider ifdbProvider = externalProviderManager.getIfdbProvider();
		boolean isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable = ifdbProvider.resolveIsProtocolAccountingDefinitionDsMandantCodeIndependentOnConfigurable(
				aMarketId);
		if (!isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationCustomerNationalIdentNameFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationProtocolRemainingDaysThresholdFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationCustomerWithoutProtocolInDaysFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationShortTermSolicitationAnalysisInDaysFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveLongTermSolicitationAnalysisInDaysFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveScoringPointsValidityInDaysFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsProtocolManagementSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, false, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsMultiMandantProtocolCreationSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsFinancialApprovalSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, true, null, false);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsAlphanumericZipCodeSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, true, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsDvlaSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, true, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsCapReferenceSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, true, null, null);
	}

	@Override
	public BCnPermissionLevel resolveMarketSystemConfigurationIsLoginEnabledFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		return resolveMarketSystemConfigurationFieldPermissionLevel(aSessionUser, aMarketId, false, null, null);
	}

	private BCnPermissionLevel resolveMarketSystemConfigurationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			boolean aFinancialApprovalRelatedField, Boolean aProtocolRelevantDataExist, Boolean aFinancialApprovalRelevantDataExist) {

		BCnPermissionLevel permissionLevel = resolveMarketSystemConfigurationModificationPermissionLevel(
				aSessionUser,
				aMarketId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		Set<BCnUserRole> supportedUserRoleSet = new HashSet<>();
		supportedUserRoleSet.add(BCnUserRole.SUPERVISOR);
		//	supportedUserRoleSet.add(BCnUserRole.SUPERVISOR_READONLY);

		if (aFinancialApprovalRelatedField) {
			supportedUserRoleSet.add(BCnUserRole.SUPERVISOR_FA);
			supportedUserRoleSet.add(BCnUserRole.SUPERVISOR_CONFIDENTIAL);
		}
		if (!supportedUserRoleSet.contains(aSessionUser.getCurrentUserRole())) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aProtocolRelevantDataExist != null) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

			BCcMarketEO marketEO = resolveMarket(aMarketId);
			boolean protocolRelevantDataExist = marketEO.isProtocolManagementSupported();
			if (marketEO.isProtocolManagementSupported()) {
				protocolRelevantDataExist = protocolDAO.resolveProtocolExist(aMarketId, null);
			}

			if (protocolRelevantDataExist != aProtocolRelevantDataExist) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aFinancialApprovalRelevantDataExist != null) {
			BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

			BCcMarketEO marketEO = resolveMarket(aMarketId);
			boolean financialApprovalRelevantDataExist = marketEO.isFinancialApprovalSupported();
			if (marketEO.isFinancialApprovalSupported()) {
				financialApprovalRelevantDataExist = financeDAO.resolveFinancialApprovalExist(aMarketId, null);
			}
			if (financialApprovalRelevantDataExist != aFinancialApprovalRelevantDataExist) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	/* Market Mandant System Configuration*/

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_MARKET_MANDANT_SYSTEM_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_MARKET_MANDANT_SYSTEM_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_MARKET_MANDANT_SYSTEM_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcSystemConfigurationEO systemConfigurationEO = resolveSystemConfiguration(aSystemConfigurationId);
		permissionLevel = validateSystemConfigurationAccess(aSessionUser, systemConfigurationEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_MARKET_MANDANT_SYSTEM_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcSystemConfigurationEO systemConfigurationEO = resolveSystemConfiguration(aSystemConfigurationId);
		permissionLevel = validateSystemConfigurationAccess(aSessionUser, systemConfigurationEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationIsProtocolManagementSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSystemConfigurationId) {

		BCnPermissionLevel permissionLevel = resolveMarketMandantSystemConfigurationFieldPermissionLevel(
				aSessionUser,
				aSystemConfigurationId,
				false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSystemConfigurationEO systemConfigurationEO = resolveSystemConfiguration(aSystemConfigurationId);
		if (!systemConfigurationEO.getMarket().isProtocolManagementSupported()) {
			return BCnPermissionLevel.DISABLED;
		}

		if (systemConfigurationEO.isProtocolManagementSupported()) {
			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			boolean protocolExist = protocolDAO.resolveProtocolExist(systemConfigurationEO.getMarketId(), systemConfigurationEO.getMandantId());
			if (protocolExist) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationIsFinancialApprovalSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {

		BCnPermissionLevel permissionLevel = resolveMarketMandantSystemConfigurationFieldPermissionLevel(
				aSessionUser,
				aSystemConfigurationId,
				true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSystemConfigurationEO systemConfigurationEO = resolveSystemConfiguration(aSystemConfigurationId);
		if (!systemConfigurationEO.getMarket().isFinancialApprovalSupported()) {
			return BCnPermissionLevel.DISABLED;
		}
		if (systemConfigurationEO.isFinancialApprovalSupported()) {
			BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
			boolean financialApprovalExist = financeDAO.resolveFinancialApprovalExist(
					systemConfigurationEO.getMarketId(),
					systemConfigurationEO.getMandantId());
			if (financialApprovalExist) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, true);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationFinancialApprovalOpinionAuthorizationExpirationInHoursFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, true);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationIsPassengerCarSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, true);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationIsCommercialCarSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, true);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationFtExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevelFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, true);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationIsScoringToolSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, false);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationIsScoringToolSupportedForAllDealersFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, false);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, false);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, false);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, false);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationCentralAccountActorTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveMarketMandantSystemConfigurationFieldPermissionLevel(aSessionUser, aSystemConfigurationId, false);
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return aSystemConfigurationId == null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveMarketMandantSystemConfigurationMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aSystemConfigurationId);
	}

	private BCnPermissionLevel resolveMarketMandantSystemConfigurationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId,
			boolean aFinancialApprovalRelatedField) {

		BCnPermissionLevel permissionLevel = resolveMarketMandantSystemConfigurationModificationPermissionLevel(
				aSessionUser,
				aSystemConfigurationId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		Set<BCnUserRole> supportedUserRoleSet = new HashSet<>();
		supportedUserRoleSet.add(BCnUserRole.SUPERVISOR);
		//supportedUserRoleSet.add(BCnUserRole.SUPERVISOR_READONLY);

		if (aFinancialApprovalRelatedField) {
			supportedUserRoleSet.add(BCnUserRole.SUPERVISOR_FA);
			supportedUserRoleSet.add(BCnUserRole.SUPERVISOR_CONFIDENTIAL);
		}
		if (!supportedUserRoleSet.contains(aSessionUser.getCurrentUserRole())) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	/* External System Configuration*/

	@Override
	public BCnPermissionLevel resolveExternalSystemConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_EXTERNAL_SYSTEM_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_EXTERNAL_SYSTEM_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_EXTERNAL_SYSTEM_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = resolveExternalSystemConfiguration(aExternalSystemConfigurationId);
		permissionLevel = validateExternalSystemConfigurationAccess(aSessionUser, externalSystemConfigurationEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemConfigurationMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemConfigurationId) {
		return aExternalSystemConfigurationId == null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemConfigurationMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemConfigurationId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aExternalSystemConfigurationId);
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveGeneralSystemConfigurationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				null,
				null,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	/* Email template Configuration */

	@Override
	public BCnPermissionLevel resolveEmailTemplateConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_EMAIL_TEMPLATE_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailTemplateConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_EMAIL_TEMPLATE_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailTemplateConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailTemplateConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_EMAIL_TEMPLATE_CONFIGURATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailTemplateConfigurationCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_EMAIL_TEMPLATE_CONFIGURATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailTemplateConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailTemplateConfigurationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_EMAIL_TEMPLATE_CONFIGURATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcEmailTemplateConfigurationEO financialApprovalEmailConfigurationEO = resolveEmailTemplateConfiguration(
				aEmailTemplateConfigurationId);
		permissionLevel = validateEmailTemplateConfigurationAccess(aSessionUser, financialApprovalEmailConfigurationEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailTemplateConfigurationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailTemplateConfigurationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_EMAIL_TEMPLATE_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcEmailTemplateConfigurationEO emailTemplateConfigurationEO = resolveEmailTemplateConfiguration(
				aEmailTemplateConfigurationId);
		permissionLevel = validateEmailTemplateConfigurationAccess(aSessionUser, emailTemplateConfigurationEO, true);

		return permissionLevel;
	}

	@Override
	public BCiEmailTemplateConfigurationSecurityCondition resolveEmailTemplateConfigurationSecurityCondition(
			BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		List<BCnEmailTemplateContext> contextList = BCsCommonSecurityUtils.resolveSupportedEmailTemplateContextList(
				aSessionUser,
				aWriteableAccess);

		BCiMarketCondition marketCondition;
		if (contextList.size() == 1) {
			BCnEmailTemplateContext emailTemplateContext = contextList.get(0);
			marketCondition = BCsCommonSecurityUtils.resolveMarketCondition(
					aSessionUser,
					getDaoManager(),
					true,
					emailTemplateContext.equals(BCnEmailTemplateContext.CUSTOMER_PAYMENT_TERM) ? true : null,
					emailTemplateContext.equals(BCnEmailTemplateContext.FINANCIAL_APPROVAL) ? true : null);
		}
		else {
			marketCondition = BCsCommonSecurityUtils.resolveMarketCondition(
					aSessionUser,
					getDaoManager(),
					true,
					null,
					null);
		}

		return new BCcEmailTemplateConfigurationSecurityCondition(marketCondition, BCnEmailTemplateType.resolveEmailTypeSet(contextList));
	}

	@Override
	public BCnPermissionLevel resolveEmailNotificationConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_EMAIL_NOTIFICATION_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailNotificationConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_EMAIL_NOTIFICATION_CONFIGURATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailNotificationConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_EMAIL_NOTIFICATION_CONFIGURATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailNotificationConfigurationCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_EMAIL_NOTIFICATION_CONFIGURATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailNotificationConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_EMAIL_NOTIFICATION_CONFIGURATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailNotificationConfigurationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_EMAIL_NOTIFICATION_CONFIGURATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEmailNotificationConfigurationMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aEmailNotificationConfigurationId);
	}

	@Override
	public BCnPermissionLevel resolveEmailNotificationConfigurationTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId,
			BCnEmailNotificationEventType aEmailNotificationEventType) {

		List<BCnEmailNotificationEventType> emailNotificationEventTypeList = BCsCommonSecurityUtils.resolveSupportedEmailNotificationEventTypeList(
				aSessionUser,
				true);

		if (!emailNotificationEventTypeList.contains(aEmailNotificationEventType)) {
			return BCnPermissionLevel.HIDDEN;
		}
		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCiGeneralMarketSecurityCondition resolveEmailNotificationConfigurationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		return resolveGeneralMarketSecurityCondition(aSessionUser, null, null, true, aWriteableAccess);
	}

	/* User management */

	@Override
	public BCnPermissionLevel resolveUserListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_USER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_USER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_USER);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_USER);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserIsConfidentialDataAccessibleFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aUserRoleId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserRoleEO userRoleEO = systemDAO.getUserRole(aUserRoleId, LockMode.NONE);

		if (BCnUserRole.SUPERVISOR_CONFIDENTIAL.equals(userRoleEO.getUserRoleDefinition().getUserRole())) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveUserModificationPermissionLevel(aSessionUser, userRoleEO.getUser().getUserId());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (!BCnUserRole.SUPERVISOR_CONFIDENTIAL.equals(aSessionUser.getCurrentUserRole())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	/* KAM district management */

	@Override
	public BCnPermissionLevel resolveKamDistrictListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_KAM_DISTRICT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveKamDistrictListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_KAM_DISTRICT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveKamDistrictViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aKamDistrictId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_KAM_DISTRICT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcKamDistrictEO kamDistrictEO = resolveKamDistrict(aKamDistrictId);
		permissionLevel = validateKamDistrictAccess(aSessionUser, kamDistrictEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveKamDistrictCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_KAM_DISTRICT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveKamDistrictModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aKamDistrictId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_KAM_DISTRICT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcKamDistrictEO kamDistrictEO = resolveKamDistrict(aKamDistrictId);
		permissionLevel = validateKamDistrictAccess(aSessionUser, kamDistrictEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveKamDistrictDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aKamDistrictId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_KAM_DISTRICT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcKamDistrictEO kamDistrictEO = resolveKamDistrict(aKamDistrictId);
		permissionLevel = validateKamDistrictAccess(aSessionUser, kamDistrictEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		boolean isKamDistrictReferenced = systemDAO.resolveIsKamDistrictReferenced(kamDistrictEO.getKamDistrictId());
		if (isKamDistrictReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveKamDistrictMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aKamDistrictId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aKamDistrictId);
	}

	@Override
	public BCiGeneralMarketSecurityCondition resolveKamDistrictSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketSecurityCondition generalMarketSecurityCondition = resolveGeneralMarketSecurityCondition(
				aSessionUser,
				true,
				null,
				true,
				aWriteableAccess);
		return generalMarketSecurityCondition;
	}

	/* Sales area */

	@Override
	public BCnPermissionLevel resolveSalesAreaListViewingPermissionLevel(BCiSessionUser aSessionUser, BCnSalesAreaType aSalesAreaType) {
		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_SALES_AREA_LIST,
				null,
				aSalesAreaType,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnSalesAreaType aSalesAreaType) {
		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_SALES_AREA_LIST,
				null,
				aSalesAreaType,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId) {
		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_SALES_AREA,
				aSalesAreaId,
				null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaCreationPermissionLevel(BCiSessionUser aSessionUser, BCnSalesAreaType aSalesAreaType) {
		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_SALES_AREA,
				null,
				aSalesAreaType,
				Set.of(BCnSalesAreaType.ZONE_MANAGER, BCnSalesAreaType.F2M),
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId) {
		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_SALES_AREA,
				aSalesAreaId,
				null,
				Set.of(BCnSalesAreaType.ZONE_MANAGER, BCnSalesAreaType.F2M),
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId) {
		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_SALES_AREA,
				aSalesAreaId,
				null,
				Set.of(BCnSalesAreaType.ZONE_MANAGER, BCnSalesAreaType.F2M),
				true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean isSalesAreaReferenced = getDaoManager().getSystemDAO().resolveIsSalesAreaReferenced(aSalesAreaId);
		if (isSalesAreaReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aSalesAreaId);
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aSalesAreaId);
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType) {

		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaId,
				aSalesAreaType,
				Set.of(BCnSalesAreaType.DEALER),
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaRegionFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType) {

		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaId,
				aSalesAreaType,
				Set.of(BCnSalesAreaType.DEALER),
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType) {

		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaId,
				aSalesAreaType,
				Set.of(BCnSalesAreaType.DEALER),
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaBusinessTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType) {
		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaId,
				aSalesAreaType,
				Set.of(BCnSalesAreaType.DEALER),
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaResponsibleUserFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType) {

		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaId,
				aSalesAreaType,
				Set.of(BCnSalesAreaType.ZONE_MANAGER, BCnSalesAreaType.F2M),
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesAreaIsDefaultFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType) {

		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaId,
				aSalesAreaType,
				Set.of(BCnSalesAreaType.ZONE_MANAGER),
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleAreaMasterSalesAreaFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType) {

		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaId,
				aSalesAreaType,
				Set.of(BCnSalesAreaType.DEALER),
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleAreaDealerSalesAreaFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType) {

		BCnPermissionLevel permissionLevel = resolveSalesAreaPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaId,
				aSalesAreaType,
				Set.of(BCnSalesAreaType.ZONE_MANAGER, BCnSalesAreaType.F2M),
				false);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveSalesAreaPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnAdminSecurityAction aSecurityAction,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType,
			Set<BCnSalesAreaType> aValidSalesAreaTypeSet,
			boolean aWriteableAccess) {

		if (aSalesAreaId == null && aSalesAreaType == null) {
			throw new IllegalArgumentException("The identifier of a sales area or the sales area type has to be defined!");
		}

		if (aSecurityAction != null) {
			BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		BCnSalesAreaType salesAreaType;
		BCcSalesAreaEO salesAreaEO;
		if (aSalesAreaId != null) {
			salesAreaEO = resolveSalesArea(aSalesAreaId);
			salesAreaType = salesAreaEO.getSalesAreaType();

			if (aSalesAreaType != null && !aSalesAreaType.equals(salesAreaType)) {
				throw new IllegalArgumentException(
						"Incompatible sales area type [" + aSalesAreaType + "] with the sales area [" + aSalesAreaId + "]");
			}
		}
		else {
			salesAreaEO = null;
			salesAreaType = aSalesAreaType;
		}

		if (aValidSalesAreaTypeSet != null) {
			if (!aValidSalesAreaTypeSet.contains(salesAreaType)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (salesAreaEO != null) {
			BCnPermissionLevel permissionLevel = validateSalesAreaAccess(aSessionUser, salesAreaEO, aWriteableAccess);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveSalesAreaSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess
		);
		return generalMarketMandantSecurityCondition;
	}

	/* Benefit management */

	@Override
	public BCnPermissionLevel resolveBenefitListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_BENEFIT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBenefitListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_BENEFIT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBenefitViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBenefitId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_BENEFIT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBenefitEO benefitEO = resolveBenefit(aBenefitId);
		permissionLevel = validateBenefitAccess(aSessionUser, benefitEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBenefitCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_BENEFIT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBenefitModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBenefitId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_BENEFIT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBenefitEO benefitEO = resolveBenefit(aBenefitId);
		permissionLevel = validateBenefitAccess(aSessionUser, benefitEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBenefitDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBenefitId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_BENEFIT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBenefitEO benefitEO = resolveBenefit(aBenefitId);
		permissionLevel = validateBenefitAccess(aSessionUser, benefitEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		boolean isBenefitReferenced = systemDAO.resolveIsBenefitReferenced(benefitEO.getBenefitId());
		if (isBenefitReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBenefitMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBenefitId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aBenefitId);
	}

	@Override
	public BCiGeneralMarketSecurityCondition resolveBenefitSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketSecurityCondition generalMarketSecurityCondition = resolveGeneralMarketSecurityCondition(
				aSessionUser,
				true, null, true,
				aWriteableAccess
		);
		return generalMarketSecurityCondition;
	}

	/* Customer branch */

	@Override
	public BCnPermissionLevel resolveCustomerBranchListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CUSTOMER_BRANCH_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerBranchListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CUSTOMER_BRANCH_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerBranchViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CUSTOMER_BRANCH);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerBranchEO customerBranchEO = resolveCustomerBranch(aCustomerBranchId);
		permissionLevel = validateCustomerBranchAccess(aSessionUser, customerBranchEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerBranchCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CUSTOMER_BRANCH);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerBranchModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CUSTOMER_BRANCH);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerBranchEO customerBranchEO = resolveCustomerBranch(aCustomerBranchId);
		permissionLevel = validateCustomerBranchAccess(aSessionUser, customerBranchEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerBranchDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CUSTOMER_BRANCH);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerBranchEO customerBranchEO = resolveCustomerBranch(aCustomerBranchId);
		permissionLevel = validateCustomerBranchAccess(aSessionUser, customerBranchEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		boolean isCustomerBranchReferenced = customerDAO.resolveIsCustomerBranchReferenced(customerBranchEO.getCustomerBranchId());
		if (isCustomerBranchReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerBranchMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aCustomerBranchId);
	}

	@Override
	public BCnPermissionLevel resolveCustomerBranchActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId) {

		BCnPermissionLevel permissionLevel;
		if (aCustomerBranchId == null) {
			permissionLevel = resolveCustomerBranchCreationPermissionLevel(aSessionUser);
		}
		else {
			permissionLevel = resolveCustomerBranchModificationPermissionLevel(aSessionUser, aCustomerBranchId);

			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			boolean isCustomerBranchReferenced = customerDAO.resolveIsCustomerBranchReferenced(aCustomerBranchId);
			if (isCustomerBranchReferenced) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketSecurityCondition resolveCustomerBranchSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketSecurityCondition generalMarketSecurityCondition = resolveGeneralMarketSecurityCondition(
				aSessionUser,
				true, null, true,
				aWriteableAccess
		);
		return generalMarketSecurityCondition;
	}


	/* Customer interest management */

	@Override
	public BCnPermissionLevel resolveCustomerInterestListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CUSTOMER_INTEREST_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId) {

		return resolveCustomerInterestPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST,
				aCustomerInterestId,
				false,
				false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CUSTOMER_INTEREST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId) {

		return resolveCustomerInterestPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_CUSTOMER_INTEREST,
				aCustomerInterestId,
				false,
				true);
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId) {

		return resolveCustomerInterestPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_CUSTOMER_INTEREST,
				aCustomerInterestId,
				true,
				true);
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerInterestId) {

		return resolveCustomerInterestPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_CUSTOMER_INTEREST,
				aCustomerInterestId,
				true,
				true);
	}

	private BCnPermissionLevel resolveCustomerInterestPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnAdminSecurityAction aSecurityAction,
			BCcDataId aCustomerInterestId,
			boolean aTestReference,
			boolean aWritableAccess) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerInterestEO customerInterestEO = resolveCustomerInterest(aCustomerInterestId);
		permissionLevel = validateCustomerInterestAccess(aSessionUser, customerInterestEO, aWritableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aTestReference) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			if (customerDAO.resolveIsCustomerInterestReferenced(aCustomerInterestId)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	/* Customer origin */

	@Override
	public BCnPermissionLevel resolveCustomerOriginListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CUSTOMER_ORIGIN_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CUSTOMER_ORIGIN_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CUSTOMER_ORIGIN);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerOriginEO customerOriginEO = resolveCustomerOrigin(aCustomerOriginId);
		permissionLevel = validateCustomerOriginAccess(aSessionUser, customerOriginEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CUSTOMER_ORIGIN);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CUSTOMER_ORIGIN);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerOriginEO customerOriginEO = resolveCustomerOrigin(aCustomerOriginId);
		permissionLevel = validateCustomerOriginAccess(aSessionUser, customerOriginEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CUSTOMER_ORIGIN);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerOriginEO customerOriginEO = resolveCustomerOrigin(aCustomerOriginId);
		permissionLevel = validateCustomerOriginAccess(aSessionUser, customerOriginEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		boolean isCustomerOriginReferenced = customerDAO.resolveIsCustomerOriginReferenced(customerOriginEO.getCustomerOriginId());
		if (isCustomerOriginReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aCustomerOriginId);
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId) {
		BCnPermissionLevel permissionLevel = resolveCustomerOriginFieldPermissionLevel(aSessionUser, aCustomerOriginId, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerOriginCustomerCareFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId) {

		BCnPermissionLevel permissionLevel = resolveCustomerOriginFieldPermissionLevel(aSessionUser, aCustomerOriginId, true);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerOriginFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerOriginId,
			boolean aCheckReference) {

		BCnPermissionLevel permissionLevel;
		if (aCustomerOriginId == null) {
			permissionLevel = resolveCustomerOriginCreationPermissionLevel(aSessionUser);
		}
		else {
			permissionLevel = resolveCustomerOriginModificationPermissionLevel(aSessionUser, aCustomerOriginId);

			if (aCheckReference) {
				BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
				boolean isCustomerOriginReferenced = customerDAO.resolveIsCustomerOriginReferenced(aCustomerOriginId);
				if (isCustomerOriginReferenced) {
					permissionLevel = BCnPermissionLevel.DISABLED;
				}
			}
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;

	}

	@Override
	public BCiGeneralMarketSecurityCondition resolveCustomerOriginSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketSecurityCondition generalMarketSecurityCondition = resolveGeneralMarketSecurityCondition(
				aSessionUser,
				true, null, true,
				aWriteableAccess
		);
		return generalMarketSecurityCondition;
	}

	/* Payment term lead time */

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_PAYMENT_TERM_LEAD_TIME_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_PAYMENT_TERM_LEAD_TIME);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (!aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_PAYMENT_TERM_LEAD_TIME);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_PAYMENT_TERM_LEAD_TIME);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		boolean isPaymentTermLeadTimeUsed = systemDAO.resolveIsPaymentTermLeadTimeUsed(aPaymentTermLeadTimeId);
		if (isPaymentTermLeadTimeUsed) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeId) {

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeFieldPermission(
				aSessionUser, aPaymentTermLeadTimeId, true, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeInDaysFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeId) {

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeFieldPermission(
				aSessionUser, aPaymentTermLeadTimeId, true, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeIsActiveFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeId) {

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeFieldPermission(
				aSessionUser, aPaymentTermLeadTimeId, true, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeMarketRestrictionFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeId,
			BCcDataId aMarketId) {

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeFieldPermission(
				aSessionUser, aPaymentTermLeadTimeId, false, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMarketEO marketEO = resolveMarket(aMarketId);
		permissionLevel = validateMarketAccess(aSessionUser, marketEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolvePaymentTermLeadTimeFieldPermission(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeId,
			boolean aIsInternationalMarketOnly,
			boolean aIsNotUsed) {

		BCnPermissionLevel permissionLevel;
		if (aPaymentTermLeadTimeId == null) {
			permissionLevel = resolvePaymentTermLeadTimeCreationPermissionLevel(aSessionUser);
		}
		else {
			permissionLevel = resolvePaymentTermLeadTimeModificationPermissionLevel(aSessionUser, aPaymentTermLeadTimeId);
		}
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aIsInternationalMarketOnly && !aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aIsNotUsed && aPaymentTermLeadTimeId != null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			boolean isPaymentTermLeadTimeUsed = systemDAO.resolveIsPaymentTermLeadTimeUsed(aPaymentTermLeadTimeId);
			if (isPaymentTermLeadTimeUsed) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	/* Payment term lead time type */

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_PAYMENT_TERM_LEAD_TIME_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_PAYMENT_TERM_LEAD_TIME_TYPE);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_PAYMENT_TERM_LEAD_TIME_TYPE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (!aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_PAYMENT_TERM_LEAD_TIME_TYPE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = resolvePaymentTermLeadTimeType(aPaymentTermLeadTimeTypeId);
		permissionLevel = validatePaymentTermLeadTimeTypeAccess(aSessionUser, paymentTermLeadTimeTypeEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_PAYMENT_TERM_LEAD_TIME_TYPE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		boolean isPaymentTermLeadTimeTypeUsed = systemDAO.resolveIsPaymentTermLeadTimeTypeUsed(aPaymentTermLeadTimeTypeId);
		if (isPaymentTermLeadTimeTypeUsed) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = resolvePaymentTermLeadTimeType(aPaymentTermLeadTimeTypeId);
		permissionLevel = validatePaymentTermLeadTimeTypeAccess(aSessionUser, paymentTermLeadTimeTypeEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeTypeId) {

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeTypeFieldPermission(
				aSessionUser, aPaymentTermLeadTimeTypeId, true, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId) {

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeTypeFieldPermission(
				aSessionUser, aPaymentTermLeadTimeTypeId, true, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeIsActiveFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeTypeId) {

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeTypeFieldPermission(
				aSessionUser, aPaymentTermLeadTimeTypeId, true, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeMarketRestrictionFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeTypeId, BCcDataId aMarketId) {

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeTypeFieldPermission(
				aSessionUser, aPaymentTermLeadTimeTypeId, false, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMarketEO marketEO = resolveMarket(aMarketId);
		permissionLevel = validateMarketAccess(aSessionUser, marketEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeLocalizationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId,
			BCcDataId aResourceKeyId) {

		if (aResourceKeyId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeTypeFieldPermission(
				aSessionUser,
				aPaymentTermLeadTimeTypeId,
				false,
				false);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolvePaymentTermLeadTimeTypeLocalizationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId,
			BCcDataId aResourceKeyId) {

		if (aResourceKeyId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolvePaymentTermLeadTimeTypeFieldPermission(
				aSessionUser,
				aPaymentTermLeadTimeTypeId,
				false,
				false);

		return permissionLevel;
	}

	private BCnPermissionLevel resolvePaymentTermLeadTimeTypeFieldPermission(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId,
			boolean aIsInternationalMarketOnly,
			boolean aIsNotUsed) {

		BCnPermissionLevel permissionLevel;
		if (aPaymentTermLeadTimeTypeId == null) {
			permissionLevel = resolvePaymentTermLeadTimeTypeCreationPermissionLevel(aSessionUser);
		}
		else {
			permissionLevel = resolvePaymentTermLeadTimeTypeModificationPermissionLevel(aSessionUser, aPaymentTermLeadTimeTypeId);
		}
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aIsInternationalMarketOnly && !aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aIsNotUsed && aPaymentTermLeadTimeTypeId != null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			boolean isPaymentTermLeadTimeTypeUsed = systemDAO.resolveIsPaymentTermLeadTimeTypeUsed(aPaymentTermLeadTimeTypeId);
			if (isPaymentTermLeadTimeTypeUsed) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	/* Payment term approval */

	@Override
	public BCnPermissionLevel resolvePaymentTermApprovalTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {
		BCnPermissionLevel permissionLevel = resolvePaymentTermApprovalTypePermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_PAYMENT_TERM_APPROVAL_TYPE_DETAIL,
				aMarketId,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermApprovalTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {

		BCnPermissionLevel permissionLevel = resolvePaymentTermApprovalTypePermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_PAYMENT_TERM_APPROVAL_TYPE,
				aMarketId,
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePaymentTermApprovalTypeMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aMarketId);
	}

	private BCnPermissionLevel resolvePaymentTermApprovalTypePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnAdminSecurityAction aSecurityAction,
			BCcDataId aMarketId,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMarketEO marketEO;
		if (aMarketId != null) {
			marketEO = resolveMarket(aMarketId);
		}
		else {
			marketEO = resolveMarket(aSessionUser.getCurrentMarketId());
		}

		if (marketEO.isInternationalMarket()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return validateMarketAccess(aSessionUser, marketEO, aWritableAccess);

	}

	/* Car model set */

	@Override
	public BCnPermissionLevel resolveCarModelSetListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL_SET_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CAR_MODEL_SET_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {

		return resolveCarModelSetPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CAR_MODEL_SET,
				aCarModelSetId,
				null,
				false);
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_MODEL_SET);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarModelSetId != null) {
			BCcCarModelSetEO carModelSetEO = resolveCarModelSet(aCarModelSetId);

			BCnCarModelType carModelSetType = carModelSetEO.getCarModelSetType();
			if (!BCnCarModelType.MANUAL.equals(carModelSetType)) {
				return BCnPermissionLevel.HIDDEN;
			}

			permissionLevel = validateCarModelSetAccess(aSessionUser, carModelSetEO, false);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		return resolveCarModelSetPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_CAR_MODEL_SET,
				aCarModelSetId,
				aCarModelSetEO -> !aCarModelSetEO.getOriginType().isMigration()
						&& carModelDAO.resolveIsCarModelSetUsed(aCarModelSetEO.getCarModelSetId())
						&& !BCnUserRole.SUPERVISOR.equals(aSessionUser.getCurrentUserRole())
						&& !BCnUserRole.NATIONAL_POA.equals(aSessionUser.getCurrentUserRole()),
				true);
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		return resolveCarModelSetPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_CAR_MODEL_SET,
				aCarModelSetId,
				aCarModelSetEO -> carModelDAO.resolveIsCarModelSetReferenced(aCarModelSetEO.getCarModelSetId()),
				true);
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetPublishingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {

		return resolveCarModelSetPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.PUBLISH_CAR_MODEL_SET,
				aCarModelSetId,
				BCcCarModelSetEO::isAvailableForDealers,
				true);
	}

	private BCnPermissionLevel resolveCarModelSetPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnAdminSecurityAction aSecurityAction,
			BCcDataId aCarModelSetId,
			Function<BCcCarModelSetEO, Boolean> aCarModelSetEvaluationFunction,
			boolean aWritableAccess) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(aCarModelSetId);
		permissionLevel = validateCarModelSetAccess(aSessionUser, carModelSetEO, aWritableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aWritableAccess) {
			BCnCarModelType carModelSetType = carModelSetEO.getCarModelSetType();
			if (!BCnCarModelType.MANUAL.equals(carModelSetType)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aCarModelSetEvaluationFunction != null) {
			if (aCarModelSetEvaluationFunction.apply(carModelSetEO)) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aCarModelSetId);
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aCarModelSetId);
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetDescriptionFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		return resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, false);
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetNameFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		return resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, false);
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetYearFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		return resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, false);
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		return resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, false);
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetCarModelAddingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetCarModelRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId,
			BCcDataId aCarModelId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCnPermissionLevel permissionLevel = resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, null);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean protocolBaseConditionCarModelUsed = protocolDAO.resolveIsProtocolBaseConditionCarModelUsed(aCarModelSetId, aCarModelId);
		if (protocolBaseConditionCarModelUsed) {
			return BCnPermissionLevel.DISABLED;
		}
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCarModelSetFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId,
			Boolean aCarModelSetIsUsed) {

		BCnPermissionLevel permissionLevel = resolveCarModelSetModificationPermissionLevel(aSessionUser, aCarModelSetId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aCarModelSetIsUsed != null) {
			BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
			boolean isCarModelSetUsed = carModelDAO.resolveIsCarModelSetUsed(aCarModelSetId);
			if (aCarModelSetIsUsed != isCarModelSetUsed) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveCarModelSetSecurityCondition(
			BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess
		);
		return generalMarketMandantSecurityCondition;
	}

	/* Car model */

	@Override
	public BCnPermissionLevel resolveCarModelListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CAR_MODEL_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_MODEL);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarModelId != null) {
			BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
			permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CAR_MODEL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);

		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!carModelEO.isUpdateEnabled()) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnCarModelType carModelType = carModelEO.getCarModelType();
		if (!BCnCarModelType.MANUAL.equals(carModelType)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelAttributeEO carModelAttributeEO = carModelEO.getCarModelAttributeCollection().stream()
				.filter(e -> BCnCarModelAttributeType.CAR_LINE.equals(e.getAttributeType()))
				.findFirst()
				.orElse(null);

		if (carModelAttributeEO == null) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcExternalCarLineEO externalCarLineEO = carModelDAO.findExternalCarLine(
				carModelEO.getMarketMandantId(),
				carModelAttributeEO.getValue());

		if (externalCarLineEO == null) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelCarLineFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aSessionUser, aCarModelId, null, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelCarUtilizationFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aSessionUser, aCarModelId, null, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelYearFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aSessionUser, aCarModelId, false, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelNameFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aSessionUser, aCarModelId, null, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aSessionUser, aCarModelId, null, null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelAttributeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aSessionUser, aCarModelId, null, null);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCarModelFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId,
			Boolean aIsCarModelUsedInSets, Boolean aIsCarModelUsedInProtocols) {

		BCnPermissionLevel permissionLevel = resolveCarModelModificationPermissionLevel(aSessionUser, aCarModelId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
		if (aIsCarModelUsedInSets != null) {

			BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
			boolean isCarModelUsed = carModelDAO.resolveIsCarModelUsed(carModelEO.getCarModelId());

			if (isCarModelUsed != aIsCarModelUsedInSets) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		if (aIsCarModelUsedInProtocols != null) {

			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

			int protocolBaseConditionCount = BCsCommonUtils.coalesce(
					protocolDAO.getProtocolBaseConditionCount(carModelEO.getCarModelId()),
					0L).intValue();

			if (protocolBaseConditionCount > 0 != aIsCarModelUsedInProtocols) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveCarModelDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CAR_MODEL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);

		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!carModelEO.isUpdateEnabled()) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnCarModelType carModelType = carModelEO.getCarModelType();
		if (!BCnCarModelType.MANUAL.equals(carModelType)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		if (carModelDAO.resolveIsCarModelReferenced(aCarModelId)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelVersionListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL_VERSION_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelVersionListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CAR_MODEL_VERSION_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDefaultCarModelVersionModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_DEFAULT_CAR_MODEL_VERSION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);

		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnCarModelType carModelType = carModelEO.getCarModelType();
		if (BCnCarModelType.CUSTOM.equals(carModelType)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAffectedCarModelVersionCodesReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.GENERATE_AFFECTED_CAR_MODEL_VERSION_CODES_REPORT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarModelId != null) {
			BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
			if (carModelEO.isSpecificCarModel()) {
				return BCnPermissionLevel.HIDDEN;
			}

			permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelHistoryListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CAR_MODEL_HISTORY_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelHistoryListExportPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_CAR_MODEL_HISTORY_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aCarModelId);
	}

	@Override
	public BCnPermissionLevel resolveCarModelMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aCarModelId);
	}

	@Override
	public BCiCarModelSecurityCondition resolveCarModelSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);

		BCiMarketMandantCondition marketMandantCondition = generalMarketMandantSecurityCondition.getMarketMandantCondition();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		Set<BCnMandantType> mandantTypeSet = new HashSet<>();
		if (!marketMandantCondition.getMarketMandantIdMap().isEmpty()) {
			for (Map.Entry<BCcDataId, Set<BCcDataId>> entry : marketMandantCondition.getMarketMandantIdMap().entrySet()) {
				List<BCcMandantEO> mandantList;
				if (entry.getValue() == null || entry.getValue().isEmpty()) {
					mandantList = systemDAO.getMandantList(entry.getKey());
				}
				else {
					mandantList = systemDAO.getMandantList(entry.getValue());
				}

				mandantList.stream().map(e -> e.getMandant().getMandantType()).forEach(mandantTypeSet::add);
				if (mandantTypeSet.size() == BCnMandantType.values().length) {
					break;
				}
			}
		}
		else {
			mandantTypeSet = Stream.of(BCnMandantType.values()).collect(Collectors.toSet());
		}

		Set<BCnCarModelDefinitionType> carModelDefinitionTypeSet = mandantTypeSet.stream().map(e -> {
			if (BCnMandantType.PSA.equals(e)) {
				return BCnCarModelDefinitionType.PSA;
			}
			if (BCnMandantType.FCA.equals(e)) {
				return BCnCarModelDefinitionType.FCA;
			}
			throw new IllegalArgumentException("Unsupported mandant type [" + e + "]!");

		}).collect(Collectors.toSet());

		BCcCarModelSecurityCondition carModelSecurityCondition = new BCcCarModelSecurityCondition(
				marketMandantCondition,
				carModelDefinitionTypeSet);
		return carModelSecurityCondition;
	}

	/* CAP reference */

	@Override
	public BCnPermissionLevel resolveCapReferenceListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAP_REFERENCE_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMarketEO marketEO = resolveMarket(aSessionUser.getCurrentMarketId());
		if (!marketEO.isCapReferenceSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCapReferenceListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CAP_REFERENCE_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMarketEO marketEO = resolveMarket(aSessionUser.getCurrentMarketId());
		if (!marketEO.isCapReferenceSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCapReferenceViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aExternalCarModelVersionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAP_REFERENCE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcExternalCarModelVersionEO externalCarModelVersionEO = resolveExternalCarModelVersion(aExternalCarModelVersionId);
		if (externalCarModelVersionEO.getExternalCapReference() == null) {
			return BCnPermissionLevel.HIDDEN;
		}
		permissionLevel = validateExternalCarModelVersionAccess(aSessionUser, externalCarModelVersionEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCapReferenceMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalCarModelVersionId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aExternalCarModelVersionId);
	}

	@Override
	public BCnPermissionLevel resolveCapReferenceMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalCarModelVersionId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aExternalCarModelVersionId);
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveCapReferenceSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess
		);
		return generalMarketMandantSecurityCondition;
	}

	/* Car brand */

	@Override
	public BCnPermissionLevel resolveCarBrandConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CAR_BRAND_CONFIGURATION_LIST);

		if (aSessionUser.isCurrentMarketInternational()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBrandConfigurationCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_BRAND_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarBrandId != null) {
			BCcCarBrandEO carBrandEO = resolveCarBrand(aCarBrandId);
			permissionLevel = validateCarBrandAccess(aSessionUser, carBrandEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBrandConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBrandConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CAR_BRAND_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarBrandConfigurationId != null) {
			BCcCarBrandConfigurationEO carBrandConfigurationEO = resolveCarBrandConfiguration(aCarBrandConfigurationId);
			permissionLevel = validateCarBrandConfigurationAccess(aSessionUser, carBrandConfigurationEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBrandConfigurationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBrandConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CAR_BRAND_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		boolean isCarBrandConfigurationReferenced = carDAO.resolveIsCarBrandConfigurationReferenced(aCarBrandConfigurationId);
		if (isCarBrandConfigurationReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBrandConfigurationCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMarketId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.COPY_CAR_BRAND_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiGeneralMarketSecurityCondition marketSecurityCondition = resolveCarBrandSecurityCondition(aSessionUser, true);
		Set<BCcDataId> marketIdSet = marketSecurityCondition.getMarketCondition().getMarketIdSet();
		if (marketIdSet != null && !marketIdSet.contains(aMarketId)) {
			return BCnPermissionLevel.HIDDEN;
		}

		Integer currentYear = BCsDateTimeUtils.createMonthYearOfDate(BCsDateTimeUtils.createCurrentDate(),
				BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()).getYear();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		List<Integer> carBrandConfigurationYears = carDAO.getCarBrandConfigurationYearList(aMarketId);

		if (carBrandConfigurationYears.isEmpty() || (carBrandConfigurationYears.contains(currentYear)
				&& carBrandConfigurationYears.contains(currentYear + 1))) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBrandViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_BRAND);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarBrandEO carBrandEO = resolveCarBrand(aCarBrandId);
		permissionLevel = validateCarBrandAccess(aSessionUser, carBrandEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBrandCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_BRAND);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBrandModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CAR_BRAND);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarBrandEO carBrandEO = resolveCarBrand(aCarBrandId);
		permissionLevel = validateCarBrandAccess(aSessionUser, carBrandEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBrandDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CAR_BRAND);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarBrandEO carBrandEO = resolveCarBrand(aCarBrandId);
		permissionLevel = validateCarBrandAccess(aSessionUser, carBrandEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		boolean isCarBrandReferenced = carDAO.resolveIsCarBrandReferenced(aCarBrandId);
		if (isCarBrandReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarBrandMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aCarBrandId);
	}

	@Override
	public BCnPermissionLevel resolveExternalCarBrandDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBrandId,
			BCcDataId aMarketId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_EXTERNAL_CAR_BRAND_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarBrandEO carBrandEO = resolveCarBrand(aCarBrandId);
		permissionLevel = validateCarBrandAccess(aSessionUser, carBrandEO, false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiExternalCarPoolProvider carPoolProvider = externalProviderManager.getCarPoolProvider();
		boolean isExternalSystemSupported = carPoolProvider.resolveIsExternalSystemSupportedForMarket(aMarketId);
		if (!isExternalSystemSupported) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalCarBrandDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBrandId,
			BCcDataId aMarketId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_EXTERNAL_CAR_BRAND_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarBrandEO carBrandEO = resolveCarBrand(aCarBrandId);
		permissionLevel = validateCarBrandAccess(aSessionUser, carBrandEO, true);

		BCiExternalCarPoolProvider carPoolProvider = externalProviderManager.getCarPoolProvider();
		boolean isExternalSystemSupported = carPoolProvider.resolveIsExternalSystemSupportedForMarket(aMarketId);
		if (!isExternalSystemSupported) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketSecurityCondition resolveCarBrandSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiGeneralMarketSecurityCondition generalMarketSecurityCondition = resolveGeneralMarketSecurityCondition(
				aSessionUser,
				true, null, true,
				aWriteableAccess
		);
		return generalMarketSecurityCondition;
	}

	/* Car segment */

	@Override
	public BCnPermissionLevel resolveCarSegmentConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CAR_SEGMENT_CONFIGURATION_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarSegmentConfigurationCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarSegmentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_SEGMENT_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarSegmentId != null) {
			BCcCarSegmentEO carSegmentEO = resolveCarSegment(aCarSegmentId);
			permissionLevel = validateCarSegmentAccess(aSessionUser, carSegmentEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarSegmentConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarSegmentConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CAR_SEGMENT_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarSegmentConfigurationId != null) {
			BCcCarSegmentConfigurationEO carSegmentConfigurationEO = resolveCarSegmentConfiguration(aCarSegmentConfigurationId);
			permissionLevel = validateCarSegmentConfigurationAccess(aSessionUser, carSegmentConfigurationEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarSegmentConfigurationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarSegmentConfigurationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CAR_SEGMENT_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		boolean isCarSegmentConfigurationReferenced = carDAO.resolveIsCarSegmentConfigurationReferenced(aCarSegmentConfigurationId);
		if (isCarSegmentConfigurationReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarSegmentConfigurationCopyingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.COPY_CAR_SEGMENT_CONFIGURATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		Integer currentYear = BCsDateTimeUtils.createMonthYearOfDate(BCsDateTimeUtils.createCurrentDate(),
				BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()).getYear();

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		List<Integer> carSegmentConfigurationYears = carDAO.getCarSegmentConfigurationYearList();

		if (carSegmentConfigurationYears.isEmpty() || (carSegmentConfigurationYears.contains(currentYear)
				&& carSegmentConfigurationYears.contains(currentYear + 1))) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarSegmentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarSegmentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_SEGMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarSegmentEO carSegmentEO = resolveCarSegment(aCarSegmentId);
		permissionLevel = validateCarSegmentAccess(aSessionUser, carSegmentEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarSegmentCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_SEGMENT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarSegmentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarSegmentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CAR_SEGMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarSegmentEO carSegmentEO = resolveCarSegment(aCarSegmentId);
		permissionLevel = validateCarSegmentAccess(aSessionUser, carSegmentEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarSegmentDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarSegmentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CAR_SEGMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarSegmentEO carSegmentEO = resolveCarSegment(aCarSegmentId);
		permissionLevel = validateCarSegmentAccess(aSessionUser, carSegmentEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		boolean isCarSegmentReferenced = carDAO.resolveIsCarSegmentReferenced(aCarSegmentId);
		if (isCarSegmentReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	/* Data import/export */

	@Override
	public BCnPermissionLevel resolveUserLoginStatisticsReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.GENERATE_USER_LOGIN_STATISTICS_REPORT);
		return permissionLevel;
	}


	/* Protocol commercial policy */

	@Override
	public BCnPermissionLevel resolveProtocolCommercialPolicyDataExportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_PROTOCOL_COMMERCIAL_POLICY_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProtocolCommercialPolicyDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.IMPORT_PROTOCOL_COMMERCIAL_POLICY_DATA);
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveProtocolCommercialPolicySecurityCondition(
			BCiSessionUser aSessionUser) {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				true
		);

		return marketMandantSecurityCondition;
	}

	/* Financial Approval Document Type management */

	@Override
	public BCnPermissionLevel resolveFinancialApprovalDocumentTypeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalDocumentTypeListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalDocumentTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalDocumentTypeId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalDocumentTypeCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_DOCUMENT_TYPE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalDocumentTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalDocumentTypeId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_DOCUMENT_TYPE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalDocumentTypeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalDocumentTypeId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_DOCUMENT_TYPE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO = financeDAO.getFinancialApprovalDocumentType(
				aFinancialApprovalDocumentTypeId,
				LockMode.NONE);
		if (financialApprovalDocumentTypeEO.isDealSheet()) {
			return BCnPermissionLevel.HIDDEN;
		}

		boolean isFinancialApprovalDocumentTypeReferenced = financeDAO.resolveIsFinancialApprovalDocumentTypeReferenced(
				aFinancialApprovalDocumentTypeId);
		if (isFinancialApprovalDocumentTypeReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	/* Financial Approval Request Type */

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestTypeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestTypeListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestTypeId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestTypeCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_REQUEST_TYPE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestTypeId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_REQUEST_TYPE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalRequestTypeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestTypeId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_REQUEST_TYPE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		boolean isFinancialApprovalRequestTypeReferenced = financeDAO.resolveIsFinancialApprovalRequestTypeReferenced(
				aFinancialApprovalRequestTypeId);
		if (isFinancialApprovalRequestTypeReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	/* Financial Approval User */

	@Override
	public BCnPermissionLevel resolveFinancialApprovalUserListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_USER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalUserListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_USER_LIST);
		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalUserSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				null,
				true,
				null,
				false,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}

	/* Financial Approval Email Notification */

	@Override
	public BCnPermissionLevel resolveFinancialApprovalEmailNotificationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalEmailNotificationListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalEmailNotificationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalEmailNotificationId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalEmailNotificationCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalEmailNotificationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalEmailNotificationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		/* HPTASK simon.kohout 12.08.2022 10:05 access validation - if market/mandant is not null we can check access for them */
		BCcFinancialApprovalEmailNotificationEO financialApprovalEmailNotificationEO = resolveFinancialApprovalEmailNotification(
				aFinancialApprovalEmailNotificationId);
		permissionLevel = validateFinancialApprovalEmailNotificationAccess(aSessionUser, financialApprovalEmailNotificationEO, true);
		/* HPTASK Hynek Noll 12.08.2022 18:15 use market/mandant access below? instead of the above validate call? */
//		if (financialApprovalEmailNotificationEO.getMarket() != null) {
//
//		}
//		if (financialApprovalEmailNotificationEO.getMandant() != null) {
//
//		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalEmailNotificationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalEmailNotificationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcFinancialApprovalEmailNotificationEO financialApprovalEmailNotificationEO = resolveFinancialApprovalEmailNotification(
				aFinancialApprovalEmailNotificationId);
		permissionLevel = validateFinancialApprovalEmailNotificationAccess(aSessionUser, financialApprovalEmailNotificationEO, true);

		return permissionLevel;
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalEmailNotificationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				null,
				true,
				null,
				true,
				aWriteableAccess);
		return generalMarketMandantSecurityCondition;
	}


	/* Financial Approval Tooltip*/

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTooltipListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_TOOLTIP_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTooltipListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_FINANCIAL_APPROVAL_TOOLTIP_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTooltipViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTooltipId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_FINANCIAL_APPROVAL_TOOLTIP);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTooltipCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_FINANCIAL_APPROVAL_TOOLTIP);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTooltipModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTooltipId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_FINANCIAL_APPROVAL_TOOLTIP);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFinancialApprovalTooltipDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTooltipId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_FINANCIAL_APPROVAL_TOOLTIP);
		return permissionLevel;
	}

	/* Central Account */

	@Override
	public BCnPermissionLevel resolveCentralAccountListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CENTRAL_ACCOUNT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCentralAccountListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CENTRAL_ACCOUNT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCentralAccountViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCentralAccountId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CENTRAL_ACCOUNT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCentralAccountEO centralAccountEO = resolveCentralAccount(aCentralAccountId);
		permissionLevel = validateCentralAccountAccess(aSessionUser, centralAccountEO, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCentralAccountCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CENTRAL_ACCOUNT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCentralAccountModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCentralAccountId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CENTRAL_ACCOUNT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCentralAccountEO centralAccountEO = resolveCentralAccount(aCentralAccountId);
		permissionLevel = validateCentralAccountAccess(aSessionUser, centralAccountEO, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCentralAccountDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCentralAccountId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CENTRAL_ACCOUNT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCentralAccountEO centralAccountEO = resolveCentralAccount(aCentralAccountId);
		permissionLevel = validateCentralAccountAccess(aSessionUser, centralAccountEO, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCentralAccountMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCentralAccountId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aCentralAccountId);
	}

	@Override
	public BCnPermissionLevel resolveCentralAccountMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCentralAccountId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aCentralAccountId);
	}

	@Override
	public BCiGeneralMarketMandantSecurityCondition resolveCentralAccountSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		BCiGeneralMarketMandantSecurityCondition generalMarketMandantSecurityCondition = resolveGeneralMarketMandantSecurityCondition(
				aSessionUser,
				true,
				null,
				null,
				true,
				aWriteableAccess);

		return generalMarketMandantSecurityCondition;
	}

	private BCnPermissionLevel validateMarketAccess(
			BCiSessionUser aSessionUser,
			BCcMarketEO aMarketEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				() -> aMarketEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves market
	 *
	 * @param aMarketId Market identifier
	 * @return market EO
	 */
	private BCcMarketEO resolveMarket(BCcDataId aMarketId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);

		return marketEO;
	}

	private BCnPermissionLevel validateSystemConfigurationAccess(
			BCiSessionUser aSessionUser,
			BCcSystemConfigurationEO aSystemConfigurationEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				aSystemConfigurationEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCnPermissionLevel validateExternalSystemConfigurationAccess(
			BCiSessionUser aSessionUser,
			BCcExternalSystemConfigurationEO aExternalSystemConfigurationEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				aExternalSystemConfigurationEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves system configuration
	 *
	 * @param aSystemConfigurationId System configuration identifier
	 * @return System configuration EO
	 */
	private BCcSystemConfigurationEO resolveSystemConfiguration(BCcDataId aSystemConfigurationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aSystemConfigurationId, LockMode.NONE);

		return systemConfigurationEO;
	}

	/**
	 * Resolves external system configuration
	 *
	 * @param aExternalSystemConfigurationId External system configuration identifier
	 * @return External system configuration EO
	 */
	private BCcExternalSystemConfigurationEO resolveExternalSystemConfiguration(BCcDataId aExternalSystemConfigurationId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.getExternalSystemConfiguration(
				aExternalSystemConfigurationId);

		return externalSystemConfigurationEO;
	}

	/**
	 * Validates whether the KAM district is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aKamDistrictEO Tested KAM district
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateKamDistrictAccess(
			BCiSessionUser aSessionUser,
			BCcKamDistrictEO aKamDistrictEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				aKamDistrictEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcKamDistrictEO resolveKamDistrict(BCcDataId aKamDistrictId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcKamDistrictEO kamDistrictEO = systemDAO.getKamDistrict(aKamDistrictId, LockMode.NONE);
		return kamDistrictEO;
	}

	/**
	 * Validates whether the sales area is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aSalesAreaEO Tested sales area
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateSalesAreaAccess(
			BCiSessionUser aSessionUser,
			BCcSalesAreaEO aSalesAreaEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aSalesAreaEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcSalesAreaEO resolveSalesArea(BCcDataId aSalesAreaId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcSalesAreaEO salesAreaEO = systemDAO.getSalesArea(aSalesAreaId, LockMode.NONE);
		return salesAreaEO;
	}

	/**
	 * Validates whether the benefit is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aBenefitEO Tested benefit
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateBenefitAccess(
			BCiSessionUser aSessionUser,
			BCcBenefitEO aBenefitEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				aBenefitEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcBenefitEO resolveBenefit(BCcDataId aBenefitId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcBenefitEO benefitEO = systemDAO.getBenefit(aBenefitId, LockMode.NONE);
		return benefitEO;
	}

	/**
	 * Validates whether the customer branch is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerBranchEO Tested customer branch
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerBranchAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerBranchEO aCustomerBranchEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				aCustomerBranchEO.getCustomerBranchGroup());

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcCustomerBranchEO resolveCustomerBranch(BCcDataId aCustomerBranchId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerBranchEO customerBranchEO = customerDAO.getCustomerBranch(aCustomerBranchId, LockMode.NONE);
		return customerBranchEO;
	}

	/**
	 * Validates whether the customer interest is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestEO Tested customer interest
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerInterestAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerInterestEO aCustomerInterestEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				aCustomerInterestEO.getCustomerInterestGroup());

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves customer interest according to the customer interest identifier
	 *
	 * @param aCustomerInterestId Customer interest identifier
	 * @return customer interest EO
	 */
	private BCcCustomerInterestEO resolveCustomerInterest(BCcDataId aCustomerInterestId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerInterestEO customerInterestEO = customerDAO.getCustomerInterest(aCustomerInterestId, LockMode.NONE);

		return customerInterestEO;
	}

	/**
	 * Validates whether the customer origin is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerOriginEO Tested customer origin
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerOriginAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerOriginEO aCustomerOriginEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser,
				aCustomerOriginEO.getCustomerOriginGroup());

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcCustomerOriginEO resolveCustomerOrigin(BCcDataId aCustomerOriginId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerOriginEO customerOriginEO = customerDAO.getCustomerOrigin(aCustomerOriginId, LockMode.NONE);
		return customerOriginEO;
	}

	/**
	 * Validates car brand configuration access
	 *
	 * @param aSessionUser Session user
	 * @param aCarBrandConfigurationEO car brand configuration
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarBrandConfigurationAccess(
			BCiSessionUser aSessionUser,
			BCcCarBrandConfigurationEO aCarBrandConfigurationEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
				aSessionUser, aCarBrandConfigurationEO);
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcCarBrandConfigurationEO resolveCarBrandConfiguration(BCcDataId aCarBrandConfigurationId) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBrandConfigurationEO carBrandConfigurationEO = carDAO.getCarBrandConfiguration(aCarBrandConfigurationId, LockMode.NONE);
		return carBrandConfigurationEO;
	}

	/**
	 * Validates car brand access
	 *
	 * @param aSessionUser Session user
	 * @param aCarBrandEO car brand
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarBrandAccess(BCiSessionUser aSessionUser, BCcCarBrandEO aCarBrandEO, boolean aWritableAccess) {
		return BCnPermissionLevel.ENABLED;
	}

	private BCcCarBrandEO resolveCarBrand(BCcDataId aCarBrandId) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarBrandEO carBrandEO = carDAO.getCarBrand(aCarBrandId, LockMode.NONE);
		return carBrandEO;
	}

	/**
	 * Validates car segment configuration access
	 *
	 * @param aSessionUser Session user
	 * @param aCarSegmentConfigurationEO car segment configuration
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarSegmentConfigurationAccess(
			BCiSessionUser aSessionUser,
			BCcCarSegmentConfigurationEO aCarSegmentConfigurationEO,
			boolean aWritableAccess) {
		return validateCarSegmentAccess(aSessionUser, aCarSegmentConfigurationEO.getCarSegment(), aWritableAccess);
	}

	private BCcCarSegmentConfigurationEO resolveCarSegmentConfiguration(BCcDataId aCarSegmentConfigurationId) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarSegmentConfigurationEO carSegmentConfigurationEO = carDAO.getCarSegmentConfiguration(aCarSegmentConfigurationId, LockMode.NONE);
		return carSegmentConfigurationEO;
	}

	/**
	 * Validates car segment access
	 *
	 * @param aSessionUser Session user
	 * @param aCarSegmentEO car segment
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarSegmentAccess(BCiSessionUser aSessionUser, BCcCarSegmentEO aCarSegmentEO, boolean aWritableAccess) {
		return aCarSegmentEO.isEstimatedTotal() ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	private BCcCarSegmentEO resolveCarSegment(BCcDataId aCarSegmentId) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarSegmentEO carSegmentEO = carDAO.getCarSegment(aCarSegmentId, LockMode.NONE);
		return carSegmentEO;
	}

	/**
	 * Validates whether the car model set is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetEO Tested car model set
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarModelSetAccess(
			BCiSessionUser aSessionUser,
			BCcCarModelSetEO aCarModelSetEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aCarModelSetEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves car model set
	 *
	 * @param aCarModelSetId Car model set identifier
	 * @return car model set EO
	 */
	private BCcCarModelSetEO resolveCarModelSet(BCcDataId aCarModelSetId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);

		return carModelSetEO;
	}

	/**
	 * Validates whether the car model is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelEO Tested car model
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarModelAccess(
			BCiSessionUser aSessionUser,
			BCcCarModelEO aCarModelEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aCarModelEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves car model
	 *
	 * @param aCarModelId Car model identifier
	 * @return car model set EO
	 */
	private BCcCarModelEO resolveCarModel(BCcDataId aCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		return carModelEO;
	}

	/**
	 * Validates whether the external car model version is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aExternalCarModelVersionEO Tested external car model version
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateExternalCarModelVersionAccess(
			BCiSessionUser aSessionUser,
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
			boolean aWritableAccess) {

		BCcMarketEO marketEO = aExternalCarModelVersionEO.getMarket();
		if (!marketEO.isCapReferenceSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aExternalCarModelVersionEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves external car model version
	 *
	 * @param aExternalCarModelVersionId External car model version identifier
	 * @return external car model version EO
	 */
	private BCcExternalCarModelVersionEO resolveExternalCarModelVersion(BCcDataId aExternalCarModelVersionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.getExternalCarModelVersion(
				aExternalCarModelVersionId,
				LockMode.NONE);

		return externalCarModelVersionEO;
	}

	/**
	 * Validates whether the financial approval email notification is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalEmailNotificationEO Tested financial approval email notification
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateFinancialApprovalEmailNotificationAccess(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalEmailNotificationEO aFinancialApprovalEmailNotificationEO,
			boolean aWritableAccess) {

		BCcMarketEO marketEO = aFinancialApprovalEmailNotificationEO.getMarket();

		BCnSecurityAccessType securityAccessType;
		if (marketEO != null) {
			securityAccessType = BCsCommonSecurityUtils.validateMarketDependentDataAccess(
					aSessionUser,
					aFinancialApprovalEmailNotificationEO);
		}
		else {
			securityAccessType = BCnSecurityAccessType.WRITABLE;
		}

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcFinancialApprovalEmailNotificationEO resolveFinancialApprovalEmailNotification(BCcDataId aFinancialApprovalEmailNotificationId) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalEmailNotificationEO financialApprovalEmailNotificationEO = financeDAO.getFinancialApprovalEmailNotification(
				aFinancialApprovalEmailNotificationId,
				LockMode.NONE);
		return financialApprovalEmailNotificationEO;
	}

	private BCcEmailTemplateConfigurationEO resolveEmailTemplateConfiguration(BCcDataId aEmailTemplateConfigurationId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcEmailTemplateConfigurationEO financialApprovalEmailConfigurationEO = systemDAO.getEmailTemplateConfiguration(
				aEmailTemplateConfigurationId,
				LockMode.NONE);
		return financialApprovalEmailConfigurationEO;
	}

	/**
	 * Validates whether the email template configuration is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aEmailTemplateConfigurationEO Tested email template configuration
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateEmailTemplateConfigurationAccess(
			BCiSessionUser aSessionUser,
			BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO,
			boolean aWritableAccess) {

		BCcMarketEO marketEO = aEmailTemplateConfigurationEO.getMarket();

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateEmailTemplateConfigurationAccess(
				aSessionUser,
				aEmailTemplateConfigurationEO);
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcPaymentTermLeadTimeTypeEO resolvePaymentTermLeadTimeType(BCcDataId aPaymentTermLeadTimeTypeId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = systemDAO.getPaymentTermLeadTimeType(
				aPaymentTermLeadTimeTypeId,
				LockMode.NONE);
		return paymentTermLeadTimeTypeEO;
	}

	private BCnPermissionLevel validatePaymentTermLeadTimeTypeAccess(
			BCiSessionUser aSessionUser,
			BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = aPaymentTermLeadTimeTypeEO.isDefault()
				? BCnSecurityAccessType.READ_ONLY
				: BCnSecurityAccessType.WRITABLE;
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates whether the central account is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCentralAccountEO Central Account EO
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCentralAccountAccess(
			BCiSessionUser aSessionUser,
			BCcCentralAccountEO aCentralAccountEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMarketMandantDependentDataAccess(
				aSessionUser,
				aCentralAccountEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	private BCcCentralAccountEO resolveCentralAccount(BCcDataId aCentralAccountId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcCentralAccountEO centralAccountEO = systemDAO.getCentralAccount(aCentralAccountId, LockMode.NONE);
		return centralAccountEO;
	}

}