package com.bcpraha.prj.sdbp.bl.facade.budget;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContextAware;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBudgetAnalysisGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBudgetAnalysisPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.to.budget.analysis.BCiBudgetAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdbp.bl.core.budget.BCiBudgetAnalysisSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.budget.BCiBudgetSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetResolver;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.sdbp.bl.facade.budget.analysis.BCcBudgetAnalysisTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.budget.analysis.BCcPromoActionTypeBudgetGroupNameCache;
import com.bcpraha.prj.sdbp.bl.facade.budget.analysis.BCiBudgetAnalysisDataResolver;
import com.bcpraha.prj.sdbp.bl.facade.car.BCcCarTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.car.BCiCarTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.sdbp.bl.facade.customer.BCiCustomerCategoryTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.planning.BCiPlanningTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisAvailablePromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisGroupingTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisMonetaryBasisTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisPromoteActionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisGroupingTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisMonetaryBasisTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiChangedBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiNewBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCarModelSelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarModelSelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCcgdStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSelectionTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetDwhTransmissionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisFacade}
 * </p>
 * <p>
 * Description: Budget Analysis Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2021 10:42
 */
@Service
public class BCcBudgetAnalysisFacade extends BCcCommonFacade implements BCiBudgetAnalysisFacade, ApplicationContextAware {

	private static final String BUDGET_ANALYSIS_ID_PARAM_NAME = "aBudgetAnalysisId";

	@Autowired
	private BCiBudgetSecurityResolver budgetSecurityResolver;

	@Autowired
	private BCcBudgetAnalysisTOHelper budgetAnalysisTOHelper;

	@Autowired
	private BCcCarTOHelper carTOHelper;

	@Autowired
	private BCiPlanningTOResolver planningTOResolver;

	@Autowired
	private BCiCarTOResolver carTOResolver;

	@Autowired
	private BCiBudgetAnalysisDataResolver budgetAnalysisDataResolver;

