package com.bcpraha.prj.sdbp.bl.facade.budget;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBaselineBudgetGridViewType;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.to.budget.baseline.BCiBaselineBudgetItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdbp.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdbp.bl.core.budget.BCiBudgetSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.BCcBaselineBudgetTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.BCiBaselineBudgetTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.report.BCiBaselineBudgetPlanTemplateReportService;
import com.bcpraha.prj.sdbp.bl.facade.car.BCiCarTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.sdbp.bl.facade.planning.BCiPlanningTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiChangedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiCopiedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiNewBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetItemEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetFacade}
 * </p>
 * <p>
 * Description: Baseline budget facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2021 17:50
 */
@Service
public class BCcBaselineBudgetFacade extends BCcCommonFacade implements BCiBaselineBudgetFacade {

	private static final String BASELINE_BUDGET_ID_PARAM_NAME = "aBaselineBudgetId";

	@Autowired
	private BCcBaselineBudgetTOHelper baselineBudgetTOHelper;

	@Autowired
	private BCiBaselineBudgetTOResolver baselineBudgetTOResolver;

	@Autowired
	private BCiBudgetSecurityResolver budgetSecurityResolver;

	@Autowired
	private BCiBaselineBudgetPlanTemplateReportService baselineBudgetPlanTemplateReportService;

	@Autowired
	private BCiPlanningTOResolver planningTOResolver;

