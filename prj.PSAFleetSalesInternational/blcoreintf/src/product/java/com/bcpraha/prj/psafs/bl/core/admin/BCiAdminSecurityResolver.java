package com.bcpraha.prj.psafs.bl.core.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiAdminSecurityResolver}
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
 * @date 22.10.2013 13:29:00
 */
public interface BCiAdminSecurityResolver extends BCiCommonSecurityResolver<BCnAdminSecurityAction> {

	/* Market System Configuration */

	/**
	 * Resolves permission level for the market system configuration list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the market system configuration list viewing
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the market system configuration list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the market system configuration list export
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the market system configuration viewing
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the market system configuration viewing
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration base data viewing
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration base data viewing
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for the market system configuration modification
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the market system configuration modification
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration PreferredLanguage field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration PreferredLanguage field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationPreferredLanguageFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration DistanceUnit field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration DistanceUnit field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationDistanceUnitTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration "isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen" field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration ""isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen" " field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration CustomerNationalIdentName field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration CustomerNationalIdentName field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationCustomerNationalIdentNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration ProtocolRemainingDaysThreshold field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration ProtocolRemainingDaysThreshold field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationProtocolRemainingDaysThresholdFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration CustomerWithoutProtocolInDays field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration CustomerWithoutProtocolInDays field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationCustomerWithoutProtocolInDaysFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration "short tem solicitation analysis in days" field
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the short term solicitation analysis in days
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationShortTermSolicitationAnalysisInDaysFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration "long term solicitation analysisInDays" field
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the long term solicitation analysisInDays
	 */
	BCnPermissionLevel resolveLongTermSolicitationAnalysisInDaysFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration "scoring points validity in days" field
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the scoring points validity in days
	 */
	BCnPermissionLevel resolveScoringPointsValidityInDaysFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration "is scoring tool protocol solicitation document mandatory" field
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the is scoring tool protocol solicitation document mandatory
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration IsProtocolManagementSupported field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration IsProtocolManagementSupported field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsProtocolManagementSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration "is multi mandant protocol creation supported" field
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the is multi mandant protocol mass creation supported
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsMultiMandantProtocolCreationSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration "is default discount generated in protocol solicitation" field
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the is default discount generated in protocol solicitation
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration IsFinancialApprovalSupported field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration IsFinancialApprovalSupported field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsFinancialApprovalSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration IsAlphanumericZipCodeSupported field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration IsAlphanumericZipCodeSupported field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsAlphanumericZipCodeSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration IsDvlaSupported field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration IsDvlaSupported field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsDvlaSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration IsCapReferenceSupported field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration IsCapReferenceSupported field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsCapReferenceSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration IsLoginEnabled field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration IsLoginEnabled field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationIsLoginEnabledFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for market system configuration market field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for market system configuration market field
	 */
	BCnPermissionLevel resolveMarketSystemConfigurationMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/* Market Mandant System Configuration */

