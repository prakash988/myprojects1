package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionBudgetStrategyType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdbp.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionApprovalEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionSecurityResolver}
 * </p>
 * <p>
 * Description: Promote Action Security Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2019 15:42
 */
@Service
public class BCcPromoteActionSecurityResolver extends BCcCommonSecurityResolver<BCnPromoteActionSecurityAction>
		implements BCiPromoteActionSecurityResolver {

	@Override
	public Class<BCnPromoteActionSecurityAction> getSecurityActionClass() {
		return BCnPromoteActionSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnPromoteActionSecurityAction aSecurityAction) {

		if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_DATA.equals(aSecurityAction)) {
			return resolvePromoteActionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION.equals(aSecurityAction)) {
			return resolvePromoteActionCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.DELETE_PROMOTE_ACTION.equals(aSecurityAction)) {
			return resolvePromoteActionDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION_VERSION.equals(aSecurityAction)) {
			return resolvePromoteActionVersionCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.COPY_PROMOTE_ACTION_VERSION.equals(aSecurityAction)) {
			return resolvePromoteActionVersionCopyingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_VERSION.equals(aSecurityAction)) {
			return resolvePromoteActionVersionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_PLAN_DATA.equals(aSecurityAction)) {
			return resolvePromoteActionPlanDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_PLAN_DATA.equals(aSecurityAction)) {
			return resolvePromoteActionPlanDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_APPROVAL_STATE.equals(aSecurityAction)) {
			return resolvePromoteActionApprovalStateModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_BUDGET_PLAN_TEMPLATE.equals(aSecurityAction)) {
			return resolvePromoteActionBudgetPlanTemplateGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_TOC_DOCUMENT.equals(aSecurityAction)) {
			return resolvePromoteActionTocDocumentGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_STATISTICS_DATA.equals(aSecurityAction)) {
			return resolvePromoteActionStatisticsDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_STATISTICS_REPORT.equals(aSecurityAction)) {
			return resolvePromoteActionStatisticsReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_DOCUMENT_LIST.equals(aSecurityAction)) {
			return resolvePromoteActionDocumentListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.EXPORT_PROMOTE_ACTION_DOCUMENT_LIST.equals(aSecurityAction)) {
			return resolvePromoteActionDocumentListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_DOCUMENT.equals(aSecurityAction)) {
			return resolvePromoteActionDocumentViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION_DOCUMENT.equals(aSecurityAction)) {
			return resolvePromoteActionDocumentCreationPermissionLevel(aSessionUser, null, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_DOCUMENT.equals(aSecurityAction)) {
			return resolvePromoteActionDocumentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.DELETE_PROMOTE_ACTION_DOCUMENT.equals(aSecurityAction)) {
			return resolvePromoteActionDocumentDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_TOC_DATA.equals(aSecurityAction)) {
			return resolvePromoteActionTocDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_TOC_DATA.equals(aSecurityAction)) {
			return resolvePromoteActionTocDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnPromoteActionSecurityAction aSecurityAction) {
		if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_LIST.equals(aSecurityAction)) {
			return resolvePromoteActionListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPromoteActionSecurityAction.EXPORT_PROMOTE_ACTION_LIST.equals(aSecurityAction)) {
			return resolvePromoteActionListExportPermissionLevel(aSessionUser);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PUBLISHED_PROMOTE_ACTION_OVERVIEW.equals(aSecurityAction)) {
			return resolvePublishedPromoteActionOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_VERSION_LIST.equals(aSecurityAction)) {
			return resolvePromoteActionVersionListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPromoteActionSecurityAction.EXPORT_PROMOTE_ACTION_VERSION_LIST.equals(aSecurityAction)) {
			return resolvePromoteActionVersionListExportPermissionLevel(aSessionUser);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_VERSION_OVERVIEW.equals(aSecurityAction)) {
			return resolvePromoteActionVersionOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION.equals(aSecurityAction)) {
			return resolvePromoteActionCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnPromoteActionSecurityAction.UPDATE_PROMOTE_ACTION_BUDGET_PLANS.equals(aSecurityAction)) {
			return resolveUpdatePromoteActionBudgetPlansPermissionLevel(aSessionUser);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_STATISTICS_OVERVIEW.equals(aSecurityAction)) {
			return resolvePromoteActionStatisticsOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_ANALYSIS_DATA.equals(aSecurityAction)) {
			return resolvePromoteActionAnalysisViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_ANALYSIS_REPORT.equals(aSecurityAction)) {
			return resolvePromoteActionAnalysisReportGeneratingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionListExportPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.EXPORT_PROMOTE_ACTION_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePublishedPromoteActionOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PUBLISHED_PROMOTE_ACTION_OVERVIEW);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionVersionListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_VERSION_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionVersionListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.EXPORT_PROMOTE_ACTION_VERSION_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionVersionOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_VERSION_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aPromoteActionId == null && aPromoteActionVersionId == null) {
			throw new IllegalArgumentException("Both promote action id and version can  not be null!");
		}

		if (aPromoteActionVersionId == null) {
			BCcPromoteActionEO promoteActionEO = resolvePromoteAction(aPromoteActionId);
			permissionLevel = validatePromoteActionAccess(aSessionUser, promoteActionEO, false);
		}
		else {
			BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
			if (aPromoteActionId != null && !BCsObjectUtils.objectsEqual(
					promoteActionVersionEO.getPromoteAction().getPromoteActionId(),
					aPromoteActionId)) {
				throw new IllegalArgumentException("Throw invalid action/version id combination!");
			}
			permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
		permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aPromoteActionVersionId != null) {
			BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
			permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPromoteActionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnPromoteActionSecurityAction.DELETE_PROMOTE_ACTION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionEO promoteActionEO = resolvePromoteAction(aPromoteActionId);

		permissionLevel = validatePromoteActionAccess(aSessionUser, promoteActionEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean validatePromoteActionVersion = promoteActionEO.getPromoteActionVersionCollection().stream()
				.anyMatch(aPromoteActionVersionEO ->
						BCnPromoteActionVersionState.PUBLISHED.equals(aPromoteActionVersionEO.getPromoteActionVersionState())
								|| BCnPromoteActionVersionState.PREVIOUSLY_PUBLISHED.equals(aPromoteActionVersionEO.getPromoteActionVersionState()));
		if (validatePromoteActionVersion) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionVersionCreationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION_VERSION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionEO promoteActionEO = resolvePromoteAction(aPromoteActionId);
		permissionLevel = validatePromoteActionAccess(aSessionUser, promoteActionEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionVersionCopyingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION_VERSION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
		permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionVersionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_VERSION);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
		permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionPlanningYearModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionId, BCcDataId aPromoteActionVersionId) {
		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				aPromoteActionId,
				aPromoteActionVersionId,
				null,
				true,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				null);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionCarBrandModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionId, BCcDataId aPromoteActionVersionId) {
		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				aPromoteActionId,
				aPromoteActionVersionId,
				null,
				true,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				null);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionBaselineBudgetModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionId, BCcDataId aPromoteActionVersionId) {
		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				aPromoteActionId,
				aPromoteActionVersionId,
				null,
				true,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				null);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionId, BCcDataId aPromoteActionVersionId) {

		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				aPromoteActionId,
				aPromoteActionVersionId,
				null,
				true,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				null);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDataSourceTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId) {
		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				aPromoteActionId,
				aPromoteActionVersionId,
				aPromoteActionTypeId,
				true,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				BCnPromoteActionBudgetStrategyType.PLANNING_SHEET);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionSalesTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId) {

		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				aPromoteActionId,
				aPromoteActionVersionId,
				aPromoteActionTypeId,
				true,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				BCnPromoteActionBudgetStrategyType.PLANNING_SHEET);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionValidTimePeriodModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				null,
				aPromoteActionVersionId,
				null,
				false,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				null);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionVolumeBasisModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId, BCcDataId aPromoteActionTypeId) {

		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				null,
				aPromoteActionVersionId,
				aPromoteActionTypeId,
				false,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				BCnPromoteActionBudgetStrategyType.PLANNING_SHEET);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionConditionModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId, BCcDataId aPromoteActionTypeId) {

		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				null,
				aPromoteActionVersionId,
				aPromoteActionTypeId,
				false,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				BCnPromoteActionBudgetStrategyType.PLANNING_SHEET);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionExternalConditionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId) {

		return resolvePromoteActionFieldModificationPermissionLevel(
				aSessionUser,
				null,
				aPromoteActionVersionId,
				aPromoteActionTypeId,
				false,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				BCnPromoteActionBudgetStrategyType.PLANNING_SHEET);
	}

	private BCnPermissionLevel resolvePromoteActionFieldModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId,
			boolean aIsPromoteActionConnectedToMaxOneVersion,
			BCnPromoteActionVersionState aPromoteActionVersionState,
			BCnPromoteActionBudgetStrategyType aPromoteActionBudgetStrategyType) {

		BCcPromoteActionEO promoteActionEO = null;
		if (aPromoteActionId != null) {
			promoteActionEO = resolvePromoteAction(aPromoteActionId);
		}

		BCcPromoteActionVersionEO promoteActionVersionEO = null;
		if (aPromoteActionVersionId != null) {
			promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
			if (promoteActionEO != null) {
				BCcPromoteActionEO promoteAction = promoteActionVersionEO.getPromoteAction();
				if (!promoteActionEO.equals(promoteAction)) {
					throw new IllegalStateException("Given promote action and promote action connected to given version is not same!");
				}
			}
		}

		BCcPromoteActionTypeEO promoteActionTypeEO = null;
		if (aPromoteActionTypeId != null) {
			promoteActionTypeEO = resolvePromoteActionType(aPromoteActionTypeId);
		}
		else if (promoteActionEO != null) {
			promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		}

		//promote action budget strategy type
		if (aPromoteActionBudgetStrategyType != null) {

			if (promoteActionTypeEO == null) {
				throw new IllegalStateException(
						"Promote action type is null and expected promote action budget strategy type is " + aPromoteActionBudgetStrategyType + "!");
			}
			else {
				BCnPromoteActionBudgetStrategyType promoteActionBudgetStrategyType = promoteActionTypeEO.getPromoteActionBudgetStrategyType();
				if (!aPromoteActionBudgetStrategyType.equals(promoteActionBudgetStrategyType)) {
					return BCnPermissionLevel.HIDDEN;
				}
			}
		}

		// promote action creation/modification
		BCnPermissionLevel permissionLevel;
		if (aPromoteActionId == null) {
			permissionLevel = resolvePromoteActionCreationPermissionLevel(aSessionUser, aPromoteActionVersionId);
		}
		else {
			if (aPromoteActionVersionId == null) {
				permissionLevel = resolvePromoteActionVersionCreationPermissionLevel(aSessionUser, aPromoteActionId);
			}
			else {
				permissionLevel = resolvePromoteActionVersionModificationPermissionLevel(aSessionUser, aPromoteActionVersionId);
			}
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		// promote action version collection max number
		if (aIsPromoteActionConnectedToMaxOneVersion) {
			if (promoteActionEO != null) {
				Collection<BCcPromoteActionVersionEO> promoteActionVersionCollection = promoteActionEO.getPromoteActionVersionCollection();
				int promoteActionVersionCollectionSize = promoteActionVersionCollection.size();
				if (aPromoteActionVersionId == null) {
					promoteActionVersionCollectionSize++;
				}
				if (promoteActionVersionCollectionSize > 1) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		//promote action version state
		if (aPromoteActionVersionState != null) {

			if (promoteActionVersionEO == null) {
				if (!BCnPromoteActionVersionState.NOT_PUBLISHED.equals(aPromoteActionVersionState)) {
					throw new IllegalStateException(
							"Promote action version is null and expected promote action version state is " + aPromoteActionVersionState + "!");
				}
			}
			else {
				BCnPromoteActionVersionState promoteActionVersionState = promoteActionVersionEO.getPromoteActionVersionState();
				if (!aPromoteActionVersionState.equals(promoteActionVersionState)) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		return permissionLevel;
	}

	/* Promote action plan */

	@Override
	public BCnPermissionLevel resolvePromoteActionPlanDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_PLAN_DATA,
				aPromoteActionVersionId,
				null,
				null,
				null,
				null,
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionPlanDataModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_PLAN_DATA,
				aPromoteActionVersionId,
				null,
				null,
				null,
				null,
				null,
				null,
				false,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionBudgetPlanTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_BUDGET_PLAN_TEMPLATE,
				aPromoteActionVersionId,
				BCnPromoteActionBudgetStrategyType.PLANNING_SHEET,
				true,
				true,
				null,
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionTocDocumentGenerationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_TOC_DOCUMENT,
				aPromoteActionVersionId,
				null,
				null,
				null,
				null,
				true,
				BCnPromoteActionSectionState.PROCESSING,
				false,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionBudgetPlanDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_PLAN_DATA,
				aPromoteActionVersionId,
				BCnPromoteActionBudgetStrategyType.PLANNING_SHEET,
				true,
				true,
				BCnPromoteActionSectionState.PROCESSING,
				null,
				null,
				true,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionTocInternalDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionTocDocumentModificationPermissionLevel(aSessionUser, aPromoteActionVersionId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionTocDealerDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionTocDocumentModificationPermissionLevel(aSessionUser, aPromoteActionVersionId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionTocCustomerDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionTocDocumentModificationPermissionLevel(aSessionUser, aPromoteActionVersionId);
		return permissionLevel;
	}

	private BCnPermissionLevel resolvePromoteActionTocDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_PLAN_DATA,
				aPromoteActionVersionId,
				null,
				null,
				null,
				null,
				true,
				BCnPromoteActionSectionState.PROCESSING,
				true,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
		BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();

		if (promoteActionTypeEO.isTocTextBlockSupported() && !promoteActionVersionEO.getPromoteActionTocTextBlockCollection().isEmpty()) {
			permissionLevel = BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionTocSectionViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_PLAN_DATA,
				aPromoteActionVersionId,
				null,
				null,
				null,
				null,
				true,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionBudgetSectionViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_PLAN_DATA,
				aPromoteActionVersionId,
				null,
				true,
				true,
				null,
				null,
				null,
				false,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionSimplePlanModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_PLAN_DATA,
				aPromoteActionVersionId,
				BCnPromoteActionBudgetStrategyType.SIMPLE,
				null,
				true,
				BCnPromoteActionSectionState.PROCESSING,
				null,
				null,
				true,
				true);

		return permissionLevel;
	}

	private BCnPermissionLevel resolvePromoteActionPlanPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnPromoteActionSecurityAction aPromoteActionSecurityAction,
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionBudgetStrategyType aBudgetStrategyType,
			Boolean aIsBudgetPlanSupported,
			Boolean aBudgetSectionExist,
			BCnPromoteActionSectionState aBudgetSectionState,
			Boolean aTocSectionExist,
			BCnPromoteActionSectionState aTocSectionState,
			boolean aIsField,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aPromoteActionSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel) && !aIsField) {
			return permissionLevel;
		}

		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
		permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel) && !aIsField) {
			return permissionLevel;
		}

		if (aBudgetStrategyType != null || aIsBudgetPlanSupported != null) {
			BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();
			BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
			BCnPromoteActionBudgetStrategyType promoteActionBudgetStrategyType = promoteActionTypeEO.getPromoteActionBudgetStrategyType();

			if (aBudgetStrategyType != null
					&& !BCsObjectUtils.objectsEqual(aBudgetStrategyType, promoteActionBudgetStrategyType)) {
				return BCnPermissionLevel.HIDDEN;
			}

			if (aIsBudgetPlanSupported != null && promoteActionBudgetStrategyType.isBudgetPlanSupported() != aIsBudgetPlanSupported) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (aBudgetSectionExist != null || aBudgetSectionState != null || aTocSectionExist != null || aTocSectionState != null) {

			Map<BCnPromoteActionSectionType, BCcPromoteActionSectionEO> promoteActionSectionMap = promoteActionVersionEO.getPromoteActionSectionCollection().stream()
					.collect(Collectors.toMap(BCcPromoteActionSectionEO::getPromoteActionSectionType, e -> e));

			if (aBudgetSectionExist != null || aBudgetSectionState != null) {
				BCcPromoteActionSectionEO promoteActionSectionEO = promoteActionSectionMap.get(BCnPromoteActionSectionType.BUDGET);
				if (promoteActionSectionEO == null) {
					return BCnPermissionLevel.HIDDEN;
				}

				if (aBudgetSectionState != null
						&& !BCsObjectUtils.objectsEqual(aBudgetSectionState, promoteActionSectionEO.getPromoteActionSectionState())) {
					return BCnPermissionLevel.DISABLED;
				}
			}

			if (aTocSectionExist != null || aTocSectionState != null) {
				BCcPromoteActionSectionEO promoteActionSectionEO = promoteActionSectionMap.get(BCnPromoteActionSectionType.TOC);
				if (promoteActionSectionEO == null) {
					return BCnPermissionLevel.HIDDEN;
				}

				if (aTocSectionState != null
						&& !BCsObjectUtils.objectsEqual(aTocSectionState, promoteActionSectionEO.getPromoteActionSectionState())) {
					return BCnPermissionLevel.DISABLED;
				}
			}

		}

		if (aWriteableAccess && !BCnPromoteActionVersionState.NOT_PUBLISHED.equals(promoteActionVersionEO.getPromoteActionVersionState())) {
			return BCnPermissionLevel.DISABLED;
		}

		/* isField is always true at this point */
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionApprovalStateModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionSectionApprovalId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_APPROVAL_STATE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionSectionApprovalEO promoteActionSectionApprovalEO = resolvePromoteActionApproval(aPromoteActionSectionApprovalId);
		BCcPromoteActionSectionEO promoteActionSectionEO = promoteActionSectionApprovalEO.getPromoteActionSection();
		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionSectionEO.getPromoteActionVersion();

		permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcUserRoleDefinitionEO userRoleDefinitionEO = promoteActionSectionApprovalEO.getUserRoleDefinition();
		if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentUserRole(), userRoleDefinitionEO.getUserRole())
				&& !BCnUserRole.ADMINISTRATOR.equals(aSessionUser.getCurrentUserRole())) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnPromoteActionSectionState.READY_FOR_RELEASE.equals(promoteActionSectionEO.getPromoteActionSectionState())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionStatisticsOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_STATISTICS_OVERVIEW);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionStatisticsDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionStatisticsPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_STATISTICS_DATA,
				aPromoteActionVersionId,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionStatisticsReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolvePromoteActionStatisticsPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_STATISTICS_REPORT,
				aPromoteActionVersionId,
				false);

		return permissionLevel;
	}

	private BCnPermissionLevel resolvePromoteActionStatisticsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnPromoteActionSecurityAction aPromoteActionSecurityAction,
			BCcDataId aPromoteActionVersionId,
			boolean aWriteableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aPromoteActionSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
		permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, aWriteableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		if (!BCnPromoteActionBudgetStrategyType.PLANNING_SHEET.equals(promoteActionTypeEO.getPromoteActionBudgetStrategyType())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDocumentListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_DOCUMENT_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionEO promoteActionEO = resolvePromoteAction(aPromoteActionId);
		permissionLevel = validatePromoteActionAccess(aSessionUser, promoteActionEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDocumentListExportPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.EXPORT_PROMOTE_ACTION_DOCUMENT_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionEO promoteActionEO = resolvePromoteAction(aPromoteActionId);
		permissionLevel = validatePromoteActionAccess(aSessionUser, promoteActionEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDocumentViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionDocumentId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_DOCUMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionDocumentEO promoteActionDocumentEO = resolvePromoteActionDocument(aPromoteActionDocumentId);
		permissionLevel = validatePromoteActionDocumentAccess(aSessionUser, promoteActionDocumentEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDocumentCreationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionId, BCcDataId aPromoteActionVersionId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION_DOCUMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionEO promoteActionEO;
		if (aPromoteActionId != null) {
			promoteActionEO = resolvePromoteAction(aPromoteActionId);
		}
		else {
			BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
			promoteActionEO = promoteActionVersionEO.getPromoteAction();
		}

		permissionLevel = validatePromoteActionAccess(aSessionUser, promoteActionEO, true);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionDocumentId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_DOCUMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionDocumentEO promoteActionDocumentEO = resolvePromoteActionDocument(aPromoteActionDocumentId);
		permissionLevel = validatePromoteActionDocumentAccess(aSessionUser, promoteActionDocumentEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDocumentDeletionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionDocumentId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.DELETE_PROMOTE_ACTION_DOCUMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionDocumentEO promoteActionDocumentEO = resolvePromoteActionDocument(aPromoteActionDocumentId);
		permissionLevel = validatePromoteActionDocumentAccess(aSessionUser, promoteActionDocumentEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.DOWNLOAD_PROMOTE_ACTION_DOCUMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionDocumentEO promoteActionDocumentEO = resolvePromoteActionDocument(aPromoteActionDocumentId);
		permissionLevel = validatePromoteActionDocumentAccess(aSessionUser, promoteActionDocumentEO, false);

		return permissionLevel;
	}

	@Override
	public BCiPromoteActionSecurityCondition resolvePromoteActionSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCiDaoManager daoManager = getDaoManager();

		BCiCarBrandCondition carBrandCondition = BCsCommonSecurityUtils.resolveCarBrandCondition(aSessionUser);

		BCcDataId[] promoteActionTypeIds = BCsCommonSecurityUtils.resolvePromoteActionTypeIds(
				aSessionUser,
				daoManager,
				aWriteableAccess);

		return new BCcPromoteActionSecurityCondition(carBrandCondition, promoteActionTypeIds);
	}

	@Override
	public BCnPermissionLevel resolveUpdatePromoteActionBudgetPlansPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.UPDATE_PROMOTE_ACTION_BUDGET_PLANS);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionTocDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId) {

		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
		BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();

		if (!promoteActionTypeEO.isTocTextBlockSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_TOC_DATA,
				aPromoteActionVersionId,
				null,
				null,
				null,
				null,
				true,
				null,
				false,
				false);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionTocDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionVersionId) {

		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(aPromoteActionVersionId);
		BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();

		if (!promoteActionTypeEO.isTocTextBlockSupported()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return resolvePromoteActionPlanPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_TOC_DATA,
				aPromoteActionVersionId,
				null,
				null,
				null,
				null,
				true,
				BCnPromoteActionSectionState.PROCESSING,
				false,
				true);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionSelectionDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPromoteActionSelectionDocumentId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.DOWNLOAD_PROMOTE_ACTION_SECTION_DOCUMENT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = resolvePromoteActionSectionDocument(
				aPromoteActionSelectionDocumentId);

		BCcPromoteActionSectionEO promoteActionSectionEO = promoteActionSectionDocumentEO.getPromoteActionSection();
		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionSectionEO.getPromoteActionVersion();

		permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionAnalysisViewingPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_ANALYSIS_DATA);
	}

	@Override
	public BCnPermissionLevel resolvePromoteActionAnalysisReportGeneratingPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(
				aSessionUser,
				BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_ANALYSIS_REPORT);
	}

	/**
	 * Resolves promote action according to the promote actions identifier
	 *
	 * @param aPromoteActionId promote action identifier
	 * @return the promote action
	 */
	private BCcPromoteActionEO resolvePromoteAction(BCcDataId aPromoteActionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);

		return promoteActionEO;
	}

	/**
	 * Resolves promote action according to the promote action section documents identifier
	 *
	 * @param aPromoteActionSectionDocumentId promote action section document identifier
	 * @return the promote action section document
	 */
	private BCcPromoteActionSectionDocumentEO resolvePromoteActionSectionDocument(BCcDataId aPromoteActionSectionDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = promoteActionDAO.getPromoteActionSectionDocument(
				aPromoteActionSectionDocumentId,
				LockMode.NONE);

		return promoteActionSectionDocumentEO;
	}

	/**
	 * Resolves the promote action version according to its identifier
	 *
	 * @param aPromoteActionVersionId promote action version identifier
	 * @return the promote action version
	 */
	private BCcPromoteActionVersionEO resolvePromoteActionVersion(BCcDataId aPromoteActionVersionId) {
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);
		return promoteActionVersionEO;
	}

	/**
	 * Resolves the promote action type according to its identifier
	 *
	 * @param aPromoteActionTypeId promote action type identifier
	 * @return the promote action type
	 */
	private BCcPromoteActionTypeEO resolvePromoteActionType(BCcDataId aPromoteActionTypeId) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionDAO.getPromoteActionType(aPromoteActionTypeId, LockMode.NONE);
		return promoteActionTypeEO;
	}

	/**
	 * Resolves promote action document according to its identifier
	 *
	 * @param aPromoteActionDocumentId Promote action document identifier
	 * @return the promote action document
	 */
	private BCcPromoteActionDocumentEO resolvePromoteActionDocument(BCcDataId aPromoteActionDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionDocumentEO promoteActionDocumentEO = promoteActionDAO.getPromoteActionDocument(aPromoteActionDocumentId, LockMode.NONE);

		return promoteActionDocumentEO;
	}

	/**
	 * Resolves promote action approval according to its identifier
	 *
	 * @param aPromoteActionSectionApprovalId Promote action approval identifier
	 * @return the promote action section approval
	 */
	private BCcPromoteActionSectionApprovalEO resolvePromoteActionApproval(BCcDataId aPromoteActionSectionApprovalId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionSectionApprovalEO promoteActionSectionApprovalEO = promoteActionDAO.getPromoteActionSectionApproval(
				aPromoteActionSectionApprovalId,
				LockMode.NONE);

		return promoteActionSectionApprovalEO;
	}

	/**
	 * Validates whether the promote action is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionEO Tested promote action
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validatePromoteActionAccess(
			BCiSessionUser aSessionUser,
			BCcPromoteActionEO aPromoteActionEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validatePromoteActionAccess(aSessionUser, aPromoteActionEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates whether the promote action version is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionEO Tested promote action version
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validatePromoteActionVersionAccess(
			BCiSessionUser aSessionUser,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			boolean aWritableAccess) {

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();

		BCnPermissionLevel permissionLevel = validatePromoteActionAccess(aSessionUser, promoteActionEO, aWritableAccess);

		return permissionLevel;
	}

	/**
	 * Validates whether the promote action document is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionDocumentEO Tested promote action document
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validatePromoteActionDocumentAccess(
			BCiSessionUser aSessionUser,
			BCcPromoteActionDocumentEO aPromoteActionDocumentEO,
			boolean aWritableAccess) {

		BCcPromoteActionVersionEO promoteActionVersionEO = aPromoteActionDocumentEO.getPromoteActionVersion();

		BCnPermissionLevel permissionLevel = validatePromoteActionVersionAccess(aSessionUser, promoteActionVersionEO, aWritableAccess);

		return permissionLevel;
	}

}
