package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnDistrictRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnRegionRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSalesmanRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiDistrictRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiRegionRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingInfoItemOTO;
import com.bcpraha.prj.sdsc.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiCompetitionSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiTrophySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.competition.ranking.BCcRankingTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.competition.ranking.BCiRankingTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.competition.ranking.BCiSalesmanRankingListReportService;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCcgdCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCcgdDistrictRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCcgdRankingListDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCcgdRegionRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCcgdSalesmanRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCcgdSalesmanRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiDistrictRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRankingListDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRegionRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCnHighlightedRankingType;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCnRankingType;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcRankingFacade}
 * </p>
 * <p>
 * Description: Ranking facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.12.2018 13:09
 */
@Service
public class BCcRankingFacade extends BCcCommonFacade implements BCiRankingFacade {

	private static final String COMPETITION_ID_PARAM_NAME = "aCompetitionId";

	@Autowired
	private BCiCompetitionSecurityResolver competitionSecurityResolver;

	@Autowired
	private BCiMemberSecurityResolver memberSecurityResolver;

	@Autowired
	private BCiTrophySecurityResolver trophySecurityResolver;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCcCompetitionTOHelper competitionTOHelper;

	@Autowired
	private BCcRankingTOHelper rankingTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCiRankingTOResolver rankingTOResolver;

	@Autowired
	private BCiSalesmanRankingListReportService salesmanRankingListReportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyCompetitionRankingListViewConfiguration(
			BCcDataId aCompetitionId, BCiViewConfigurationOTO aViewConfigurationOTO) {

		BCiSessionUser sessionUser = getSessionUser();

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.COMPETITION_RANKING_LIST);

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCiCompetitionContextDataOTO competitionContextDataOTO = competitionTOHelper.fillCompetitionContextDataOTO(
				new BCcgdCompetitionContextDataOTO(),
				competitionEO);

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		Map<BCnWidgetType, BCnPermissionLevel> permissionLevelMap = new HashMap<>();

		BCnPermissionLevel rankingListViewingPermissionLevel = competitionSecurityResolver.resolveRankingListViewingPermissionLevel(
				sessionUser,
				aCompetitionId);