	@Autowired
	private BCiCarTOResolver carTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.VIEW_BASELINE_BUDGET_LIST, paramName = BASELINE_BUDGET_ID_PARAM_NAME)
	public BCiBaselineBudgetBrowseViewOTO getBaselineBudgetBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();

		List<BCiBaselineBudgetItemOTO> baselineBudgetItemList = budgetDAO.getBaselineBudgetItemList(aDataFilter);
		Long count = budgetDAO.getBaselineBudgetItemCount(aDataFilter);

		BCnPermissionLevel baselineBudgetCreationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetCreationPermissionLevel(
				sessionUser);

		BCnPermissionLevel baselineBudgetListExportPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetListExportPermissionLevel(
				sessionUser);

		BCiBaselineBudgetBrowseViewOTO baselineBudgetBrowseViewOTO = baselineBudgetTOHelper.fillBaselineBudgetBrowseViewOTO(
				new BCcgdBaselineBudgetBrowseViewOTO(),
				baselineBudgetItemList,
				count,
				baselineBudgetCreationPermissionLevel,
				baselineBudgetListExportPermissionLevel);

		return baselineBudgetBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.VIEW_BASELINE_BUDGET_LIST)
	public BCiGridConfigurationOTO modifyBaselineBudgetGridConfiguration(
			BCnBaselineBudgetGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.EXPORT_BASELINE_BUDGET_LIST)
	public String getBaselineBudgetBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = this.getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				createBaselineBudgetBrowseExport(aFilter, aProcessTask));

		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.EXPORT_BASELINE_BUDGET_LIST)
	public BCcDataId getBaselineBudgetBrowseExport(BCiExportDataFilterITO<?> aFilter) {

		return createBaselineBudgetBrowseExport(aFilter, null);
	}

	private BCcDataId createBaselineBudgetBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) budgetDAO::getBaselineBudgetItemList);

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.VIEW_BASELINE_BUDGET_OVERVIEW)
	public BCiBaselineBudgetOverviewOTO getBaselineBudgetOverview() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		Integer totalCount = budgetDAO.getBaselineBudgetCount();
		Integer fixedMarketingBudgetCount = 0;
		Integer variableMarketingBudgetCount = budgetDAO.getBaselineBudgetCount();

		BCnPermissionLevel viewBaselineBudgetListPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetListViewingPermissionLevel(
				sessionUser);

		BCiBaselineBudgetOverviewOTO baselineBudgetOverviewOTO = baselineBudgetTOHelper.fillBaselineBudgetOverviewOTO(
				new BCcgdBaselineBudgetOverviewOTO(),
				totalCount,
				fixedMarketingBudgetCount,
				variableMarketingBudgetCount,
				viewBaselineBudgetListPermissionLevel);

		return baselineBudgetOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.VIEW_BASELINE_BUDGET, paramName = BASELINE_BUDGET_ID_PARAM_NAME)
	public BCiBaselineBudgetDetailOTO getBaselineBudgetDetail(BCcDataId aBaselineBudgetId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcBaselineBudgetEO baselineBudgetEO = budgetDAO.getBaselineBudget(aBaselineBudgetId, LockMode.NONE);

		BCiBaselineBudgetPlanDataOTO baselineBudgetPlanDataOTO = baselineBudgetTOResolver.resolveBaselineBudgetPlanData(
				baselineBudgetEO.getPlanningYear(),
				baselineBudgetEO.getCustomerCategoryStructure(),
				baselineBudgetEO.getCarModelSet(),
				baselineBudgetEO.getCarBrand(),
				baselineBudgetEO);

		BCnPermissionLevel baselineBudgetVersionCreationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetVersionCreationPermissionLevel(
				sessionUser,
				aBaselineBudgetId);
		BCnPermissionLevel baselineBudgetVersionCopyingPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetVersionCopyingPermissionLevel(
				sessionUser,
				aBaselineBudgetId);
		BCnPermissionLevel baselineBudgetModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetModificationPermissionLevel(
				sessionUser,
				aBaselineBudgetId);
		BCnPermissionLevel baselineBudgetDeletionPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetDeletionPermissionLevel(
				sessionUser,
				aBaselineBudgetId);
		BCnPermissionLevel baselineBudgetPlanTemplateGenerationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetPlanTemplateGenerationPermissionLevel(
				sessionUser,
				aBaselineBudgetId);
		BCnPermissionLevel baselineBudgetPlanningYearModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetPlanningYearModificationPermissionLevel(
				sessionUser,
				aBaselineBudgetId,
				null);
		BCnPermissionLevel baselineBudgetCarBrandModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetCarBrandModificationPermissionLevel(
				sessionUser,
				aBaselineBudgetId,
				null);
		BCnPermissionLevel baselineBudgetNameModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetNameModificationPermissionLevel(
				sessionUser,
				aBaselineBudgetId,
				null);
		BCnPermissionLevel baselineBudgetDescriptionModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetDescriptionModificationPermissionLevel(
				sessionUser,
				aBaselineBudgetId,
				null);
		BCnPermissionLevel baselineBudgetPlanDocumentModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetPlanDocumentModificationPermissionLevel(
				sessionUser,
				aBaselineBudgetId,
				null);

		BCiBaselineBudgetDetailOTO baselineBudgetDetailOTO = baselineBudgetTOHelper.fillBaselineBudgetDetailOTO(
				new BCcgdBaselineBudgetDetailOTO(),
				baselineBudgetEO,
				baselineBudgetPlanDataOTO,
				baselineBudgetVersionCreationPermissionLevel,
				baselineBudgetVersionCopyingPermissionLevel,
				baselineBudgetModificationPermissionLevel,
				baselineBudgetDeletionPermissionLevel,
				baselineBudgetPlanTemplateGenerationPermissionLevel,
				baselineBudgetPlanningYearModificationPermissionLevel,
				baselineBudgetCarBrandModificationPermissionLevel,
				baselineBudgetNameModificationPermissionLevel,
				baselineBudgetDescriptionModificationPermissionLevel,
				baselineBudgetPlanDocumentModificationPermissionLevel);

		return baselineBudgetDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiBaselineBudgetDetailOTO getBaselineBudgetDetailForNew(BCcDataId aSourceBaselineBudgetId, boolean aIsCopy) {

		BCiSessionUser sessionUser = getSessionUser();

		if (aSourceBaselineBudgetId == null) {
			BCnPermissionLevel baselineBudgetCreationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetCreationPermissionLevel(
					sessionUser);

			if (!BCnPermissionLevel.ENABLED.equals(baselineBudgetCreationPermissionLevel)) {
				throw new AccessDeniedException("User can not create a new baseline budget!");
			}
		}
		else {
			if (aIsCopy) {
				BCnPermissionLevel baselineBudgetCopyingPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetVersionCopyingPermissionLevel(
						sessionUser,
						aSourceBaselineBudgetId);

				if (!BCnPermissionLevel.ENABLED.equals(baselineBudgetCopyingPermissionLevel)) {
					throw new AccessDeniedException("User can not create a copy of this baseline budget!");
				}
			}
			else {
				BCnPermissionLevel baselineBudgetVersionCreationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetVersionCreationPermissionLevel(
						sessionUser,
						aSourceBaselineBudgetId);

				if (!BCnPermissionLevel.ENABLED.equals(baselineBudgetVersionCreationPermissionLevel)) {
					throw new AccessDeniedException("User can not create a new version of this baseline budget!");
				}
			}
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCnPermissionLevel baselineBudgetVersionCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel baselineBudgetVersionCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel baselineBudgetModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel baselineBudgetDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel baselineBudgetPlanTemplateGenerationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel baselineBudgetPlanningYearModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetPlanningYearModificationPermissionLevel(
				sessionUser,
				null,
				aSourceBaselineBudgetId);
		BCnPermissionLevel baselineBudgetCarBrandModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetCarBrandModificationPermissionLevel(
				sessionUser,
				null,
				aSourceBaselineBudgetId);
		BCnPermissionLevel baselineBudgetNameModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetNameModificationPermissionLevel(
				sessionUser,
				null,
				aSourceBaselineBudgetId);
		BCnPermissionLevel baselineBudgetDescriptionModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetDescriptionModificationPermissionLevel(
				sessionUser,
				null,
				aSourceBaselineBudgetId);
		BCnPermissionLevel baselineBudgetPlanDocumentModificationPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetPlanDocumentModificationPermissionLevel(
				sessionUser,
				null,
				aSourceBaselineBudgetId);

		BCcBaselineBudgetEO sourceBaselineBudgetEO;
		int versionNumber;
		BCcDocumentEO baselineBudgetPlanDocumentEO;
		BCiBaselineBudgetPlanDataOTO baselineBudgetPlanDataOTO;
		if (aSourceBaselineBudgetId != null) {
			sourceBaselineBudgetEO = budgetDAO.getBaselineBudget(aSourceBaselineBudgetId, LockMode.NONE);

			versionNumber = resolveNextBaselineBudgetVersion(
					sourceBaselineBudgetEO.getPlanningYear(),
					sourceBaselineBudgetEO.getCarBrand(),
					sourceBaselineBudgetEO.getBaselineBudgetName());

			baselineBudgetPlanDataOTO = baselineBudgetTOResolver.resolveBaselineBudgetPlanData(
					sourceBaselineBudgetEO.getPlanningYear(),
					sourceBaselineBudgetEO.getCustomerCategoryStructure(),
					sourceBaselineBudgetEO.getCarModelSet(),
					sourceBaselineBudgetEO.getCarBrand(),
					aIsCopy ? sourceBaselineBudgetEO : null);

			baselineBudgetPlanDocumentEO = aIsCopy ? sourceBaselineBudgetEO.getDocument() : null;
		}
		else {
			sourceBaselineBudgetEO = null;
			baselineBudgetPlanDocumentEO = null;
			baselineBudgetPlanDataOTO = null;
			versionNumber = 1;
		}

		BCiBaselineBudgetDetailOTO baselineBudgetDetailOTO = baselineBudgetTOHelper.fillBaselineBudgetDetailOTOForNewBaselineBudget(
				new BCcgdBaselineBudgetDetailOTO(),
				sourceBaselineBudgetEO,
				versionNumber,
				baselineBudgetPlanDocumentEO,
				baselineBudgetPlanDataOTO,
				baselineBudgetVersionCreationPermissionLevel,
				baselineBudgetVersionCopyingPermissionLevel,
				baselineBudgetModificationPermissionLevel,
				baselineBudgetDeletionPermissionLevel,
				baselineBudgetPlanTemplateGenerationPermissionLevel,
				baselineBudgetPlanningYearModificationPermissionLevel,
				baselineBudgetCarBrandModificationPermissionLevel,
				baselineBudgetNameModificationPermissionLevel,
				baselineBudgetDescriptionModificationPermissionLevel,
				baselineBudgetPlanDocumentModificationPermissionLevel);

		return baselineBudgetDetailOTO;
	}

	private int resolveNextBaselineBudgetVersion(BCcPlanningYearEO aPlanningYearEO, BCnCarBrand aCarBrand, String aName) {
		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();
		BCcBaselineBudgetEO latestBaselineBudget = budgetDAO.findLatestBaselineBudget(aPlanningYearEO.getPlanningYearId(), aCarBrand, aName);
		return latestBaselineBudget == null ? 1 : latestBaselineBudget.getVersionNumber() + 1;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.CREATE_BASELINE_BUDGET)
	public BCcDataId createBaselineBudget(BCiNewBaselineBudgetITO aNewBaselineBudgetITO) {

		BCcDataId newBaselineBudgetId = createBaselineBudgetData(getSessionUser(), aNewBaselineBudgetITO, null);
		return newBaselineBudgetId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.COPY_BASELINE_BUDGET, paramName = "aCopiedBaselineBudgetITO.sourceBaselineBudgetId")
	public BCcDataId copyBaselineBudget(BCiCopiedBaselineBudgetITO aCopiedBaselineBudgetITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcBaselineBudgetEO sourceBaselineBudgetEO = budgetDAO.getBaselineBudget(
				aCopiedBaselineBudgetITO.getSourceBaselineBudgetId(),
				LockMode.NONE);

		BCcDataId newBaselineBudgetId = createBaselineBudgetData(sessionUser, aCopiedBaselineBudgetITO, sourceBaselineBudgetEO);

		return newBaselineBudgetId;
	}

	private BCcDataId createBaselineBudgetData(
			BCiSessionUser aSessionUser,
			BCiBaselineBudgetITO aBaselineBudgetITO,
			BCcBaselineBudgetEO aSourceBaselineBudgetEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId planningYearId = aBaselineBudgetITO.getPlanningYearId();
		BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(planningYearId, LockMode.NONE);

		BCcBaselineBudgetEO baselineBudgetEO = new BCcBaselineBudgetEO();
		int versionNumber;
		if (aSourceBaselineBudgetEO != null) {
			versionNumber = resolveNextBaselineBudgetVersion(
					planningYearEO,
					aBaselineBudgetITO.getCarBrand(),
					aBaselineBudgetITO.getBaselineBudgetName());

			copySourceBaselineBudgetData(baselineBudgetEO, aSourceBaselineBudgetEO);

			BCcDataId baselineBudgetPlanDocumentId = aBaselineBudgetITO.getBaselineBudgetPlanDocumentId();
			if (baselineBudgetPlanDocumentId != null) {
				baselineBudgetEO.setDocument(aSourceBaselineBudgetEO.getDocument());
			}
		}
		else {
			versionNumber = 1;

			BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getActiveCustomerCategoryStructure();
			BCcCarModelSetEO carModelSetEO = resolveDefaultCarModelSet(planningYearEO);

			baselineBudgetEO.setCustomerCategoryStructure(customerCategoryStructureEO);
			baselineBudgetEO.setCarModelSet(carModelSetEO);
		}
		baselineBudgetEO.setVersionNumber(versionNumber);

		updateBaselineBudgetData(
				aSessionUser,
				aBaselineBudgetITO,
				baselineBudgetEO,
				aSourceBaselineBudgetEO != null ? aSourceBaselineBudgetEO.getBaselineBudgetId() : null);
		getEventLoggingScheduler().scheduleBaselineBudgetCreationLogEvent(baselineBudgetEO);
		return baselineBudgetEO.getBaselineBudgetId();
	}

	private void copySourceBaselineBudgetData(BCcBaselineBudgetEO aTargetBaselineBudgetEO, BCcBaselineBudgetEO aSourceBaselineBudgetEO) {
		aTargetBaselineBudgetEO.setPlanningYear(aSourceBaselineBudgetEO.getPlanningYear());
		aTargetBaselineBudgetEO.setCustomerCategoryStructure(aSourceBaselineBudgetEO.getCustomerCategoryStructure());
		aTargetBaselineBudgetEO.setCarModelSet(aSourceBaselineBudgetEO.getCarModelSet());
		aTargetBaselineBudgetEO.setCarBrand(aSourceBaselineBudgetEO.getCarBrand());
		aTargetBaselineBudgetEO.setBaselineBudgetName(aSourceBaselineBudgetEO.getBaselineBudgetName());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.MODIFY_BASELINE_BUDGET, paramName = "aChangedBaselineBudgetITO.baselineBudgetId")
	public void modifyBaselineBudget(BCiChangedBaselineBudgetITO aChangedBaselineBudgetITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCcBaselineBudgetEO baselineBudgetEO = budgetDAO.getBaselineBudget(aChangedBaselineBudgetITO.getBaselineBudgetId(), LockMode.NONE);

		boolean changed = updateBaselineBudgetData(sessionUser, aChangedBaselineBudgetITO, baselineBudgetEO, null);
		if (changed) {
			getEventLoggingScheduler().scheduleBaselineBudgetModificationLogEvent(baselineBudgetEO);
		}
	}

	private boolean updateBaselineBudgetData(
			BCiSessionUser aSessionUser,
			BCiBaselineBudgetITO aBaselineBudgetITO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BCcDataId aSourceBaselineBudgetId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcDataId planningYearId = aBaselineBudgetITO.getPlanningYearId();
		BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(planningYearId, LockMode.NONE);

		BCiGeneralCarBrandSecurityCondition baselineBudgetSecurityCondition = budgetSecurityResolver.resolveBaselineBudgetSecurityCondition(
				aSessionUser,
				true);

		BCsFacadeValidationUtils.validateCarBrandContext(
				baselineBudgetSecurityCondition.getCarBrandCondition(),
				aBaselineBudgetITO.getCarBrand());

		validateBaselineBudgetVersion(
				aBaselineBudgetEO,
				planningYearEO,
				aBaselineBudgetITO.getBaselineBudgetName(),
				aBaselineBudgetITO.getCarBrand());

		BCcPlanningYearEO originalPlanningYearEO = aBaselineBudgetEO.getPlanningYear() != null ? aBaselineBudgetEO.getPlanningYear() : null;
		boolean planningYearChanged = validateAndUpdateValue(
				planningYearEO,
				originalPlanningYearEO,
				!BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.PLANNING_YEAR_ID_NULLABLE,
				() -> budgetSecurityResolver.resolveBaselineBudgetPlanningYearModificationPermissionLevel(
						aSessionUser,
						aBaselineBudgetEO.getBaselineBudgetId(),
						aSourceBaselineBudgetId),
				BCcgFacadeTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_DETAIL_OTO.PLANNING_YEAR,
				aBaselineBudgetEO::setPlanningYear,
				false);

		boolean changed = validateAndUpdateValue(
				aBaselineBudgetITO.getCarBrand(),
				aBaselineBudgetEO.getCarBrand(),
				!BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_BRAND_NULLABLE,
				() -> budgetSecurityResolver.resolveBaselineBudgetCarBrandModificationPermissionLevel(
						aSessionUser,
						aBaselineBudgetEO.getBaselineBudgetId(),
						aSourceBaselineBudgetId),
				BCcgFacadeTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_DETAIL_OTO.CAR_BRAND,
				aBaselineBudgetEO::setCarBrand,
				planningYearChanged);

		changed = validateAndUpdateValue(
				aBaselineBudgetITO.getBaselineBudgetName(),
				aBaselineBudgetEO.getBaselineBudgetName(),
				!BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_NULLABLE,
				() -> budgetSecurityResolver.resolveBaselineBudgetNameModificationPermissionLevel(
						aSessionUser,
						aBaselineBudgetEO.getBaselineBudgetId(),
						aSourceBaselineBudgetId),
				BCcgFacadeTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_DETAIL_OTO.BASELINE_BUDGET_NAME,
				aBaselineBudgetEO::setBaselineBudgetName,
				changed);

		changed = validateAndUpdateValue(
				aBaselineBudgetITO.getDescription(),
				aBaselineBudgetEO.getDescription(),
				!BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_NULLABLE,
				() -> budgetSecurityResolver.resolveBaselineBudgetDescriptionModificationPermissionLevel(
						aSessionUser,
						aBaselineBudgetEO.getBaselineBudgetId(),
						aSourceBaselineBudgetId),
				BCcgFacadeTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_DETAIL_OTO.DESCRIPTION,
				aBaselineBudgetEO::setDescription,
				changed);

		BCcDocumentEO documentEO = aBaselineBudgetITO.getBaselineBudgetPlanDocumentId() == null
				? null
				: resourceDAO.getDocument(aBaselineBudgetITO.getBaselineBudgetPlanDocumentId());
		boolean documentChanged = validateAndUpdateValue(
				documentEO,
				aBaselineBudgetEO.getDocument(),
				!BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.DOCUMENT_ID_NULLABLE,
				() -> budgetSecurityResolver.resolveBaselineBudgetPlanDocumentModificationPermissionLevel(
						aSessionUser,
						aBaselineBudgetEO.getBaselineBudgetId(),
						aSourceBaselineBudgetId),
				BCcgFacadeTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_DETAIL_OTO.BASELINE_BUDGET_PLAN_DOCUMENT,
				aBaselineBudgetEO::setDocument,
				false);
		if (documentChanged) {
			changed = true;
		}

		if (planningYearChanged) {
			BCcCarModelSetEO carModelSetEO = resolveDefaultCarModelSet(planningYearEO);

			if (!BCsObjectUtils.objectsEqual(aBaselineBudgetEO.getCarModelSet(), carModelSetEO)) {
				/* changing planning year might change the car model set which might make some of the baselineBudgetItems redundant or missing */
				aBaselineBudgetEO.setCarModelSet(carModelSetEO);

				List<BCcCarModelEO> carModelList = carDAO.getCarModelList(carModelSetEO.getCarModelSetId(), true, null);

				List<BCcBaselineBudgetItemEO> toDeleteList = aBaselineBudgetEO.getBaselineBudgetItemCollection().stream()
						.filter(bbi -> !carModelList.contains(bbi.getValueLevel().getCarModel()))
						.collect(Collectors.toList());
				if (!toDeleteList.isEmpty()) {
					for (BCcBaselineBudgetItemEO baselineBudgetItemEOToDelete : toDeleteList) {
						budgetDAO.deleteBaselineBudgetItem(baselineBudgetItemEOToDelete);
					}
					budgetDAO.flush();
				}
			}
		}

		if (changed || aBaselineBudgetEO.getBaselineBudgetId() == null) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			aBaselineBudgetEO.setChangedBy(userEO);
			aBaselineBudgetEO.setChangedAt(currentDate);

			if (aBaselineBudgetEO.getBaselineBudgetId() == null) {
				aBaselineBudgetEO.setCreatedBy(userEO);
				aBaselineBudgetEO.setCreatedAt(currentDate);

				budgetDAO.insertBaselineBudget(aBaselineBudgetEO);

				if (aBaselineBudgetEO.getDocument() != null) {
					documentChanged = true;
				}
			}
		}

		if (documentChanged) {
			baselineBudgetTOResolver.updateBaselineBudgetPlanData(aBaselineBudgetEO);
		}
		return changed;
	}

	private void validateBaselineBudgetVersion(
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BCcPlanningYearEO aPlanningYearEO,
			String aBaselineBudgetName,
			BCnCarBrand aCarBrand) {

		BCsFacadeValidationUtils.validateDuplicity(
				aBaselineBudgetEO,
				aBaselineBudgetName,
				(aValue) -> getDaoManager().getBudgetDAO().getBaselineBudgetList(
						aPlanningYearEO.getPlanningYearId(),
						aCarBrand,
						aBaselineBudgetEO.getVersionNumber(),
						aBaselineBudgetName),
				BCrgSDBPBundle.FACADE_BASELINEBUDGET_DUPLICATEDVERSION,
				BCcgFacadeTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_DETAIL_OTO.VERSION_NUMBER);

	}

	private BCcCarModelSetEO resolveDefaultCarModelSet(BCcPlanningYearEO aPlanningYearEO) {
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCiCarModelSetResolver carModelSetResolver = getApplicationContext().getBean(BCiCarModelSetResolver.class);

		BCcDataId carModelSetId = carModelSetResolver.resolveCarModelSetId(
				aPlanningYearEO.getYear(),
				BCnPlanningInstrumentType.VOLUME_FORECAST,
				null);
		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(carModelSetId, LockMode.NONE);

		return carModelSetEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.DELETE_BASELINE_BUDGET, paramName = BASELINE_BUDGET_ID_PARAM_NAME)
	public void deleteBaselineBudget(BCcDataId aBaselineBudgetId, Long aChangeTimestamp) {
		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		BCcBaselineBudgetEO baselineBudgetEO = budgetDAO.getBaselineBudget(
				aBaselineBudgetId,
				LockMode.PESSIMISTIC_WRITE);

		baselineBudgetEO.setChangeTimestamp(aChangeTimestamp);

		budgetDAO.deleteBaselineBudget(baselineBudgetEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.GENERATE_BASELINE_BUDGET_PLAN_TEMPLATE, paramName = BASELINE_BUDGET_ID_PARAM_NAME)
	public BCcDataId getBaselineBudgetPlanTemplate(BCcDataId aBaselineBudgetId) {

		return createBaselineBudgetPlanTemplate(aBaselineBudgetId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.BUDGET_SECURITY_ACTION.GENERATE_BASELINE_BUDGET_PLAN_TEMPLATE, paramName = BASELINE_BUDGET_ID_PARAM_NAME)
	public String getBaselineBudgetPlanTemplateAsyncProcess(BCcDataId aBaselineBudgetId) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createBaselineBudgetPlanTemplate(
				aBaselineBudgetId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createBaselineBudgetPlanTemplate(
			BCcDataId aBaselineBudgetId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				baselineBudgetPlanTemplateReportService,
				aProcessTask,
				() -> baselineBudgetTOResolver.resolveBaselineBudgetPlanTemplateReportData(aBaselineBudgetId));
		return docId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, Integer>> getAvailablePlanningYearList() {
		List<BCiKeyValueOTO<BCcDataId, Integer>> availablePlanningYearList = planningTOResolver.getAvailablePlanningYearList();
		return availablePlanningYearList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnCarBrand> getAvailableCarBrandList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralCarBrandSecurityCondition baselineBudgetSecurityCondition = budgetSecurityResolver.resolveBaselineBudgetSecurityCondition(
				sessionUser,
				false);

		return carTOResolver.getAvailableCarBrandList(baselineBudgetSecurityCondition.getCarBrandCondition());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<Integer> getAvailableFilterPlanningYearList() {
		List<Integer> availableFilterPlanningYearList = planningTOResolver.getAvailableFilterPlanningYearList();
		return availableFilterPlanningYearList;
	}

}