	/**
	 * Resolves permission level for the market mandant system configuration list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the market mandant system configuration list viewing
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the market mandant system configuration list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the market mandant system configuration list export
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the market mandant system configuration viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for the market mandant system configuration viewing
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for the market mandant system configuration modification
	 *
	 * @param aSessionUser Session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for the market mandant system configuration modification
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration IsProtocolManagementSupported field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration IsProtocolManagementSupported field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationIsProtocolManagementSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration IsFinancialApprovalSupported field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration IsFinancialApprovalSupported field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationIsFinancialApprovalSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration IsProfitabilityStudyMandatoryForFinancialApproval field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration IsProfitabilityStudyMandatoryForFinancialApproval field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration FinancialApprovalOpinionAuthorizationExpirationInHours field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration FinancialApprovalOpinionAuthorizationExpirationInHours field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationFinancialApprovalOpinionAuthorizationExpirationInHoursFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration IsPassengerCarSupported field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration IsPassengerCarSupported field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationIsPassengerCarSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration IsCommercialCarSupported field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration IsCommercialCarSupported field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationIsCommercialCarSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration FtExportTerminatedProtocolsThresholdInMonths field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration FtExportTerminatedProtocolsThresholdInMonths field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationFtExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevelFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration Scoring Tool Supported field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration Scoring Tool Supported field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationIsScoringToolSupportedFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration Scoring Tool Supported for all dealers field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration Scoring Tool Supported field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationIsScoringToolSupportedForAllDealersFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration Scoring Tool Supported for all dealers field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration max Automatic Solicitation CarPool Difference Threshold field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration Scoring Tool Supported for all dealers field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration max Automatic Solicitation CarPool CarCountRatio field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration Scoring Tool Supported for all dealers field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration min Automatic Solicitation Car Count Threshold field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for central account actor type field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationCentralAccountActorTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration market field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration market field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/**
	 * Resolves permission level for market mandant system configuration mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @return permission level for market mandant system configuration mandant field
	 */
	BCnPermissionLevel resolveMarketMandantSystemConfigurationMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSystemConfigurationId);

	/* External System Configuration */

	/**
	 * Resolves permission level for the external system configuration list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the external system configuration list viewing
	 */
	BCnPermissionLevel resolveExternalSystemConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the external system configuration list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the external system configuration list export
	 */
	BCnPermissionLevel resolveExternalSystemConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the external system configuration viewing
	 *
	 * @param aSessionUser Session user
	 * @param aExternalSystemConfigurationId Identifier of the external system configuration
	 * @return permission level for the external system configuration viewing
	 */
	BCnPermissionLevel resolveExternalSystemConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemConfigurationId);

	/**
	 * Resolves permission level for external system configuration market field
	 *
	 * @param aSessionUser the session user
	 * @param aExternalSystemConfigurationId Identifier of the external system configuration
	 * @return permission level for external system configuration market field
	 */
	BCnPermissionLevel resolveExternalSystemConfigurationMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemConfigurationId);

	/**
	 * Resolves permission level for external system configuration mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aExternalSystemConfigurationId Identifier of the external system configuration
	 * @return permission level for external system configuration mandant field
	 */
	BCnPermissionLevel resolveExternalSystemConfigurationMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemConfigurationId);

	/**
	 * Resolves the general security condition for the system configuration entities
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the system configuration entities
	 */
	BCiGeneralMarketMandantSecurityCondition resolveGeneralSystemConfigurationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Email Template Configuration */

	/**
	 * Resolves permission level for the email template configuration list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the email template configuration list viewing
	 */
	BCnPermissionLevel resolveEmailTemplateConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the email template configuration list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the email template configuration list export
	 */
	BCnPermissionLevel resolveEmailTemplateConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the email template configuration viewing
	 *
	 * @param aSessionUser Session user
	 * @param aEmailTemplateConfigurationId Identifier of the email template configuration
	 * @return permission level for the email template configuration viewing
	 */
	BCnPermissionLevel resolveEmailTemplateConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailTemplateConfigurationId);

	/**
	 * Resolves permission level for the email template configuration creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the email template configuration creation
	 */
	BCnPermissionLevel resolveEmailTemplateConfigurationCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the email template configuration modification
	 *
	 * @param aSessionUser Session user
	 * @param aEmailTemplateConfigurationId Identifier of the email template configuration
	 * @return permission level for the email template configuration modification
	 */
	BCnPermissionLevel resolveEmailTemplateConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailTemplateConfigurationId);

	/**
	 * Resolves permission level for the email template configuration deletion
	 *
	 * @param aSessionUser Session user
	 * @param aEmailTemplateConfigurationId Identifier of the email template configuration
	 * @return permission level for the email template configuration deletion
	 */
	BCnPermissionLevel resolveEmailTemplateConfigurationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailTemplateConfigurationId);

	/**
	 * Resolves the security condition for the email template configuration entity
	 *
	 * @param aSessionUser the session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the email template configuration entity
	 */
	BCiEmailTemplateConfigurationSecurityCondition resolveEmailTemplateConfigurationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Email Notification Configuration */

	/**
	 * Resolves permission level for the email notification configuration list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the email notification configuration list viewing
	 */
	BCnPermissionLevel resolveEmailNotificationConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the email notification configuration list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the email notification configuration list export
	 */
	BCnPermissionLevel resolveEmailNotificationConfigurationListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the email notification configuration viewing
	 *
	 * @param aSessionUser Session user
	 * @param aEmailNotificationConfigurationId Identifier of the email notification configuration
	 * @return permission level for the email notification configuration viewing
	 */
	BCnPermissionLevel resolveEmailNotificationConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId);

	/**
	 * Resolves permission level for the email notification configuration creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the email notification configuration creation
	 */
	BCnPermissionLevel resolveEmailNotificationConfigurationCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the email notification configuration modification
	 *
	 * @param aSessionUser Session user
	 * @param aEmailNotificationConfigurationId Identifier of the email notification configuration
	 * @return permission level for the email notification configuration modification
	 */
	BCnPermissionLevel resolveEmailNotificationConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId);

	/**
	 * Resolves permission level for the email notification configuration deletion
	 *
	 * @param aSessionUser Session user
	 * @param aEmailNotificationConfigurationId Identifier of the email notification configuration
	 * @return permission level for the email notification configuration deletion
	 */
	BCnPermissionLevel resolveEmailNotificationConfigurationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId);

	/**
	 * Resolves permission level for the email notification configuration market field
	 *
	 * @param aSessionUser the session user
	 * @param aEmailNotificationConfigurationId Identifier of the email notification configuration
	 * @return permission level for the email notification configuration market field
	 */
	BCnPermissionLevel resolveEmailNotificationConfigurationMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId);

	/**
	 * Resolves permission level for the email notification configuration market field
	 *
	 * @param aSessionUser the session user
	 * @param aEmailNotificationConfigurationId Identifier of the email notification configuration
	 * @param aEmailNotificationEventType email notification event type
	 * @return permission level for the email notification configuration market field
	 */
	BCnPermissionLevel resolveEmailNotificationConfigurationTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aEmailNotificationConfigurationId,
			BCnEmailNotificationEventType aEmailNotificationEventType);

	/**
	 * Resolves the security condition for the email notification configuration entity
	 *
	 * @param aSessionUser the session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the email notification configuration entity
	 */
	BCiGeneralMarketSecurityCondition resolveEmailNotificationConfigurationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* User management */

	/**
	 * Resolves permission level for the user list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user viewing
	 */
	BCnPermissionLevel resolveUserListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user export
	 */
	BCnPermissionLevel resolveUserListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user viewing
	 *
	 * @param aSessionUser Session user
	 * @param aUserId Identifier of the user
	 * @return permission level for the user modification
	 */
	BCnPermissionLevel resolveUserViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId);

	/**
	 * Resolves permission level for the user modification
	 *
	 * @param aSessionUser Session user
	 * @param aUserId Identifier of the user
	 * @return permission level for the user modification
	 */
	BCnPermissionLevel resolveUserModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId);

	/**
	 * Resolves field permission level for the "isConfidentialAccessDataAllowed"
	 *
	 * @param aSessionUser Session user
	 * @param aUserRoleId identifier of the user role
	 * @return field permission level
	 */
	BCnPermissionLevel resolveUserIsConfidentialDataAccessibleFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserRoleId);

	/* KAM district management */

	/**
	 * Resolves permission level for the kam district list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the kam district viewing
	 */
	BCnPermissionLevel resolveKamDistrictListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the kam district list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the kam district export
	 */
	BCnPermissionLevel resolveKamDistrictListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the kam district viewing
	 *
	 * @param aSessionUser Session user
	 * @param aKamDistrictId Identifier of the kam district
	 * @return permission level for the kam district viewing
	 */
	BCnPermissionLevel resolveKamDistrictViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aKamDistrictId);

	/**
	 * Resolves permission level for the kam district creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the kam district creation
	 */
	BCnPermissionLevel resolveKamDistrictCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the kam district modification
	 *
	 * @param aSessionUser Session user
	 * @param aKamDistrictId Identifier of the kam district
	 * @return permission level for the kam district modification
	 */
	BCnPermissionLevel resolveKamDistrictModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aKamDistrictId);

	/**
	 * Resolves permission level for the kam district deletion
	 *
	 * @param aSessionUser Session user
	 * @param aKamDistrictId Identifier of the kam district
	 * @return permission level for the kam district deletion
	 */
	BCnPermissionLevel resolveKamDistrictDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aKamDistrictId);

	/**
	 * Resolves permission level for the KAM district market field
	 *
	 * @param aSessionUser the session user
	 * @param aKamDistrictId Identifier of the KAM district
	 * @return permission level for the KAM district market field
	 */
	BCnPermissionLevel resolveKamDistrictMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aKamDistrictId);

	/**
	 * Resolves the security condition for the kam district entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the kam district entity
	 */
	BCiGeneralMarketSecurityCondition resolveKamDistrictSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Sales area */

	/**
	 * Resolves permission level for the sales area list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSalesAreaType the sales area type
	 * @return permission level for the sales area viewing
	 */
	BCnPermissionLevel resolveSalesAreaListViewingPermissionLevel(BCiSessionUser aSessionUser, BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for the sales area list exporting
	 *
	 * @param aSessionUser Session user
	 * @param aSalesAreaType the sales area type
	 * @return permission level for the sales area export
	 */
	BCnPermissionLevel resolveSalesAreaListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for the sales area viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @return permission level for the sales area viewing
	 */
	BCnPermissionLevel resolveSalesAreaViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId);

	/**
	 * Resolves permission level for the sales area creation
	 *
	 * @param aSessionUser Session user
	 * @param aSalesAreaType the sales area type
	 * @return permission level for the sales area creation
	 */
	BCnPermissionLevel resolveSalesAreaCreationPermissionLevel(BCiSessionUser aSessionUser, BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for the sales area modification
	 *
	 * @param aSessionUser Session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @return permission level for the sales area modification
	 */
	BCnPermissionLevel resolveSalesAreaModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId);

	/**
	 * Resolves permission level for the sales area deletion
	 *
	 * @param aSessionUser Session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @return permission level for the sales area deletion
	 */
	BCnPermissionLevel resolveSalesAreaDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId);

	/**
	 * Resolves permission level for the sales area market field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @return permission level for the sales area market field
	 */
	BCnPermissionLevel resolveSalesAreaMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId);

	/**
	 * Resolves permission level for sales area mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @return permission level for sales area mandant field
	 */
	BCnPermissionLevel resolveSalesAreaMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSalesAreaId);

	/**
	 * Resolves permission level for sales area code field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @param aSalesAreaType the sales area type
	 * @return permission level for sales area code field
	 */
	BCnPermissionLevel resolveSalesAreaCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for sales area region field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @param aSalesAreaType the sales area type
	 * @return permission level for sales area region field
	 */
	BCnPermissionLevel resolveSalesAreaRegionFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for sales area valid until field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @param aSalesAreaType the sales area type
	 * @return permission level for sales area valid until field
	 */
	BCnPermissionLevel resolveSalesAreaValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for sales area business type field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @param aSalesAreaType the sales area type
	 * @return permission level for sales area business type field
	 */
	BCnPermissionLevel resolveSalesAreaBusinessTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for sales area responsible user field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @param aSalesAreaType the sales area type
	 * @return permission level for sales area responsible user field
	 */
	BCnPermissionLevel resolveSalesAreaResponsibleUserFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for sales area is default user field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId identifier of the sales area
	 * @param aSalesAreaType the sales area type
	 * @return permission level for sales area is default field
	 */
	BCnPermissionLevel resolveSalesAreaIsDefaultFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for sales area master sales area field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @param aSalesAreaType the sales area type
	 * @return permission level for sales area master sales area field
	 */
	BCnPermissionLevel resolveSaleAreaMasterSalesAreaFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves permission level for sales area dealer (slave) sales area field
	 *
	 * @param aSessionUser the session user
	 * @param aSalesAreaId Identifier of the sales area
	 * @param aSalesAreaType the sales area type
	 * @return permission level for sales area dealer (slave) sales area field
	 */
	BCnPermissionLevel resolveSaleAreaDealerSalesAreaFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType);

	/**
	 * Resolves the security condition for the sales area entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the sales area entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveSalesAreaSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Benefit management */

	/**
	 * Resolves permission level for the benefit list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the benefit list viewing
	 */
	BCnPermissionLevel resolveBenefitListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the benefit list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the benefit list export
	 */
	BCnPermissionLevel resolveBenefitListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the benefit viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBenefitId Identifier of the benefit
	 * @return permission level for the benefit viewing
	 */
	BCnPermissionLevel resolveBenefitViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBenefitId);

	/**
	 * Resolves permission level for the benefit creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the benefit creation
	 */
	BCnPermissionLevel resolveBenefitCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the benefit modification
	 *
	 * @param aSessionUser Session user
	 * @param aBenefitId Identifier of the benefit
	 * @return permission level for the benefit modification
	 */
	BCnPermissionLevel resolveBenefitModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBenefitId);

	/**
	 * Resolves permission level for the benefit deletion
	 *
	 * @param aSessionUser Session user
	 * @param aBenefitId Identifier of the benefit
	 * @return permission level for the benefit deletion
	 */
	BCnPermissionLevel resolveBenefitDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBenefitId);

	/**
	 * Resolves permission level for the benefit market field
	 *
	 * @param aSessionUser the session user
	 * @param aBenefitId Identifier of the benefit
	 * @return permission level for the benefit market field
	 */
	BCnPermissionLevel resolveBenefitMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBenefitId);

	/**
	 * Resolves the security condition for the benefit entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the benefit entity
	 */
	BCiGeneralMarketSecurityCondition resolveBenefitSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Customer branch */

	/**
	 * Resolves permission level for the customer branch list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer branch viewing
	 */
	BCnPermissionLevel resolveCustomerBranchListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer branch list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer branch export
	 */
	BCnPermissionLevel resolveCustomerBranchListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer branch viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerBranchId Identifier of the customer branch
	 * @return permission level for the customer branch modification
	 */
	BCnPermissionLevel resolveCustomerBranchViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId);

	/**
	 * Resolves permission level for the customer branch creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer branch creation
	 */
	BCnPermissionLevel resolveCustomerBranchCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer branch modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerBranchId Identifier of the customer branch
	 * @return permission level for the customer branch modification
	 */
	BCnPermissionLevel resolveCustomerBranchModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId);

	/**
	 * Resolves permission level for the customer branch deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerBranchId Identifier of the customer branch
	 * @return permission level for the customer branch modification
	 */
	BCnPermissionLevel resolveCustomerBranchDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId);

	/**
	 * Resolves permission level for the Customer branch market field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerBranchId Identifier of the Customer branch
	 * @return permission level for the Customer branch market field
	 */
	BCnPermissionLevel resolveCustomerBranchMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId);

	/**
	 * Resolves permission level for the customer branch active field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerBranchId Identifier of the customer branch
	 * @return permission level for the customer branch active field
	 */
	BCnPermissionLevel resolveCustomerBranchActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerBranchId);

	/**
	 * Resolves the security condition for the customer branch entity
	 *
	 * @param aSessionUser the session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer branch entity
	 */
	BCiGeneralMarketSecurityCondition resolveCustomerBranchSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);


	/* Customer interest management */

	/**
	 * Resolves permission level for the customer interest list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer interest viewing
	 */
	BCnPermissionLevel resolveCustomerInterestListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer interest list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer interest export
	 */
	BCnPermissionLevel resolveCustomerInterestListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer interest viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return permission level for the customer interest modification
	 */
	BCnPermissionLevel resolveCustomerInterestViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId);

	/**
	 * Resolves permission level for the customer interest creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer interest creation
	 */
	BCnPermissionLevel resolveCustomerInterestCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer interest modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return permission level for the customer interest modification
	 */
	BCnPermissionLevel resolveCustomerInterestModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId);

	/**
	 * Resolves permission level for the customer interest deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return permission level for the customer interest modification
	 */
	BCnPermissionLevel resolveCustomerInterestDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId);

	/**
	 * Resolves permission level for modification of the customer interest type
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return permission level for the customer interest type modification
	 */
	BCnPermissionLevel resolveCustomerInterestTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId);

	/* Customer origin */

	/**
	 * Resolves permission level for the customer origin list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer origin viewing
	 */
	BCnPermissionLevel resolveCustomerOriginListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer origin list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer origin export
	 */
	BCnPermissionLevel resolveCustomerOriginListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer origin viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerOriginId Identifier of the customer origin
	 * @return permission level for the customer origin modification
	 */
	BCnPermissionLevel resolveCustomerOriginViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId);

	/**
	 * Resolves permission level for the customer origin creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer origin creation
	 */
	BCnPermissionLevel resolveCustomerOriginCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer origin modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerOriginId Identifier of the customer origin
	 * @return permission level for the customer origin modification
	 */
	BCnPermissionLevel resolveCustomerOriginModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId);

	/**
	 * Resolves permission level for the customer origin deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerOriginId Identifier of the customer origin
	 * @return permission level for the customer origin modification
	 */
	BCnPermissionLevel resolveCustomerOriginDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId);

	/**
	 * Resolves permission level for the Customer origin market field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerOriginId Identifier of the Customer origin
	 * @return permission level for the Customer origin market field
	 */
	BCnPermissionLevel resolveCustomerOriginMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId);

	/**
	 * Resolves permission level for the customer origin active field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerOriginId Identifier of the customer origin
	 * @return permission level for the customer origin active field
	 */
	BCnPermissionLevel resolveCustomerOriginActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId);

	/**
	 * Resolves permission level for the customer origin customer care field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerOriginId Identifier of the customer origin
	 * @return permission level for the customer origin customer care field
	 */
	BCnPermissionLevel resolveCustomerOriginCustomerCareFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerOriginId);

	/**
	 * Resolves the security condition for the customer origin entity
	 *
	 * @param aSessionUser the session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer origin entity
	 */
	BCiGeneralMarketSecurityCondition resolveCustomerOriginSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Payment term lead time */

	/**
	 * Resolves permission level for the payment term lead time list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the payment term lead time viewing
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the payment term lead time list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the payment term lead time export
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the payment term lead time viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeId Identifier of the payment term lead time
	 * @return permission level for the payment term lead time view
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeId);

	/**
	 * Resolves permission level for the payment term lead time creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the payment term lead time creation
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the payment term lead time modification
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeId Identifier of the payment term lead time
	 * @return permission level for the payment term lead time modification
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeId);

	/**
	 * Resolves permission level for the payment term lead time deletion
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeId Identifier of the payment term lead time
	 * @return permission level for the payment term lead time deletion
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeId);

	/**
	 * Resolves permission level for the payment term lead time code field
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeId Identifier of the payment term lead time
	 * @return permission level for the payment term lead time code field
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeCodeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeId);

	/**
	 * Resolves permission level for the payment term lead time in days field
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeId Identifier of the payment term lead time
	 * @return permission level for the payment term lead time in days field
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeInDaysFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeId);

	/**
	 * Resolves permission level for the payment term lead time is active field
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeId Identifier of the payment term lead time
	 * @return permission level for the payment term lead time is active field
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeIsActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeId);

	/**
	 * Resolves permission level for the payment term lead time market restriction field
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeId Identifier of the payment term lead time
	 * @param aMarketId Identifier of the payment term lead time restriction
	 * @return permission level for the payment term lead time market restriction field
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeMarketRestrictionFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeId,
			BCcDataId aMarketId);

	/* Payment term lead time type */

	/**
	 * Resolves permission level for the payment term lead time type list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the payment term lead timev viewing
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the payment term lead time type list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the payment term lead time type export
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the payment term lead time type viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeTypeId Identifier of the payment term lead time type
	 * @return permission level for the payment term lead time type view
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId);

	/**
	 * Resolves permission level for the payment term lead time type creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the payment term lead time type creation
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the payment term lead time type modification
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeTypeId Identifier of the payment term lead time type
	 * @return permission level for the payment term lead time type modification
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId);

	/**
	 * Resolves permission level for the payment term lead time type deletion
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeTypeId Identifier of the payment term lead time type
	 * @return permission level for the payment term lead time type deletion
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId);

	/**
	 * Resolves permission level for the payment term lead time type code field
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeTypeId Identifier of the payment term lead time type
	 * @return permission level for the payment term lead time type code field
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId);

	/**
	 * Resolves permission level for the payment term lead time type name field
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeTypeId Identifier of the payment term lead time type
	 * @return permission level for the payment term lead time type name field
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId);

	/**
	 * Resolves permission level for the payment term lead time type is active field
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeTypeId Identifier of the payment term lead time type
	 * @return permission level for the payment term lead timev is active field
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeIsActiveFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId);

	/**
	 * Resolves permission level for the payment term lead time type market restriction field
	 *
	 * @param aSessionUser Session user
	 * @param aPaymentTermLeadTimeTypeId Identifier of the payment term lead time type
	 * @param aMarketId market id
	 * @return permission level for the payment term lead time type market restriction field
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeMarketRestrictionFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPaymentTermLeadTimeTypeId, BCcDataId aMarketId);

	/**
	 * Resolves permission level for the payment term lead time type localization modification
	 *
	 * @param aSessionUser session user
	 * @param aPaymentTermLeadTimeTypeId payment term lead time type id
	 * @param aResourceKeyId resource key id
	 * @return permission level for the payment term lead time type localization modification
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeLocalizationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId,
			BCcDataId aResourceKeyId);

	/**
	 * Resolves permission level for the payment term lead time type localization modification
	 *
	 * @param aSessionUser session user
	 * @param aPaymentTermLeadTimeTypeId payment term lead time type id
	 * @param aResourceKeyId resource key id
	 * @return permission level for the payment term lead time type localization modification
	 */
	BCnPermissionLevel resolvePaymentTermLeadTimeTypeLocalizationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPaymentTermLeadTimeTypeId,
			BCcDataId aResourceKeyId);

	/* Payment term approval */

	/**
	 * Resolves permission level for the payment term approval type viewing
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the payment term approval type
	 * @return permission level for the payment term approval type viewing
	 */
	BCnPermissionLevel resolvePaymentTermApprovalTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for the payment term approval type modification
	 *
	 * @param aSessionUser Session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the payment term approval type modification
	 */
	BCnPermissionLevel resolvePaymentTermApprovalTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for the payment term approval type  market field
	 *
	 * @param aSessionUser the session user
	 * @param aMarketId Identifier of the market
	 * @return permission level for the payment term approval type market field
	 */
	BCnPermissionLevel resolvePaymentTermApprovalTypeMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId);

	/* Car model set */

	/**
	 * Resolves permission level for the car model set list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model set viewing
	 */
	BCnPermissionLevel resolveCarModelSetListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model set list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car set model export
	 */
	BCnPermissionLevel resolveCarModelSetListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model set viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId car model set id
	 * @return permission level for the car model set viewing
	 */
	BCnPermissionLevel resolveCarModelSetViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set creation
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId car model set id (the source car model set in case of the copying)
	 * @return permission level for the car model set creation
	 */
	BCnPermissionLevel resolveCarModelSetCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set modification
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set modification
	 */
	BCnPermissionLevel resolveCarModelSetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set modification
	 */
	BCnPermissionLevel resolveCarModelSetDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set publish
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set publish
	 */
	BCnPermissionLevel resolveCarModelSetPublishingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for car model set market field
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for car model set market field
	 */
	BCnPermissionLevel resolveCarModelSetMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for car model set mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for car model set mandant field
	 */
	BCnPermissionLevel resolveCarModelSetMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set name field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set name field
	 */
	BCnPermissionLevel resolveCarModelSetNameFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set description field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set description field
	 */
	BCnPermissionLevel resolveCarModelSetDescriptionFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set year field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set year field
	 */
	BCnPermissionLevel resolveCarModelSetYearFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set active field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set active field
	 */
	BCnPermissionLevel resolveCarModelSetActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model adding
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model adding
	 */
	BCnPermissionLevel resolveCarModelSetCarModelAddingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model removing
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model removing
	 */
	BCnPermissionLevel resolveCarModelSetCarModelRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId,
			BCcDataId aCarModelId);

	/**
	 * Resolves the security condition for the car model set entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the car model set entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveCarModelSetSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Car model */

	/**
	 * Resolves permission level for the car model list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model list viewing
	 */
	BCnPermissionLevel resolveCarModelListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model list export
	 */
	BCnPermissionLevel resolveCarModelListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId car model id
	 * @return permission level for the car model viewing
	 */
	BCnPermissionLevel resolveCarModelViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model creation
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId car model id (the source car model in case of the copying)
	 * @return permission level for the car model creation
	 */
	BCnPermissionLevel resolveCarModelCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model modification
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model modification
	 */
	BCnPermissionLevel resolveCarModelModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car line field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car line field
	 */
	BCnPermissionLevel resolveCarModelCarLineFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car utilization field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car utilization field
	 */
	BCnPermissionLevel resolveCarModelCarUtilizationFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car year field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car year field
	 */
	BCnPermissionLevel resolveCarModelYearFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model name field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model name field
	 */
	BCnPermissionLevel resolveCarModelNameFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car active field
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car active field
	 */
	BCnPermissionLevel resolveCarModelActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model attribute modification
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model attribute modification
	 */
	BCnPermissionLevel resolveCarModelAttributeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model deletion
	 *
	 * @param aSessionUser Session customer interest
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model modification
	 */
	BCnPermissionLevel resolveCarModelDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId car model id
	 * @return permission level for the car model list viewing
	 */
	BCnPermissionLevel resolveCarModelVersionListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model list export
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId car model id
	 * @return permission level for the car model list export
	 */
	BCnPermissionLevel resolveCarModelVersionListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for modification of the "default car model version"
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for ""default car model version" modification
	 */
	BCnPermissionLevel resolveDefaultCarModelVersionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId);

	/**
	 * Resolves permission level for generation of the "affected lcdv codes" report
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for "affected lcdv codes" report generation
	 */
	BCnPermissionLevel resolveAffectedCarModelVersionCodesReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId);

	/**
	 * Resolves permission level for view car model history list
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for view car model history
	 */
	BCnPermissionLevel resolveCarModelHistoryListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId);

	/**
	 * Resolves permission level for export car model history list
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for export car model history
	 */
	BCnPermissionLevel resolveCarModelHistoryListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId);

	/**
	 * Resolves permission level for car model market field
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for car model market field
	 */
	BCnPermissionLevel resolveCarModelMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for car model mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for car model mandant field
	 */
	BCnPermissionLevel resolveCarModelMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves the security condition for the car model entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the car model entity
	 */
	BCiCarModelSecurityCondition resolveCarModelSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* CAP reference */

	/**
	 * Resolves permission level for viewing CAP reference list
	 *
	 * @param aSessionUser Session user
	 * @return permission level for CAP reference viewing
	 */
	BCnPermissionLevel resolveCapReferenceListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for exporting CAP reference list
	 *
	 * @param aSessionUser Session user
	 * @return permission level for CAP reference export
	 */
	BCnPermissionLevel resolveCapReferenceListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for viewing CAP reference
	 *
	 * @param aSessionUser Session user
	 * @param aExternalCarModelVersionId Identifier of the external car model version
	 * @return permission level for CAP reference viewing
	 */
	BCnPermissionLevel resolveCapReferenceViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aExternalCarModelVersionId);

	/**
	 * Resolves permission level for CAP reference market field
	 *
	 * @param aSessionUser the session user
	 * @param aExternalCarModelVersionId Identifier of the external car model version
	 * @return permission level for CAP reference market field
	 */
	BCnPermissionLevel resolveCapReferenceMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalCarModelVersionId);

	/**
	 * Resolves permission level for CAP reference mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aExternalCarModelVersionId Identifier of the external car model version
	 * @return permission level for CAP reference mandant field
	 */
	BCnPermissionLevel resolveCapReferenceMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalCarModelVersionId);

	/**
	 * Resolves the security condition for the CAP reference entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the CAP reference entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveCapReferenceSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Car brand */

	/**
	 * Resolves permission level for car brand configuration list viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for car brand configuration list viewing
	 */
	BCnPermissionLevel resolveCarBrandConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for car brand configuration creation
	 *
	 * @param aSessionUser session user
	 * @param aCarBrandId Identifier of the car brand
	 * @return permission level for car brand configuration creation
	 */
	BCnPermissionLevel resolveCarBrandConfigurationCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId);

	/**
	 * Resolves permission level for car brand configuration modification
	 *
	 * @param aSessionUser session user
	 * @param aCarBrandConfigurationId Identifier of the car brand configuration
	 * @return permission level for car brand configuration modification
	 */
	BCnPermissionLevel resolveCarBrandConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBrandConfigurationId);

	/**
	 * Resolves permission level for car brand configuration deletion
	 *
	 * @param aSessionUser session user
	 * @param aCarBrandConfigurationId Identifier of the car brand configuration
	 * @return permission level for car brand configuration deletion
	 */
	BCnPermissionLevel resolveCarBrandConfigurationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBrandConfigurationId);

	/**
	 * Resolves permission level for car brand configuration copying
	 *
	 * @param aSessionUser session user
	 * @param aMarketId Identifier of the market of the car brand configuration (can be null for all markets)
	 * @return permission level for car brand configuration copying
	 */
	BCnPermissionLevel resolveCarBrandConfigurationCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMarketId);

	/**
	 * Resolves permission level for car brand viewing
	 *
	 * @param aSessionUser session user
	 * @param aCarBrandId Identifier of the car brand
	 * @return permission level for car brand viewing
	 */
	BCnPermissionLevel resolveCarBrandViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId);

	/**
	 * Resolves permission level for car brand creation
	 *
	 * @param aSessionUser session user
	 * @return permission level for car brand creation
	 */
	BCnPermissionLevel resolveCarBrandCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for car brand modification
	 *
	 * @param aSessionUser session user
	 * @param aCarBrandId Identifier of the car brand
	 * @return permission level for car brand modification
	 */
	BCnPermissionLevel resolveCarBrandModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId);

	/**
	 * Resolves permission level for car brand deletion
	 *
	 * @param aSessionUser session user
	 * @param aCarBrandId Identifier of the car brand
	 * @return permission level for car brand deletion
	 */
	BCnPermissionLevel resolveCarBrandDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId);

	/**
	 * Resolves permission level for the car brand market field
	 *
	 * @param aSessionUser the session user
	 * @param aCarBrandId Identifier of the car brand
	 * @return permission level for the car brand market field
	 */
	BCnPermissionLevel resolveCarBrandMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarBrandId);

	/**
	 * Resolves permission level for car brand viewing
	 *
	 * @param aSessionUser session user
	 * @param aCarBrandId Identifier of the car brand
	 * @param aMarketId Identifier of the market
	 * @return permission level for external car brand data viewing
	 */
	BCnPermissionLevel resolveExternalCarBrandDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBrandId,
			BCcDataId aMarketId);

	/**
	 * Resolves permission level for car brand modification
	 *
	 * @param aSessionUser session user
	 * @param aCarBrandId Identifier of the car brand
	 * @param aMarketId Identifier of the market
	 * @return permission level for external car brand data modification
	 */
	BCnPermissionLevel resolveExternalCarBrandDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarBrandId,
			BCcDataId aMarketId);

	/**
	 * Resolves the security condition for the car brand entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the car brand entity
	 */
	BCiGeneralMarketSecurityCondition resolveCarBrandSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);


	/* Car segment */

	/**
	 * Resolves permission level for car segment configuration list viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for car segment configuration list viewing
	 */
	BCnPermissionLevel resolveCarSegmentConfigurationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for car segment configuration creation
	 *
	 * @param aSessionUser session user
	 * @param aCarSegmentId Identifier of the respective car segment
	 * @return permission level for car segment configuration creation
	 */
	BCnPermissionLevel resolveCarSegmentConfigurationCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarSegmentId);

	/**
	 * Resolves permission level for car segment configuration modification
	 *
	 * @param aSessionUser session user
	 * @param aCarSegmentConfigurationId Identifier of the car segment configuration
	 * @return permission level for car segment configuration modification
	 */
	BCnPermissionLevel resolveCarSegmentConfigurationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarSegmentConfigurationId);

	/**
	 * Resolves permission level for car segment configuration deletion
	 *
	 * @param aSessionUser session user
	 * @param aCarSegmentConfigurationId Identifier of the car segment configuration
	 * @return permission level for car segment configuration deletion
	 */
	BCnPermissionLevel resolveCarSegmentConfigurationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarSegmentConfigurationId);

	/**
	 * Resolves permission level for car segment configuration copying
	 *
	 * @param aSessionUser session user
	 * @return permission level for car segment configuration copying
	 */
	BCnPermissionLevel resolveCarSegmentConfigurationCopyingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for car segment viewing
	 *
	 * @param aSessionUser session user
	 * @param aCarSegmentId Identifier of the car segment
	 * @return permission level for car segment viewing
	 */
	BCnPermissionLevel resolveCarSegmentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarSegmentId);

	/**
	 * Resolves permission level for car segment creation
	 *
	 * @param aSessionUser session user
	 * @return permission level for car segment creation
	 */
	BCnPermissionLevel resolveCarSegmentCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for car segment modification
	 *
	 * @param aSessionUser session user
	 * @param aCarSegmentId Identifier of the car segment
	 * @return permission level for car segment modification
	 */
	BCnPermissionLevel resolveCarSegmentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarSegmentId);

	/**
	 * Resolves permission level for car segment deletion
	 *
	 * @param aSessionUser session user
	 * @param aCarSegmentId Identifier of the car segment
	 * @return permission level for car segment deletion
	 */
	BCnPermissionLevel resolveCarSegmentDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarSegmentId);

	/* Data import/export */

	/**
	 * Resolves permission level for user login statistics report
	 *
	 * @param aSessionUser session user
	 * @return permission level for user login statistics report
	 */
	BCnPermissionLevel resolveUserLoginStatisticsReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/* Protocol commercial policy */

	/**
	 * Resolves permission level for export of protocol commercial policy data
	 *
	 * @param aSessionUser session user
	 * @return permission level for export of protocol commercial policy data
	 */
	BCnPermissionLevel resolveProtocolCommercialPolicyDataExportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for import of protocol commercial policy data
	 *
	 * @param aSessionUser session user
	 * @return permission level for import of protocol commercial policy data
	 */
	BCnPermissionLevel resolveProtocolCommercialPolicyDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the security condition for the protocol commercial policy
	 *
	 * @param aSessionUser Session user
	 * @return the security condition for the protocol commercial policy
	 */
	BCiGeneralMarketMandantSecurityCondition resolveProtocolCommercialPolicySecurityCondition(BCiSessionUser aSessionUser);

	/* Financial approval document type */

	/**
	 * Resolves financial approval document type list viewing permission level
	 *
	 * @param aSessionUser session user
	 * @return financial approval document type list viewing permission level
	 */
	BCnPermissionLevel resolveFinancialApprovalDocumentTypeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves financial approval document type list export permission level
	 *
	 * @param aSessionUser session user
	 * @return financial approval document type list export permission level
	 */
	BCnPermissionLevel resolveFinancialApprovalDocumentTypeListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves financial approval document type viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aFinancialApprovalDocumentTypeId financial approval document type id
	 * @return financial approval document type viewing permission level
	 */
	BCnPermissionLevel resolveFinancialApprovalDocumentTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalDocumentTypeId);

	/**
	 * Resolves financial approval document type creation permission level
	 *
	 * @param aSessionUser session user
	 * @return financial approval document type creation permission level
	 */
	BCnPermissionLevel resolveFinancialApprovalDocumentTypeCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves financial approval document type modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aFinancialApprovalDocumentTypeId financial approval document type id
	 * @return financial approval document type modification permission level
	 */
	BCnPermissionLevel resolveFinancialApprovalDocumentTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalDocumentTypeId);

	/**
	 * Resolves financial approval document type deletion permission level
	 *
	 * @param aSessionUser session user
	 * @param aFinancialApprovalDocumentTypeId financial approval document type id
	 * @return financial approval document type deletion permission level
	 */
	BCnPermissionLevel resolveFinancialApprovalDocumentTypeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalDocumentTypeId);

	/* Financial Approval Request Type */

	/**
	 * Resolves permission level for the financial approval request type list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval request type list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestTypeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval request type list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval request type list export
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestTypeListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval request type viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalRequestTypeId Identifier of the financial approval request type
	 * @return permission level for the financial approval request type viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestTypeId);

	/**
	 * Resolves permission level for the financial approval request type creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval request type creation
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestTypeCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval request type modification
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalRequestTypeId Identifier of the financial approval request type
	 * @return permission level for the financial approval request type modification
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestTypeId);

	/**
	 * Resolves permission level for the financial approval request type deletion
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalRequestTypeId Identifier of the financial approval request type
	 * @return permission level for the financial approval request type deletion
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestTypeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestTypeId);


	/* Financial Approval User */

	/**
	 * Resolves permission level for the financial approval user list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval user list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalUserListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval user list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval user list export
	 */
	BCnPermissionLevel resolveFinancialApprovalUserListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the security condition for the financial approval user entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the financial approval user entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalUserSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Financial Approval Email Notification */

	/**
	 * Resolves permission level for the financial approval email notification list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval email notification list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalEmailNotificationListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval email notification list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval email notification list export
	 */
	BCnPermissionLevel resolveFinancialApprovalEmailNotificationListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval email notification viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalEmailNotificationId Identifier of the financial approval email notification
	 * @return permission level for the financial approval email notification viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalEmailNotificationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalEmailNotificationId);

	/**
	 * Resolves permission level for the financial approval email notification creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval email notification creation
	 */
	BCnPermissionLevel resolveFinancialApprovalEmailNotificationCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval email notification modification
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalEmailNotificationId Identifier of the financial approval email notification
	 * @return permission level for the financial approval email notification modification
	 */
	BCnPermissionLevel resolveFinancialApprovalEmailNotificationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalEmailNotificationId);

	/**
	 * Resolves permission level for the financial approval email notification deletion
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalEmailNotificationId Identifier of the financial approval email notification
	 * @return permission level for the financial approval email notification deletion
	 */
	BCnPermissionLevel resolveFinancialApprovalEmailNotificationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalEmailNotificationId);

	/**
	 * Resolves the security condition for the financial approval email notification entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the financial approval email notification entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalEmailNotificationSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);


	/* Financial Approval Tooltip */

	/**
	 * Resolves permission level for the financial approval tooltip list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval tooltip list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalTooltipListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval tooltip list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval tooltip list export
	 */
	BCnPermissionLevel resolveFinancialApprovalTooltipListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval tooltip viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTooltipId Identifier of the financial approval tooltip
	 * @return permission level for the financial approval tooltip viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalTooltipViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTooltipId);

	/**
	 * Resolves permission level for the financial approval tooltip creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval tooltip creation
	 */
	BCnPermissionLevel resolveFinancialApprovalTooltipCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval tooltip modification
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTooltipId Identifier of the financial approval tooltip
	 * @return permission level for the financial approval tooltip modification
	 */
	BCnPermissionLevel resolveFinancialApprovalTooltipModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTooltipId);

	/**
	 * Resolves permission level for the financial approval tooltip deletion
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTooltipId Identifier of the financial approval tooltip
	 * @return permission level for the financial approval tooltip deletion
	 */
	BCnPermissionLevel resolveFinancialApprovalTooltipDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTooltipId);

	/* Central Account */

	/**
	 * Resolves permission level for central account list viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for central account list viewing
	 */
	BCnPermissionLevel resolveCentralAccountListViewingPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for central account list export
	 *
	 * @param aSessionUser session user
	 * @return permission level for central account list export
	 */
	BCnPermissionLevel resolveCentralAccountListExportPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission for central account viewing
	 *
	 * @param aSessionUser session user
	 * @param aCentralAccountId central account id
	 * @return permission for central account viewing
	 */
	BCnPermissionLevel resolveCentralAccountViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCentralAccountId);

	/**
	 * Resolves permission for central account creation
	 *
	 * @param aSessionUser session user
	 * @return permission for central account creation
	 */
	BCnPermissionLevel resolveCentralAccountCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission for central account modification
	 *
	 * @param aSessionUser session user
	 * @param aCentralAccountId central account id
	 * @return permission for central account modification
	 */
	BCnPermissionLevel resolveCentralAccountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCentralAccountId);

	/**
	 * Resolves permission for central account deletion
	 *
	 * @param aSessionUser session user
	 * @param aCentralAccountId central account id
	 * @return permission for central account deletion
	 */
	BCnPermissionLevel resolveCentralAccountDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCentralAccountId);

	/**
	 * Resolves permission level for central account market field
	 *
	 * @param aSessionUser the session user
	 * @param aCentralAccountId Identifier of the central account
	 * @return permission level for central account market field
	 */
	BCnPermissionLevel resolveCentralAccountMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCentralAccountId);

	/**
	 * Resolves permission level for central account mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aCentralAccountId Identifier of the central account
	 * @return permission level for central account mandant field
	 */
	BCnPermissionLevel resolveCentralAccountMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCentralAccountId);

	/**
	 * Resolves central account security condition
	 *
	 * @param aSessionUser session user
	 * @param aWriteableAccess writable access
	 * @return central account security condition
	 */
	BCiGeneralMarketMandantSecurityCondition resolveCentralAccountSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);
}
