package com.bcpraha.prj.sdbp.bl.core.budget;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdbp.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;

/**
 * <p>
 * Title: {@link BCcBudgetSecurityResolver}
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
 * @author vojtech.foret
 * @date 19.07.2019 15:42
 */
@Service
public class BCcBudgetSecurityResolver extends BCcCommonSecurityResolver<BCnBudgetSecurityAction> implements BCiBudgetSecurityResolver {

	@Override
	public Class<BCnBudgetSecurityAction> getSecurityActionClass() {
		return BCnBudgetSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnBudgetSecurityAction aSecurityAction) {

		if (BCnBudgetSecurityAction.VIEW_BASELINE_BUDGET.equals(aSecurityAction)) {
			return resolveBaselineBudgetViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBudgetSecurityAction.COPY_BASELINE_BUDGET.equals(aSecurityAction)) {
			return resolveBaselineBudgetVersionCopyingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBudgetSecurityAction.MODIFY_BASELINE_BUDGET.equals(aSecurityAction)) {
			return resolveBaselineBudgetModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBudgetSecurityAction.DELETE_BASELINE_BUDGET.equals(aSecurityAction)) {
			return resolveBaselineBudgetDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBudgetSecurityAction.GENERATE_BASELINE_BUDGET_PLAN_TEMPLATE.equals(aSecurityAction)) {
			return resolveBaselineBudgetPlanTemplateGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBudgetSecurityAction.VIEW_BUDGET_ANALYSIS.equals(aSecurityAction)) {
			return resolveBudgetAnalysisViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBudgetSecurityAction.MODIFY_BUDGET_ANALYSIS.equals(aSecurityAction)) {
			return resolveBudgetAnalysisModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBudgetSecurityAction.DELETE_BUDGET_ANALYSIS.equals(aSecurityAction)) {
			return resolveBudgetAnalysisDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBudgetSecurityAction.CALCULATE_BUDGET_ANALYSIS.equals(aSecurityAction)) {
			return resolveBudgetAnalysisCalculationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnBudgetSecurityAction.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS.equals(aSecurityAction)) {
			return resolveBudgetAnalysisPromoteActionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnBudgetSecurityAction aSecurityAction) {
		if (BCnBudgetSecurityAction.VIEW_BASELINE_BUDGET_OVERVIEW.equals(aSecurityAction)) {
			return resolveBaselineBudgetOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnBudgetSecurityAction.VIEW_BASELINE_BUDGET_LIST.equals(aSecurityAction)) {
			return resolveBaselineBudgetListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnBudgetSecurityAction.EXPORT_BASELINE_BUDGET_LIST.equals(aSecurityAction)) {
			return resolveBaselineBudgetListExportPermissionLevel(aSessionUser);
		}
		else if (BCnBudgetSecurityAction.CREATE_BASELINE_BUDGET.equals(aSecurityAction)) {
			return resolveBaselineBudgetCreationPermissionLevel(aSessionUser);
		}
		else if (BCnBudgetSecurityAction.VIEW_BUDGET_ANALYSIS_OVERVIEW.equals(aSecurityAction)) {
			return resolveBudgetAnalysisOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnBudgetSecurityAction.VIEW_BUDGET_ANALYSIS_LIST.equals(aSecurityAction)) {
			return resolveBudgetAnalysisListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnBudgetSecurityAction.EXPORT_BUDGET_ANALYSIS_LIST.equals(aSecurityAction)) {
			return resolveBudgetAnalysisListExportPermissionLevel(aSessionUser);
		}
		else if (BCnBudgetSecurityAction.CREATE_BUDGET_ANALYSIS.equals(aSecurityAction)) {
			return resolveBudgetAnalysisCreationPermissionLevel(aSessionUser);
		}
		else if (BCnBudgetSecurityAction.CALCULATE_BUDGET_ANALYSIS.equals(aSecurityAction)) {
			return resolveBudgetAnalysisCalculationPermissionLevel(aSessionUser, null);
		}
		else if (BCnBudgetSecurityAction.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS.equals(aSecurityAction)) {
			return resolveBudgetAnalysisPromoteActionModificationPermissionLevel(aSessionUser, null);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.VIEW_BASELINE_BUDGET_OVERVIEW);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.VIEW_BASELINE_BUDGET_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetListExportPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnBudgetSecurityAction.EXPORT_BASELINE_BUDGET_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.VIEW_BASELINE_BUDGET);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBaselineBudgetEO baselineBudgetEO = resolveBaselineBudget(aBaselineBudgetId);
		permissionLevel = validateBaselineBudgetAccess(aSessionUser, baselineBudgetEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetCreationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.CREATE_BASELINE_BUDGET);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetVersionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSourceBaselineBudgetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.CREATE_BASELINE_BUDGET_VERSION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSourceBaselineBudgetId != null) {
			BCcBaselineBudgetEO baselineBudgetEO = resolveBaselineBudget(aSourceBaselineBudgetId);
			permissionLevel = validateBaselineBudgetAccess(aSessionUser, baselineBudgetEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetVersionCopyingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSourceBaselineBudgetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.COPY_BASELINE_BUDGET);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSourceBaselineBudgetId != null) {
			BCcBaselineBudgetEO baselineBudgetEO = resolveBaselineBudget(aSourceBaselineBudgetId);
			permissionLevel = validateBaselineBudgetAccess(aSessionUser, baselineBudgetEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBaselineBudgetId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.MODIFY_BASELINE_BUDGET);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBaselineBudgetEO baselineBudgetEO = resolveBaselineBudget(aBaselineBudgetId);
		permissionLevel = validateBaselineBudgetAccess(aSessionUser, baselineBudgetEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBaselineBudgetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.DELETE_BASELINE_BUDGET);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBaselineBudgetEO baselineBudgetEO = resolveBaselineBudget(aBaselineBudgetId);

		permissionLevel = validateBaselineBudgetAccess(aSessionUser, baselineBudgetEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
		boolean referenced = budgetDAO.resolveIsBaselineBudgetReferenced(aBaselineBudgetId);
		if (referenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetPlanTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnBudgetSecurityAction.GENERATE_BASELINE_BUDGET_PLAN_TEMPLATE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBaselineBudgetEO baselineBudgetEO = resolveBaselineBudget(aBaselineBudgetId);
		permissionLevel = validateBaselineBudgetAccess(aSessionUser, baselineBudgetEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
		List<BCcBaselineBudgetCustomerCategoryContextEO> customerCategoryContextList = budgetDAO.getBaselineBudgetCustomerCategoryContextList(
				baselineBudgetEO.getPlanningYear().getPlanningYearId(),
				baselineBudgetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId());

		if (customerCategoryContextList.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnBudgetSecurityAction.DOWNLOAD_BASELINE_BUDGET_DOCUMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBaselineBudgetEO baselineBudgetEO = resolveBaselineBudget(aBaselineBudgetId);
		permissionLevel = validateBaselineBudgetAccess(aSessionUser, baselineBudgetEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetPlanningYearModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId) {
		return resolveBaselineBudgetFieldModificationPermissionLevel(aSessionUser, aBaselineBudgetId, aSourceBaselineBudgetId, 1);
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetNameModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId) {
		return resolveBaselineBudgetFieldModificationPermissionLevel(aSessionUser, aBaselineBudgetId, aSourceBaselineBudgetId, 1);
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetCarBrandModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId) {
		return resolveBaselineBudgetFieldModificationPermissionLevel(aSessionUser, aBaselineBudgetId, aSourceBaselineBudgetId, 1);
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetDescriptionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId) {
		return resolveBaselineBudgetFieldModificationPermissionLevel(aSessionUser, aBaselineBudgetId, aSourceBaselineBudgetId, null);
	}

	@Override
	public BCnPermissionLevel resolveBaselineBudgetPlanDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId) {

		if (aBaselineBudgetId == null) {
			if (aSourceBaselineBudgetId == null) {
				return BCnPermissionLevel.HIDDEN;
			}
			else {
				BCnPermissionLevel permissionLevel = resolveBaselineBudgetVersionCreationPermissionLevel(aSessionUser, aSourceBaselineBudgetId);
				if (BCnPermissionLevel.HIDDEN.equals(permissionLevel)) {
					return BCnPermissionLevel.HIDDEN;
				}
				else {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		BCnPermissionLevel permissionLevel = resolveBaselineBudgetFieldModificationPermissionLevel(
				aSessionUser,
				aBaselineBudgetId,
				aSourceBaselineBudgetId,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBaselineBudgetEO baselineBudgetEO = resolveBaselineBudget(aBaselineBudgetId);
		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
		List<BCcBaselineBudgetCustomerCategoryContextEO> customerCategoryContextList = budgetDAO.getBaselineBudgetCustomerCategoryContextList(
				baselineBudgetEO.getPlanningYear().getPlanningYearId(),
				baselineBudgetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId());

		if (customerCategoryContextList.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveBaselineBudgetFieldModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId,
			Integer aMaxVersionNumber) {

		if (aSourceBaselineBudgetId != null && aBaselineBudgetId != null) {
			throw new IllegalStateException("Only one id can be not null!");
		}

		BCnPermissionLevel permissionLevel;
		BCcBaselineBudgetEO baselineBudgetEO;
		if (aBaselineBudgetId != null) {
			permissionLevel = resolveBaselineBudgetModificationPermissionLevel(aSessionUser, aBaselineBudgetId);
			baselineBudgetEO = resolveBaselineBudget(aBaselineBudgetId);
		}
		else if (aSourceBaselineBudgetId != null) {
			permissionLevel = resolveBaselineBudgetVersionCreationPermissionLevel(aSessionUser, aSourceBaselineBudgetId);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				permissionLevel = resolveBaselineBudgetVersionCopyingPermissionLevel(aSessionUser, aSourceBaselineBudgetId);
			}
			baselineBudgetEO = resolveBaselineBudget(aSourceBaselineBudgetId);
		}
		else {
			permissionLevel = resolveBaselineBudgetCreationPermissionLevel(aSessionUser);
			baselineBudgetEO = null;
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aMaxVersionNumber != null && baselineBudgetEO != null) {
			BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
			BCcBaselineBudgetEO lastBaselineBudgetEO = budgetDAO.findLatestBaselineBudget(
					baselineBudgetEO.getPlanningYear().getPlanningYearId(),
					baselineBudgetEO.getCarBrand(),
					baselineBudgetEO.getBaselineBudgetName());

			int versionNumber = lastBaselineBudgetEO == null ? 0 : lastBaselineBudgetEO.getVersionNumber();
			versionNumber = aSourceBaselineBudgetId != null ? versionNumber + 1 : versionNumber;
			if (aMaxVersionNumber.compareTo(versionNumber) < 0) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCiGeneralCarBrandSecurityCondition resolveBaselineBudgetSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		return resolveGeneralCarBrandSecurityCondition(aSessionUser, aWriteableAccess);
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.VIEW_BUDGET_ANALYSIS_OVERVIEW);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.VIEW_BUDGET_ANALYSIS_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisListExportPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnBudgetSecurityAction.EXPORT_BUDGET_ANALYSIS_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBudgetAnalysisId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnBudgetSecurityAction.VIEW_BUDGET_ANALYSIS);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBudgetAnalysisEO budgetAnalysisEO = resolveBudgetAnalysis(aBudgetAnalysisId);
		permissionLevel = validaBudgetAnalysisAccess(aSessionUser, budgetAnalysisEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisCreationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.CREATE_BUDGET_ANALYSIS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aBudgetAnalysisId) {
		BCnPermissionLevel permissionLevel = resolveBudgetAnalysisCreationPermissionLevel(aSessionUser);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aBudgetAnalysisId != null) {
			BCcBudgetAnalysisEO budgetAnalysisEO = resolveBudgetAnalysis(aBudgetAnalysisId);
			permissionLevel = validaBudgetAnalysisAccess(aSessionUser, budgetAnalysisEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aBudgetAnalysisId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.MODIFY_BUDGET_ANALYSIS);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBudgetAnalysisEO budgetAnalysisEO = resolveBudgetAnalysis(aBudgetAnalysisId);
		permissionLevel = validaBudgetAnalysisAccess(aSessionUser, budgetAnalysisEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisDeletionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aBudgetAnalysisId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.DELETE_BUDGET_ANALYSIS);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcBudgetAnalysisEO budgetAnalysisEO = resolveBudgetAnalysis(aBudgetAnalysisId);
		permissionLevel = validaBudgetAnalysisAccess(aSessionUser, budgetAnalysisEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisCalculationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aBudgetAnalysisId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnBudgetSecurityAction.CALCULATE_BUDGET_ANALYSIS);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aBudgetAnalysisId != null) {
			BCcBudgetAnalysisEO budgetAnalysisEO = resolveBudgetAnalysis(aBudgetAnalysisId);
			permissionLevel = validaBudgetAnalysisAccess(aSessionUser, budgetAnalysisEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisPromoteActionTypeBudgetGroupFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBudgetAnalysisId,
			BCnBudgetAnalysisType aBudgetAnalysisType) {

		BCnBudgetAnalysisType budgetAnalysisType;
		if (aBudgetAnalysisId != null) {
			BCcBudgetAnalysisEO budgetAnalysisEO = resolveBudgetAnalysis(aBudgetAnalysisId);
			budgetAnalysisType = budgetAnalysisEO.getBudgetAnalysisType();
			if (aBudgetAnalysisType != null && !BCsObjectUtils.objectsEqual(budgetAnalysisType, aBudgetAnalysisType)) {
				throw new IllegalArgumentException("Invalid analysis type");
			}
		}
		else {
			if (aBudgetAnalysisType == null) {
				throw new IllegalArgumentException("Analysis type can not be null!");
			}
			budgetAnalysisType = aBudgetAnalysisType;
		}

		if (!BCnBudgetAnalysisType.PENETRATION.equals(budgetAnalysisType)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel;
		if (aBudgetAnalysisId != null) {
			permissionLevel = resolveBudgetAnalysisModificationPermissionLevel(aSessionUser, aBudgetAnalysisId);
		}
		else {
			permissionLevel = resolveBudgetAnalysisCreationPermissionLevel(aSessionUser);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBudgetAnalysisPromoteActionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aBudgetAnalysisId) {

		BCnPermissionLevel permissionLevel;
		if (aBudgetAnalysisId != null) {
			permissionLevel = resolveBudgetAnalysisModificationPermissionLevel(aSessionUser, aBudgetAnalysisId);
		}
		else {
			permissionLevel = resolveBudgetAnalysisCreationPermissionLevel(aSessionUser);
		}

		return permissionLevel;
	}

	@Override
	public BCiBudgetAnalysisSecurityCondition resolveBudgetAnalysisSecurityCondition(BCiSessionUser aSessionUser) {

		BCiCarBrandCondition carBrandCondition = BCsCommonSecurityUtils.resolveCarBrandCondition(aSessionUser);

		return new BCcBudgetAnalysisSecurityCondition(carBrandCondition, aSessionUser.getUserId());
	}

	/**
	 * Resolves baseline budget according to the baseline budgets identifier
	 *
	 * @param aBaselineBudgetId baseline budget identifier
	 * @return the baseline budget
	 */
	private BCcBaselineBudgetEO resolveBaselineBudget(BCcDataId aBaselineBudgetId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcBaselineBudgetEO baselineBudgetEO = budgetDAO.getBaselineBudget(aBaselineBudgetId, LockMode.NONE);

		return baselineBudgetEO;
	}

	private BCcBudgetAnalysisEO resolveBudgetAnalysis(BCcDataId aBudgetAnalysisId) {

		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
		BCcBudgetAnalysisEO budgetAnalysisEO = budgetDAO.getBudgetAnalysis(aBudgetAnalysisId, LockMode.NONE);

		return budgetAnalysisEO;
	}

	/**
	 * Validates whether the baseline budget is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aBaselineBudgetEO Tested baseline budget
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateBaselineBudgetAccess(
			BCiSessionUser aSessionUser,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCnSecurityAccessType.WRITABLE;

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates whether the budget analysis is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aBudgetAnalysisEO Tested budget analysis
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validaBudgetAnalysisAccess(
			BCiSessionUser aSessionUser,
			BCcBudgetAnalysisEO aBudgetAnalysisEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType;
		if (BCnBudgetAnalysisVisibilityType.SHARED.equals(aBudgetAnalysisEO.getVisibilityType())) {
			if (aSessionUser.getUserId().equals(aBudgetAnalysisEO.getCreatedBy().getUserId())) {
				securityAccessType = BCnSecurityAccessType.WRITABLE;
			}
			else {
				securityAccessType = BCnSecurityAccessType.READ_ONLY;
			}
		}
		else if (BCnBudgetAnalysisVisibilityType.PRIVATE.equals(aBudgetAnalysisEO.getVisibilityType())) {
			if (aSessionUser.getUserId().equals(aBudgetAnalysisEO.getCreatedBy().getUserId())) {
				securityAccessType = BCnSecurityAccessType.WRITABLE;
			}
			else {
				securityAccessType = BCnSecurityAccessType.NONE;
			}
		}
		else {
			throw new IllegalStateException("Unknown Budget Analysis Visibility Type");
		}

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

}
