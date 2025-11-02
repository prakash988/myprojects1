package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiPromoteActionSecurityResolver}
 * </p>
 * <p>
 * Description: Promote action security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2019 14:20
 */
public interface BCiPromoteActionSecurityResolver extends BCiCommonSecurityResolver<BCnPromoteActionSecurityAction> {

	/**
	 * Resolves permission level for promote action list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promote action list viewing
	 */
	BCnPermissionLevel resolvePromoteActionListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promote action list export
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promote action list export
	 */
	BCnPermissionLevel resolvePromoteActionListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for published promote action overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for published promote action overview viewing
	 */
	BCnPermissionLevel resolvePublishedPromoteActionOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promote action version list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promote action version list viewing
	 */
	BCnPermissionLevel resolvePromoteActionVersionListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promote action version list export
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promote action version list export
	 */
	BCnPermissionLevel resolvePromoteActionVersionListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promote action version overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promote action version overview viewing
	 */
	BCnPermissionLevel resolvePromoteActionVersionOverviewViewingPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promote action viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the promote action
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action viewing
	 */
	BCnPermissionLevel resolvePromoteActionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action viewing base data
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action viewing base data
	 */
	BCnPermissionLevel resolvePromoteActionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action creation
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the "source" promote action version
	 * @return permission level for promote action creation
	 */
	BCnPermissionLevel resolvePromoteActionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action deletion
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the promote action
	 * @return permission level for promote action deletion
	 */
	BCnPermissionLevel resolvePromoteActionDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionId);

	/**
	 * Resolves permission level for promote action version creation
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the parent promote action version
	 * @return permission level for promote action version creation
	 */
	BCnPermissionLevel resolvePromoteActionVersionCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionId);

	/**
	 * Resolves permission level for promote action version copying
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the "source" promote action version
	 * @return permission level for promote action version copying
	 */
	BCnPermissionLevel resolvePromoteActionVersionCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action version modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action modification
	 */
	BCnPermissionLevel resolvePromoteActionVersionModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action planning year modification
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return permission level for promote action planning year modification
	 */
	BCnPermissionLevel resolvePromoteActionPlanningYearModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action car brand modification
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return permission level for promote action car brand modification
	 */
	BCnPermissionLevel resolvePromoteActionCarBrandModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action baseline budget
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return permission level for promote action baseline budget modification
	 */
	BCnPermissionLevel resolvePromoteActionBaselineBudgetModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action type modification
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return permission level for promote action type modification
	 */
	BCnPermissionLevel resolvePromoteActionTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action data type source modification
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @param aPromoteActionTypeId the identifier of the promote action type
	 * @return permission level for promote action data source type modification
	 */
	BCnPermissionLevel resolvePromoteActionDataSourceTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId, BCcDataId aPromoteActionTypeId);

	/**
	 * Resolves permission level for promote action sales type modification
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @param aPromoteActionTypeId the identifier of the promote action type
	 * @return permission level for promote action sales type modification
	 */
	BCnPermissionLevel resolvePromoteActionSalesTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId);

	/**
	 * Resolves permission level for promote action valid time period modification
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return permission level for promote action valid time period modification
	 */
	BCnPermissionLevel resolvePromoteActionValidTimePeriodModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action volume basis modification
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @param aPromoteActionTypeId the identifier of the promote action type
	 * @return permission level for promote action volume basis modification
	 */
	BCnPermissionLevel resolvePromoteActionVolumeBasisModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId);

	/**
	 * Resolves permission level for promote action condition modification
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @param aPromoteActionTypeId the identifier of the promote action type
	 * @return permission level for promote action condition modification
	 */
	BCnPermissionLevel resolvePromoteActionConditionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId);

	/**
	 * Resolves permission level for promote action condition modification
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @param aPromoteActionTypeId the identifier of the promote action type
	 * @return permission level for promote action condition modification
	 */
	BCnPermissionLevel resolvePromoteActionExternalConditionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId);

	/* Promote action plan */

	/**
	 * Resolves permission level for promote action plan version data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action
	 * @return permission level for promote action plan version data viewing
	 */
	BCnPermissionLevel resolvePromoteActionPlanDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action plan data modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action plan data modification
	 */
	BCnPermissionLevel resolvePromoteActionPlanDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action budget plan template generation
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action budget plan template generation
	 */
	BCnPermissionLevel resolvePromoteActionBudgetPlanTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves promote action toc document generation permission level
	 *
	 * @param aSessionUser session user
	 * @param aPromoteActionVersionId promote action version id
	 * @return promote action toc document generation permission level
	 */
	BCnPermissionLevel resolvePromoteActionTocDocumentGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action budget plan document modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action budget plan document modification
	 */
	BCnPermissionLevel resolvePromoteActionBudgetPlanDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action toc internal document modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action toc internal document modification
	 */
	BCnPermissionLevel resolvePromoteActionTocInternalDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action budget plan toc dealer document modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action toc dealer document modification
	 */
	BCnPermissionLevel resolvePromoteActionTocDealerDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action budget plan toc customer document modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action toc customer document modification
	 */
	BCnPermissionLevel resolvePromoteActionTocCustomerDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action toc section viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action toc section viewing
	 */
	BCnPermissionLevel resolvePromoteActionTocSectionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action budget section viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action budget section viewing
	 */
	BCnPermissionLevel resolvePromoteActionBudgetSectionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action plan modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action plan modification
	 */
	BCnPermissionLevel resolvePromoteActionSimplePlanModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action approval state modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionSectionApprovalId Identifier of the approval
	 * @return permission level for promote action approval state modification
	 */
	BCnPermissionLevel resolvePromoteActionApprovalStateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionSectionApprovalId);

	/**
	 * Resolves permission level for promote action statistics overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for promote action statistics overview viewing
	 */
	BCnPermissionLevel resolvePromoteActionStatisticsOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for promote action statistics data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action statistics data viewing
	 */
	BCnPermissionLevel resolvePromoteActionStatisticsDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action statistics report generation
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action statistics report generation
	 */
	BCnPermissionLevel resolvePromoteActionStatisticsReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId);


	/* Promote action document */

	/**
	 * Resolves permission level for promote action document list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the promote action
	 * @return permission level for promote action document list viewing
	 */
	BCnPermissionLevel resolvePromoteActionDocumentListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionId);

	/**
	 * Resolves permission level for promote action document list exporting
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the promote action
	 * @return permission level for exporting promote action document list
	 */
	BCnPermissionLevel resolvePromoteActionDocumentListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionId);

	/**
	 * Resolves permission level for promote action document viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionDocumentId Identifier of the promote action document
	 * @return permission level for promote action document viewing
	 */
	BCnPermissionLevel resolvePromoteActionDocumentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionDocumentId);

	/**
	 * Resolves permission level for promote action document creation
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of promote action
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @return permission level for promote action document list creation
	 */
	BCnPermissionLevel resolvePromoteActionDocumentCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action document modification
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionDocumentId Identifier of the promote action document
	 * @return permission level for promote action document modification
	 */
	BCnPermissionLevel resolvePromoteActionDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionDocumentId);

	/**
	 * Resolves permission level for promote action document deletion
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionDocumentId Identifier of the promote action document
	 * @return permission level for promote action document deletion
	 */
	BCnPermissionLevel resolvePromoteActionDocumentDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionDocumentId);

	/**
	 * Resolves permission level for promote action document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionDocumentId Identifier of the promote action document
	 * @return permission level for promote action document downloading
	 */
	BCnPermissionLevel resolvePromoteActionDocumentDownloadingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionDocumentId);

	/**
	 * Resolves the security condition for the promote action entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the promote action entity
	 */
	BCiPromoteActionSecurityCondition resolvePromoteActionSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for updating promote action budget plans
	 *
	 * @param aSessionUser Session user
	 * @return permission level for updating promote action budget plans
	 */
	BCnPermissionLevel resolveUpdatePromoteActionBudgetPlansPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves promote action toc viewing permission level
	 *
	 * @param aSessionUser session user
	 * @param aPromoteActionVersionId promote action version id
	 * @return promote action toc viewing permission level
	 */
	BCnPermissionLevel resolvePromoteActionTocDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves promote action toc modification permission level
	 *
	 * @param aSessionUser session user
	 * @param aPromoteActionVersionId promote action version id
	 * @return promote action toc modification permission level
	 */
	BCnPermissionLevel resolvePromoteActionTocDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId);

	/**
	 * Resolves permission level for promote action document selection downloading
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionSelectionDocumentId Identifier of the promote action selection document
	 * @return permission level for promote action document selection downloading
	 */
	BCnPermissionLevel resolvePromoteActionSelectionDocumentDownloadingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionSelectionDocumentId);

	/**
	 * Resolves promote action analysis viewing permission level
	 *
	 * @param aSessionUser session user
	 * @return promote action analysis viewing permission level
	 */
	BCnPermissionLevel resolvePromoteActionAnalysisViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves promote action analysis report generating permission level
	 *
	 * @param aSessionUser session user
	 * @return promote action analysis report generating permission level
	 */
	BCnPermissionLevel resolvePromoteActionAnalysisReportGeneratingPermissionLevel(BCiSessionUser aSessionUser);
}
