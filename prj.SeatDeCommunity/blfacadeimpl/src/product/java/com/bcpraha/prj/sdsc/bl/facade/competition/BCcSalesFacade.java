package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnCompetitionSaleRegistrationGridViewType;
import com.bcpraha.prj.sdsc.bl.common.to.competition.sales.BCiCompetitionSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiCompetitionSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.competition.sales.BCcCompetitionSalesTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.competition.sales.BCiCompetitionSalesTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.competition.sales.report.BCiInvalidSaleRegistrationReportService;
import com.bcpraha.prj.sdsc.bl.facade.sales.BCiSalesTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCcgdCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.BCcgdCompetitionSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.BCiCompetitionSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSalesRatingOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;

/**
 * <p>
 * Title: {@link BCcSalesFacade}
 * </p>
 * <p>
 * Description: Sales facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 13:40
 */
@Service
public class BCcSalesFacade extends BCcCommonFacade implements BCiSalesFacade {

	private static final String COMPETITION_ID_PARAM_NAME = "aCompetitionId";

	@Autowired
	private BCcCompetitionTOHelper competitionTOHelper;

	@Autowired
	private BCcCompetitionSalesTOHelper competitionSalesTOHelper;

	@Autowired
	private BCiCompetitionSecurityResolver competitionSecurityResolver;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCiSalesTOResolver salesTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiCompetitionSalesTOResolver competitionSalesTOResolver;

	@Autowired
	private BCiInvalidSaleRegistrationReportService invalidSaleRegistrationReportService;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_SALES_RATING, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyCompetitionSalesRatingViewConfiguration(
			BCcDataId aCompetitionId, BCiViewConfigurationOTO aViewConfigurationOTO) {

		BCiSessionUser sessionUser = getSessionUser();

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.COMPETITION_SALES_RATING);

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCiSalesRatingOverviewContextDataOTO salesRatingOverviewContextDataOTO = competitionSalesTOHelper.fillSalesRatingOverviewContextDataOTO(
				new BCcgdSalesRatingOverviewContextDataOTO(),
				competitionEO,
				true);

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		Map<BCnWidgetType, BCnPermissionLevel> permissionLevelMap = new HashMap<>();

		BCnPermissionLevel salesRatingViewingPermissionLevel = competitionSecurityResolver.resolveSalesRatingViewingPermissionLevel(
				sessionUser,
				aCompetitionId);

		contextMap.put(BCnWidgetType.SALES_RATING_OVERVIEW, salesRatingOverviewContextDataOTO);
		permissionLevelMap.put(BCnWidgetType.SALES_RATING_OVERVIEW, salesRatingViewingPermissionLevel);

		systemTOResolver.resolveSalesmanContextSelectionWidgetConfiguration(
				sessionUser,
				competitionEO.getCompetitionId(),
				permissionLevelMap,
				contextMap);

