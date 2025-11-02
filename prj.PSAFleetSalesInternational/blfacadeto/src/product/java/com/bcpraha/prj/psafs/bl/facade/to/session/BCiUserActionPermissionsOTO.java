package com.bcpraha.prj.psafs.bl.facade.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiUserActionPermissionsOTO}
 * </p>
 * <p>
 * Description: User action permission OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 14.3.2013 21:41:32
 */
@PlTO
public interface BCiUserActionPermissionsOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for home dashboard
	 */
	BCnPermissionLevel getViewHomeDashboard();

	/**
	 * @return permission level for accessing customer list
	 */
	BCnPermissionLevel getViewCustomerListPermissionLevel();

	/**
	 * @return permission level for accessing protocol list
	 */
	BCnPermissionLevel getViewProtocolListPermissionLevel();

	/**
	 * @return permission level for accessing protocol request list
	 */
	BCnPermissionLevel getViewProtocolRequestListPermissionLevel();

	/**
	 * @return permission level for accessing the bonus list
	 */
	BCnPermissionLevel getViewBonusListPermissionLevel();

	/**
	 * @return permission level for accessing the bonus payment list
	 */
	BCnPermissionLevel getViewBonusPaymentListPermissionLevel();

	/**
	 * @return permission level for accessing contact list
	 */
	BCnPermissionLevel getViewContactListPermissionLevel();

	/**
	 * @return permission level for accessing dealer list
	 */
	BCnPermissionLevel getViewDealerListPermissionLevel();

	/**
	 * @return financial approval email configuration list permission level
	 */
	BCnPermissionLevel getViewEmailTemplateConfigurationListPermissionLevel();

	/**
	 * @return email notification configuration list permission level
	 */
	BCnPermissionLevel getViewEmailNotificationConfigurationListPermissionLevel();

	/**
	 * @return permission level for accessing market system configuration list
	 */
	BCnPermissionLevel getViewMarketSystemConfigurationListPermissionLevel();

	/**
	 * @return permission level for accessing market mandant system configuration list
	 */
	BCnPermissionLevel getViewMarketMandantSystemConfigurationListPermissionLevel();

	/**
	 * @return permission level for accessing external system configuration list
	 */
	BCnPermissionLevel getViewExternalSystemConfigurationListPermissionLevel();

	/**
	 * @return permission level for accessing user list
	 */
	BCnPermissionLevel getViewUserListPermissionLevel();

	/**
	 * @return permission level for accessing the KAM district list
	 */
	BCnPermissionLevel getViewKamDistrictListPermissionLevel();

	/**
	 * @return permission level for accessing the dealer sales area list
	 */
	BCnPermissionLevel getViewDealerSalesAreaListPermissionLevel();

	/**
	 * @return permission level for accessing the zone manager sales area list
	 */
	BCnPermissionLevel getViewZoneManagerSalesAreaListPermissionLevel();

	/**
	 * @return permission level for accessing the f2m leaser sales area list
	 */
	BCnPermissionLevel getViewF2mLeaserSalesAreaListPermissionLevel();

	/**
	 * @return permission level for accessing the benefit list
	 */
	BCnPermissionLevel getViewBenefitListPermissionLevel();

	/**
	 * @return view car brand configuration list
	 */
	BCnPermissionLevel getViewCarBrandConfigurationListPermissionLevel();

	/**
	 * @return permission level for accessing the car segment configuration list
	 */
	BCnPermissionLevel getViewCarSegmentConfigurationListPermissionLevel();

	/**
	 * @return permission level for the "central account list" viewing
	 */
	BCnPermissionLevel getViewCentralAccountListPermissionLevel();

	/**
	 * @return permission level for accessing customer interest list
	 */
	BCnPermissionLevel getViewCustomerInterestListPermissionLevel();

	/**
	 * @return permission level for accessing customer branch list
	 */
	BCnPermissionLevel getViewCustomerBranchListPermissionLevel();

	/**
	 * @return permission level for accessing customer origin list
	 */
	BCnPermissionLevel getViewCustomerOriginListPermissionLevel();

	/**
	 * @return permission level for accessing payment term lead time list
	 */
	BCnPermissionLevel getViewPaymentTermLeadTimeListPermissionLevel();

	/**
	 * @return permission level for accessing payment term lead time type list
	 */
	BCnPermissionLevel getViewPaymentTermLeadTimeTypeListPermissionLevel();

	/**
	 * @return permission level for accessing payment term approval type
	 */
	BCnPermissionLevel getViewPaymentTermApprovalTypePermissionLevel();

	/**
	 * @return permission level for accessing car model set list
	 */
	BCnPermissionLevel getViewCarModelSetListPermissionLevel();

	/**
	 * @return permission level for accessing car model list
	 */
	BCnPermissionLevel getViewCarModelListPermissionLevel();

	/**
	 * @return view cap reference list
	 */
	BCnPermissionLevel getViewCapReferenceListPermissionLevel();

	/**
	 * @return permission level for accessing promo code group list
	 */
	BCnPermissionLevel getViewPromoCodeGroupListPermissionLevel();

	/**
	 * @return permission level for accessing promo code list
	 */
	BCnPermissionLevel getViewPromoCodeListPermissionLevel();

	/**
	 * @return permission level for accessing sub sub channel list
	 */
	BCnPermissionLevel getViewSubSubChannelListPermissionLevel();

	/**
	 * @return permission level for accessing protocol accounting definition list
	 */
	BCnPermissionLevel getViewProtocolAccountingDefinitionListPermissionLevel();

	/**
	 * @return permission level for accessing the protocol types
	 */
	BCnPermissionLevel getViewProtocolTypeListPermissionLevel();

	/**
	 * @return permission level for accessing the protocol base conditions
	 */
	BCnPermissionLevel getViewProtocolBaseConditionListPermissionLevel();

	/**
	 * @return permission level for accessing the protocol mass operations
	 */
	BCnPermissionLevel getViewProtocolMassOperationListPermissionLevel();

	/**
	 * @return permission level for accessing the scoring group kpi
	 */
	BCnPermissionLevel getViewScoringKpiValueListPermissionLevel();

	/**
	 * @return permission level for accessing the scoring groups
	 */
	BCnPermissionLevel getViewScoringGroupListPermissionLevel();

	/**
	 * @return permission level for accessing the protocol discount authorization list
	 */
	BCnPermissionLevel getViewProtocolDiscountAuthorizationListPermissionLevel();

	/**
	 * @return permission level for accessing the protocol margin authorization list
	 */
	BCnPermissionLevel getViewProtocolMarginAuthorizationListPermissionLevel();

	/**
	 * @return permission level for protocol solicitation analysis data
	 */
	BCnPermissionLevel getViewProtocolSolicitationAnalysisDataPermissionLevel();

	/**
	 * @return permission level for accessing sales analysis list
	 */
	BCnPermissionLevel getViewSalesAnalysisListPermissionLevel();

	/* Financial Approval */

	/**
	 * @return financial approval list permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalListPermissionLevel();

	/**
	 * @return financial approval type list permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalTypeListPermissionLevel();

	/**
	 * @return financial approval authorization rule list permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalAuthorizationRuleListPermissionLevel();

	/**
	 * @return financial approval document type list permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalDocumentTypeListPermissionLevel();

	/**
	 * @return financial approval request type list permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalRequestTypeListPermissionLevel();

	/**
	 * @return financial approval user list permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalUserListPermissionLevel();

	/**
	 * @return financial approval email notification list permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalEmailNotificationListPermissionLevel();

	/**
	 * @return financial approval tooltip list permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalTooltipListPermissionLevel();

	/**
	 * @return permission level for accessing global customer payment approval list
	 */
	BCnPermissionLevel getViewCustomerPaymentApprovalListPermissionLevel();

	/**
	 * @return permission level for accessing the customer user notes
	 */
	BCnPermissionLevel getViewCustomerUserNotesPermissionLevel();

	/* Login and password */

	/**
	 * @return permission level for changing of the user role
	 */
	BCnPermissionLevel getChangeUserRolePermissionLevel();

	/**
	 * @return permission level for changing of the user role
	 */
	BCnPermissionLevel getChangeUserPasswordPermissionLevel();

	/**
	 * @return permission level for changing of the user language
	 */
	BCnPermissionLevel getChangeUserLanguagePermissionLevel();

	/* System */

	/**
	 * @return permission level for KAM sales area report generation
	 */
	BCnPermissionLevel getGenerateKamSalesAreaReportPermissionLevel();

	/**
	 * @return view security action list permission level
	 */
	BCnPermissionLevel getViewSecurityActionListPermissionLevel();

	/* Admin */

	/**
	 * @return permission level for scheduling the external export
	 */
	BCnPermissionLevel getScheduleExternalSystemDataExportPermissionLevel();

	/**
	 * @return permission level for scheduling the external export
	 */
	BCnPermissionLevel getScheduleFadInitDataExportPermissionLevel();

	/**
	 * @return permission level for c1st data export
	 */
	BCnPermissionLevel getExportC1stInitDataPermissionLevel();

	/**
	 * @return permission level for accessing the external system log list
	 */
	BCnPermissionLevel getViewExternalSystemLogListPermissionLevel();

	/**
	 * @return permission level for importing the external fad data
	 */
	BCnPermissionLevel getImportExternalFadDataPermissionLevel();

	/**
	 * @return permission level for fixing overlapping protocols
	 */
	BCnPermissionLevel getFixOverlappingProtocolsPermissionLevel();

	/**
	 * @return permission level for exporting the bulk schedule external system protocol
	 */
	BCnPermissionLevel getBulkScheduleExternalSystemProtocolDataExportPermissionLevel();

	/**
	 * @return permission level for exporting the protocol commercial policy data
	 */
	BCnPermissionLevel getExportProtocolCommercialPolicyDataPermissionLevel();

	/**
	 * @return permission level for importing the protocol commercial policy data
	 */
	BCnPermissionLevel getImportProtocolCommercialPolicyDataPermissionLevel();

	/**
	 * @return permission level for importing the customer subsidiary data
	 */
	BCnPermissionLevel getImportCustomerSubsidiaryGlobalDataPermissionLevel();

	/* Reports */

	/**
	 * @return permission level for user login statistics export
	 */
	BCnPermissionLevel getGenerateUserLoginStatisticsReportPermissionLevel();

	/**
	 * @return permission level for accessing the quartz job list
	 */
	BCnPermissionLevel getViewQuartzJobListPermissionLevel();

}
