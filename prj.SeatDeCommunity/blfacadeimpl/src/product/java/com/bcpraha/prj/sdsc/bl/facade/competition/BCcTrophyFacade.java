package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnSystemImageType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCcgdRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiCompetitionSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiTrophySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiSalesmanTrophyStatus;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.competition.trophy.BCcTrophyTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCcgdTrophyBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCcgdTrophyItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCcgdTrophyListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCcgdTrophyOverviewItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCcgdTrophyOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyOverviewItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyOverviewOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcSystemImageEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcTrophyFacade}
 * </p>
 * <p>
 * Description: Trophy facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/28/2019 9:25 AM
 */
@Service
public class BCcTrophyFacade extends BCcCommonFacade implements BCiTrophyFacade {

	@Autowired
	private BCcTrophyTOHelper trophyTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiTrophySecurityResolver trophySecurityResolver;

	@Autowired
	private BCiCompetitionSecurityResolver competitionSecurityResolver;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TROPHY_SECURITY_ACTION.VIEW_TROPHIES)
	public BCiViewConfigurationOTO modifyTrophiesViewConfiguration(
			BCcDataId aTrophyStepId, BCiViewConfigurationOTO aViewConfigurationOTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();
		BCiSessionUser sessionUser = getSessionUser();

		BCcTrophyStepEO trophyStepEO = aTrophyStepId == null ? null : trophyDAO.getTrophyStep(aTrophyStepId, LockMode.NONE);
		List<BCcSalesCompetitionEO> competitionList = salesCompetitionDAO.getSalesCompetitionList(aTrophyStepId, null, null, null, null);

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.TROPHIES);

		Map<BCnWidgetType, BCnPermissionLevel> permissionLevelMap = new HashMap<>();

		permissionLevelMap.put(
				BCnWidgetType.ACTIVE_TROPHY_LIST,
				trophySecurityResolver.resolveTrophyListViewingPermissionLevel(sessionUser));
		permissionLevelMap.put(
				BCnWidgetType.INACTIVE_TROPHY_LIST,
				trophySecurityResolver.resolveTrophyListViewingPermissionLevel(sessionUser));
		permissionLevelMap.put(
				BCnWidgetType.TROPHY_OVERVIEW,
				trophySecurityResolver.resolveTrophyOverviewViewingPermissionLevel(sessionUser));

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Calendar calendar = Calendar.getInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		int currentYear = calendar.get(Calendar.YEAR);
		calendar.set(Calendar.YEAR, currentYear - 1);
		Date evaluationUntilStartDate = calendar.getTime();

		boolean active = competitionList.stream().anyMatch(competition -> competition.getDisplaySince().before(currentDate)
				&& competition.getDisplayUntil().after(currentDate));
		boolean inactive =
				!active && competitionList.stream().anyMatch(competition -> competition.getEvaluationUntil().after(evaluationUntilStartDate));

		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextMap = new HashMap<>();
		widgetContextMap.put(BCnWidgetType.TROPHY_OVERVIEW, null);

		widgetContextMap.put(
				BCnWidgetType.ACTIVE_TROPHY_LIST,
				trophyTOHelper.fillTrophyListContextDataOTO(new BCcgdTrophyListContextDataOTO(), active ? trophyStepEO : null, true));
		widgetContextMap.put(
				BCnWidgetType.INACTIVE_TROPHY_LIST,
				trophyTOHelper.fillTrophyListContextDataOTO(
						new BCcgdTrophyListContextDataOTO(),
						inactive ? trophyStepEO : null,
						false));

		systemTOResolver.resolveSalesmanContextSelectionWidgetConfiguration(
				sessionUser,
				null,
				permissionLevelMap,
				widgetContextMap);

		modifyViewConfiguration(aViewConfigurationOTO, permissionLevelMap, widgetContextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TROPHY_SECURITY_ACTION.VIEW_TROPHY_OVERVIEW)
	public BCiTrophyOverviewOTO getTrophyOverview(Integer aTrophyShelfSize) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		int year = calendar.get(Calendar.YEAR);

		BCcSalesmanEO salesmanEO = systemTOResolver.resolveSalesman(sessionUser, false);
		if (salesmanEO == null) {
			return trophyTOHelper.fillTrophyOverviewOTO(
					new BCcgdTrophyOverviewOTO(),
					year,
					Collections.emptyList(),
					aTrophyShelfSize);
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		calendar.set(Calendar.MONTH, calendar.getActualMinimum(Calendar.MONTH));
		Date startOfYear = BCsDateTimeUtils.getStartOfMonth(calendar);

		List<BCcSalesCompetitionEO> salesCompetitionList = salesCompetitionDAO.getSalesCompetitionList(
				null,
				startOfYear,
				null,
				currentDate,
				null);

		List<BCiTrophyOverviewItemOTO> trophyOverviewItemList = resolveTrophyInfoList(
				salesCompetitionList,
				salesmanEO,
				((aTrophySaleEvaluationGroupEO, aTrophyStepEO, aSalesmanTrophyStatus) ->
						trophyTOHelper.fillTrophyOverviewItemOTO(
								new BCcgdTrophyOverviewItemOTO(),
								aTrophySaleEvaluationGroupEO,
								aTrophyStepEO,
								aSalesmanTrophyStatus.isWon(),
								resolveTrophyImage(aTrophyStepEO))
				));

		return trophyTOHelper.fillTrophyOverviewOTO(
				new BCcgdTrophyOverviewOTO(),
				year,
				trophyOverviewItemList, aTrophyShelfSize);
	}

	private BCcImageEO resolveTrophyImage(BCcTrophyStepEO aTrophyStepEO) {

		BCcImageEO trophyImageEO = aTrophyStepEO.getTrophyImage();
		if (trophyImageEO != null) {
			return trophyImageEO;
		}
		BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();

		BCcSystemImageEO systemImageEO = resourceDAO.findSystemImage(BCnSystemImageType.TROPHY_DEFAULT_IMAGE);

		return systemImageEO == null ? null : systemImageEO.getImage();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TROPHY_SECURITY_ACTION.VIEW_TROPHY_OVERVIEW)
	public BCiTrophyBrowseViewOTO getTrophyBrowseView(
			BCcDataId aTrophyStepId,
			boolean aActive,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcSalesmanEO salesmanEO = systemTOResolver.resolveSalesman(sessionUser, false);

		if (salesmanEO == null) {
			return trophyTOHelper.fillTrophyBrowseViewOTO(
					new BCcgdTrophyBrowseViewOTO(),
					new ArrayList<>(),
					null,
					0L
			);
		}

		List<BCcCompetitionEO> competitionList = aActive
				? getActiveTrophyCompetitionList(sessionUser)
				: getInactiveTrophyCompetitionList(sessionUser);

		List<BCiTrophyItemOTO> trophyItemList = resolveTrophyInfoList(
				competitionList,
				salesmanEO,
				((aTrophySaleEvaluationGroupEO, aTrophyStepEO, aSalesmanTrophyStatus) -> {
					BCnPermissionLevel competitionInformationViewingPermissionLevel = competitionSecurityResolver.resolveInformationViewingPermissionLevel(
							sessionUser,
							aTrophySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId());

					return trophyTOHelper.fillTrophyItemOTO(
							new BCcgdTrophyItemOTO(),
							aSalesmanTrophyStatus,
							aTrophyStepEO,
							aTrophySaleEvaluationGroupEO,
							resolveTrophyImage(aTrophyStepEO),
							competitionInformationViewingPermissionLevel);
				}
				));
		int totalCount = trophyItemList.size();

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = null;
		if (aTrophyStepId != null) {
			recordPositionInResultSetOTO = IntStream.range(0, totalCount)
					.boxed()
					.filter(i -> {
						BCiTrophyItemOTO trophyItemOTO = trophyItemList.get(i);
						return BCsObjectUtils.objectsEqual(trophyItemOTO.getTrophyStepId(), aTrophyStepId);
					})
					.findFirst()
					.map(i -> trophyTOHelper.fillRecordPositionInResultSetOTO(
							new BCcgdRecordPositionInResultSetOTO(),
							aTrophyStepId,
							aRecordCount == null ? 1 : i / aRecordCount + 1,
							aRecordCount == null ? i : i % aRecordCount,
							true))
					.orElse(trophyTOHelper.fillRecordPositionInResultSetOTO(
							new BCcgdRecordPositionInResultSetOTO(),
							aTrophyStepId,
							null,
							null,
							false));
		}

		List<BCiTrophyItemOTO> trophyItemListPage;
		if (trophyItemList.isEmpty()) {
			trophyItemListPage = new ArrayList<>();
		}
		else {
			int startIndex = aStartIndex == null ? 0 : aStartIndex;
			if (startIndex >= trophyItemList.size()) {
				trophyItemListPage = new ArrayList<>();
			}
			else {
				int endIndex = aRecordCount == null ? trophyItemList.size() : Math.min(startIndex + aRecordCount, trophyItemList.size());

				trophyItemListPage = trophyItemList.subList(startIndex, endIndex);
			}
		}

		return trophyTOHelper.fillTrophyBrowseViewOTO(
				new BCcgdTrophyBrowseViewOTO(),
				trophyItemListPage,
				recordPositionInResultSetOTO,
				(long) totalCount
		);
	}

	private <T extends BCiTrophyInfoOTO> List<T> resolveTrophyInfoList(
			List<? extends BCcCompetitionEO> aCompetitionList,
			BCcSalesmanEO aSalesmanEO,
			BCiTrophyInfoFillFunction<T> aFillFunction) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		List<T> trophyItemList = aCompetitionList.stream()
				.filter(competitionEO -> {
					BCiSalesCompetitionProvider provider = competitionProviders.getProvider(competitionEO.getCompetitionId());
					boolean isSalesmanTrophyAccessible = provider.resolveIsSalesmanTrophyAccessible(aSalesmanEO.getSalesmanId());
					return isSalesmanTrophyAccessible;
				})
				.sorted(Comparator.comparing(BCcCompetitionEO::getDisplaySince))
				.flatMap(competitionEO -> {

					BCcSaleEvaluationGroupEO saleEvaluationGroupEO = salesCompetitionDAO.findSaleEvaluationGroup(
							competitionEO.getCompetitionId(),
							aSalesmanEO.getSalesmanId());

					if (saleEvaluationGroupEO == null) {
						return Stream.empty();
					}

					BCiSalesCompetitionProvider salesCompetitionProvider = competitionProviders.getProvider(competitionEO.getCompetitionId());

					return saleEvaluationGroupEO.getTrophySaleEvaluationGroupCollection().stream()
							.sorted(Comparator
									.comparing(BCcTrophySaleEvaluationGroupEO::getTrophyGroupNumber)
									.thenComparing(BCcTrophySaleEvaluationGroupEO::getSortOrder))
							.flatMap(trophySaleEvaluationGroupEO -> {

								BCcTrophyEO trophyEO = trophySaleEvaluationGroupEO.getTrophy();

								return trophyEO.getTrophyStepCollection().stream()
										.sorted(Comparator.comparing(BCcTrophyStepEO::getSortOrder))
										.map(trophyStepEO -> {
											BCiSalesmanTrophyStatus salesmanTrophyStatus = salesCompetitionProvider.resolveSalesmanTrophyStatus(
													aSalesmanEO.getSalesmanId(),
													trophySaleEvaluationGroupEO.getTrophySaleEvaluationGroupId(),
													trophyStepEO.getTrophyStepId());

											return salesmanTrophyStatus.isVisible() ? aFillFunction.fillTrophyInfo(
													trophySaleEvaluationGroupEO,
													trophyStepEO,
													salesmanTrophyStatus) : null;

										}).filter(Objects::nonNull);
							});
				})
				.collect(Collectors.toList());

		return trophyItemList;
	}

	private List<BCcCompetitionEO> getActiveTrophyCompetitionList(BCiSessionUser aSessionUser) {

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		return competitionDAO.getCompetitionList(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				currentDate,
				null,
				null,
				null,
				null,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				null);
	}

	private List<BCcCompetitionEO> getInactiveTrophyCompetitionList(BCiSessionUser aSessionUser) {

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();

		Calendar calendar = Calendar.getInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		int currentYear = calendar.get(Calendar.YEAR);
		calendar.set(Calendar.YEAR, currentYear - 1);
		Date displayUntilStartDate = calendar.getTime();

		return competitionDAO.getCompetitionList(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				displayUntilStartDate,
				BCsDateTimeUtils.createCurrentDate(),
				null,
				null,
				null,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				null);
	}

	private interface BCiTrophyInfoFillFunction<T extends BCiTrophyInfoOTO> {

		/**
		 * Resolves trophy info
		 *
		 * @param aTrophySaleEvaluationGroupEO evaluation group EO
		 * @param aTrophyStepEO trophy step EO
		 * @param aSalesmanTrophyStatus salesman trophy status
		 * @return filled TO
		 */
		T fillTrophyInfo(
				BCcTrophySaleEvaluationGroupEO aTrophySaleEvaluationGroupEO,
				BCcTrophyStepEO aTrophyStepEO,
				BCiSalesmanTrophyStatus aSalesmanTrophyStatus);
	}
}