	@Autowired
	private BCiCustomerCategoryTOResolver customerCategoryTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.VIEW_BUDGET_ANALYSIS_LIST)
	public BCiBudgetAnalysisBrowseViewOTO getBudgetAnalysisBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();

		BCiBudgetAnalysisSecurityCondition budgetAnalysisSecurityCondition = budgetSecurityResolver.resolveBudgetAnalysisSecurityCondition(
				sessionUser);

		List<BCiBudgetAnalysisItemOTO> budgetAnalysisItemList = budgetDAO.getBudgetAnalysisItemList(
				budgetAnalysisSecurityCondition.getPrivateBudgetAnalysisUserId(),
				aDataFilter);
		Long count = budgetDAO.getBudgetAnalysisItemCount(budgetAnalysisSecurityCondition.getPrivateBudgetAnalysisUserId(), aDataFilter);

		BCnPermissionLevel budgetAnalysisCreationPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel budgetAnalysisCopyingPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisCopyingPermissionLevel(
				sessionUser, null);
		BCnPermissionLevel budgetAnalysisListExportPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisListExportPermissionLevel(
				sessionUser);

		BCiBudgetAnalysisBrowseViewOTO budgetAnalysisBrowseViewOTO = budgetAnalysisTOHelper.fillBudgetAnalysisBrowseViewOTO(
				new BCcgdBudgetAnalysisBrowseViewOTO(),
				budgetAnalysisItemList,
				count,
				budgetAnalysisCreationPermissionLevel,
				budgetAnalysisCopyingPermissionLevel,
				budgetAnalysisListExportPermissionLevel);

		return budgetAnalysisBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.VIEW_BASELINE_BUDGET_LIST)
	public BCiGridConfigurationOTO modifyBudgetAnalysisGridConfiguration(
			BCnBudgetAnalysisGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();
		List<BCiAbstractFilterNode> childList = logicalNode.getChildList();

		if (BCnBudgetAnalysisGridViewType.PRIVATE_VISIBILITY.equals(aViewType)) {
			String userName = getSessionUser().getUserDisplayName();

			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.CREATED_BY_USER_NAME,
					BCnComparisonOperator.EQUALS, userName));
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.VISIBILITY_TYPE,
					BCnComparisonOperator.EQUALS, BCnBudgetAnalysisVisibilityType.PRIVATE));
		}
		else if (BCnBudgetAnalysisGridViewType.SHARED_VISIBILITY.equals(aViewType)) {
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.VISIBILITY_TYPE,
					BCnComparisonOperator.EQUALS, BCnBudgetAnalysisVisibilityType.SHARED));
		}

		modifyGridConfiguration(aGridConfiguration, null, null, null);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.EXPORT_BUDGET_ANALYSIS_LIST)
	public String getBudgetAnalysisBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = this.getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				createBudgetAnalysisBrowseExport(getSessionUser(), aFilter, aProcessTask));

		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.EXPORT_BUDGET_ANALYSIS_LIST)
	public BCcDataId getBudgetAnalysisBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createBudgetAnalysisBrowseExport(getSessionUser(), aFilter, null);
	}

	private BCcDataId createBudgetAnalysisBrowseExport(
			BCiSessionUser aSessionUser, BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
		BCiBudgetAnalysisSecurityCondition budgetAnalysisSecurityCondition = budgetSecurityResolver.resolveBudgetAnalysisSecurityCondition(
				aSessionUser);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) dataFilter -> budgetDAO.getBudgetAnalysisItemList(
						budgetAnalysisSecurityCondition.getPrivateBudgetAnalysisUserId(),
						dataFilter));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.VIEW_BUDGET_ANALYSIS_OVERVIEW)
	public BCiBudgetAnalysisOverviewOTO getBudgetAnalysisOverview() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcDataId userId = sessionUser.getUserId();
		Integer privateAnalyseCount = budgetDAO.getBudgetAnalysisCount(userId, BCnBudgetAnalysisVisibilityType.PRIVATE);
		Integer sharedAnalyseCount = budgetDAO.getBudgetAnalysisCount(null, BCnBudgetAnalysisVisibilityType.SHARED);

		BCnPermissionLevel viewBudgetAnalysisListPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisListViewingPermissionLevel(
				sessionUser);

		BCiBudgetAnalysisOverviewOTO budgetAnalysisOverviewOTO = budgetAnalysisTOHelper.fillBudgetAnalysisOverviewOTO(
				new BCcgdBudgetAnalysisOverviewOTO(),
				privateAnalyseCount,
				sharedAnalyseCount,
				viewBudgetAnalysisListPermissionLevel);

		return budgetAnalysisOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.VIEW_BUDGET_ANALYSIS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public BCiBudgetAnalysisDetailOTO getBudgetAnalysisDetail(BCcDataId aBudgetAnalysisId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcBudgetAnalysisEO budgetAnalysisEO = budgetDAO.getBudgetAnalysis(aBudgetAnalysisId, LockMode.NONE);

		BCnPermissionLevel promoteActionTypeBudgetGroupFieldPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisPromoteActionTypeBudgetGroupFieldPermissionLevel(
				sessionUser,
				aBudgetAnalysisId,
				null);
		BCnPermissionLevel budgetAnalysisCalculationPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisCalculationPermissionLevel(
				sessionUser,
				aBudgetAnalysisId);
		BCnPermissionLevel budgetAnalysisCopyingPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisCopyingPermissionLevel(
				sessionUser,
				aBudgetAnalysisId);
		BCnPermissionLevel budgetAnalysisModificationPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisModificationPermissionLevel(
				sessionUser,
				aBudgetAnalysisId);
		BCnPermissionLevel budgetAnalysisDeletionPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisDeletionPermissionLevel(
				sessionUser,
				aBudgetAnalysisId);

		List<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupList = promoteActionDAO.getPromoteActionTypeBudgetGroupList(null);

		BCcPromoActionTypeBudgetGroupNameCache cache = new BCcPromoActionTypeBudgetGroupNameCache(promoteActionTypeBudgetGroupList);

		BCiBudgetAnalysisVolumeBasisVersionOTO sourceVolumeBasisVersionOTO = resolveVolumeBasisVersion(budgetAnalysisEO.getSourceVolumeBasisVersion());
		BCiBudgetAnalysisVolumeBasisVersionOTO targetVolumeBasisVersionOTO = resolveVolumeBasisVersion(budgetAnalysisEO.getTargetVolumeBasisVersion());

		List<BCiBudgetAnalysisPromoteActionItemOTO> budgetAnalysisPromoteActionItemList = new ArrayList<>();
		for (BCcBudgetAnalysisPromoteActionEO budgetAnalysisPromoteActionEO : budgetAnalysisEO.getBudgetAnalysisPromoteActionCollection()) {

			BCcPromoteActionEO promoteActionEO = budgetAnalysisPromoteActionEO.getPromoteAction();

			BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(
					budgetAnalysisEO.getPromoteActionVersionSelectionType(),
					promoteActionEO,
					budgetAnalysisPromoteActionEO.getPreferredPromoteActionVersion(),
					true);

			boolean isPromoteActionValidPeriodWarning = resolveIsPromoteActionValidPeriodWarning(
					budgetAnalysisEO.getValidSince(),
					budgetAnalysisEO.getValidUntil(),
					promoteActionVersionEO);
			BCnPermissionLevel promoteActionVersionModificationPermissionLevel = resolvePromoteActionVersionModificationPermissionLevel(
					budgetAnalysisEO.getPromoteActionVersionSelectionType());

			String promoteActionTypeBudgetGroupName = cache.getPromoteActionTypeBudgetGroupName(promoteActionEO);

			BCiBudgetAnalysisPromoteActionItemOTO budgetAnalysisPromoteActionItemOTO = budgetAnalysisTOHelper.fillBudgetAnalysisPromoteActionItemOTO(
					new BCcgdBudgetAnalysisPromoteActionItemOTO(),
					promoteActionEO,
					promoteActionVersionEO,
					resolveVolumeBasisVersion(promoteActionVersionEO),
					budgetAnalysisPromoteActionEO.isSelected(),
					isPromoteActionValidPeriodWarning,
					promoteActionTypeBudgetGroupName,
					promoteActionVersionModificationPermissionLevel);

			budgetAnalysisPromoteActionItemList.add(budgetAnalysisPromoteActionItemOTO);
		}

		BCiBudgetAnalysisDataOTO budgetAnalysisDataOTO;
		try {
			budgetAnalysisDataOTO = resolveBudgetAnalysisData(budgetAnalysisEO);
		}
		catch (BCxLocalizableException aException) {
			budgetAnalysisDataOTO = null;
		}

		BCiBudgetAnalysisMonetaryBasisTypeOTO sourceMonetaryBasisTypeOTO = resolveMonetaryBasisType(
				budgetAnalysisEO.getSourceMonetaryBasisType(),
				budgetAnalysisEO.getBudgetAnalysisType());
		BCiBudgetAnalysisMonetaryBasisTypeOTO targetMonetaryBasisTypeOTO = resolveMonetaryBasisType(
				budgetAnalysisEO.getTargetMonetaryBasisType(),
				budgetAnalysisEO.getBudgetAnalysisType());

		BCiBudgetAnalysisGroupingTypeOTO groupingTypeOTO = resolveGroupingType(budgetAnalysisEO.getGroupingType());

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = budgetAnalysisTOHelper.fillBudgetAnalysisDetailOTO(
				new BCcgdBudgetAnalysisDetailOTO(),
				budgetAnalysisEO,
				sourceMonetaryBasisTypeOTO,
				sourceVolumeBasisVersionOTO,
				targetMonetaryBasisTypeOTO,
				targetVolumeBasisVersionOTO,
				promoteActionTypeBudgetGroupList,
				budgetAnalysisPromoteActionItemList,
				groupingTypeOTO,
				budgetAnalysisDataOTO,
				promoteActionTypeBudgetGroupFieldPermissionLevel,
				budgetAnalysisCalculationPermissionLevel,
				budgetAnalysisCopyingPermissionLevel,
				budgetAnalysisModificationPermissionLevel,
				budgetAnalysisDeletionPermissionLevel);

		return budgetAnalysisDetailOTO;
	}

	private BCiBudgetAnalysisDataOTO resolveBudgetAnalysisData(BCcBudgetAnalysisEO aBudgetAnalysisEO) {

		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(aBudgetAnalysisEO.getPlanningYear());

		List<BCcPromoteActionVersionEO> promoteActionVersionList = aBudgetAnalysisEO.getBudgetAnalysisPromoteActionCollection().stream()
				.filter(BCcBudgetAnalysisPromoteActionEO::isSelected)
				.map(e -> resolvePromoteActionVersion(
						aBudgetAnalysisEO.getPromoteActionVersionSelectionType(),
						e.getPromoteAction(),
						e.getPreferredPromoteActionVersion(),
						true))
				.collect(Collectors.toList());

		List<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupList = aBudgetAnalysisEO.getBudgetAnalysisPromoteActionTypeBudgetGroupCollection()
				.stream().map(BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO::getPromoteActionTypeBudgetGroup)
				.collect(Collectors.toList());

		List<BCcDataId> carModelIdList = aBudgetAnalysisEO.getBudgetAnalysisCarModelCollection().stream()
				.map(e -> e.getCarModel().getCarModelId())
				.collect(Collectors.toList());
		List<BCcDataId> customerCategoryIdList = aBudgetAnalysisEO.getBudgetAnalysisCustomerCategoryCollection().stream()
				.map(e -> e.getCustomerCategory().getCustomerCategoryId())
				.collect(Collectors.toList());

		BCiBudgetAnalysisDataOTO budgetAnalysisDataOTO = budgetAnalysisDataResolver.resolveBudgetAnalysisData(
				aBudgetAnalysisEO.getGroupingType(),
				aBudgetAnalysisEO.getKpiType(),
				carModelSetEO,
				aBudgetAnalysisEO.getCarBrand(),
				aBudgetAnalysisEO.getValidSince(),
				aBudgetAnalysisEO.getValidUntil(),
				aBudgetAnalysisEO.getSourceMonetaryBasisType(),
				aBudgetAnalysisEO.getSourceBaselineBudget(),
				aBudgetAnalysisEO.getSourceDataSourceType(),
				aBudgetAnalysisEO.getSourceVolumeBasisVersion(),
				aBudgetAnalysisEO.getSourcePenetrationPercentage(),
				aBudgetAnalysisEO.getTargetMonetaryBasisType(),
				aBudgetAnalysisEO.getTargetBaselineBudget(),
				aBudgetAnalysisEO.getTargetVolumeBasisVersion(),
				aBudgetAnalysisEO.getTargetDataSourceType(),
				aBudgetAnalysisEO.getTargetPenetrationPercentage(),
				promoteActionTypeBudgetGroupList,
				promoteActionVersionList,
				carModelIdList,
				customerCategoryIdList);

		return budgetAnalysisDataOTO;
	}

	private BCiBudgetAnalysisMonetaryBasisTypeOTO resolveMonetaryBasisType(
			BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType,
			BCnBudgetAnalysisType aBudgetAnalysisType) {

		BCiBudgetAnalysisMonetaryBasisTypeOTO budgetAnalysisMonetaryBasisTypeOTO = budgetAnalysisTOHelper.fillBudgetAnalysisMonetaryBasisTypeOTO(
				new BCcgdBudgetAnalysisMonetaryBasisTypeOTO(),
				aMonetaryBasisType,
				aBudgetAnalysisType,
				resolveBaselineBudgetFieldPermissionLevel(aMonetaryBasisType),
				resolvePenetrationPercentageFieldPermissionLevel(aMonetaryBasisType),
				resolveVolumeBasisVersionFieldPermissionLevel(aMonetaryBasisType, aBudgetAnalysisType));

		return budgetAnalysisMonetaryBasisTypeOTO;
	}

	private BCiBudgetAnalysisVolumeBasisVersionOTO resolveVolumeBasisVersion(BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO) {
		if (aVolumeBasisVersionEO == null) {
			return null;
		}

		return budgetAnalysisTOHelper.fillBudgetAnalysisVolumeBasisVersionOTO(
				new BCcgdBudgetAnalysisVolumeBasisVersionOTO(),
				aVolumeBasisVersionEO,
				aKeyValueOTO -> planningTOResolver.getVolumeBasisVersion(aVolumeBasisVersionEO, aKeyValueOTO));
	}

	private BCiBudgetAnalysisVolumeBasisVersionOTO resolveVolumeBasisVersion(BCcPromoteActionVersionEO aPromoteActionVersionEO) {
		BCcVolumePlanningSheetEO volumePlanningSheetEO = aPromoteActionVersionEO.getVolumePlanningSheet();
		if (volumePlanningSheetEO == null) {
			return null;
		}

		return resolveVolumeBasisVersion(volumePlanningSheetEO.getPlanningInstrumentVersion());
	}

	private BCnPermissionLevel resolveBaselineBudgetFieldPermissionLevel(BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType) {
		if (BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET.equals(aMonetaryBasisType)) {
			return BCnPermissionLevel.ENABLED;
		}
		return BCnPermissionLevel.HIDDEN;
	}

	private BCnPermissionLevel resolvePenetrationPercentageFieldPermissionLevel(BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType) {
		if (BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE.equals(aMonetaryBasisType)) {
			return BCnPermissionLevel.ENABLED;
		}
		return BCnPermissionLevel.HIDDEN;
	}

	private BCnPermissionLevel resolveVolumeBasisVersionFieldPermissionLevel(
			BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType,
			BCnBudgetAnalysisType aBudgetAnalysisType) {
		if (!BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET.equals(aMonetaryBasisType)
				&& BCnBudgetAnalysisType.UPE.equals(aBudgetAnalysisType)) {
			return BCnPermissionLevel.HIDDEN;
		}
		return BCnPermissionLevel.ENABLED;
	}

	private BCnPermissionLevel resolvePromoteActionVersionModificationPermissionLevel(BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType) {
		return BCnBudgetAnalysisPromoteActionVersionSelectionType.MANUAL.equals(aSelectionType)
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.DISABLED;
	}

	private BCiBudgetAnalysisGroupingTypeOTO resolveGroupingType(BCnBudgetAnalysisGroupingType aGroupingType) {

		BCnPermissionLevel carModelFieldPermissionLevel = resolveCarModelFieldPermissionLevel(aGroupingType);
		BCnPermissionLevel customerCategoryFieldPermissionLevel = resolveCustomerCategoryFieldPermissionLevel(aGroupingType);

		BCiBudgetAnalysisGroupingTypeOTO budgetAnalysisGroupingTypeOTO = budgetAnalysisTOHelper.fillBudgetAnalysisGroupingTypeOTO(
				new BCcgdBudgetAnalysisGroupingTypeOTO(),
				aGroupingType,
				carModelFieldPermissionLevel,
				customerCategoryFieldPermissionLevel);

		return budgetAnalysisGroupingTypeOTO;
	}

	private BCnPermissionLevel resolveCustomerCategoryFieldPermissionLevel(BCnBudgetAnalysisGroupingType aGroupingType) {
		return BCnBudgetAnalysisGroupingType.CUSTOMER_CATEGORY.equals(aGroupingType) ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	private BCnPermissionLevel resolveCarModelFieldPermissionLevel(BCnBudgetAnalysisGroupingType aGroupingType) {
		return BCnBudgetAnalysisGroupingType.CAR_MODEL.equals(aGroupingType) ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
	}

	private boolean resolveIsPromoteActionValidPeriodWarning(
			Date aValidSince,
			Date aValidUntil,
			BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		if (aPromoteActionVersionEO == null) {
			return false;
		}

		if (aValidSince != null) {
			if (aValidSince.after(aPromoteActionVersionEO.getValidSince())) {
				return true;
			}
		}

		if (aValidUntil != null) {
			if (aValidUntil.before(aPromoteActionVersionEO.getValidUntil())) {
				return true;
			}
		}

		return false;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiBudgetAnalysisDetailOTO getBudgetAnalysisDetailForNew(
			BCcDataId aBudgetAnalysisId,
			BCnBudgetAnalysisType aBudgetAnalysisType) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel;
		if (aBudgetAnalysisId == null) {
			permissionLevel = budgetSecurityResolver.resolveBudgetAnalysisCreationPermissionLevel(sessionUser);
		}
		else {
			permissionLevel = budgetSecurityResolver.resolveBudgetAnalysisCopyingPermissionLevel(sessionUser, aBudgetAnalysisId);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not create/copy budget analysis!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.BUDGET_ANALYSIS,
				null);

		List<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupList = promoteActionDAO.getPromoteActionTypeBudgetGroupList(null);

		BCnPermissionLevel promoteActionTypeBudgetGroupFieldPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisPromoteActionTypeBudgetGroupFieldPermissionLevel(
				sessionUser,
				aBudgetAnalysisId,
				aBudgetAnalysisType);
		BCnPermissionLevel budgetAnalysisCalculationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel budgetAnalysisCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel budgetAnalysisModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel budgetAnalysisDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		if (aBudgetAnalysisId == null) {
			if (aBudgetAnalysisType == null) {
				throw new IllegalArgumentException("The budget analysis can not be null!");
			}

			BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = budgetAnalysisTOHelper.fillBudgetAnalysisDetailOTOForNew(
					new BCcgdBudgetAnalysisDetailOTO(),
					transactionEO,
					aBudgetAnalysisType,
					promoteActionTypeBudgetGroupList,
					promoteActionTypeBudgetGroupFieldPermissionLevel,
					budgetAnalysisCalculationPermissionLevel,
					budgetAnalysisCopyingPermissionLevel,
					budgetAnalysisModificationPermissionLevel,
					budgetAnalysisDeletionPermissionLevel);

			return budgetAnalysisDetailOTO;
		}

		BCcPromoActionTypeBudgetGroupNameCache cache = new BCcPromoActionTypeBudgetGroupNameCache(promoteActionTypeBudgetGroupList);

		BCcBudgetAnalysisEO budgetAnalysisEO = budgetDAO.getBudgetAnalysis(aBudgetAnalysisId, LockMode.NONE);
		List<BCiBudgetAnalysisPromoteActionItemOTO> budgetAnalysisPromoteActionItemList = new ArrayList<>();
		for (BCcBudgetAnalysisPromoteActionEO budgetAnalysisPromoteActionEO : budgetAnalysisEO.getBudgetAnalysisPromoteActionCollection()) {

			BCcPromoteActionEO promoteActionEO = budgetAnalysisPromoteActionEO.getPromoteAction();

			createBudgetAnalysisPromoteActionTransaction(
					null,
					promoteActionEO,
					transactionEO,
					budgetAnalysisPromoteActionEO.isSelected(),
					budgetAnalysisPromoteActionEO.getPreferredPromoteActionVersion());

			BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(
					budgetAnalysisEO.getPromoteActionVersionSelectionType(),
					promoteActionEO,
					budgetAnalysisPromoteActionEO.getPreferredPromoteActionVersion(),
					true);
			boolean isPromoteActionValidPeriodWarning = resolveIsPromoteActionValidPeriodWarning(
					budgetAnalysisEO.getValidSince(),
					budgetAnalysisEO.getValidUntil(),
					promoteActionVersionEO);

			String promoteActionTypeBudgetGroupName = cache.getPromoteActionTypeBudgetGroupName(promoteActionEO);

			BCnPermissionLevel promoteActionVersionModificationPermissionLevel = resolvePromoteActionVersionModificationPermissionLevel(
					budgetAnalysisEO.getPromoteActionVersionSelectionType());
			BCiBudgetAnalysisPromoteActionItemOTO budgetAnalysisPromoteActionItemOTO = budgetAnalysisTOHelper.fillBudgetAnalysisPromoteActionItemOTO(
					new BCcgdBudgetAnalysisPromoteActionItemOTO(),
					promoteActionEO,
					promoteActionVersionEO,
					resolveVolumeBasisVersion(promoteActionVersionEO),
					budgetAnalysisPromoteActionEO.isSelected(),
					isPromoteActionValidPeriodWarning,
					promoteActionTypeBudgetGroupName,
					promoteActionVersionModificationPermissionLevel);
			budgetAnalysisPromoteActionItemList.add(budgetAnalysisPromoteActionItemOTO);
		}

		BCiBudgetAnalysisMonetaryBasisTypeOTO sourceMonetaryBasisTypeOTO = resolveMonetaryBasisType(
				budgetAnalysisEO.getSourceMonetaryBasisType(),
				budgetAnalysisEO.getBudgetAnalysisType());
		BCiBudgetAnalysisVolumeBasisVersionOTO sourceVolumeBasisVersionOTO = resolveVolumeBasisVersion(budgetAnalysisEO.getSourceVolumeBasisVersion());

		BCiBudgetAnalysisMonetaryBasisTypeOTO targetMonetaryBasisTypeOTO = resolveMonetaryBasisType(
				budgetAnalysisEO.getTargetMonetaryBasisType(),
				budgetAnalysisEO.getBudgetAnalysisType());
		BCiBudgetAnalysisVolumeBasisVersionOTO targetVolumeBasisVersionOTO = resolveVolumeBasisVersion(budgetAnalysisEO.getTargetVolumeBasisVersion());

		BCiBudgetAnalysisGroupingTypeOTO groupingTypeOTO = resolveGroupingType(budgetAnalysisEO.getGroupingType());
		BCiBudgetAnalysisDataOTO budgetAnalysisDataOTO = resolveBudgetAnalysisData(budgetAnalysisEO);

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = budgetAnalysisTOHelper.fillBudgetAnalysisDetailOTOForNew(
				new BCcgdBudgetAnalysisDetailOTO(),
				transactionEO,
				budgetAnalysisEO,
				sourceMonetaryBasisTypeOTO,
				sourceVolumeBasisVersionOTO,
				targetMonetaryBasisTypeOTO,
				targetVolumeBasisVersionOTO,
				promoteActionTypeBudgetGroupList,
				budgetAnalysisPromoteActionItemList,
				groupingTypeOTO,
				budgetAnalysisDataOTO,
				promoteActionTypeBudgetGroupFieldPermissionLevel,
				budgetAnalysisCalculationPermissionLevel,
				budgetAnalysisCopyingPermissionLevel,
				budgetAnalysisModificationPermissionLevel,
				budgetAnalysisDeletionPermissionLevel);

		return budgetAnalysisDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.CREATE_BUDGET_ANALYSIS)
	public BCcDataId createBudgetAnalysis(BCiNewBudgetAnalysisITO aNewBudgetAnalysisITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcBudgetAnalysisEO budgetAnalysisEO = new BCcBudgetAnalysisEO();
		budgetAnalysisEO.setBudgetAnalysisType(aNewBudgetAnalysisITO.getBudgetAnalysisType());
		updateBudgetAnalysisData(sessionUser, budgetAnalysisEO, aNewBudgetAnalysisITO);

		return budgetAnalysisEO.getBudgetAnalysisId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS, paramName = "aChangedBudgetAnalysisITO.budgetAnalysisId")
	public void modifyBudgetAnalysis(BCiChangedBudgetAnalysisITO aChangedBudgetAnalysisITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcBudgetAnalysisEO budgetAnalysisEO = budgetDAO.getBudgetAnalysis(
				aChangedBudgetAnalysisITO.getBudgetAnalysisId(),
				LockMode.PESSIMISTIC_WRITE);

		budgetAnalysisEO.setChangeTimestamp(aChangedBudgetAnalysisITO.getChangeTimestamp());
		updateBudgetAnalysisData(sessionUser, budgetAnalysisEO, aChangedBudgetAnalysisITO);
	}

	private void updateBudgetAnalysisData(
			BCiSessionUser aSessionUser,
			BCcBudgetAnalysisEO aBudgetAnalysisEO,
			BCiBudgetAnalysisITO aBudgetAnalysisITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		/* Validations */

		BCiBudgetAnalysisSecurityCondition budgetAnalysisSecurityCondition = budgetSecurityResolver.resolveBudgetAnalysisSecurityCondition(
				aSessionUser);

		BCsFacadeValidationUtils.validateCarBrandContext(
				budgetAnalysisSecurityCondition.getCarBrandCondition(),
				aBudgetAnalysisITO.getCarBrand());

		BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(aBudgetAnalysisITO.getPlanningYearId(), LockMode.NONE);
		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(planningYearEO);

		Date validSince = normalizeValidSince(aSessionUser, aBudgetAnalysisITO.getValidSince());
		Date validUntil = normalizeValidUntil(aSessionUser, aBudgetAnalysisITO.getValidUntil());

		BCcBaselineBudgetEO sourceBaselineBudgetEO = aBudgetAnalysisITO.getSourceBaselineBudgetId() != null
				? budgetDAO.getBaselineBudget(aBudgetAnalysisITO.getSourceBaselineBudgetId(), LockMode.NONE) : null;
		BCcPlanningInstrumentVersionEO sourceVolumeBasisVersionEO =
				aBudgetAnalysisITO.getSourceVolumeBasisVersionId() != null ? planningDAO.getPlanningInstrumentVersion(
						aBudgetAnalysisITO.getSourceVolumeBasisVersionId(),
						LockMode.NONE) : null;

		BCcBaselineBudgetEO targetBaselineBudgetEO = aBudgetAnalysisITO.getTargetBaselineBudgetId() != null ? budgetDAO.getBaselineBudget(
				aBudgetAnalysisITO.getTargetBaselineBudgetId(),
				LockMode.NONE) : null;
		BCcPlanningInstrumentVersionEO targetVolumeBasisVersionEO =
				aBudgetAnalysisITO.getTargetVolumeBasisVersionId() != null ? planningDAO.getPlanningInstrumentVersion(
						aBudgetAnalysisITO.getTargetVolumeBasisVersionId(),
						LockMode.NONE) : null;

		List<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupList = !aBudgetAnalysisITO.getPromoteActionTypeBudgetGroupList().isEmpty()
				? promoteActionDAO.getPromoteActionTypeBudgetGroupList(aBudgetAnalysisITO.getPromoteActionTypeBudgetGroupList())
				: Collections.emptyList();

		List<BCcPromoteActionVersionEO> promoteActionVersionList = resolveSelectedPromoteActionVersionList(
				aBudgetAnalysisEO,
				aBudgetAnalysisITO.getTransactionId(),
				aBudgetAnalysisITO.getPromoteActionVersionSelectionType());

		validateBudgetAnalysisCalculationParameters(
				aSessionUser,
				aBudgetAnalysisEO.getBudgetAnalysisType(),
				aBudgetAnalysisITO.getGroupingType(),
				aBudgetAnalysisITO.getKpiType(),
				planningYearEO,
				carModelSetEO,
				aBudgetAnalysisITO.getCarBrand(),
				validSince,
				validUntil,
				aBudgetAnalysisITO.getSourceMonetaryBasisType(),
				sourceBaselineBudgetEO,
				aBudgetAnalysisITO.getSourceDataSourceType(),
				aBudgetAnalysisITO.getSourcePenetrationPercentage(),
				sourceVolumeBasisVersionEO,
				aBudgetAnalysisITO.getTargetMonetaryBasisType(),
				targetBaselineBudgetEO,
				targetVolumeBasisVersionEO,
				aBudgetAnalysisITO.getTargetDataSourceType(),
				aBudgetAnalysisITO.getTargetPenetrationPercentage(),
				aBudgetAnalysisITO.getCarModelList(),
				aBudgetAnalysisITO.getCustomerCategoryList(),
				promoteActionTypeBudgetGroupList,
				promoteActionVersionList);

		/* Data update */

		boolean updated = validateAndUpdateValue(
				planningYearEO,
				aBudgetAnalysisEO.getPlanningYear(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PLANNING_YEAR_ID_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.PLANNING_YEAR,
				aBudgetAnalysisEO::setPlanningYear,
				false);
		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getCarBrand(),
				aBudgetAnalysisEO.getCarBrand(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_BRAND_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.CAR_BRAND,
				aBudgetAnalysisEO::setCarBrand,
				updated);
		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getBudgetAnalysisName(),
				aBudgetAnalysisEO.getBudgetAnalysisName(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_NAME_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.BUDGET_ANALYSIS_NAME,
				aBudgetAnalysisEO::setBudgetAnalysisName,
				updated);
		updated = validateAndUpdateValue(
				validSince,
				aBudgetAnalysisEO.getValidSince(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_SINCE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.VALID_SINCE,
				aBudgetAnalysisEO::setValidSince,
				updated);
		updated = validateAndUpdateValue(
				validUntil,
				aBudgetAnalysisEO.getValidUntil(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_UNTIL_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.VALID_UNTIL,
				aBudgetAnalysisEO::setValidUntil,
				updated);
		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getVisibilityType(),
				aBudgetAnalysisEO.getVisibilityType(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VISIBILITY_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.VISIBILITY_TYPE,
				aBudgetAnalysisEO::setVisibilityType,
				updated);

		/* Source */

		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getSourceMonetaryBasisType(),
				aBudgetAnalysisEO.getSourceMonetaryBasisType(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_MONETARY_BASIS_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.SOURCE_MONETARY_BASIS_TYPE,
				aBudgetAnalysisEO::setSourceMonetaryBasisType,
				updated);
		updated = validateAndUpdateValue(
				sourceBaselineBudgetEO,
				aBudgetAnalysisEO.getSourceBaselineBudget(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_BASELINE_BUDGET_ID_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.SOURCE_BASELINE_BUDGET,
				aBudgetAnalysisEO::setSourceBaselineBudget,
				updated);
		updated = validateAndUpdateValue(
				sourceVolumeBasisVersionEO,
				aBudgetAnalysisEO.getSourceVolumeBasisVersion(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_VOLUME_BASIS_VERSION_ID_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.SOURCE_VOLUME_BASIS_VERSION,
				aBudgetAnalysisEO::setSourceVolumeBasisVersion,
				updated);
		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getSourceDataSourceType(),
				aBudgetAnalysisEO.getSourceDataSourceType(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_DATA_SOURCE_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.SOURCE_DATA_SOURCE_TYPE,
				aBudgetAnalysisEO::setSourceDataSourceType,
				updated);
		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getSourcePenetrationPercentage(),
				aBudgetAnalysisEO.getSourcePenetrationPercentage(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_PENETRATION_PERCENTAGE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.SOURCE_PENETRATION_PERCENTAGE,
				aBudgetAnalysisEO::setSourcePenetrationPercentage,
				updated);

		/* Target */

		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getTargetMonetaryBasisType(),
				aBudgetAnalysisEO.getTargetMonetaryBasisType(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_MONETARY_BASIS_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.TARGET_MONETARY_BASIS_TYPE,
				aBudgetAnalysisEO::setTargetMonetaryBasisType,
				updated);
		updated = validateAndUpdateValue(
				targetBaselineBudgetEO,
				aBudgetAnalysisEO.getTargetBaselineBudget(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_BASELINE_BUDGET_ID_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.TARGET_BASELINE_BUDGET,
				aBudgetAnalysisEO::setTargetBaselineBudget,
				updated);
		updated = validateAndUpdateValue(
				targetVolumeBasisVersionEO,
				aBudgetAnalysisEO.getTargetVolumeBasisVersion(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_VOLUME_BASIS_VERSION_ID_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.TARGET_VOLUME_BASIS_VERSION,
				aBudgetAnalysisEO::setTargetVolumeBasisVersion,
				updated);
		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getTargetDataSourceType(),
				aBudgetAnalysisEO.getTargetDataSourceType(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_DATA_SOURCE_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.TARGET_DATA_SOURCE_TYPE,
				aBudgetAnalysisEO::setTargetDataSourceType,
				updated);
		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getTargetPenetrationPercentage(),
				aBudgetAnalysisEO.getTargetPenetrationPercentage(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_PENETRATION_PERCENTAGE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.TARGET_PENETRATION_PERCENTAGE,
				aBudgetAnalysisEO::setTargetPenetrationPercentage,
				updated);

		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getGroupingType(),
				aBudgetAnalysisEO.getGroupingType(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.GROUPING_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.GROUPING_TYPE,
				aBudgetAnalysisEO::setGroupingType,
				updated);
		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getKpiType(),
				aBudgetAnalysisEO.getKpiType(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.KPI_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.KPI_TYPE,
				aBudgetAnalysisEO::setKpiType,
				updated);
		updated = validateAndUpdateValue(
				aBudgetAnalysisITO.getPromoteActionVersionSelectionType(),
				aBudgetAnalysisEO.getPromoteActionVersionSelectionType(),
				!BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PA_VERSION_SELECTION_TYPE_NULLABLE,
				() -> BCnPermissionLevel.ENABLED,
				BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.PROMOTE_ACTION_VERSION_SELECTION_TYPE,
				aBudgetAnalysisEO::setPromoteActionVersionSelectionType,
				updated);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		BCcDataId originalBudgetAnalysisId = aBudgetAnalysisEO.getBudgetAnalysisId();
		if (aBudgetAnalysisEO.getBudgetAnalysisId() == null) {
			aBudgetAnalysisEO.setChangedAt(currentDate);
			aBudgetAnalysisEO.setChangedBy(userEO);
			aBudgetAnalysisEO.setCreatedAt(currentDate);
			aBudgetAnalysisEO.setCreatedBy(userEO);

			budgetDAO.insertBudgetAnalysis(aBudgetAnalysisEO);
		}

		updated =
				updatePromoteActionTypeGroups(aSessionUser, aBudgetAnalysisEO, aBudgetAnalysisITO.getPromoteActionTypeBudgetGroupList()) || updated;
		updated = updateCarModels(aBudgetAnalysisEO, aBudgetAnalysisITO.getCarModelList()) || updated;
		updated = updateCustomerCategories(aBudgetAnalysisEO, aBudgetAnalysisITO.getCustomerCategoryList()) || updated;
		updated =
				commitBudgetAnalysisTransaction(aSessionUser, originalBudgetAnalysisId, aBudgetAnalysisEO, aBudgetAnalysisITO.getTransactionId())
						|| updated;

		if (updated) {
			aBudgetAnalysisEO.setChangedAt(currentDate);
			aBudgetAnalysisEO.setChangedBy(userEO);
		}

	}

	private boolean updatePromoteActionTypeGroups(
			BCiSessionUser aSessionUser,
			BCcBudgetAnalysisEO aBudgetAnalysisEO,
			List<BCcDataId> aPromoteActionTypeBudgetGroupList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCnPermissionLevel promoteActionTypeBudgetGroupFieldPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisPromoteActionTypeBudgetGroupFieldPermissionLevel(
				aSessionUser,
				aBudgetAnalysisEO.getBudgetAnalysisId(),
				null);

		Map<BCcDataId, BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO> promoteActionTypeGroupMap = aBudgetAnalysisEO.getBudgetAnalysisPromoteActionTypeBudgetGroupCollection().stream()
				.collect(Collectors.toMap(
						e -> e.getPromoteActionTypeBudgetGroup().getPromoteActionTypeBudgetGroupId(),
						e -> e));

		boolean dataChanged = false;
		if (aPromoteActionTypeBudgetGroupList != null) {
			for (BCcDataId promoteActionTypeBudgetGroupId : aPromoteActionTypeBudgetGroupList) {
				BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO budgetAnalysisPromoteActionTypeBudgetGroupEO = promoteActionTypeGroupMap.remove(
						promoteActionTypeBudgetGroupId);

				if (budgetAnalysisPromoteActionTypeBudgetGroupEO == null) {
					dataChanged = true;

					BCcPromoteActionTypeBudgetGroupEO promoteActionTypeBudgetGroupEO = promoteActionDAO.getPromoteActionTypeBudgetGroup(
							promoteActionTypeBudgetGroupId,
							LockMode.NONE);

					budgetAnalysisPromoteActionTypeBudgetGroupEO = new BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO();

					budgetAnalysisPromoteActionTypeBudgetGroupEO.setPromoteActionTypeBudgetGroup(promoteActionTypeBudgetGroupEO);
					budgetAnalysisPromoteActionTypeBudgetGroupEO.setBudgetAnalysis(aBudgetAnalysisEO);

					budgetDAO.insertBudgetAnalysisPromoteActionTypeBudgetGroup(budgetAnalysisPromoteActionTypeBudgetGroupEO);
				}
			}
		}

		for (BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO budgetAnalysisPromoteActionTypeBudgetGroupEO : promoteActionTypeGroupMap.values()) {
			dataChanged = true;
			budgetDAO.deleteBudgetAnalysisPromoteActionTypeBudgetGroup(budgetAnalysisPromoteActionTypeBudgetGroupEO);
		}

		if (dataChanged && !BCnPermissionLevel.ENABLED.equals(promoteActionTypeBudgetGroupFieldPermissionLevel)) {
			throw new BCxInvalidDataException(
					"The \"" + BCcgFacadeTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_DETAIL_OTO.PROMOTE_ACTION_TYPE_BUDGET_GROUP_LIST
							+ "\" can't be modified!");
		}

		return dataChanged;
	}

	private boolean updateCarModels(BCcBudgetAnalysisEO aBudgetAnalysisEO, List<BCcDataId> aCarModelIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		Map<BCcDataId, BCcBudgetAnalysisCarModelEO> carModelMap = aBudgetAnalysisEO.getBudgetAnalysisCarModelCollection().stream()
				.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), Function.identity()));

		boolean dataChanged = false;
		if (aCarModelIdList != null) {
			for (BCcDataId carModelId : aCarModelIdList) {
				if (carModelMap.remove(carModelId) != null) {
					continue;
				}
				dataChanged = true;

				BCcCarModelEO carModelEO = carDAO.getCarModel(carModelId, LockMode.NONE);

				BCcBudgetAnalysisCarModelEO budgetAnalysisCarModelEO = new BCcBudgetAnalysisCarModelEO();

				budgetAnalysisCarModelEO.setCarModel(carModelEO);
				budgetAnalysisCarModelEO.setBudgetAnalysis(aBudgetAnalysisEO);

				budgetDAO.insertBudgetAnalysisCarModel(budgetAnalysisCarModelEO);
			}
		}

		for (BCcBudgetAnalysisCarModelEO budgetAnalysisCarModelEO : carModelMap.values()) {
			dataChanged = true;
			budgetDAO.deleteBudgetAnalysisCarModel(budgetAnalysisCarModelEO);
		}
		return dataChanged;

	}

	private boolean updateCustomerCategories(BCcBudgetAnalysisEO aBudgetAnalysisEO, List<BCcDataId> aCustomerCategoryIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		Map<BCcDataId, BCcBudgetAnalysisCustomerCategoryEO> customerCategoryMap = aBudgetAnalysisEO.getBudgetAnalysisCustomerCategoryCollection().stream()
				.collect(Collectors.toMap(e -> e.getCustomerCategory().getCustomerCategoryId(), Function.identity()));

		boolean dataChanged = false;
		if (aCustomerCategoryIdList != null) {
			for (BCcDataId customerCategoryId : aCustomerCategoryIdList) {
				if (customerCategoryMap.remove(customerCategoryId) != null) {
					continue;
				}
				dataChanged = true;

				BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(customerCategoryId, LockMode.NONE);

				BCcBudgetAnalysisCustomerCategoryEO budgetAnalysisCustomerCategoryEO = new BCcBudgetAnalysisCustomerCategoryEO();

				budgetAnalysisCustomerCategoryEO.setCustomerCategory(customerCategoryEO);
				budgetAnalysisCustomerCategoryEO.setBudgetAnalysis(aBudgetAnalysisEO);

				budgetDAO.insertBudgetAnalysisCustomerCategory(budgetAnalysisCustomerCategoryEO);
			}
		}

		for (BCcBudgetAnalysisCustomerCategoryEO budgetAnalysisCustomerCategoryEO : customerCategoryMap.values()) {
			dataChanged = true;
			budgetDAO.deleteBudgetAnalysisCustomerCategory(budgetAnalysisCustomerCategoryEO);
		}
		return dataChanged;

	}

	private boolean commitBudgetAnalysisTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aOriginalBudgetAnalysisId,
			BCcBudgetAnalysisEO aBudgetAnalysisEO,
			BCcDataId aTransactionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		if (aTransactionId == null) {
			throw new IllegalArgumentException("Transaction can not be null!");
		}

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateBudgetAnalysisTransaction(aSessionUser, transactionEO.getTransactionId(), aOriginalBudgetAnalysisId);

		boolean updated = false;

		Map<BCcPromoteActionEO, BCcBudgetAnalysisPromoteActionEO> promoteActionMap = aBudgetAnalysisEO.getBudgetAnalysisPromoteActionCollection().stream().collect(
				Collectors.toMap(BCcBudgetAnalysisPromoteActionEO::getPromoteAction, e -> e));

		List<BCcBudgetAnalysisPromoteActionTransactionEO> budgetAnalysisPromoteActionTransactionList = budgetDAO.getBudgetAnalysisPromoteActionTransactionList(
				aTransactionId);

		for (BCcBudgetAnalysisPromoteActionTransactionEO budgetAnalysisPromoteActionTransactionEO : budgetAnalysisPromoteActionTransactionList) {
			BCcPromoteActionEO promoteActionEO = resolvePromoteAction(budgetAnalysisPromoteActionTransactionEO);
			BCcBudgetAnalysisPromoteActionEO budgetAnalysisPromoteActionEO = promoteActionMap.remove(promoteActionEO);

			BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(
					aBudgetAnalysisEO.getPromoteActionVersionSelectionType(),
					promoteActionEO,
					budgetAnalysisPromoteActionTransactionEO.getPreferredPromoteActionVersion(),
					true);
			boolean isValid = validatePromoteAction(
					promoteActionEO,
					promoteActionVersionEO,
					aBudgetAnalysisEO.getCarBrand(),
					aBudgetAnalysisEO.getValidSince(),
					aBudgetAnalysisEO.getValidUntil());

			if (!isValid) {
				throw new IllegalArgumentException("Promote action [" + promoteActionEO.getPromoteActionId() + "] is not valid!");
			}

			if (budgetAnalysisPromoteActionEO == null) {
				budgetAnalysisPromoteActionEO = new BCcBudgetAnalysisPromoteActionEO();
				budgetAnalysisPromoteActionEO.setPromoteAction(promoteActionEO);
				budgetAnalysisPromoteActionEO.setBudgetAnalysis(aBudgetAnalysisEO);
			}

			validatePreferredPromoteActionVersion(
					budgetAnalysisPromoteActionTransactionEO.getPreferredPromoteActionVersion(),
					budgetAnalysisPromoteActionEO);
			updated = validateAndUpdateValue(
					budgetAnalysisPromoteActionTransactionEO.getPreferredPromoteActionVersion(),
					budgetAnalysisPromoteActionEO.getPreferredPromoteActionVersion(),
					!BCcgTOConstraintMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.PREFERRED_PA_VERSION_ID_NULLABLE,
					() -> BCnPermissionLevel.ENABLED,
					"preferredPromoteActionVersion",
					budgetAnalysisPromoteActionEO::setPreferredPromoteActionVersion,
					updated);

			updated = validateAndUpdateValue(
					budgetAnalysisPromoteActionTransactionEO.isSelected(),
					budgetAnalysisPromoteActionEO.isSelected(),
					!BCcgTOConstraintMetadata.DBU_BA_PROMOTE_ACTION_ENTITY.IS_SELECTED_NULLABLE,
					() -> BCnPermissionLevel.ENABLED,
					"isSelected",
					budgetAnalysisPromoteActionEO::setSelected,
					updated);

			if (budgetAnalysisPromoteActionEO.getBudgetAnalysisPromoteActionId() == null) {
				budgetDAO.insertBudgetAnalysisPromoteAction(budgetAnalysisPromoteActionEO);
				updated = true;
			}
		}

		for (BCcBudgetAnalysisPromoteActionEO budgetAnalysisPromoteActionEO : promoteActionMap.values()) {
			budgetDAO.deleteBudgetAnalysisPromoteAction(budgetAnalysisPromoteActionEO);
			updated = true;
		}

		systemDAO.deleteTransaction(transactionEO);

		return updated;
	}

	private void validatePreferredPromoteActionVersion(
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCcBudgetAnalysisPromoteActionEO aBudgetAnalysisPromoteActionEO) {

		if (aPromoteActionVersionEO != null
				&& !BCsObjectUtils.objectsEqual(aPromoteActionVersionEO.getPromoteAction(), aBudgetAnalysisPromoteActionEO.getPromoteAction())) {
			throw new IllegalArgumentException("The preferred promote action version must be of the related promote action");
		}
		BCnBudgetAnalysisPromoteActionVersionSelectionType promoteActionVersionSelectionType = aBudgetAnalysisPromoteActionEO.getBudgetAnalysis().getPromoteActionVersionSelectionType();

		if (BCnBudgetAnalysisPromoteActionVersionSelectionType.MANUAL.equals(promoteActionVersionSelectionType)) {
			if (aPromoteActionVersionEO == null) {
				throw new IllegalArgumentException(
						"The preferred promote action version must be specified when it's selection is set to manual");

			}
		}
		else if (aPromoteActionVersionEO != null) {
			throw new IllegalArgumentException(
					"The preferred promote action version must not be specified when it's selection is not set to manual");

		}

	}

	private void validateBudgetAnalysisCalculationParameters(
			BCiSessionUser aSessionUser,
			BCnBudgetAnalysisType aBudgetAnalysisType,
			BCnBudgetAnalysisGroupingType aGroupingType,
			BCnBudgetAnalysisKpiType aKpiType,
			BCcPlanningYearEO aPlanningYearEO,
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil,
			BCnBudgetAnalysisMonetaryBasisType aSourceMonetaryBasisType,
			BCcBaselineBudgetEO aSourceBaselineBudgetEO,
			BCnDataSourceType aSourceDataSourceType,
			BigDecimal aSourcePenetrationPercentage,
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BCnBudgetAnalysisMonetaryBasisType aTargetMonetaryBasisType,
			BCcBaselineBudgetEO aTargetBaselineBudgetEO,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			BigDecimal aTargetPenetrationPercentage,
			List<BCcDataId> aCarModelIdList,
			List<BCcDataId> aCustomerCategoryIdList,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeGroupList,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList) {

		List<BCnBudgetAnalysisKpiType> availableBudgetAnalysisKpiTypeList = resolveAvailableBudgetAnalysisKpiTypeList(aBudgetAnalysisType);
		if (!availableBudgetAnalysisKpiTypeList.contains(aKpiType)) {
			throw new IllegalArgumentException(
					"Kpi type [" + aKpiType + "] is not supported for budget analysis type [" + aBudgetAnalysisType + "]!");
		}

		List<BCnBudgetAnalysisMonetaryBasisType> availableBudgetAnalysisMonetaryBasisTypeList = resolveAvailableBudgetAnalysisMonetaryBasisTypeList(
				aBudgetAnalysisType,
				aPromoteActionTypeGroupList);
		if (!availableBudgetAnalysisMonetaryBasisTypeList.contains(aSourceMonetaryBasisType)) {
			throw new IllegalArgumentException(
					"Source monetary basis type [" + aSourceMonetaryBasisType + "] is not supported for budget analysis type [" + aBudgetAnalysisType
							+ "]!");
		}

		if (!availableBudgetAnalysisMonetaryBasisTypeList.contains(aTargetMonetaryBasisType)) {
			throw new IllegalArgumentException(
					"Target monetary basis type [" + aTargetMonetaryBasisType + "] is not supported for budget analysis type [" + aBudgetAnalysisType
							+ "]!");
		}

		validateValidityPeriod(aSessionUser, aValidSince, aValidUntil, aPlanningYearEO);

		validateBaselineBudget(aSourceBaselineBudgetEO, aSourceMonetaryBasisType, aPlanningYearEO, aCarBrand);
		validateVolumeBasisVersion(
				aBudgetAnalysisType,
				aSourceMonetaryBasisType,
				aSourceVolumeBasisVersionEO,
				aPlanningYearEO,
				aSourceDataSourceType);
		validatePenetrationPercentage(aSourceMonetaryBasisType, aSourcePenetrationPercentage);

		validateBaselineBudget(aTargetBaselineBudgetEO, aTargetMonetaryBasisType, aPlanningYearEO, aCarBrand);
		validateVolumeBasisVersion(
				aBudgetAnalysisType,
				aTargetMonetaryBasisType,
				aTargetVolumeBasisVersionEO,
				aPlanningYearEO,
				aTargetDataSourceType);
		validatePenetrationPercentage(aTargetMonetaryBasisType, aTargetPenetrationPercentage);

		validateCarModels(
				aGroupingType,
				aCarModelSetEO,
				aCarBrand,
				aSourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				aTargetVolumeBasisVersionEO,
				aTargetDataSourceType,
				aPromoteActionVersionList,
				aCarModelIdList);
		validateCustomerCategories(
				aGroupingType,
				aSourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				aTargetVolumeBasisVersionEO,
				aTargetDataSourceType,
				aPromoteActionVersionList,
				aCustomerCategoryIdList);

	}

	private void validateValidityPeriod(
			BCiSessionUser aSessionUser,
			Date aValidSince,
			Date aValidUntil,
			BCcPlanningYearEO aPlanningYearEO) {

		if (aValidSince == null || aValidUntil == null) {
			throw new IllegalArgumentException("Valid since/until can not be null!");
		}

		if (!aValidSince.before(aValidUntil)) {
			throw new IllegalArgumentException("Valid since must be before valid until");
		}

		if (aPlanningYearEO == null) {
			return;
		}

		Integer year = aPlanningYearEO.getYear();
		Integer validSinceYear = BCsDateTimeUtils.createYearOfDate(
				aValidSince,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		Integer validUntilYear = BCsDateTimeUtils.createYearOfDate(
				aValidUntil,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		if (year.compareTo(validSinceYear) != 0 || year.compareTo(validUntilYear) != 0) {
			throw new IllegalArgumentException("Invalid validity period! Valid period is not part of selected planning year!");
		}

	}

	private void validateBaselineBudget(
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType,
			BCcPlanningYearEO aPlanningYearEO,
			BCnCarBrand aCarBrand) {

		if (aBaselineBudgetEO == null) {
			if (BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET.equals(aMonetaryBasisType)) {
				throw new IllegalArgumentException("Baseline budget is mandatory for [" + aMonetaryBasisType + "]!");
			}
			return;
		}
		else if (!BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET.equals(aMonetaryBasisType)) {
			throw new IllegalArgumentException("The [" + aMonetaryBasisType + "]! does not support baseline budget!");
		}

		if (aPlanningYearEO != null && !BCsObjectUtils.objectsEqual(aBaselineBudgetEO.getPlanningYear(), aPlanningYearEO)) {
			throw new IllegalArgumentException("Invalid baseline budget planning year!");
		}
		if (aCarBrand != null && !BCsObjectUtils.objectsEqual(aBaselineBudgetEO.getCarBrand(), aCarBrand)) {
			throw new IllegalArgumentException("Invalid baseline budget brand!");
		}
	}

	private void validatePenetrationPercentage(
			BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType,
			BigDecimal aPenetrationPercentage) {

		if (BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE.equals(aMonetaryBasisType)) {
			if (aPenetrationPercentage == null) {
				throw new IllegalArgumentException("Penetration percentage is mandatory for [" + aMonetaryBasisType + "]!");
			}
		}
		else {
			if (aPenetrationPercentage != null) {
				throw new IllegalArgumentException("The [" + aMonetaryBasisType + "]! does not support penetration percentage!");
			}
		}
	}

	private void validateVolumeBasisVersion(
			BCnBudgetAnalysisType aBudgetAnalysisType,
			BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType,
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			BCcPlanningYearEO aPlanningYearEO,
			BCnDataSourceType aDataSourceType) {

		if (BCnBudgetAnalysisType.UPE.equals(aBudgetAnalysisType)
				&& !BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET.equals(aMonetaryBasisType)) {

			if (aDataSourceType != null) {
				throw new IllegalArgumentException("Data source type must be null");
			}
			if (aVolumeBasisVersionEO != null) {
				throw new IllegalArgumentException("Volume basis version must be null");
			}
		}
		else {
			if (aDataSourceType == null) {
				throw new IllegalArgumentException("Data source type cannot be null");
			}
			if (aVolumeBasisVersionEO == null) {
				throw new IllegalArgumentException("Volume basis version cannot be null");
			}
		}

		if (aVolumeBasisVersionEO == null) {
			return;
		}

		Collection<BCcPlanningSheetEO> planningSheetCollection = aVolumeBasisVersionEO.getPlanningSheetCollection();
		BCcPlanningSheetEO planningSheetEO = planningSheetCollection.stream()
				.filter(aPlanningSheetEO -> BCsObjectUtils.objectsEqual(aPlanningSheetEO.getDataSourceType(), aDataSourceType)
						&& !aPlanningSheetEO.isDeleted())
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException(
						"No planning sheet was found for the planning instrument version [" + aVolumeBasisVersionEO.getPlanningInstrumentVersionId()
								+ "] and the data source type [" + aDataSourceType + "]!"));

		if (BCnPlanningSheetState.DRAFT.equals(planningSheetEO.getState())) {
			throw new IllegalArgumentException(
					"The planning sheet [" + planningSheetEO.getPlanningSheetId() + "] can't be in the DRAFT state");
		}

		BCcPlanningInstrumentEO planningInstrumentEO = aVolumeBasisVersionEO.getPlanningInstrumentInput().getPlanningInstrument();
		BCnPlanningInstrumentType planningInstrumentType = planningInstrumentEO.getPlanningInstrumentType();

		if (!BCnPlanningInstrumentType.VOLUME_FORECAST.equals(planningInstrumentType) && !BCnPlanningInstrumentType.VOLUME_BUDGET.equals(
				planningInstrumentType)) {
			throw new IllegalArgumentException("Planning instrument with id: " + planningInstrumentEO.getPlanningInstrumentId().getValue()
					+ " connected to volumeBasisVersion hasn't VOLUME_FORECAST/VOLUME BUDGET type!");
		}
		if (aPlanningYearEO != null && !BCsObjectUtils.objectsEqual(planningInstrumentEO.getPlanningYear(), aPlanningYearEO)) {
			throw new IllegalArgumentException("Planning instrument with id: " + planningInstrumentEO.getPlanningInstrumentId().getValue()
					+ " connected to volumeBasisVersion isn't connected to planningYear with id: " + aPlanningYearEO.getPlanningYearId().getValue());
		}
	}

	private void validateCarModels(
			BCnBudgetAnalysisGroupingType aGroupingType,
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand,
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BCnDataSourceType aSourceDataSourceType,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList,
			List<BCcDataId> aCarModelIdList) {

		if (aCarModelIdList == null || aCarModelIdList.isEmpty()) {
			return;
		}

		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aGroupingType);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new IllegalStateException("Car model is not supported for [" + aGroupingType + "]!");
		}

		List<BCcDataId> supportedCarModelList = budgetAnalysisDataResolver.resolveSupportedCarModelList(
				aCarModelSetEO,
				aCarBrand,
				aSourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				aTargetVolumeBasisVersionEO,
				aTargetDataSourceType,
				aPromoteActionVersionList,
				BCcCarModelEO::getCarModelId);

		if (!supportedCarModelList.containsAll(aCarModelIdList)) {
			throw new IllegalArgumentException("Invalid car model!");
		}

	}

	private void validateCustomerCategories(
			BCnBudgetAnalysisGroupingType aGroupingType,
			BCcPlanningInstrumentVersionEO aSourceVolumeBasisVersionEO,
			BCnDataSourceType aSourceDataSourceType,
			BCcPlanningInstrumentVersionEO aTargetVolumeBasisVersionEO,
			BCnDataSourceType aTargetDataSourceType,
			List<BCcPromoteActionVersionEO> aPromoteActionVersionList,
			List<BCcDataId> aCustomerCategoryIdList) {

		if (aCustomerCategoryIdList == null || aCustomerCategoryIdList.isEmpty()) {
			return;
		}

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryFieldPermissionLevel(aGroupingType);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new IllegalStateException("Customer category is not supported for [" + aGroupingType + "]!");
		}

		BCiBudgetAnalysisDataResolver.BCiBudgetAnalysisCustomerCategoryData budgetAnalysisCustomerCategoryData = budgetAnalysisDataResolver.resolveSupportedCustomerCategoryData(
				aSourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				aTargetVolumeBasisVersionEO,
				aTargetDataSourceType,
				aPromoteActionVersionList);
		List<BCiCustomerCategoryInfo> customerCategoryInfoList = budgetAnalysisCustomerCategoryData.getCustomerCategoryList();

		Set<BCcDataId> selectedCustomerCategoryIdSet = new HashSet<>(aCustomerCategoryIdList);
		customerCategoryInfoList.forEach(e -> selectedCustomerCategoryIdSet.remove(e.getCustomerCategoryId()));

		if (!selectedCustomerCategoryIdSet.isEmpty()) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			BCcCustomerCategoryStructureEO customerCategoryStructureEO = budgetAnalysisCustomerCategoryData.getCustomerCategoryStructure();
			List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
					customerCategoryStructureEO.getCustomerCategoryStructureId(),
					selectedCustomerCategoryIdSet,
					true);

			String customerCategoryNames = "";
			for (BCcEffectiveCustomerCategoryStructureEO e : effectiveCustomerCategoryStructureList) {
				selectedCustomerCategoryIdSet.remove(e.getCustomerCategoryId());
				customerCategoryNames = BCsCommonUtils.concatenateValues(",", customerCategoryNames, e.getCustomerCategoryName());
			}

			if (!selectedCustomerCategoryIdSet.isEmpty()) {
				List<BCcCustomerCategoryEO> customerCategoryList = customerDAO.getCustomerCategoryList(selectedCustomerCategoryIdSet, null, null);
				String missingCustomerCategoryNames = customerCategoryList.stream().map(BCcCustomerCategoryEO::getCustomerCategoryName)
						.collect(Collectors.joining(","));
				customerCategoryNames = BCsCommonUtils.concatenateValues(",", customerCategoryNames, missingCustomerCategoryNames);
			}

			throw BCsExceptionFactory.localizableException(
					BCsLocalizator.getText(BCrgSDBPBundle.FACADE_BUDGET_ANALYSIS_INVALIDCUSTOMERCATEGORIES, customerCategoryNames),
					BCnMessageType.WARNING);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.DELETE_BUDGET_ANALYSIS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public void deleteBudgetAnalysis(BCcDataId aBudgetAnalysisId, Long aChangeTimestamp) {
		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcBudgetAnalysisEO budgetAnalysisEO = budgetDAO.getBudgetAnalysis(
				aBudgetAnalysisId,
				LockMode.PESSIMISTIC_WRITE);

		budgetAnalysisEO.setChangeTimestamp(aChangeTimestamp);

		budgetDAO.deleteBudgetAnalysis(budgetAnalysisEO);
	}

	/* Promote actions */

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.CALCULATE_BUDGET_ANALYSIS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public BCiStartTransactionResultOTO startBudgetAnalysisTransaction(BCcDataId aBudgetAnalysisId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();

		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.BUDGET_ANALYSIS,
				aBudgetAnalysisId);

		BCcBudgetAnalysisEO budgetAnalysisEO = budgetDAO.getBudgetAnalysis(aBudgetAnalysisId, LockMode.NONE);
		for (BCcBudgetAnalysisPromoteActionEO budgetAnalysisPromoteActionEO : budgetAnalysisEO.getBudgetAnalysisPromoteActionCollection()) {
			createBudgetAnalysisPromoteActionTransaction(
					budgetAnalysisPromoteActionEO,
					null,
					transactionEO,
					budgetAnalysisPromoteActionEO.isSelected(),
					budgetAnalysisPromoteActionEO.getPreferredPromoteActionVersion());
		}

		BCiStartTransactionResultOTO startTransactionResultOTO = budgetAnalysisTOHelper.fillStartTransactionResultOTO(
				new BCcgdStartTransactionResultOTO(),
				transactionEO,
				false);

		return startTransactionResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public List<BCiBudgetAnalysisPromoteActionItemOTO> modifyBudgetAnalysisPromoteActionList(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		validateBudgetAnalysisTransaction(sessionUser, aTransactionId, aBudgetAnalysisId);

		Date validSince = normalizeValidSince(sessionUser, aValidSince);
		Date validUntil = normalizeValidUntil(sessionUser, aValidUntil);

		List<BCiBudgetAnalysisPromoteActionItemOTO> budgetAnalysisPromoteActionItemList = new ArrayList<>();
		List<BCcBudgetAnalysisPromoteActionTransactionEO> budgetAnalysisPromoteActionTransactionList = budgetDAO.getBudgetAnalysisPromoteActionTransactionList(
				aTransactionId);

		List<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupList = promoteActionDAO.getPromoteActionTypeBudgetGroupList(null);
		BCcPromoActionTypeBudgetGroupNameCache cache = new BCcPromoActionTypeBudgetGroupNameCache(promoteActionTypeBudgetGroupList);
		for (BCcBudgetAnalysisPromoteActionTransactionEO budgetAnalysisPromoteActionTransactionEO : budgetAnalysisPromoteActionTransactionList) {
			BCcPromoteActionEO promoteActionEO = resolvePromoteAction(budgetAnalysisPromoteActionTransactionEO);

			BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(
					aSelectionType,
					promoteActionEO,
					budgetAnalysisPromoteActionTransactionEO.getPreferredPromoteActionVersion(),
					false);

			boolean isValid = promoteActionVersionEO != null && validatePromoteAction(
					promoteActionEO,
					promoteActionVersionEO,
					aCarBrand,
					validSince,
					validUntil);

			if (isValid) {
				if (BCnBudgetAnalysisPromoteActionVersionSelectionType.MANUAL.equals(aSelectionType)) {
					budgetAnalysisPromoteActionTransactionEO.setPreferredPromoteActionVersion(promoteActionVersionEO);
				}
				else {
					budgetAnalysisPromoteActionTransactionEO.setPreferredPromoteActionVersion(null);
				}

				boolean isPromoteActionValidPeriodWarning = resolveIsPromoteActionValidPeriodWarning(
						validSince,
						validUntil,
						promoteActionVersionEO);

				String promoteActionTypeBudgetGroupName = cache.getPromoteActionTypeBudgetGroupName(promoteActionEO);

				BCnPermissionLevel promoteActionVersionModificationPermissionLevel = resolvePromoteActionVersionModificationPermissionLevel(
						aSelectionType);
				BCiBudgetAnalysisPromoteActionItemOTO budgetAnalysisPromoteActionItemOTO = budgetAnalysisTOHelper.fillBudgetAnalysisPromoteActionItemOTO(
						new BCcgdBudgetAnalysisPromoteActionItemOTO(),
						promoteActionEO,
						promoteActionVersionEO,
						resolveVolumeBasisVersion(promoteActionVersionEO),
						budgetAnalysisPromoteActionTransactionEO.isSelected(),
						isPromoteActionValidPeriodWarning,
						promoteActionTypeBudgetGroupName,
						promoteActionVersionModificationPermissionLevel);
				budgetAnalysisPromoteActionItemList.add(budgetAnalysisPromoteActionItemOTO);
			}
			else {
				budgetDAO.deleteBudgetAnalysisPromoteActionTransaction(budgetAnalysisPromoteActionTransactionEO);
			}
		}

		return budgetAnalysisPromoteActionItemList;
	}

	private boolean validatePromoteAction(
			BCcPromoteActionEO aPromoteActionEO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil) {

		BCnCarBrand carBrand = aPromoteActionEO.getPromoteActionCarBrand().getCarBrand();

		if (carBrand != null && !BCsObjectUtils.objectsEqual(aCarBrand, carBrand)) {
			return false;
		}
		if (aPromoteActionVersionEO.getValidSince().after(aValidUntil) || aPromoteActionVersionEO.getValidUntil().before(aValidSince)) {
			return false;
		}
		return true;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.CALCULATE_BUDGET_ANALYSIS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public BCiBudgetAnalysisPromoteActionModificationResultOTO modifyBudgetAnalysisPromoteActionSelection(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId,
			BCcDataId aPromoteActionId,
			Date aValidSince,
			Date aValidUntil,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			boolean aIsSelected) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		validateBudgetAnalysisTransaction(sessionUser, aTransactionId, aBudgetAnalysisId);

		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);
		BCcBudgetAnalysisPromoteActionTransactionEO budgetAnalysisPromoteActionTransactionEO = budgetDAO.getBudgetAnalysisPromoteActionTransaction(
				promoteActionEO.getPromoteActionId(),
				aTransactionId);

		budgetAnalysisPromoteActionTransactionEO.setSelected(aIsSelected);

		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(
				aSelectionType,
				promoteActionEO,
				budgetAnalysisPromoteActionTransactionEO.getPreferredPromoteActionVersion(),
				true);
		boolean isPromoteActionValidPeriodWarning = resolveIsPromoteActionValidPeriodWarning(
				normalizeValidSince(sessionUser, aValidSince),
				normalizeValidUntil(sessionUser, aValidUntil),
				promoteActionVersionEO);

		List<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupList = promoteActionDAO.getPromoteActionTypeBudgetGroupList(null);
		BCcPromoActionTypeBudgetGroupNameCache cache = new BCcPromoActionTypeBudgetGroupNameCache(promoteActionTypeBudgetGroupList);
		String promoteActionTypeBudgetGroupName = cache.getPromoteActionTypeBudgetGroupName(promoteActionEO);

		BCnPermissionLevel promoteActionVersionModificationPermissionLevel = resolvePromoteActionVersionModificationPermissionLevel(
				aSelectionType);
		BCiBudgetAnalysisPromoteActionItemOTO budgetAnalysisPromoteActionItemOTO = budgetAnalysisTOHelper.fillBudgetAnalysisPromoteActionItemOTO(
				new BCcgdBudgetAnalysisPromoteActionItemOTO(),
				promoteActionEO,
				promoteActionVersionEO,
				resolveVolumeBasisVersion(promoteActionVersionEO),
				budgetAnalysisPromoteActionTransactionEO.isSelected(),
				isPromoteActionValidPeriodWarning,
				promoteActionTypeBudgetGroupName,
				promoteActionVersionModificationPermissionLevel);

		BCiBudgetAnalysisPromoteActionModificationResultOTO budgetAnalysisPromoteActionModificationResultOTO = budgetAnalysisTOHelper.fillBudgetAnalysisPromoteActionModificationResultOTO(
				new BCcgdBudgetAnalysisPromoteActionModificationResultOTO(),
				budgetAnalysisPromoteActionItemOTO);

		return budgetAnalysisPromoteActionModificationResultOTO;
	}

	private BCcPromoteActionVersionEO resolvePromoteActionVersion(
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			BCcPromoteActionEO aPromoteActionEO,
			BCcPromoteActionVersionEO aPreferredPromoteActionVersionEO,
			boolean aPromoteActionVersionExpected) {

		BCcPromoteActionVersionEO promoteActionVersionEO;
		Collection<BCcPromoteActionVersionEO> promoteActionVersionCollection = aPromoteActionEO.getPromoteActionVersionCollection();
		if (BCnBudgetAnalysisPromoteActionVersionSelectionType.LAST.equals(aSelectionType)) {
			promoteActionVersionEO = promoteActionVersionCollection.stream()
					.max(Comparator.comparingInt(BCcPromoteActionVersionEO::getVersionNumber)).orElse(null);
		}
		else if (BCnBudgetAnalysisPromoteActionVersionSelectionType.MANUAL.equals(aSelectionType)) {
			promoteActionVersionEO =
					aPreferredPromoteActionVersionEO == null ? aPromoteActionEO.getCurrentPromoteActionVersion() : aPreferredPromoteActionVersionEO;
		}
		else if (BCnBudgetAnalysisPromoteActionVersionSelectionType.PUBLISHED.equals(aSelectionType)) {
			promoteActionVersionEO = promoteActionVersionCollection.stream()
					.filter(aPromoteActionVersionEO -> BCnPromoteActionVersionState.PUBLISHED.equals(aPromoteActionVersionEO.getPromoteActionVersionState()))
					.findAny()
					.orElse(null);
		}
		else {
			throw new IllegalStateException("Unsupported selection type [" + aSelectionType + "]!");
		}

		if (promoteActionVersionEO == null && aPromoteActionVersionExpected) {
			throw new IllegalStateException("PromoteActionVersion can not be null!");
		}

		if (promoteActionVersionEO != null && !BCsObjectUtils.objectsEqual(aPromoteActionEO, promoteActionVersionEO.getPromoteAction())) {
			throw new IllegalStateException("Invalid version! Expected action [" + aPromoteActionEO.getPromoteActionId() + "] but found ["
					+ promoteActionVersionEO.getPromoteActionId() + "]!");
		}

		return promoteActionVersionEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public BCiBudgetAnalysisPromoteActionModificationResultOTO modifyBudgetAnalysisPromoteActionVersion(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId,
			Date aValidSince,
			Date aValidUntil,
			BCcDataId aPromoteActionVersionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		validateBudgetAnalysisTransaction(sessionUser, aTransactionId, aBudgetAnalysisId);

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);

		BCcBudgetAnalysisPromoteActionTransactionEO budgetAnalysisPromoteActionTransactionEO = budgetDAO.getBudgetAnalysisPromoteActionTransaction(
				promoteActionVersionEO.getPromoteActionId(),
				aTransactionId);
		budgetAnalysisPromoteActionTransactionEO.setPreferredPromoteActionVersion(promoteActionVersionEO);

		boolean isPromoteActionValidPeriodWarning = resolveIsPromoteActionValidPeriodWarning(
				normalizeValidSince(sessionUser, aValidSince),
				normalizeValidUntil(sessionUser, aValidUntil),
				promoteActionVersionEO);

		BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();

		List<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupList = promoteActionDAO.getPromoteActionTypeBudgetGroupList(null);
		BCcPromoActionTypeBudgetGroupNameCache cache = new BCcPromoActionTypeBudgetGroupNameCache(promoteActionTypeBudgetGroupList);
		String promoteActionTypeBudgetGroupName = cache.getPromoteActionTypeBudgetGroupName(promoteActionEO);

		BCigdBudgetAnalysisPromoteActionItemOTO budgetAnalysisPromoteActionItemOTO = budgetAnalysisTOHelper.fillBudgetAnalysisPromoteActionItemOTO(
				new BCcgdBudgetAnalysisPromoteActionItemOTO(),
				promoteActionEO,
				promoteActionVersionEO,
				resolveVolumeBasisVersion(promoteActionVersionEO),
				budgetAnalysisPromoteActionTransactionEO.isSelected(),
				isPromoteActionValidPeriodWarning,
				promoteActionTypeBudgetGroupName,
				BCnPermissionLevel.ENABLED);

		BCiBudgetAnalysisPromoteActionModificationResultOTO budgetAnalysisPromoteActionModificationResultOTO = budgetAnalysisTOHelper.fillBudgetAnalysisPromoteActionModificationResultOTO(
				new BCcgdBudgetAnalysisPromoteActionModificationResultOTO(),
				budgetAnalysisPromoteActionItemOTO);

		return budgetAnalysisPromoteActionModificationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.CALCULATE_BUDGET_ANALYSIS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public void rollbackBudgetAnalysisTransaction(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateBudgetAnalysisTransaction(sessionUser, aTransactionId, aBudgetAnalysisId);

		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO getBudgetAnalysisAvailablePromoteActionBrowseView(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aTransactionId,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		validateBudgetAnalysisAvailablePromoteActionSelectionTransaction(
				sessionUser,
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId);

		Date validSince = normalizeValidSince(sessionUser, aValidSince);
		Date validUntil = normalizeValidUntil(sessionUser, aValidUntil);
		BCnPromoteActionCarBrand promoteActionCarBrand = conversionCarBrandToPromoteActionCarBrand(aCarBrand);

		List<BCiPromoteActionItemOTO> promoteActionItemList = promoteActionDAO.getPromoteActionItemList(
				null,
				aTransactionId,
				promoteActionCarBrand,
				null,
				validUntil,
				validSince,
				null,
				aDataFilter);

		Long promoteActionItemCount = promoteActionDAO.getPromoteActionItemCount(
				null,
				aTransactionId,
				promoteActionCarBrand,
				null,
				validUntil,
				validSince,
				null,
				aDataFilter);

		BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO budgetAnalysisAvailablePromoteActionBrowseViewOTO = budgetAnalysisTOHelper.fillBudgetAnalysisAvailablePromoteActionBrowseViewOTO(
				new BCcgdBudgetAnalysisAvailablePromoteActionBrowseViewOTO(),
				promoteActionItemList,
				promoteActionItemCount);

		return budgetAnalysisAvailablePromoteActionBrowseViewOTO;
	}

	private BCnPromoteActionCarBrand conversionCarBrandToPromoteActionCarBrand(BCnCarBrand aCarBrand) {
		BCnPromoteActionCarBrand promoteActionCarBrand;
		if (aCarBrand == null) {
			promoteActionCarBrand = BCnPromoteActionCarBrand.SEAT_CUPRA;
		}
		else if (BCnCarBrand.CUPRA.equals(aCarBrand)) {
			promoteActionCarBrand = BCnPromoteActionCarBrand.CUPRA;
		}
		else if (BCnCarBrand.SEAT.equals(aCarBrand)) {
			promoteActionCarBrand = BCnPromoteActionCarBrand.SEAT;
		}
		else {
			promoteActionCarBrand = null;
		}

		return promoteActionCarBrand;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyBudgetAnalysisAvailablePromoteActionGridConfiguration(
			BCcDataId aBudgetAnalysisId,
			BCnBudgetAnalysisPromoteActionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(aGridConfiguration, null, null, null);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public String getBudgetAnalysisAvailablePromoteActionBrowseExportAsyncProcess(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aTransactionId,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil,
			BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createBudgetAnalysisAvailablePromoteActionBrowseExport(
				getSessionUser(),
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId,
				aCarBrand,
				aValidSince,
				aValidUntil,
				aFilter, aProcessTask));
		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public BCcDataId getBudgetAnalysisAvailablePromoteActionBrowseExport(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aTransactionId,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil,
			BCiExportDataFilterITO<?> aFilter) {
		return createBudgetAnalysisAvailablePromoteActionBrowseExport(
				getSessionUser(),
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId,
				aCarBrand,
				aValidSince,
				aValidUntil,
				aFilter,
				null);
	}

	/**
	 * Stock car browse data resolver.
	 */
	private BCcDataId createBudgetAnalysisAvailablePromoteActionBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aTransactionId,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		validateBudgetAnalysisAvailablePromoteActionSelectionTransaction(
				getSessionUser(),
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId);

		BCnPromoteActionCarBrand promoteActionCarBrand = conversionCarBrandToPromoteActionCarBrand(aCarBrand);
		Date validSince = normalizeValidSince(aSessionUser, aValidSince);
		Date validUntil = normalizeValidUntil(aSessionUser, aValidUntil);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {

					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return getDaoManager().getPromoteActionDAO().getPromoteActionItemList(
								null,
								aTransactionId,
								promoteActionCarBrand,
								null,
								validUntil,
								validSince,
								null,
								aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return getDaoManager().getPromoteActionDAO().getPromoteActionItemCount(
								null,
								aTransactionId,
								promoteActionCarBrand,
								null,
								validUntil,
								validSince,
								null,
								aFilter);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public BCcDataId startBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCnCarBrand aCarBrand,
			Date aValidSince,
			Date aValidUntil) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.BUDGET_ANALYSIS_AVAILABLE_PROMOTE_ACTION_LIST,
				aBudgetAnalysisTransactionId);

		List<BCcBudgetAnalysisPromoteActionTransactionEO> budgetAnalysisPromoteActionTransactionList = budgetDAO.getBudgetAnalysisPromoteActionTransactionList(
				aBudgetAnalysisTransactionId);

		for (BCcBudgetAnalysisPromoteActionTransactionEO budgetAnalysisPromoteActionTransactionEO : budgetAnalysisPromoteActionTransactionList) {
			BCcPromoteActionEO promoteActionEO = budgetAnalysisPromoteActionTransactionEO.getPromoteAction();
			promoteActionEO = promoteActionEO != null
					? promoteActionEO
					: budgetAnalysisPromoteActionTransactionEO.getBudgetAnalysisPromoteAction().getPromoteAction();

			BCcPromoteActionSelectionTransactionEO promoteActionSelectionTransactionEO = new BCcPromoteActionSelectionTransactionEO();
			promoteActionSelectionTransactionEO.setPromoteAction(promoteActionEO);
			promoteActionSelectionTransactionEO.setTransaction(transactionEO);
			promoteActionDAO.insertPromoteActionSelectionTransaction(promoteActionSelectionTransactionEO);
		}

		BCcDataId transactionId = transactionEO.getTransactionId();

		return transactionId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public void selectBudgetAnalysisAvailablePromoteAction(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aTransactionId,
			BCcDataId aPromoteActionId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		validateBudgetAnalysisAvailablePromoteActionSelectionTransaction(
				sessionUser,
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId);

		BCcPromoteActionSelectionTransactionEO promoteActionSelectionTransactionEO = promoteActionDAO.findPromoteActionSelectionTransaction(
				aPromoteActionId,
				aTransactionId);

		if (promoteActionSelectionTransactionEO == null) {
			BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);
			BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);

			promoteActionSelectionTransactionEO = new BCcPromoteActionSelectionTransactionEO();

			promoteActionSelectionTransactionEO.setPromoteAction(promoteActionEO);
			promoteActionSelectionTransactionEO.setTransaction(transactionEO);

			promoteActionDAO.insertPromoteActionSelectionTransaction(promoteActionSelectionTransactionEO);
			promoteActionDAO.flush();
		}
	}

	private void validateBudgetAnalysisTransaction(BCiSessionUser aSessionUser, BCcDataId aTransactionId, BCcDataId aBudgetAnalysisId) {
		validateTransaction(aSessionUser, aTransactionId, BCnTransactionContext.BUDGET_ANALYSIS, aBudgetAnalysisId);
	}

	private void validateBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aTransactionId) {

		validateBudgetAnalysisTransaction(aSessionUser, aBudgetAnalysisTransactionId, aBudgetAnalysisId);

		validateTransaction(
				aSessionUser,
				aTransactionId,
				BCnTransactionContext.BUDGET_ANALYSIS_AVAILABLE_PROMOTE_ACTION_LIST,
				aBudgetAnalysisTransactionId);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public void deselectBudgetAnalysisAvailablePromoteAction(
			BCcDataId aBudgetAnalysisId, BCcDataId aBudgetAnalysisTransactionId, BCcDataId aTransactionId, BCcDataId aPromoteActionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		validateBudgetAnalysisAvailablePromoteActionSelectionTransaction(
				sessionUser,
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId);

		BCcPromoteActionSelectionTransactionEO promoteActionSelectionTransactionEO = promoteActionDAO.findPromoteActionSelectionTransaction(
				aPromoteActionId,
				aTransactionId);

		if (promoteActionSelectionTransactionEO != null) {
			promoteActionDAO.deletePromoteActionSelectionTransaction(promoteActionSelectionTransactionEO);
			promoteActionDAO.flush();
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public void commitBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aTransactionId,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		BCcTransactionEO budgetAnalysisTransactionEO = systemDAO.getTransaction(aBudgetAnalysisTransactionId, LockMode.NONE);

		validateBudgetAnalysisAvailablePromoteActionSelectionTransaction(
				sessionUser,
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId);

		List<BCcBudgetAnalysisPromoteActionTransactionEO> budgetAnalysisPromoteActionTransactionList = budgetDAO.getBudgetAnalysisPromoteActionTransactionList(
				aBudgetAnalysisTransactionId);

		Map<BCcPromoteActionEO, BCcBudgetAnalysisPromoteActionTransactionEO> promoteActionMap = budgetAnalysisPromoteActionTransactionList.stream()
				.collect(Collectors.toMap(this::resolvePromoteAction, e -> e));

		List<BCcPromoteActionSelectionTransactionEO> promoteActionSelectionTransactionList = promoteActionDAO.getPromoteActionSelectionTransactionList(
				null, aTransactionId);

		for (BCcPromoteActionSelectionTransactionEO promoteActionSelectionTransactionEO : promoteActionSelectionTransactionList) {
			BCcPromoteActionEO promoteActionEO = promoteActionSelectionTransactionEO.getPromoteAction();

			BCcBudgetAnalysisPromoteActionTransactionEO budgetAnalysisPromoteActionTransactionEO = promoteActionMap.remove(promoteActionEO);
			if (budgetAnalysisPromoteActionTransactionEO == null) {
				BCcPromoteActionVersionEO preferredPromoteActionVersionEO = null;
				if (BCnBudgetAnalysisPromoteActionVersionSelectionType.MANUAL.equals(aSelectionType)) {
					preferredPromoteActionVersionEO = promoteActionEO.getCurrentPromoteActionVersion();
				}

				createBudgetAnalysisPromoteActionTransaction(
						null,
						promoteActionEO,
						budgetAnalysisTransactionEO,
						false,
						preferredPromoteActionVersionEO);
			}
		}

		for (BCcBudgetAnalysisPromoteActionTransactionEO budgetAnalysisPromoteActionTransactionEO : promoteActionMap.values()) {
			budgetDAO.deleteBudgetAnalysisPromoteActionTransaction(budgetAnalysisPromoteActionTransactionEO);
		}

		systemDAO.deleteTransaction(transactionEO);
	}

	private BCcPromoteActionEO resolvePromoteAction(BCcBudgetAnalysisPromoteActionTransactionEO aBudgetAnalysisPromoteActionTransactionEO) {
		if (aBudgetAnalysisPromoteActionTransactionEO.getBudgetAnalysisPromoteAction() != null) {
			return aBudgetAnalysisPromoteActionTransactionEO.getBudgetAnalysisPromoteAction().getPromoteAction();
		}
		return aBudgetAnalysisPromoteActionTransactionEO.getPromoteAction();
	}

	private void createBudgetAnalysisPromoteActionTransaction(
			BCcBudgetAnalysisPromoteActionEO aBudgetAnalysisPromoteActionEO,
			BCcPromoteActionEO aPromoteActionEO,
			BCcTransactionEO aTransactionEO,
			boolean aIsSelected,
			BCcPromoteActionVersionEO aPreferredPromoteActionVersionEO) {

		BCcBudgetAnalysisPromoteActionTransactionEO budgetAnalysisPromoteActionTransactionEO = new BCcBudgetAnalysisPromoteActionTransactionEO();
		budgetAnalysisPromoteActionTransactionEO.setBudgetAnalysisPromoteAction(aBudgetAnalysisPromoteActionEO);
		budgetAnalysisPromoteActionTransactionEO.setPromoteAction(aPromoteActionEO);
		budgetAnalysisPromoteActionTransactionEO.setTransaction(aTransactionEO);
		budgetAnalysisPromoteActionTransactionEO.setSelected(aIsSelected);
		budgetAnalysisPromoteActionTransactionEO.setPreferredPromoteActionVersion(aPreferredPromoteActionVersionEO);

		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
		budgetDAO.insertBudgetAnalysisPromoteActionTransaction(budgetAnalysisPromoteActionTransactionEO);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public void rollbackBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aTransactionId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);

		validateBudgetAnalysisAvailablePromoteActionSelectionTransaction(
				sessionUser,
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId);

		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.CALCULATE_BUDGET_ANALYSIS, paramName = BUDGET_ANALYSIS_ID_PARAM_NAME)
	public BCiBudgetAnalysisDataOTO calculateBudgetAnalysisData(
			BCcDataId aBudgetAnalysisId,
			BCnBudgetAnalysisType aBudgetAnalysisType,
			BCiBudgetAnalysisITO aBudgetAnalysisITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcBudgetAnalysisEO budgetAnalysisEO = aBudgetAnalysisId != null ? budgetDAO.getBudgetAnalysis(aBudgetAnalysisId, LockMode.NONE) : null;

		BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(aBudgetAnalysisITO.getPlanningYearId(), LockMode.NONE);

		Date validSince = normalizeValidSince(sessionUser, aBudgetAnalysisITO.getValidSince());
		Date validUntil = normalizeValidUntil(sessionUser, aBudgetAnalysisITO.getValidUntil());

		BCcBaselineBudgetEO sourceBaselineBudgetEO = aBudgetAnalysisITO.getSourceBaselineBudgetId() != null
				? budgetDAO.getBaselineBudget(aBudgetAnalysisITO.getSourceBaselineBudgetId(), LockMode.NONE) : null;
		BCcPlanningInstrumentVersionEO sourceVolumeBasisVersionEO = aBudgetAnalysisITO.getSourceVolumeBasisVersionId() != null
				? planningDAO.getPlanningInstrumentVersion(aBudgetAnalysisITO.getSourceVolumeBasisVersionId(), LockMode.NONE)
				: null;

		BCcBaselineBudgetEO targetBaselineBudgetEO = aBudgetAnalysisITO.getTargetBaselineBudgetId() != null ? budgetDAO.getBaselineBudget(
				aBudgetAnalysisITO.getTargetBaselineBudgetId(),
				LockMode.NONE) : null;
		BCcPlanningInstrumentVersionEO targetVolumeBasisVersionEO = aBudgetAnalysisITO.getTargetVolumeBasisVersionId() != null
				? planningDAO.getPlanningInstrumentVersion(aBudgetAnalysisITO.getTargetVolumeBasisVersionId(), LockMode.NONE)
				: null;

		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(planningYearEO);

		List<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupList = !aBudgetAnalysisITO.getPromoteActionTypeBudgetGroupList().isEmpty()
				? promoteActionDAO.getPromoteActionTypeBudgetGroupList(aBudgetAnalysisITO.getPromoteActionTypeBudgetGroupList())
				: Collections.emptyList();

		List<BCcPromoteActionVersionEO> promoteActionVersionList = resolveSelectedPromoteActionVersionList(
				budgetAnalysisEO,
				aBudgetAnalysisITO.getTransactionId(),
				aBudgetAnalysisITO.getPromoteActionVersionSelectionType());

		validateBudgetAnalysisCalculationParameters(
				sessionUser,
				budgetAnalysisEO != null ? budgetAnalysisEO.getBudgetAnalysisType() : aBudgetAnalysisType,
				aBudgetAnalysisITO.getGroupingType(),
				aBudgetAnalysisITO.getKpiType(),
				planningYearEO,
				carModelSetEO,
				aBudgetAnalysisITO.getCarBrand(),
				validSince,
				validUntil,
				aBudgetAnalysisITO.getSourceMonetaryBasisType(),
				sourceBaselineBudgetEO,
				aBudgetAnalysisITO.getSourceDataSourceType(),
				aBudgetAnalysisITO.getSourcePenetrationPercentage(),
				sourceVolumeBasisVersionEO,
				aBudgetAnalysisITO.getTargetMonetaryBasisType(),
				targetBaselineBudgetEO,
				targetVolumeBasisVersionEO,
				aBudgetAnalysisITO.getTargetDataSourceType(),
				aBudgetAnalysisITO.getTargetPenetrationPercentage(),
				aBudgetAnalysisITO.getCarModelList(),
				aBudgetAnalysisITO.getCustomerCategoryList(),
				promoteActionTypeBudgetGroupList,
				promoteActionVersionList);

		BCiBudgetAnalysisDataOTO budgetAnalysisDataOTO = budgetAnalysisDataResolver.resolveBudgetAnalysisData(
				aBudgetAnalysisITO.getGroupingType(),
				aBudgetAnalysisITO.getKpiType(),
				carModelSetEO,
				aBudgetAnalysisITO.getCarBrand(),
				validSince,
				validUntil,
				aBudgetAnalysisITO.getSourceMonetaryBasisType(),
				sourceBaselineBudgetEO,
				aBudgetAnalysisITO.getSourceDataSourceType(),
				sourceVolumeBasisVersionEO,
				aBudgetAnalysisITO.getSourcePenetrationPercentage(),
				aBudgetAnalysisITO.getTargetMonetaryBasisType(),
				targetBaselineBudgetEO,
				targetVolumeBasisVersionEO,
				aBudgetAnalysisITO.getTargetDataSourceType(),
				aBudgetAnalysisITO.getTargetPenetrationPercentage(),
				promoteActionTypeBudgetGroupList,
				promoteActionVersionList,
				aBudgetAnalysisITO.getCarModelList(),
				aBudgetAnalysisITO.getCustomerCategoryList());

		return budgetAnalysisDataOTO;
	}


	/* Available data */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnBudgetAnalysisType> getAvailableBudgetAnalysisTypeList() {
		List<BCnBudgetAnalysisType> budgetAnalysisTypeList = List.of(
				BCnBudgetAnalysisType.MONETARY,
				BCnBudgetAnalysisType.PENETRATION,
				BCnBudgetAnalysisType.UPE);
		return budgetAnalysisTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, Integer>> getAvailablePlanningYearList() {
		List<BCiKeyValueOTO<BCcDataId, Integer>> availablePlanningYearList = planningTOResolver.getAvailablePlanningYearList();
		return availablePlanningYearList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiBudgetAnalysisMonetaryBasisTypeOTO> getAvailableBudgetAnalysisMonetaryBasisTypeList(
			BCnBudgetAnalysisType aBudgetAnalysisType,
			List<BCcDataId> aPromoteActionTypeBudgetGroupIdList) {

		List<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupList;
		if (aPromoteActionTypeBudgetGroupIdList != null && !aPromoteActionTypeBudgetGroupIdList.isEmpty()) {
			BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

			promoteActionTypeBudgetGroupList = promoteActionDAO.getPromoteActionTypeBudgetGroupList(aPromoteActionTypeBudgetGroupIdList);
		}
		else {
			promoteActionTypeBudgetGroupList = null;
		}

		List<BCnBudgetAnalysisMonetaryBasisType> budgetAnalysisMonetaryBasisTypeList = resolveAvailableBudgetAnalysisMonetaryBasisTypeList(
				aBudgetAnalysisType, promoteActionTypeBudgetGroupList);

		List<BCiBudgetAnalysisMonetaryBasisTypeOTO> list = budgetAnalysisMonetaryBasisTypeList.stream()
				.map(e -> budgetAnalysisTOHelper.fillBudgetAnalysisMonetaryBasisTypeOTO(
						new BCcgdBudgetAnalysisMonetaryBasisTypeOTO(),
						e,
						aBudgetAnalysisType,
						resolveBaselineBudgetFieldPermissionLevel(e),
						resolvePenetrationPercentageFieldPermissionLevel(e),
						resolveVolumeBasisVersionFieldPermissionLevel(e, aBudgetAnalysisType)))
				.collect(Collectors.toList());

		return list;
	}

	private List<BCnBudgetAnalysisMonetaryBasisType> resolveAvailableBudgetAnalysisMonetaryBasisTypeList(
			BCnBudgetAnalysisType aBudgetAnalysisType,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		boolean isBaselineBudgetPenetrationUnsupported;
		if (aPromoteActionTypeBudgetGroupList != null && !aPromoteActionTypeBudgetGroupList.isEmpty()) {
			isBaselineBudgetPenetrationUnsupported = aPromoteActionTypeBudgetGroupList.stream().anyMatch(aPromoteActionTypeBudgetGroupEO -> !aPromoteActionTypeBudgetGroupEO.isBaselineBudgetPenetrationSupported());
		}
		else {
			isBaselineBudgetPenetrationUnsupported = BCnBudgetAnalysisType.PENETRATION.equals(aBudgetAnalysisType);
		}

		List<BCnBudgetAnalysisMonetaryBasisType> budgetAnalysisMonetaryBasisTypeList = Stream.of(BCnBudgetAnalysisMonetaryBasisType.values())
				.filter(e ->
						(!BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE.equals(e) || BCnBudgetAnalysisType.PENETRATION.equals(
								aBudgetAnalysisType))
								&& (!isBaselineBudgetPenetrationUnsupported || !BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET.equals(e)))
				.collect(Collectors.toList());
		return budgetAnalysisMonetaryBasisTypeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableBaselineBudgetList(BCcDataId aPlanningYearId, BCnCarBrand aCarBrand) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		List<BCcBaselineBudgetEO> baselineBudgetList = budgetDAO.getBaselineBudgetList(aPlanningYearId, aCarBrand, null, null);
		List<BCiKeyValueOTO<BCcDataId, String>> resultList = baselineBudgetList.stream().map(e -> budgetAnalysisTOHelper.fillBudgetBaselineKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e))
				.sorted(Comparator.comparing(BCiKeyValueOTO::getText))
				.collect(Collectors.toList());

		return resultList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiBudgetAnalysisVolumeBasisVersionOTO> getAvailableVolumeBasisVersionList(BCcDataId aPlanningYearId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningYearEO planningYear = planningDAO.getPlanningYear(aPlanningYearId, LockMode.NONE);

		List<BCcVolumePlanningSheetEO> volumePlanningSheetList = planningDAO.getVolumePlanningSheetList(
				planningYear.getYear(),
				List.of(BCnPlanningInstrumentType.VOLUME_FORECAST, BCnPlanningInstrumentType.VOLUME_BUDGET),
				true,
				null,
				null,
				null,
				null,
				null);

		List<BCiBudgetAnalysisVolumeBasisVersionOTO> result = volumePlanningSheetList.stream()
				.sorted(Comparator.comparing(
						(BCcVolumePlanningSheetEO e) -> Optional.of(e.getLastVolumePlanningSheetDwhTransmission())
								.map(BCcVolumePlanningSheetDwhTransmissionEO::getDwhTransmissionDate).orElse(null),
						Comparator.nullsFirst(Comparator.naturalOrder())).reversed())
				.map(aVolumePlanningSheetEO -> resolveVolumeBasisVersion(aVolumePlanningSheetEO.getPlanningInstrumentVersion()))
				.collect(Collectors.toList());

		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnDataSourceType> getAvailableDataSourceTypeList(BCcDataId aVolumeBasisVersionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningInstrumentVersionEO volumeBasisVersionEO = planningDAO.getPlanningInstrumentVersion(
				aVolumeBasisVersionId,
				LockMode.NONE);

		List<BCnDataSourceType> dataSourceTypeList = volumeBasisVersionEO.getPlanningSheetCollection().stream()
				.filter(e -> !BCnPlanningSheetState.DRAFT.equals(e.getState()))
				.map(BCcPlanningSheetEO::getDataSourceType)
				.distinct()
				.sorted(Comparator.naturalOrder())
				.collect(Collectors.toList());

		return dataSourceTypeList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnCarBrand> getAvailableCarBrandList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiBudgetAnalysisSecurityCondition budgetAnalysisSecurityCondition = budgetSecurityResolver.resolveBudgetAnalysisSecurityCondition(
				sessionUser);

		return carTOResolver.getAvailableCarBrandList(budgetAnalysisSecurityCondition.getCarBrandCondition());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			BCcDataId aSourceVolumeBasisVersionId,
			BCnDataSourceType aSourceDataSourceType,
			BCcDataId aTargetVolumeBasisVersionId,
			BCnDataSourceType aTargetDataSourceType,
			BCcDataId aPlanningYearId,
			BCnCarBrand aCarBrand) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(aPlanningYearId, LockMode.NONE);
		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(planningYearEO);

		BCcPlanningInstrumentVersionEO sourceVolumeBasisVersionEO = aSourceVolumeBasisVersionId != null
				? planningDAO.getPlanningInstrumentVersion(aSourceVolumeBasisVersionId, LockMode.NONE)
				: null;
		BCcPlanningInstrumentVersionEO targetVolumeBasisVersionEO = aTargetVolumeBasisVersionId != null
				? planningDAO.getPlanningInstrumentVersion(aTargetVolumeBasisVersionId, LockMode.NONE)
				: null;

		BCcBudgetAnalysisEO budgetAnalysisEO = aBudgetAnalysisId != null ? budgetDAO.getBudgetAnalysis(aBudgetAnalysisId, LockMode.NONE) : null;
		List<BCcPromoteActionVersionEO> promoteActionVersionList = resolveSelectedPromoteActionVersionList(
				budgetAnalysisEO,
				aTransactionId,
				aSelectionType);

		List<BCiKeyValueOTO<BCcDataId, String>> carModelList = budgetAnalysisDataResolver.resolveSupportedCarModelList(
				carModelSetEO,
				aCarBrand,
				sourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				targetVolumeBasisVersionEO,
				aTargetDataSourceType,
				promoteActionVersionList,
				aCarModelEO -> budgetAnalysisTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aCarModelEO.getCarModelId(),
						aCarModelEO.getCarModelName()));

		return carModelList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCarModelSelectableTreeItemOTO> getAvailableCarModelList2(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			BCcDataId aSourceVolumeBasisVersionId,
			BCnDataSourceType aSourceDataSourceType,
			BCcDataId aTargetVolumeBasisVersionId,
			BCnDataSourceType aTargetDataSourceType,
			BCcDataId aPlanningYearId,
			BCnCarBrand aCarBrand) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(aPlanningYearId, LockMode.NONE);
		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(planningYearEO);

		BCcPlanningInstrumentVersionEO sourceVolumeBasisVersionEO = aSourceVolumeBasisVersionId != null
				? planningDAO.getPlanningInstrumentVersion(aSourceVolumeBasisVersionId, LockMode.NONE)
				: null;
		BCcPlanningInstrumentVersionEO targetVolumeBasisVersionEO = aTargetVolumeBasisVersionId != null
				? planningDAO.getPlanningInstrumentVersion(aTargetVolumeBasisVersionId, LockMode.NONE)
				: null;

		BCcBudgetAnalysisEO budgetAnalysisEO = aBudgetAnalysisId != null ? budgetDAO.getBudgetAnalysis(aBudgetAnalysisId, LockMode.NONE) : null;
		List<BCcPromoteActionVersionEO> promoteActionVersionList = resolveSelectedPromoteActionVersionList(
				budgetAnalysisEO,
				aTransactionId,
				aSelectionType);

		List<BCiCarModelSelectableTreeItemOTO> carModelList = budgetAnalysisDataResolver.resolveSupportedCarModelList(
				carModelSetEO,
				aCarBrand,
				sourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				targetVolumeBasisVersionEO,
				aTargetDataSourceType,
				promoteActionVersionList,
				aCarModelEO -> carTOHelper.fillCarModelSelectableTreeItemOTO(
						new BCcgdCarModelSelectableTreeItemOTO(),
						aCarModelEO.getCarModelId(),
						aCarModelEO.getCarModelName(),
						true,
						true,
						Collections.emptyList()));

		BCiCarModelSelectableTreeItemOTO rootCarModelItemOTO = carTOHelper.fillCarModelSelectableTreeItemOTO(
				new BCcgdCarModelSelectableTreeItemOTO(),
				null,
				BCsLocalizator.getText(BCrgSDBPBundle.FACADE_CAR_ROOTCARMODEL),
				true,
				false,
				carModelList);

		return List.of(rootCarModelItemOTO);
	}

	private BCcCarModelSetEO resolveCarModelSet(BCcPlanningYearEO aPlanningYearEO) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		final BCiCarModelSetResolver carModelSetResolver = getApplicationContext().getBean(BCiCarModelSetResolver.class);

		BCcDataId carModelSetId = carModelSetResolver.resolveCarModelSetId(
				aPlanningYearEO.getYear(),
				BCnPlanningInstrumentType.VOLUME_FORECAST,
				null);

		BCcCarModelSetEO carModelSetEO = carModelSetId != null ? carDAO.getCarModelSet(carModelSetId, LockMode.NONE) : null;

		return carModelSetEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerCategorySelectableTreeItemOTO> getAvailableCustomerCategoryList(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			BCcDataId aSourceVolumeBasisVersionId,
			BCnDataSourceType aSourceDataSourceType,
			BCcDataId aTargetVolumeBasisVersionId,
			BCnDataSourceType aTargetDataSourceType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcBudgetAnalysisEO budgetAnalysisEO = aBudgetAnalysisId != null ? budgetDAO.getBudgetAnalysis(aBudgetAnalysisId, LockMode.NONE) : null;
		BCcPlanningInstrumentVersionEO sourceVolumeBasisVersionEO = aSourceVolumeBasisVersionId != null
				? planningDAO.getPlanningInstrumentVersion(aSourceVolumeBasisVersionId, LockMode.NONE)
				: null;
		BCcPlanningInstrumentVersionEO targetVolumeBasisVersionEO = aTargetVolumeBasisVersionId != null
				? planningDAO.getPlanningInstrumentVersion(aTargetVolumeBasisVersionId, LockMode.NONE)
				: null;

		List<BCcPromoteActionVersionEO> promoteActionVersionList = resolveSelectedPromoteActionVersionList(
				budgetAnalysisEO,
				aTransactionId,
				aSelectionType);
		BCiBudgetAnalysisDataResolver.BCiBudgetAnalysisCustomerCategoryData budgetAnalysisCustomerCategoryData = budgetAnalysisDataResolver.resolveSupportedCustomerCategoryData(
				sourceVolumeBasisVersionEO,
				aSourceDataSourceType,
				targetVolumeBasisVersionEO,
				aTargetDataSourceType,
				promoteActionVersionList);

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = budgetAnalysisCustomerCategoryData.getCustomerCategoryStructure();
		List<BCiCustomerCategoryInfo> customerCategoryInfoList = budgetAnalysisCustomerCategoryData.getCustomerCategoryList();

		Set<BCcDataId> customerCategoryIdSet = customerCategoryInfoList.stream()
				.map(BCiCustomerCategoryInfo::getCustomerCategoryId)
				.collect(Collectors.toSet());

		List<BCiCustomerCategorySelectableTreeItemOTO> customerCategoryItemList = customerCategoryTOResolver.getAvailableCustomerCategoryTree(
				customerCategoryStructureEO,
				customerCategoryIdSet,
				true,
				true,
				false, null);

		return customerCategoryItemList;
	}

	private List<BCcPromoteActionVersionEO> resolveSelectedPromoteActionVersionList(
			BCcBudgetAnalysisEO aBudgetAnalysisEO,
			BCcDataId aTransactionId,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType) {

		if (aBudgetAnalysisEO == null && aTransactionId == null) {
			throw new IllegalArgumentException("Both analyses and transaction is null!");
		}

		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
		List<BCcPromoteActionVersionEO> promoteActionVersionList;
		if (aTransactionId == null) {
			promoteActionVersionList = aBudgetAnalysisEO.getBudgetAnalysisPromoteActionCollection().stream()
					.filter(BCcBudgetAnalysisPromoteActionEO::isSelected)
					.map(e -> resolvePromoteActionVersion(
							aSelectionType,
							e.getPromoteAction(),
							e.getPreferredPromoteActionVersion(), true))
					.collect(Collectors.toList());
		}
		else {
			List<BCcBudgetAnalysisPromoteActionTransactionEO> budgetAnalysisPromoteActionTransactionList = budgetDAO.getBudgetAnalysisPromoteActionTransactionList(
					aTransactionId);

			promoteActionVersionList = budgetAnalysisPromoteActionTransactionList.stream()
					.filter(BCcBudgetAnalysisPromoteActionTransactionEO::isSelected)
					.map(transaction -> {
						BCcPromoteActionEO promoteActionEO = resolvePromoteAction(transaction);
						return resolvePromoteActionVersion(
								aSelectionType,
								promoteActionEO,
								transaction.getPreferredPromoteActionVersion(),
								true);
					}).collect(Collectors.toList());
		}

		return promoteActionVersionList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoteActionVersionList(
			BCcDataId aPromoteActionId,
			Date aValidSince,
			Date aValidUntil) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);

		List<BCiKeyValueOTO<BCcDataId, String>> promoteActionVersionList = promoteActionEO.getPromoteActionVersionCollection().stream()
				.filter(e -> !e.getValidSince().after(aValidUntil) && !e.getValidUntil().before(aValidSince))
				.map(e -> budgetAnalysisTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getPromoteActionVersionId(),
						e.getVersionNumber().toString()))
				.collect(Collectors.toList());

		return promoteActionVersionList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiBudgetAnalysisGroupingTypeOTO> getAvailableBudgetAnalysisGroupingTypeList() {

		List<BCiBudgetAnalysisGroupingTypeOTO> list = new ArrayList<>();
		for (BCnBudgetAnalysisGroupingType groupingType : BCnBudgetAnalysisGroupingType.values()) {
			list.add(resolveGroupingType(groupingType));
		}
		return list;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnBudgetAnalysisKpiType> getAvailableBudgetAnalysisKpiTypeList(BCnBudgetAnalysisType aBudgetAnalysisType) {
		List<BCnBudgetAnalysisKpiType> budgetAnalysisKpiTypeList = resolveAvailableBudgetAnalysisKpiTypeList(aBudgetAnalysisType);
		return budgetAnalysisKpiTypeList;
	}

	private List<BCnBudgetAnalysisKpiType> resolveAvailableBudgetAnalysisKpiTypeList(BCnBudgetAnalysisType aBudgetAnalysisType) {

		Stream<BCnBudgetAnalysisKpiType> stream;
		if (BCnBudgetAnalysisType.MONETARY.equals(aBudgetAnalysisType)) {
			stream = Stream.of(
					BCnBudgetAnalysisKpiType.TOTAL_AMOUNT,
					BCnBudgetAnalysisKpiType.AVERAGE_AMOUNT,
					BCnBudgetAnalysisKpiType.CAR_COUNT);
		}
		else if (BCnBudgetAnalysisType.UPE.equals(aBudgetAnalysisType)) {
			stream = Stream.of(BCnBudgetAnalysisKpiType.UPE);
		}
		else if (BCnBudgetAnalysisType.PENETRATION.equals(aBudgetAnalysisType)) {
			stream = Stream.of(BCnBudgetAnalysisKpiType.PENETRATION_PERCENTAGE, BCnBudgetAnalysisKpiType.PENETRATION_CAR_COUNT);
		}
		else {
			throw new IllegalArgumentException("Unsupported analysis type [" + aBudgetAnalysisType + "]!");
		}

		return stream.collect(Collectors.toList());
	}

	private Date normalizeValidSince(BCiSessionUser aSessionUser, Date aValidSince) {
		return normalizeValidSince(aSessionUser, aValidSince, true);

	}

	private Date normalizeValidUntil(BCiSessionUser aSessionUser, Date aValidUntil) {
		return normalizeValidUntil(aSessionUser, aValidUntil, true);
	}

}