		modifyViewConfiguration(aViewConfigurationOTO, permissionLevelMap, contextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_SALES_RATING, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSalesRatingOverviewOTO getSalesRatingOverview(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCcDataId aDistrictId,
			BCcDataId aRegionId,
			BCnSalesRatingType aSalesRatingType,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter) {

		// Calculate the evaluation period. startEvaluationPeriod and endEvaluationPeriod.
		BCiDaoManager daoManager = getDaoManager();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();
		BCcSalesCompetitionEO salesCompetitionEO = competitionDAO.getCompetition(BCcSalesCompetitionEO.class, aCompetitionId, LockMode.NONE);
		Date startEvaluationPeriod = salesCompetitionEO.getSellingStartDate();
		Date endEvaluationPeriod = salesCompetitionEO.getSellingEndDate();

		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		BCiSessionUser sessionUser = getSessionUser();

		// Default values.
		BCnSalesRatingType salesRatingType = aSalesRatingType != null ? aSalesRatingType : BCnSalesRatingType.DEVELOPMENT;
		BCnSalesRatingFilterType salesRatingFilterType =
				aSalesRatingFilterType != null ? aSalesRatingFilterType : BCnSalesRatingFilterType.SALESMAN;
		BCcDataId salesmanId = !BCnSalesRatingFilterType.SALESMAN.equals(salesRatingFilterType)
				? null
				: systemTOResolver.resolveSalesmanId(sessionUser, false);
		BCnSaleRatingCarBrandFilter carBrandFilter =
				aSaleRatingCarBrandFilter != null ? aSaleRatingCarBrandFilter : BCnSaleRatingCarBrandFilter.ALL;

		return salesTOResolver.getSalesRatingOverview(
				sessionUser,
				aSalesmanGroupDefinitionId,
				aDistrictId,
				aRegionId,
				salesRatingType,
				salesRatingFilterType,
				carBrandFilter,
				startEvaluationPeriod,
				endEvaluationPeriod,
				(aCurrentSaleCountStartDate, aCurrentSaleCountEndDate) -> {
					if (BCnSalesRatingFilterType.SALESMAN.equals(salesRatingFilterType) && salesmanId == null) {
						return 0L;
					}
					else {
						return salesCompetitionDAO.getSaleEvaluationCount(
								new BCcDataId[] { aCompetitionId },
								null,
								null,
								carBrandFilter.getCarBrand(),
								aCurrentSaleCountStartDate,
								aCurrentSaleCountEndDate,
								aRegionId,
								aDistrictId,
								salesmanId,
								aSalesmanGroupDefinitionId,
								null,
								null);
					}
				}, (aComparableSaleCountStartDate, aComparableSaleCountEndDate) -> {

					if (BCnSalesRatingFilterType.SALESMAN.equals(salesRatingFilterType) && salesmanId == null) {
						return 0L;
					}
					else {
						BCiSalesCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);
						BCcDataId[] comparableCompetitionIds = provider.getSalesRatingComparableCompetitionIds();

						Long comparedSaleCount = 0L;

						if (comparableCompetitionIds != null && comparableCompetitionIds.length > 0) {
							comparedSaleCount = salesCompetitionDAO.getSaleEvaluationCount(
									comparableCompetitionIds,
									null,
									null,
									carBrandFilter.getCarBrand(),
									aComparableSaleCountStartDate,
									aComparableSaleCountEndDate,
									aRegionId,
									aDistrictId,
									salesmanId,
									aSalesmanGroupDefinitionId,
									null,
									null);
						}

						return comparedSaleCount;
					}
				});
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_SALE_REGISTRATION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyCompetitionSaleRegistrationListViewConfiguration(
			BCcDataId aCompetitionId, BCiViewConfigurationOTO aViewConfigurationOTO) {

		BCiSessionUser sessionUser = getSessionUser();

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.COMPETITION_SALE_REGISTRATION_LIST);

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		Map<BCnWidgetType, BCnPermissionLevel> permissionLevelMap = new HashMap<>();

		BCiCompetitionContextDataOTO competitionContextDataOTO = competitionTOHelper.fillCompetitionContextDataOTO(
				new BCcgdCompetitionContextDataOTO(),
				competitionEO);
		BCnPermissionLevel saleRegistrationListViewingPermissionLevel = competitionSecurityResolver.resolveSaleRegistrationListViewingPermissionLevel(
				sessionUser,
				competitionEO.getCompetitionId(), null);

		contextMap.put(BCnWidgetType.COMPETITION_SALE_REGISTRATION_LIST, competitionContextDataOTO);
		permissionLevelMap.put(BCnWidgetType.COMPETITION_SALE_REGISTRATION_LIST, saleRegistrationListViewingPermissionLevel);

		systemTOResolver.resolveSalesmanContextSelectionWidgetConfiguration(
				sessionUser,
				competitionEO.getCompetitionId(),
				permissionLevelMap,
				contextMap);

		modifyViewConfiguration(aViewConfigurationOTO, permissionLevelMap, contextMap);

		return aViewConfigurationOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_SALE_REGISTRATION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiCompetitionSaleRegistrationBrowseViewOTO getSaleRegistrationBrowseView(
			BCcDataId aCompetitionId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, false);

		List<BCiCompetitionSaleRegistrationItemOTO> competitionSaleRegistrationItemList = Collections.emptyList();
		Long competitionSaleRegistrationCount = 0L;

		if (salesmanId != null) {
			BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
			competitionSaleRegistrationItemList = saleRegistrationDAO.getCompetitionSaleRegistrationItemList(
					sessionUser.getCurrentDepartmentId(),
					salesmanId,
					aCompetitionId,
					aDataFilter);

			competitionSaleRegistrationCount = saleRegistrationDAO.getCompetitionSaleRegistrationCount(
					sessionUser.getCurrentDepartmentId(),
					salesmanId,
					aCompetitionId,
					aDataFilter);
		}

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCnPermissionLevel competitionSaleRegistrationListExportPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel saleRegistrationStatisticsViewingPermissionLevel = competitionSecurityResolver.resolveSaleRegistrationStatisticsViewingPermissionLevel(
				getSessionUser(),
				aCompetitionId,
				null);
		BCnPermissionLevel userAccountGroupExistenceNotificationViewingPermissionLevel = systemSecurityResolver.resolveUserAccountGroupExistenceNotificationViewingPermissionLevel(
				sessionUser);

		BCiCompetitionSaleRegistrationBrowseViewOTO competitionSaleRegistrationBrowseViewOTO = competitionSalesTOHelper.fillCompetitionSaleRegistrationBrowseViewOTO(
				new BCcgdCompetitionSaleRegistrationBrowseViewOTO(),
				competitionSaleRegistrationItemList,
				competitionSaleRegistrationCount,
				competitionEO,
				competitionSaleRegistrationListExportPermissionLevel,
				saleRegistrationStatisticsViewingPermissionLevel,
				userAccountGroupExistenceNotificationViewingPermissionLevel);

		return competitionSaleRegistrationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_SALE_REGISTRATION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifySaleRegistrationGridConfiguration(
			BCcDataId aCompetitionId, BCnCompetitionSaleRegistrationGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_SALE_REGISTRATION_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public String getSaleRegistrationBrowseExportAsyncProcess(
			BCcDataId aCompetitionId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSaleRegistrationBrowseExport(getSessionUser(), aCompetitionId, aFilter, processTask));

		return pId;
	}

	private BCcDataId createSaleRegistrationBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(aSessionUser, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return getDaoManager().getSaleRegistrationDAO().getCompetitionSaleRegistrationItemList(
								aSessionUser.getCurrentDepartmentId(),
								salesmanId,
								aCompetitionId,
								aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return getDaoManager().getSaleRegistrationDAO().getCompetitionSaleRegistrationCount(
								aSessionUser.getCurrentDepartmentId(),
								salesmanId,
								aCompetitionId,
								aFilter);
					}
				}
		);

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSaleRegistrationStatisticsOTO getSaleRegistrationStatistics(BCcDataId aCompetitionId, BCcDataId aSaleRegistrationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel saleRegistrationStatisticsViewingPermissionLevel = competitionSecurityResolver.resolveSaleRegistrationStatisticsViewingPermissionLevel(
				sessionUser,
				aCompetitionId,
				aSaleRegistrationId);

		if (!BCnPermissionLevel.ENABLED.equals(saleRegistrationStatisticsViewingPermissionLevel)) {
			throw new AccessDeniedException("User cant view the competition statistics!");
		}

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCiSaleRegistrationStatisticsOTO saleRegistrationStatisticsOTO = salesTOResolver.getSaleRegistrationStatistics(
				sessionUser,
				Collections.singletonList(competitionEO),
				aSaleRegistrationId);

		return saleRegistrationStatisticsOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.GENERATE_INVALID_SALE_REGISTRATION_REPORT, paramName = COMPETITION_ID_PARAM_NAME)
	public String getInvalidSaleRegistrationReportAsyncProcess(BCcDataId aCompetitionId) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createInvalidSaleRegistrationReport(aCompetitionId, processTask));

		return pId;
	}

	private BCcDataId createInvalidSaleRegistrationReport(
			BCcDataId aCompetitionId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId dataId = getDataReportExecutor().generateReport(
				invalidSaleRegistrationReportService,
				aProcessTask,
				() -> competitionSalesTOResolver.resolveInvalidSaleRegistrationReportData(aCompetitionId));
		return dataId;
	}

}
