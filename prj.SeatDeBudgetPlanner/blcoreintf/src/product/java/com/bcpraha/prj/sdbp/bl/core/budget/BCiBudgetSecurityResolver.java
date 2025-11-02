package com.bcpraha.prj.sdbp.bl.core.budget;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiBudgetSecurityResolver}
 * </p>
 * <p>
 * Description: Budget security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2020 18:27
 */
public interface BCiBudgetSecurityResolver extends BCiCommonSecurityResolver<BCnBudgetSecurityAction> {

	/**
	 * Resolves permission level for baseline budget overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for baseline budget overview viewing
	 */
	BCnPermissionLevel resolveBaselineBudgetOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for baseline budget list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for baseline budget list viewing
	 */
	BCnPermissionLevel resolveBaselineBudgetListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for baseline budget list export
	 *
	 * @param aSessionUser Session user
	 * @return permission level for baseline budget list export
	 */
	BCnPermissionLevel resolveBaselineBudgetListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for baseline budget viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @return permission level for baseline budget viewing
	 */
	BCnPermissionLevel resolveBaselineBudgetViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId);

	/**
	 * Resolves permission level for baseline budget creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for baseline budget creation
	 */
	BCnPermissionLevel resolveBaselineBudgetCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for baseline budget version creation
	 *
	 * @param aSessionUser Session user
	 * @param aSourceBaselineBudgetId source baseline budget id
	 * @return permission level for baseline budget version creation
	 */
	BCnPermissionLevel resolveBaselineBudgetVersionCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSourceBaselineBudgetId);

	/**
	 * Resolves permission level for baseline budget copying
	 *
	 * @param aSessionUser Session user
	 * @param aSourceBaselineBudgetId source baseline budget id
	 * @return permission level for baseline budget copying
	 */
	BCnPermissionLevel resolveBaselineBudgetVersionCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSourceBaselineBudgetId);

	/**
	 * Resolves permission level for baseline budget modification
	 *
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @return permission level for baseline budget modification
	 */
	BCnPermissionLevel resolveBaselineBudgetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBaselineBudgetId);

	/**
	 * Resolves permission level for baseline budget deletion
	 *
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @return permission level for baseline budget deletion
	 */
	BCnPermissionLevel resolveBaselineBudgetDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBaselineBudgetId);

	/**
	 * Resolves permission level for baseline budget plan template generation
	 *
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @return permission level for baseline budget  plan template generation
	 */
	BCnPermissionLevel resolveBaselineBudgetPlanTemplateGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBaselineBudgetId);

	/**
	 * Resolves permission level for baseline budget document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @return permission level for baseline budget document downloading
	 */
	BCnPermissionLevel resolveBaselineBudgetDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId);


	/**
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @param aSourceBaselineBudgetId source baseline budget id
	 * @return permission level for baseline budget planning year modification
	 */
	BCnPermissionLevel resolveBaselineBudgetPlanningYearModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId);

	/**
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @param aSourceBaselineBudgetId source baseline budget id
	 * @return permission level for baseline budget name modification
	 */
	BCnPermissionLevel resolveBaselineBudgetNameModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId);

	/**
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @param aSourceBaselineBudgetId source baseline budget id
	 * @return permission level for baseline budget car brand modification
	 */
	BCnPermissionLevel resolveBaselineBudgetCarBrandModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId);

	/**
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @param aSourceBaselineBudgetId source baseline budget id
	 * @return permission level for baseline budget description modification
	 */
	BCnPermissionLevel resolveBaselineBudgetDescriptionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId);

	/**
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetId Identifier of the baseline budget
	 * @param aSourceBaselineBudgetId source baseline budget id
	 * @return permission level for baseline budget plan document modification
	 */
	BCnPermissionLevel resolveBaselineBudgetPlanDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId);

	/**
	 * Resolves the security condition for the baseline budget
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the baseline budget
	 */
	BCiGeneralCarBrandSecurityCondition resolveBaselineBudgetSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for budget analysis overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for budget analysis overview viewing
	 */
	BCnPermissionLevel resolveBudgetAnalysisOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for budget analysis list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for budget analysis list viewing
	 */
	BCnPermissionLevel resolveBudgetAnalysisListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for budget analysis list export
	 *
	 * @param aSessionUser Session user
	 * @return permission level for budget analysis list export
	 */
	BCnPermissionLevel resolveBudgetAnalysisListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for budget analysis viewing
	 *
	 * @param aSessionUser Session user
	 * @param aBudgetAnalysisId Identifier of the budget analysis
	 * @return permission level for budget analysis viewing
	 */
	BCnPermissionLevel resolveBudgetAnalysisViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBudgetAnalysisId);

	/**
	 * Resolves permission level for budget analysis creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for budget analysis creation
	 */
	BCnPermissionLevel resolveBudgetAnalysisCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for budget analysis copying
	 *
	 * @param aSessionUser session user
	 * @param aBudgetAnalysisId Identifier of the budget analysis
	 * @return permission level for budget analysis copying
	 */
	BCnPermissionLevel resolveBudgetAnalysisCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBudgetAnalysisId);

	/**
	 * Resolves permission level for budget analysis modification
	 *
	 * @param aSessionUser Session user
	 * @param aBudgetAnalysisId Identifier of the budget analysis
	 * @return permission level for budget analysis modification
	 */
	BCnPermissionLevel resolveBudgetAnalysisModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBudgetAnalysisId);

	/**
	 * Resolves permission level for budget analysis deletion
	 *
	 * @param aSessionUser Session user
	 * @param aBudgetAnalysisId Identifier of the budget analysis
	 * @return permission level for budget analysis deletion
	 */
	BCnPermissionLevel resolveBudgetAnalysisDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBudgetAnalysisId);

	/**
	 * Resolves permission level for budget analysis calculation
	 *
	 * @param aSessionUser session user
	 * @param aBudgetAnalysisId Identifier of the budget analysis
	 * @return permission level for budget analysis calculation
	 */
	BCnPermissionLevel resolveBudgetAnalysisCalculationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBudgetAnalysisId);

	/**
	 * Resolves permission level for budget analysis promote action type group permission level
	 *
	 * @param aSessionUser the session id
	 * @param aBudgetAnalysisId budget analysis id
	 * @param aBudgetAnalysisType budget analysis type
	 * @return permission level for budget analysis promote action type group permission level
	 */
	BCnPermissionLevel resolveBudgetAnalysisPromoteActionTypeBudgetGroupFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBudgetAnalysisId,
			BCnBudgetAnalysisType aBudgetAnalysisType);

	/**
	 * Resolves permission level for budget analysis promote action modification
	 *
	 * @param aSessionUser session user
	 * @param aBudgetAnalysisId Identifier of the budget analysis
	 * @return permission level for budget promote action modification
	 */
	BCnPermissionLevel resolveBudgetAnalysisPromoteActionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBudgetAnalysisId);

	/**
	 * Resolves budget analysis security condition
	 *
	 * @param aSessionUser the session user
	 * @return budget analysis security condition
	 */
	BCiBudgetAnalysisSecurityCondition resolveBudgetAnalysisSecurityCondition(BCiSessionUser aSessionUser);

}