		contextMap.put(BCnWidgetType.COMPETITION_RANKING_LIST, competitionContextDataOTO);
		permissionLevelMap.put(BCnWidgetType.COMPETITION_RANKING_LIST, rankingListViewingPermissionLevel);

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
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiRankingListDataOTO getRankingListData(BCcDataId aCompetitionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = getDaoManager().getSalesCompetitionDAO();

		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();

		BCnPermissionLevel rankingTypeFilterViewingPermissionLevel;
		BCnPermissionLevel salesmanGroupDefinitionFilterViewingPermissionLevel;

		BCcSalesmanEO salesmanEO = systemTOResolver.resolveSalesman(sessionUser, false);
		BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO =
				salesmanEO != null ? salesCompetitionDAO.findSalesmanGroupDefinition(aCompetitionId, salesmanEO.getSalesmanId()) : null;

		if (currentUserRole.isSalesmanUserRole()) {
			rankingTypeFilterViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
			salesmanGroupDefinitionFilterViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else {
			rankingTypeFilterViewingPermissionLevel = BCnPermissionLevel.ENABLED;
			salesmanGroupDefinitionFilterViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		}

		List<BCnRankingType> availableRankingTypeList = new ArrayList<>();

		BCnPermissionLevel salesmanRankingListViewingPermissionLevel = competitionSecurityResolver.resolveSalesmanRankingListViewingPermissionLevel(
				sessionUser,
				aCompetitionId);
		BCnPermissionLevel districtRankingListViewingPermissionLevel = competitionSecurityResolver.resolveDistrictRankingListViewingPermissionLevel(
				sessionUser,
				aCompetitionId);
		BCnPermissionLevel regionRankingListViewingPermissionLevel = competitionSecurityResolver.resolveRegionRankingListViewingPermissionLevel(
				sessionUser,
				aCompetitionId);

		if (BCnPermissionLevel.ENABLED.equals(salesmanRankingListViewingPermissionLevel)) {
			availableRankingTypeList.add(BCnRankingType.SALESMAN);
		}
		if (BCnPermissionLevel.ENABLED.equals(districtRankingListViewingPermissionLevel)) {
			availableRankingTypeList.add(BCnRankingType.DISTRICT);
		}
		if (BCnPermissionLevel.ENABLED.equals(regionRankingListViewingPermissionLevel)) {
			availableRankingTypeList.add(BCnRankingType.REGION);
		}

		BCiRankingListDataOTO rankingListDataOTO = rankingTOHelper.fillRankingListDataOTO(
				new BCcgdRankingListDataOTO(),
				competitionEO,
				salesmanGroupDefinitionEO,
				availableRankingTypeList,
				rankingTypeFilterViewingPermissionLevel,
				salesmanGroupDefinitionFilterViewingPermissionLevel,
				salesmanRankingListViewingPermissionLevel,
				districtRankingListViewingPermissionLevel,
				regionRankingListViewingPermissionLevel);

		return rankingListDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_SALESMAN_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiSalesmanRankingBrowseViewOTO getSalesmanRankingBrowseView(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSalesCompetitionDAO salesCompetitionDAO = getDaoManager().getSalesCompetitionDAO();

		List<BCiSalesmanRankingFlatItemOTO> salesmanRankingFlatItemList = salesCompetitionDAO.getSalesmanRankingFlatItemList(
				aCompetitionId,
				aSalesmanGroupDefinitionId,
				aDataFilter);
		Long salesmanRankingCount = salesCompetitionDAO.getSalesmanRankingCount(aCompetitionId, aSalesmanGroupDefinitionId, aDataFilter);

		BCcSalesmanEO salesmanEO = systemTOResolver.resolveSalesman(sessionUser, false);
		BCiRecordPositionInResultSetOTO recordPositionByFilter = null;
		if (salesmanEO != null) {
			recordPositionByFilter = salesCompetitionDAO.getSalesmanRankingPositionByFilter(
					aCompetitionId,
					aSalesmanGroupDefinitionId,
					salesmanEO.getSalesmanId(),
					aDataFilter);
		}

		Map<BCcDataId, BCnHighlightedRankingType> salesmanHighlightingMap = getSalesmanHighlightingMap(
				aCompetitionId,
				aSalesmanGroupDefinitionId);
		List<BCiSalesmanRankingItemOTO> salesmanRankingList = salesmanRankingFlatItemList
				.stream()
				.map(e -> convertSalesmanRankingItem(sessionUser, e, aCompetitionId, salesmanEO, salesmanHighlightingMap.get(e.getSalesmanId())))
				.collect(Collectors.toList());

		BCnPermissionLevel salesmanRankingListExportPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel salesmanContextSelectionViewingPermissionLevel = systemSecurityResolver.resolveSalesmanContextSelectionViewingPermissionLevel(
				sessionUser);

		BCiSalesmanRankingBrowseViewOTO salesmanRankingBrowseViewOTO = rankingTOHelper.fillSalesmanRankingBrowseViewOTO(
				new BCcgdSalesmanRankingBrowseViewOTO(),
				salesmanRankingList,
				salesmanRankingCount,
				recordPositionByFilter,
				salesmanRankingListExportPermissionLevel,
				salesmanContextSelectionViewingPermissionLevel);

		return salesmanRankingBrowseViewOTO;
	}

	private Map<BCcDataId, BCnHighlightedRankingType> getSalesmanHighlightingMap(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId) {

		Map<BCcDataId, BCnHighlightedRankingType> salesmanHighlightingMap = null;

		BCiSalesCompetitionDAO salesCompetitionDAO = getDaoManager().getSalesCompetitionDAO();
		BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO = salesCompetitionDAO.getSalesmanGroupDefinition(
				aSalesmanGroupDefinitionId,
				LockMode.NONE);

		if (salesmanGroupDefinitionEO.getTopSalesmenCount() > 0) {

			BCiSalesCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);
			Set<BCcDataId> excludedSalesmanIdSet = provider.resolveDependentCompetitionTopSalesmen();

			List<BCiSalesmanRankingInfoItemOTO> salesmanRankingInfoItemList = salesCompetitionDAO.getTopSalesmanRankingInfoList(
					aCompetitionId,
					aSalesmanGroupDefinitionId, excludedSalesmanIdSet, -1, salesmanGroupDefinitionEO.getTopSalesmenCount());

			salesmanHighlightingMap =
					salesmanRankingInfoItemList
							.stream()
							.collect(
									Collectors.toMap(
											BCiSalesmanRankingInfoItemOTO::getSalesmanId,
											s -> {
												if (s.getTotalPoints() >= salesmanGroupDefinitionEO.getTopSalesmenMinPoints()) {
													return BCnHighlightedRankingType.WINNER;
												}
												else {
													return BCnHighlightedRankingType.WINNER_CONTENDER;
												}
											}));
		}

		return salesmanHighlightingMap;
	}

	private BCiSalesmanRankingItemOTO convertSalesmanRankingItem(
			BCiSessionUser aSessionUser,
			BCiSalesmanRankingFlatItemOTO aSalesmanRankingFlatItemOTO,
			BCcDataId aCompetitionId,
			BCcSalesmanEO aCurrentSalesmanEO,
			BCnHighlightedRankingType aHighlightedRankingType) {

		BCnPermissionLevel salesmanViewingPermissionLevel =
				aCurrentSalesmanEO == null || !BCsObjectUtils.objectsEqual(
						aCurrentSalesmanEO.getSalesmanId(),
						aSalesmanRankingFlatItemOTO.getSalesmanId())
						? systemSecurityResolver.resolveSalesmanContextSelectionViewingPermissionLevel(aSessionUser)
						: BCnPermissionLevel.ENABLED;

		/* HPTASK simon.kohout 20.06.2024 15:25 this must be more complicated - DEALER DIRECTOR can see info only about user in his dealer - implement security resolver method  */
		BCnPermissionLevel userInfoViewingPermissionLevel =
				BCnUserState.ACTIVE.equals(aSalesmanRankingFlatItemOTO.getUserState()) && aSalesmanRankingFlatItemOTO.isAgreementAccepted()
						? BCnPermissionLevel.ENABLED
						: salesmanViewingPermissionLevel;
		BCnPermissionLevel memberViewingPermissionLevel =
				aSalesmanRankingFlatItemOTO.getMemberId() != null && BCnPermissionLevel.ENABLED.equals(userInfoViewingPermissionLevel)
						? memberSecurityResolver.resolveMemberViewingPermissionLevel(
						aSessionUser,
						aSalesmanRankingFlatItemOTO.getMemberId())
						: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel saleRegistrationListViewingPermissionLevel = BCnPermissionLevel.ENABLED.equals(salesmanViewingPermissionLevel)
				? competitionSecurityResolver.resolveSaleRegistrationListViewingPermissionLevel(
				aSessionUser,
				aCompetitionId,
				aSalesmanRankingFlatItemOTO.getSalesmanId())
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel salesmanTrophiesViewingPermissionLevel = BCnPermissionLevel.ENABLED.equals(salesmanViewingPermissionLevel)
				? trophySecurityResolver.resolveTrophiesViewingPermissionLevel(aSessionUser)
				: BCnPermissionLevel.HIDDEN;

		return rankingTOHelper.fillSalesmanRankingItemOTO(
				new BCcgdSalesmanRankingItemOTO(),
				aSalesmanRankingFlatItemOTO,
				aCurrentSalesmanEO != null && BCsObjectUtils.objectsEqual(
						aCurrentSalesmanEO.getSalesmanId(),
						aSalesmanRankingFlatItemOTO.getSalesmanId()),
				aHighlightedRankingType != null ? aHighlightedRankingType : BCnHighlightedRankingType.NONE,
				userInfoViewingPermissionLevel,
				memberViewingPermissionLevel,
				saleRegistrationListViewingPermissionLevel,
				salesmanTrophiesViewingPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_SALESMAN_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifySalesmanRankingGridConfiguration(
			BCcDataId aCompetitionId,
			BCnSalesmanRankingGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(
				aGridConfiguration,
				null,
				createSalesmanRankingGridExcludedFieldNameSet(getSessionUser(), aCompetitionId),
				null);

		return aGridConfiguration;
	}

	private Set<String> createSalesmanRankingGridExcludedFieldNameSet(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId) {

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(competitionEO.getCompetitionId());

		Set<String> excludedFieldNameSet = new HashSet<>();

		BCnPermissionLevel salesmanTrophiesViewingPermissionLevel = competitionSecurityResolver.resolveSalesmanTrophiesViewingPermissionLevel(
				aSessionUser,
				competitionEO.getCompetitionId(),
				null);
		if (!BCnPermissionLevel.ENABLED.equals(salesmanTrophiesViewingPermissionLevel)) {
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.TROPHY_POINTS);
			boolean isSalesmanTrophyAccessible = provider.resolveIsSalesmanTrophyAccessible(null);

			if (isSalesmanTrophyAccessible) {
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.SALES_POINTS);
			}
			else {
				excludedFieldNameSet.add(BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.TOTAL_POINTS);
			}
		}

		boolean coinsSummarySupported = provider.resolveIsCoinsVisible(null);
		if (!coinsSummarySupported) {
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.TOTAL_COINS);
		}

		excludedFieldNameSet.add(BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.SALESMAN_STATUS);
		if (!BCnCompetitionType.SALESMAN_CLUB.equals(competitionEO.getCompetitionType())) {
			excludedFieldNameSet.add(BCcgFacadeTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_ITEM_OTO.SALESMAN_STATUS);
		}

		return excludedFieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_SALESMAN_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public String getSalesmanRankingBrowseExportAsyncProcess(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSalesmanRankingBrowseExport(
						getSessionUser(),
						aCompetitionId,
						aSalesmanGroupDefinitionId,
						aFilter,
						processTask));
		return pId;
	}

	private BCcDataId createSalesmanRankingBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {

					List<BCiSalesmanRankingFlatItemOTO> salesmanRankingFlatItemList = getDaoManager().getSalesCompetitionDAO().getSalesmanRankingFlatItemList(
							aCompetitionId,
							aSalesmanGroupDefinitionId,
							filter);
					List<BCiSalesmanRankingItemOTO> resultList = salesmanRankingFlatItemList.stream().
							map(e -> convertSalesmanRankingItem(
									aSessionUser,
									e,
									aCompetitionId,
									systemTOResolver.resolveSalesman(aSessionUser, false),
									null)).
							collect(Collectors.toList());

					return resultList;
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_DISTRICT_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiDistrictRankingBrowseViewOTO getDistrictRankingBrowseView(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiDataFilterITO<?> aDataFilter) {

		BCiSalesCompetitionDAO salesCompetitionDAO = getDaoManager().getSalesCompetitionDAO();

		List<BCiDistrictRankingItemOTO> districtRankingItemList = salesCompetitionDAO.getDistrictRankingItemList(
				aCompetitionId,
				aSalesmanGroupDefinitionId,
				aDataFilter);
		Long districtRankingCount = salesCompetitionDAO.getDistrictRankingCount(aCompetitionId, aSalesmanGroupDefinitionId, aDataFilter);

		BCnPermissionLevel districtRankingListExportPermissionLevel = BCnPermissionLevel.ENABLED;

		BCiDistrictRankingBrowseViewOTO districtRankingBrowseViewOTO = rankingTOHelper.fillDistrictRankingBrowseViewOTO(
				new BCcgdDistrictRankingBrowseViewOTO(),
				districtRankingItemList,
				districtRankingCount,
				districtRankingListExportPermissionLevel);

		return districtRankingBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_DISTRICT_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyDistrictRankingGridConfiguration(
			BCcDataId aCompetitionId,
			BCnDistrictRankingGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(
				aGridConfiguration,
				null,
				createDistrictRankingGridExcludedFieldNameSet(aCompetitionId),
				null);

		return aGridConfiguration;
	}

	private Set<String> createDistrictRankingGridExcludedFieldNameSet(BCcDataId aCompetitionId) {

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);

		Set<String> excludedFieldNameSet = new HashSet<>();

		boolean isSalesmanTrophyAccessible = provider.resolveIsSalesmanTrophyAccessible(null);
		if (isSalesmanTrophyAccessible) {
			excludedFieldNameSet.add(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.SALES_POINTS);
		}
		else {
			excludedFieldNameSet.add(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.TOTAL_POINTS);
		}

		boolean coinsSummarySupported = provider.resolveIsCoinsVisible(null);
		if (!coinsSummarySupported) {
			excludedFieldNameSet.add(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.TOTAL_COINS);
		}

		return excludedFieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_DISTRICT_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public String getDistrictRankingBrowseExportAsyncProcess(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createDistrictRankingBrowseExport(aCompetitionId, aSalesmanGroupDefinitionId, aFilter, processTask));
		return pId;

	}

	private BCcDataId createDistrictRankingBrowseExport(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getSalesCompetitionDAO().getDistrictRankingItemList(
						aCompetitionId,
						aSalesmanGroupDefinitionId,
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_REGION_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiRegionRankingBrowseViewOTO getRegionRankingBrowseView(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiDataFilterITO<?> aDataFilter) {

		BCiSalesCompetitionDAO salesCompetitionDAO = getDaoManager().getSalesCompetitionDAO();

		List<BCiRegionRankingItemOTO> regionRankingItemList = salesCompetitionDAO.getRegionRankingItemList(
				aCompetitionId,
				aSalesmanGroupDefinitionId,
				aDataFilter);
		Long regionRankingCount = salesCompetitionDAO.getRegionRankingCount(aCompetitionId, aSalesmanGroupDefinitionId, aDataFilter);

		BCnPermissionLevel regionRankingListExportPermissionLevel = BCnPermissionLevel.ENABLED;

		BCiRegionRankingBrowseViewOTO regionRankingBrowseViewOTO = rankingTOHelper.fillRegionRankingBrowseViewOTO(
				new BCcgdRegionRankingBrowseViewOTO(),
				regionRankingItemList,
				regionRankingCount,
				regionRankingListExportPermissionLevel);

		return regionRankingBrowseViewOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_REGION_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyRegionRankingGridConfiguration(
			BCcDataId aCompetitionId,
			BCnRegionRankingGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(
				aGridConfiguration,
				null,
				createRegionRankingGridExcludedFieldNameSet(aCompetitionId),
				null);

		return aGridConfiguration;
	}

	private Set<String> createRegionRankingGridExcludedFieldNameSet(BCcDataId aCompetitionId) {

		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);
		Set<String> excludedFieldNameSet = new HashSet<>();

		boolean isSalesmanTrophyAccessible = provider.resolveIsSalesmanTrophyAccessible(null);
		if (isSalesmanTrophyAccessible) {
			excludedFieldNameSet.add(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.SALES_POINTS);
		}
		else {
			excludedFieldNameSet.add(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.TOTAL_POINTS);
		}

		boolean coinsSummarySupported = provider.resolveIsCoinsVisible(null);
		if (!coinsSummarySupported) {
			excludedFieldNameSet.add(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.TOTAL_COINS);
		}

		return excludedFieldNameSet;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_REGION_RANKING_LIST, paramName = COMPETITION_ID_PARAM_NAME)
	public String getRegionRankingBrowseExportAsyncProcess(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createRegionRankingBrowseExport(aCompetitionId, aSalesmanGroupDefinitionId, aFilter, processTask));
		return pId;

	}

	private BCcDataId createRegionRankingBrowseExport(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getSalesCompetitionDAO().getRegionRankingItemList(
						aCompetitionId,
						aSalesmanGroupDefinitionId,
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.GENERATE_SALESMAN_RANKING_LIST_REPORT, paramName = COMPETITION_ID_PARAM_NAME)
	public String getSalesmanRankingListReportAsyncProcess(BCcDataId aCompetitionId) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSalesmanRankingListReport(aCompetitionId, processTask));
		return pId;
	}

	private BCcDataId createSalesmanRankingListReport(BCcDataId aCompetitionId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId dataId = getDataReportExecutor().generateReport(
				salesmanRankingListReportService,
				aProcessTask,
				() -> rankingTOResolver.resolveSalesmanRankingListReportData(aCompetitionId));

		return dataId;
	}
}
