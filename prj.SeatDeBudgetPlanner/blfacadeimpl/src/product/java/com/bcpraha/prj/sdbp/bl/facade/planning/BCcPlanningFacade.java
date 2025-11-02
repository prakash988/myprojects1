package com.bcpraha.prj.sdbp.bl.facade.planning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.datatype.BCcDayMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningItemType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSheetState;
import com.bcpraha.prj.sdbp.bl.core.budget.BCiBudgetCoreService;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiPlanningSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiPlanningSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiPotentialVolumePlanningSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiVolumeForecastPlanningSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiVolumePlanningCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdFavouritePlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdForecastPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdForecastPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdMonthlyPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdMonthlyPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdPlanningSheetVisitHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdPlanningYearItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdPublishedPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiChangedForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiChangedMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiCommonPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiFavouritePlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiForecastPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiForecastPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiMonthlyPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiMonthlyPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiNewForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiNewMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningInstrumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetVisitHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningYearItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPublishedPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetUserRelationEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningTreeConfigurationEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningTreeItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPlanningFacade}
 * </p>
 * <p>
 * Description: Planning Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 25.08.2021 9:16
 */
@Service
public class BCcPlanningFacade extends BCcCommonFacade implements BCiPlanningFacade {

	private static final int PLANNING_SHEET_VISIT_HISTORY_COUNT = 10;
	private static final int PUBLISHED_PLANNING_SHEET_COUNT = 10;

	@Autowired
	private BCcPlanningTOHelper planningTOHelper;

	@Autowired
	private BCiPlanningSecurityResolver planningSecurityResolver;

	@Autowired
	private BCiVolumePlanningCoreService volumePlanningCoreService;

	@Autowired
	private BCiBudgetCoreService budgetCoreService;

	@Autowired
	private BCiPotentialVolumePlanningSecurityResolver potentialVolumePlanningSecurityResolver;

	@Autowired
	private BCiVolumeForecastPlanningSecurityResolver volumeForecastPlanningSecurityResolver;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.VIEW_PLANNING_DATA)
	public BCiPlanningDataOTO getPlanningData(BCcDataId aPlanningTreeConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcPlanningTreeConfigurationEO planningTreeConfigurationEO = resolvePlanningTreeConfiguration(aPlanningTreeConfigurationId);
		BCcPlanningTreeConfiguration planningTreeConfiguration = new BCcPlanningTreeConfiguration(planningTreeConfigurationEO);

		List<BCiPlanningYearItemOTO> planningYearItemList = resolvePlanningYearItems(sessionUser, planningTreeConfiguration, false);

		List<BCiFavouritePlanningSheetItemOTO> favouritePlanningSheetList = resolveFavouritePlanningSheetItems(sessionUser);
		List<BCiPlanningSheetVisitHistoryItemOTO> planningSheetVisitHistoryItemList = resolvePlanningSheetVisitHistoryItems(sessionUser);
		List<BCiPublishedPlanningSheetItemOTO> publishedPlanningSheetItemList = resolvePublishedPlanningSheetItems(sessionUser);

		BCnPermissionLevel planningYearCreationPermissionLevel = planningSecurityResolver.resolvePlanningYearCreationPermissionLevel(sessionUser);

		BCiPlanningDataOTO planningDataOTO = planningTOHelper.fillPlanningDataOTO(
				new BCcgdPlanningDataOTO(),
				planningTreeConfigurationEO.getPlanningTreeConfigurationId(),
				planningYearItemList,
				favouritePlanningSheetList,
				planningSheetVisitHistoryItemList,
				publishedPlanningSheetItemList,
				planningYearCreationPermissionLevel);

		return planningDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.VIEW_PLANNING_DATA)
	public List<BCiPublishedPlanningSheetItemOTO> getPublishedPlanningSheetItemList() {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiPublishedPlanningSheetItemOTO> publishedPlanningSheetItemList = resolvePublishedPlanningSheetItems(sessionUser);

		return publishedPlanningSheetItemList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.VIEW_PLANNING_DATA)
	public List<BCiPlanningTreeItemOTO> getPlanningItems(
			BCcDataId aPlanningTreeConfigurationId,
			BCnPlanningItemType aParentItemType,
			BCcDataId aParentItemId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcPlanningTreeConfigurationEO planningTreeConfigurationEO = planningDAO.getPlanningTreeConfiguration(
				aPlanningTreeConfigurationId,
				LockMode.PESSIMISTIC_WRITE);
		BCcPlanningTreeConfiguration planningTreeConfiguration = new BCcPlanningTreeConfiguration(planningTreeConfigurationEO);

		BCcPlanningTreeItemEO planningTreeItemEO = planningTreeConfiguration.getPlanningTreeItemEO(aParentItemId);
		if (planningTreeItemEO != null) {
			planningTreeItemEO.setExpanded(true);
		}
		else {
			createPlanningTreeConfigurationItem(planningTreeConfigurationEO, aParentItemType, aParentItemId, true);
		}

		switch (aParentItemType) {
		case PLANNING_YEAR:
			return resolvePlanningYearChildrenList(sessionUser, planningTreeConfiguration, aParentItemId, false);
		case PLANNING_INSTRUMENT:
			return resolvePlanningInstrumentChildrenList(sessionUser, planningTreeConfiguration, aParentItemId, false);
		case MONTHLY_PLANNING_INSTRUMENT:
			return resolveMonthlyPlanningInstrumentChildrenList(sessionUser, planningTreeConfiguration, aParentItemId, false);
		case MONTHLY_PLANNING_INSTRUMENT_INPUT:
			return resolveMonthlyPlanningInstrumentInputChildrenList(sessionUser, aParentItemId);
		case FORECAST_PLANNING_INSTRUMENT:
			return resolveForecastPlanningInstrumentChildrenList(sessionUser, planningTreeConfiguration, aParentItemId, false);
		case FORECAST_PLANNING_INSTRUMENT_INPUT:
			return resolveForecastPlanningInstrumentInputChildrenList(sessionUser, aParentItemId);
		case PLANNING_SHEET:
			throw new IllegalStateException("Planning sheet item has no children");
		default:
			throw new IllegalStateException("Unknown planning item type");
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.VIEW_PLANNING_DATA)
	public void collapsePlanningItem(
			BCcDataId aPlanningTreeConfigurationId,
			BCnPlanningItemType aPlanningItemType,
			BCcDataId aPlanningItemId) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPlanningTreeConfigurationEO planningTreeConfigurationEO = planningDAO.getPlanningTreeConfiguration(
				aPlanningTreeConfigurationId,
				LockMode.PESSIMISTIC_WRITE);

		BCcPlanningTreeConfiguration planningTreeConfiguration = new BCcPlanningTreeConfiguration(planningTreeConfigurationEO);

		LinkedList<Pair<BCnPlanningItemType, BCcDataId>> planningItemStack = new LinkedList<>();
		planningItemStack.add(new ImmutablePair<>(aPlanningItemType, aPlanningItemId));
		BCcPlanningTreeItemEO currentPlanningTreeItemEO;
		Pair<BCnPlanningItemType, BCcDataId> currentPair;
		BCnPlanningItemType currentPlanningItemType;
		BCcDataId currentItemId;

		while (!planningItemStack.isEmpty()) {
			currentPair = planningItemStack.removeLast();
			currentPlanningItemType = currentPair.getLeft();
			currentItemId = currentPair.getRight();

			currentPlanningTreeItemEO = planningTreeConfiguration.getPlanningTreeItemEO(currentItemId);

			if (currentPlanningTreeItemEO != null && currentPlanningTreeItemEO.isExpanded()) {
				currentPlanningTreeItemEO.setExpanded(false);

				switch (currentPlanningItemType) {
				case PLANNING_YEAR:

					BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(currentItemId, LockMode.NONE);
					planningYearEO.getPlanningInstrumentCollection()
							.forEach(pi -> planningItemStack.addLast(new ImmutablePair<>(
									BCnPlanningItemType.PLANNING_INSTRUMENT,
									pi.getPlanningInstrumentId())));
					break;
				case PLANNING_INSTRUMENT:

					for (BCcMonthlyPlanningInstrumentEO monthlyPlanningInstrumentEO : planningDAO.getMonthlyPlanningInstrumentList(currentItemId)) {
						planningItemStack.addLast(new ImmutablePair<>(
								BCnPlanningItemType.MONTHLY_PLANNING_INSTRUMENT,
								monthlyPlanningInstrumentEO.getMonthlyPlanningInstrumentId()));
					}
					for (BCcForecastPlanningInstrumentEO monthlyPlanningInstrumentEO : planningDAO.getForecastPlanningInstrumentList(currentItemId)) {
						planningItemStack.addLast(new ImmutablePair<>(
								BCnPlanningItemType.FORECAST_PLANNING_INSTRUMENT,
								monthlyPlanningInstrumentEO.getForecastPlanningInstrumentId()));
					}
					break;
				case MONTHLY_PLANNING_INSTRUMENT:

					for (BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO : planningDAO.getMonthlyPlanningInstrumentInputList(
							currentItemId)) {
						planningItemStack.addLast(new ImmutablePair<>(
								BCnPlanningItemType.MONTHLY_PLANNING_INSTRUMENT_INPUT,
								monthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId()));
					}
					break;
				case FORECAST_PLANNING_INSTRUMENT:
					for (BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO : planningDAO.getForecastPlanningInstrumentInputList(
							currentItemId)) {
						planningItemStack.addLast(new ImmutablePair<>(
								BCnPlanningItemType.FORECAST_PLANNING_INSTRUMENT_INPUT,
								forecastPlanningInstrumentInputEO.getPlanningInstrumentInputId()));
					}
					break;
				case MONTHLY_PLANNING_INSTRUMENT_INPUT:
				case FORECAST_PLANNING_INSTRUMENT_INPUT:
					break;
				case PLANNING_SHEET:
					throw new IllegalStateException("Planning sheet item cannote be collapsed or expanded");
				default:
					throw new IllegalStateException("Unknown planning item type");
				}
			}
		}

	}

	private BCcPlanningTreeConfigurationEO resolvePlanningTreeConfiguration(BCcDataId aPlanningTreeConfigurationId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningTreeConfigurationEO planningTreeConfigurationEO;
		if (aPlanningTreeConfigurationId != null) {
			planningTreeConfigurationEO = planningDAO.getPlanningTreeConfiguration(aPlanningTreeConfigurationId, LockMode.PESSIMISTIC_WRITE);
		}
		else {
			BCcUserEO userEO = systemDAO.getUser(getSessionUser().getUserId(), LockMode.NONE);
			List<BCcPlanningTreeConfigurationEO> planningTreeConfigurationList = planningDAO.getPlanningTreeConfigurationList(
					userEO,
					false,
					null,
					null,
					null);

			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			BCcPlanningTreeConfigurationEO newPlanningTreeConfigurationEO = new BCcPlanningTreeConfigurationEO();
			newPlanningTreeConfigurationEO.setUser(userEO);
			newPlanningTreeConfigurationEO.setCreatedAt(currentDate);
			newPlanningTreeConfigurationEO.setChangedAt(currentDate);

			planningTreeConfigurationEO = planningDAO.insertPlanningTreeConfiguration(newPlanningTreeConfigurationEO);

			if (!planningTreeConfigurationList.isEmpty()) {
				BCcPlanningTreeConfigurationEO sourcePlanningTreeConfigurationEO = planningDAO.getPlanningTreeConfiguration(
						planningTreeConfigurationList.get(0).getPlanningTreeConfigurationId(),
						LockMode.PESSIMISTIC_WRITE);

				sourcePlanningTreeConfigurationEO.getPlanningTreeItemCollection().stream()
						.filter(BCcPlanningTreeItemEO::isExpanded)
						.forEach(planningTreeItemEO -> {
							BCcPlanningTreeItemEO newPlanningTreeItemEO = new BCcPlanningTreeItemEO();
							newPlanningTreeItemEO.setPlanningTreeConfiguration(planningTreeConfigurationEO);
							newPlanningTreeItemEO.setPlanningYear(planningTreeItemEO.getPlanningYear());
							newPlanningTreeItemEO.setPlanningInstrument(planningTreeItemEO.getPlanningInstrument());
							newPlanningTreeItemEO.setForecastPlanningInstrument(planningTreeItemEO.getForecastPlanningInstrument());
							newPlanningTreeItemEO.setMonthlyPlanningInstrument(planningTreeItemEO.getMonthlyPlanningInstrument());
							newPlanningTreeItemEO.setPlanningInstrumentInput(planningTreeItemEO.getPlanningInstrumentInput());
							newPlanningTreeItemEO.setPlanningInstrumentVersion(planningTreeItemEO.getPlanningInstrumentVersion());
							newPlanningTreeItemEO.setExpanded(planningTreeItemEO.isExpanded());

							planningDAO.insertPlanningTreeItem(newPlanningTreeItemEO);
						});
			}
		}
		return planningTreeConfigurationEO;
	}

	private <T> BCcPlanningTreeItemEO createPlanningTreeConfigurationItem(
			BCcPlanningTreeConfigurationEO aPlanningTreeConfigurationEO,
			BiConsumer<BCcPlanningTreeItemEO, T> aItemSetter,
			T aItem,
			boolean aExpanded) {
		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPlanningTreeItemEO planningTreeItemEO = new BCcPlanningTreeItemEO();
		planningTreeItemEO.setPlanningTreeConfiguration(aPlanningTreeConfigurationEO);
		aItemSetter.accept(planningTreeItemEO, aItem);
		planningTreeItemEO.setExpanded(aExpanded);
		return planningDAO.insertPlanningTreeItem(planningTreeItemEO);
	}

	private BCcPlanningTreeItemEO createPlanningTreeConfigurationItem(
			BCcPlanningTreeConfigurationEO aPlanningTreeConfigurationEO,
			BCnPlanningItemType aPlanningItemType,
			BCcDataId aPlanningItemId,
			boolean aExpanded) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPlanningTreeItemEO planningTreeItemEO = new BCcPlanningTreeItemEO();
		planningTreeItemEO.setPlanningTreeConfiguration(aPlanningTreeConfigurationEO);
		planningTreeItemEO.setExpanded(aExpanded);

		switch (aPlanningItemType) {
		case PLANNING_YEAR:
			BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(aPlanningItemId, LockMode.NONE);
			planningTreeItemEO.setPlanningYear(planningYearEO);
			break;
		case PLANNING_INSTRUMENT:
			BCcPlanningInstrumentEO planningInstrumentEO = planningDAO.getPlanningInstrument(aPlanningItemId, LockMode.NONE);
			planningTreeItemEO.setPlanningInstrument(planningInstrumentEO);
			break;
		case MONTHLY_PLANNING_INSTRUMENT:
			BCcMonthlyPlanningInstrumentEO monthlyPlanningInstrumentEO = planningDAO.getMonthlyPlanningInstrument(aPlanningItemId, LockMode.NONE);
			planningTreeItemEO.setMonthlyPlanningInstrument(monthlyPlanningInstrumentEO);
			break;
		case MONTHLY_PLANNING_INSTRUMENT_INPUT:
			BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = planningDAO.getMonthlyPlanningInstrumentInput(
					aPlanningItemId,
					LockMode.NONE);
			planningTreeItemEO.setPlanningInstrumentInput(monthlyPlanningInstrumentInputEO);
			break;
		case FORECAST_PLANNING_INSTRUMENT:
			BCcForecastPlanningInstrumentEO forecastPlanningInstrumentEO = planningDAO.getForecastPlanningInstrument(
					aPlanningItemId,
					LockMode.NONE);
			planningTreeItemEO.setForecastPlanningInstrument(forecastPlanningInstrumentEO);
			break;
		case FORECAST_PLANNING_INSTRUMENT_INPUT:
			BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = planningDAO.getForecastPlanningInstrumentInput(
					aPlanningItemId,
					LockMode.NONE);
			planningTreeItemEO.setPlanningInstrumentInput(forecastPlanningInstrumentInputEO);
			break;
		case PLANNING_SHEET:
			throw new IllegalStateException("There cannot be any planning tree configuration item for planning item type: " + aPlanningItemType);
		default:
			throw new IllegalStateException("Unknown planning item type: " + aPlanningItemType);
		}
		BCcPlanningTreeItemEO reloadedPlanningTreeItemEO = planningDAO.insertPlanningTreeItem(planningTreeItemEO);
		return reloadedPlanningTreeItemEO;
	}

	/* Planning year */

	private List<BCiPlanningYearItemOTO> resolvePlanningYearItems(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			boolean aResolveChildren) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcPlanningYearEO> planningYearList = planningDAO.getPlanningYearList(null, null, null);

		List<BCiPlanningYearItemOTO> planningYearItemList = planningYearList.stream()
				.map(py -> resolvePlanningYearItem(aSessionUser, aPlanningTreeConfiguration, py, aResolveChildren))
				.sorted(Comparator.comparing(BCiPlanningYearItemOTO::getYear, Comparator.reverseOrder()))
				.collect(Collectors.toList());

		return planningYearItemList;
	}

	private BCiPlanningYearItemOTO resolvePlanningYearItem(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcPlanningYearEO aPlanningYearEO,
			boolean aResolveChildren) {

		BCcPlanningTreeItemEO planningTreeItemEO = aPlanningTreeConfiguration.getPlanningTreeItemEO(aPlanningYearEO.getPlanningYearId());
		boolean expanded = planningTreeItemEO != null && planningTreeItemEO.isExpanded();

		List<BCiPlanningTreeItemOTO> children;
		boolean isLeaf;
		if (aResolveChildren || expanded) {
			children = resolvePlanningYearChildrenList(
					aSessionUser,
					aPlanningTreeConfiguration,
					aPlanningYearEO.getPlanningYearId(),
					aResolveChildren);
			isLeaf = children.isEmpty();
		}
		else {
			children = null;
			BCiPlanningSecurityCondition planningSecurityCondition = planningSecurityResolver.resolvePlanningSecurityCondition(aSessionUser);
			Set<BCnPlanningInstrumentType> planningInstrumentTypeSet = planningSecurityCondition.getPlanningInstrumentTypeSet();

			isLeaf = aPlanningYearEO.getPlanningInstrumentCollection().stream()
					.noneMatch(pi -> planningInstrumentTypeSet == null || planningInstrumentTypeSet.contains(pi.getPlanningInstrumentType()));
		}

		return planningTOHelper.fillPlanningYearItemOTO(
				new BCcgdPlanningYearItemOTO(),
				aPlanningYearEO,
				expanded,
				isLeaf,
				children);
	}

	private List<BCiPlanningTreeItemOTO> resolvePlanningYearChildrenList(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcDataId aPlanningYearId,
			boolean aResolveChildren) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCiPlanningSecurityCondition planningSecurityCondition = planningSecurityResolver.resolvePlanningSecurityCondition(aSessionUser);
		Set<BCnPlanningInstrumentType> planningInstrumentTypeSet = planningSecurityCondition.getPlanningInstrumentTypeSet();

		BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(aPlanningYearId, LockMode.NONE);
		List<BCiPlanningTreeItemOTO> planningInstrumentItemList = planningYearEO.getPlanningInstrumentCollection().stream()
				.filter(pi -> planningInstrumentTypeSet == null || planningInstrumentTypeSet.contains(pi.getPlanningInstrumentType()))
				.map(pi -> resolvePlanningInstrumentItem(aSessionUser, aPlanningTreeConfiguration, pi, aResolveChildren))
				.collect(Collectors.toList());

		return planningInstrumentItemList;
	}

	/* Planning instrument */

	private BCiPlanningInstrumentItemOTO resolvePlanningInstrumentItem(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcPlanningInstrumentEO aPlanningInstrumentEO,
			boolean aResolveChildren) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningTreeItemEO planningTreeItemEO = aPlanningTreeConfiguration.getPlanningTreeItemEO(aPlanningInstrumentEO.getPlanningInstrumentId());
		boolean expanded = planningTreeItemEO != null && planningTreeItemEO.isExpanded();

		List<BCiPlanningTreeItemOTO> children;
		boolean isLeaf;
		if (aResolveChildren || expanded) {
			children = resolvePlanningInstrumentChildrenList(
					aSessionUser,
					aPlanningTreeConfiguration,
					aPlanningInstrumentEO.getPlanningInstrumentId(),
					aResolveChildren);
			isLeaf = children.isEmpty();
		}
		else {
			children = null;
			switch (aPlanningInstrumentEO.getPlanningInstrumentType()) {
			case VOLUME_FORECAST:
				isLeaf = planningDAO.getForecastPlanningInstrumentList(aPlanningInstrumentEO.getPlanningInstrumentId()).isEmpty();
				break;
			case POTENTIAL_BASED_VOLUME_PLANNING:
				isLeaf = planningDAO.getMonthlyPlanningInstrumentList(aPlanningInstrumentEO.getPlanningInstrumentId()).isEmpty();
				break;
			default:
				throw new IllegalStateException("Unexpected value: " + aPlanningInstrumentEO.getPlanningInstrumentType());
			}

		}

		return planningTOHelper.fillPlanningInstrumentItemOTO(
				new BCcgdPlanningInstrumentItemOTO(),
				aPlanningInstrumentEO,
				expanded,
				isLeaf,
				children);
	}

	private List<BCiPlanningTreeItemOTO> resolvePlanningInstrumentChildrenList(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcDataId aPlanningInstrumentId,
			boolean aResolveChildren) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningInstrumentEO planningInstrumentEO = planningDAO.getPlanningInstrument(aPlanningInstrumentId, LockMode.NONE);

		List<BCiPlanningTreeItemOTO> planningInstrumentItemList;
		switch (planningInstrumentEO.getPlanningInstrumentType()) {
		case VOLUME_FORECAST:
			List<BCcForecastPlanningInstrumentEO> forecastPlanningInstrumentList = planningDAO.getForecastPlanningInstrumentList(
					aPlanningInstrumentId);
			planningInstrumentItemList = forecastPlanningInstrumentList.stream()
					.sorted(Comparator.comparing(BCcForecastPlanningInstrumentEO::getForecastPeriodType))
					.map(fpi -> resolveForecastPlanningInstrumentItem(aSessionUser, aPlanningTreeConfiguration, fpi, aResolveChildren))
					.collect(Collectors.toList());
			break;
		case POTENTIAL_BASED_VOLUME_PLANNING:
			List<BCcMonthlyPlanningInstrumentEO> monthlyPlanningInstrumentList = planningDAO.getMonthlyPlanningInstrumentList(
					aPlanningInstrumentId);
			planningInstrumentItemList = monthlyPlanningInstrumentList.stream()
					.sorted(Comparator.comparing(BCcMonthlyPlanningInstrumentEO::getMonth))
					.map(mpi -> resolveMonthlyPlanningInstrumentItem(aSessionUser, aPlanningTreeConfiguration, mpi, aResolveChildren))
					.collect(Collectors.toList());
			break;
		default:
			throw new IllegalStateException("Unexpected value: " + planningInstrumentEO.getPlanningInstrumentType());
		}

		return planningInstrumentItemList;
	}

	/* Monthly planning instrument */

	private BCiMonthlyPlanningInstrumentItemOTO resolveMonthlyPlanningInstrumentItem(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcMonthlyPlanningInstrumentEO aMonthlyPlanningInstrumentEO,
			boolean aResolveChildren) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCnPermissionLevel planningInstrumentInputAddingPermissionLevel =
				planningSecurityResolver.resolveMonthlyPlanningInstrumentInputCreationPermissionLevel(
						aSessionUser,
						aMonthlyPlanningInstrumentEO.getMonthlyPlanningInstrumentId());

		BCcPlanningTreeItemEO planningTreeItemEO = aPlanningTreeConfiguration.getPlanningTreeItemEO(aMonthlyPlanningInstrumentEO.getMonthlyPlanningInstrumentId());
		boolean expanded = planningTreeItemEO != null && planningTreeItemEO.isExpanded();

		List<BCiPlanningTreeItemOTO> children;
		boolean isLeaf;
		if (aResolveChildren || expanded) {
			children = resolveMonthlyPlanningInstrumentChildrenList(aSessionUser,
					aPlanningTreeConfiguration,
					aMonthlyPlanningInstrumentEO.getMonthlyPlanningInstrumentId(), true);
			isLeaf = children.isEmpty();
		}
		else {
			children = null;
			Long monthlyPlanningInstrumentInputCount = planningDAO.getMonthlyPlanningInstrumentInputCount(aMonthlyPlanningInstrumentEO.getMonthlyPlanningInstrumentId());
			isLeaf = monthlyPlanningInstrumentInputCount == 0;
		}

		return planningTOHelper.fillMonthlyPlanningInstrumentItemOTO(
				new BCcgdMonthlyPlanningInstrumentItemOTO(),
				aMonthlyPlanningInstrumentEO,
				expanded,
				isLeaf,
				children,
				planningInstrumentInputAddingPermissionLevel);
	}

	private List<BCiPlanningTreeItemOTO> resolveMonthlyPlanningInstrumentChildrenList(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcDataId aMonthlyPlanningInstrumentId,
			boolean aResolveChildren) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcMonthlyPlanningInstrumentInputEO> monthlyPlanningInstrumentInputList = planningDAO.getMonthlyPlanningInstrumentInputList(
				aMonthlyPlanningInstrumentId);
		List<BCiPlanningTreeItemOTO> monthlyPlanningInstrumentInputItemList = monthlyPlanningInstrumentInputList.stream()
				.map(mpii -> resolveMonthlyPlanningInstrumentInputItem(aSessionUser, aPlanningTreeConfiguration, mpii, aResolveChildren))
				.collect(Collectors.toList());

		return monthlyPlanningInstrumentInputItemList;
	}

	/* Monthly planning instrument input */

	private BCiMonthlyPlanningInstrumentInputItemOTO resolveMonthlyPlanningInstrumentInputItem(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcMonthlyPlanningInstrumentInputEO aMonthlyPlanningInstrumentInputEO,
			boolean aResolveChildren) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCnPermissionLevel planningInstrumentInputModificationPermissionLevel =
				planningSecurityResolver.resolveMonthlyPlanningInstrumentInputModificationPermissionLevel(
						aSessionUser,
						aMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId());
		BCnPermissionLevel potentialVolumePlanCreationPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanCreationPermissionLevel(
				aSessionUser,
				aMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId());

		BCcPlanningTreeItemEO planningTreeItemEO = aPlanningTreeConfiguration.getPlanningTreeItemEO(aMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId());
		boolean expanded = planningTreeItemEO != null && planningTreeItemEO.isExpanded();

		List<BCiPlanningTreeItemOTO> children;
		boolean isLeaf;
		if (aResolveChildren || expanded) {
			children = resolveMonthlyPlanningInstrumentInputChildrenList(
					aSessionUser,
					aMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId());
			isLeaf = children.isEmpty();
		}
		else {
			children = null;
			List<BCcPlanningSheetEO> planningSheetList = planningDAO.getPlanningSheetList(aMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId());
			isLeaf = planningSheetList.stream().noneMatch(ps -> BCnPlanningSheetType.POTENTIAL_VOLUME.equals(ps.getPlanningSheetType()));
		}

		return planningTOHelper.fillMonthlyPlanningInstrumentInputItemOTO(
				new BCcgdMonthlyPlanningInstrumentInputItemOTO(),
				aMonthlyPlanningInstrumentInputEO,
				expanded,
				isLeaf,
				children,
				planningInstrumentInputModificationPermissionLevel, potentialVolumePlanCreationPermissionLevel);
	}

	private List<BCiPlanningTreeItemOTO> resolveMonthlyPlanningInstrumentInputChildrenList(
			BCiSessionUser aSessionUser,
			BCcDataId aMonthlyPlanningInstrumentInputId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = planningDAO.getMonthlyPlanningInstrumentInput(
				aMonthlyPlanningInstrumentInputId,
				LockMode.NONE);
		List<BCiPlanningTreeItemOTO> planningSheetItemList = resolvePlanningSheetList(
				aSessionUser,
				monthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId(),
				Set.of(BCnPlanningSheetType.POTENTIAL_VOLUME));
		return planningSheetItemList;
	}

	private BCiForecastPlanningInstrumentItemOTO resolveForecastPlanningInstrumentItem(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcForecastPlanningInstrumentEO aForecastPlanningInstrumentEO,
			boolean aResolveChildren) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCnPermissionLevel planningInstrumentInputAddingPermissionLevel =
				planningSecurityResolver.resolveForecastPlanningInstrumentInputCreationPermissionLevel(
						aSessionUser,
						aForecastPlanningInstrumentEO.getForecastPlanningInstrumentId());

		BCcPlanningTreeItemEO planningTreeItemEO = aPlanningTreeConfiguration.getPlanningTreeItemEO(aForecastPlanningInstrumentEO.getForecastPlanningInstrumentId());
		boolean expanded = planningTreeItemEO != null && planningTreeItemEO.isExpanded();

		List<BCiPlanningTreeItemOTO> children;
		boolean isLeaf;
		if (aResolveChildren || expanded) {
			children = resolveForecastPlanningInstrumentChildrenList(
					aSessionUser,
					aPlanningTreeConfiguration,
					aForecastPlanningInstrumentEO.getForecastPlanningInstrumentId(),
					true);
			isLeaf = children.isEmpty();
		}
		else {
			children = null;
			Long forecastPlanningInstrumentInputCount = planningDAO.getForecastPlanningInstrumentInputCount(aForecastPlanningInstrumentEO.getForecastPlanningInstrumentId());
			isLeaf = forecastPlanningInstrumentInputCount == 0;
		}

		return planningTOHelper.fillForecastPlanningInstrumentItemOTO(
				new BCcgdForecastPlanningInstrumentItemOTO(),
				aForecastPlanningInstrumentEO,
				expanded,
				isLeaf,
				children,
				planningInstrumentInputAddingPermissionLevel);
	}

	private List<BCiPlanningTreeItemOTO> resolveForecastPlanningInstrumentChildrenList(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcDataId aForecastPlanningInstrumentId,
			boolean aResolveChildren) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcForecastPlanningInstrumentInputEO> forecastPlanningInstrumentInputList = planningDAO.getForecastPlanningInstrumentInputList(
				aForecastPlanningInstrumentId);
		List<BCiPlanningTreeItemOTO> forecastPlanningInstrumentInputItemList = forecastPlanningInstrumentInputList.stream()
				.map(mpii -> resolveForecastPlanningInstrumentInputItem(aSessionUser, aPlanningTreeConfiguration, mpii, aResolveChildren))
				.collect(Collectors.toList());

		return forecastPlanningInstrumentInputItemList;
	}

	private BCiForecastPlanningInstrumentInputItemOTO resolveForecastPlanningInstrumentInputItem(
			BCiSessionUser aSessionUser,
			BCcPlanningTreeConfiguration aPlanningTreeConfiguration,
			BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO,
			boolean aResolveChildren) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCnPermissionLevel planningInstrumentInputModificationPermissionLevel =
				planningSecurityResolver.resolveForecastPlanningInstrumentInputModificationPermissionLevel(
						aSessionUser,
						aForecastPlanningInstrumentInputEO.getPlanningInstrumentInputId());
		BCnPermissionLevel volumeForecastPlanCreationPermissionLevel = volumeForecastPlanningSecurityResolver.resolveVolumeForecastPlanCreationPermissionLevel(
				aSessionUser,
				aForecastPlanningInstrumentInputEO.getPlanningInstrumentInputId());

		BCcPlanningTreeItemEO planningTreeItemEO = aPlanningTreeConfiguration.getPlanningTreeItemEO(aForecastPlanningInstrumentInputEO.getPlanningInstrumentInputId());
		boolean expanded = planningTreeItemEO != null && planningTreeItemEO.isExpanded();

		List<BCiPlanningTreeItemOTO> children;
		boolean isLeaf;
		if (aResolveChildren || expanded) {
			children = resolveForecastPlanningInstrumentInputChildrenList(
					aSessionUser,
					aForecastPlanningInstrumentInputEO.getPlanningInstrumentInputId());
			isLeaf = children.isEmpty();
		}
		else {
			children = null;
			List<BCcPlanningSheetEO> planningSheetList = planningDAO.getPlanningSheetList(aForecastPlanningInstrumentInputEO.getPlanningInstrumentInputId());
			isLeaf = planningSheetList.stream().noneMatch(ps -> BCnPlanningSheetType.VOLUME.equals(ps.getPlanningSheetType()));
		}

		return planningTOHelper.fillForecastPlanningInstrumentInputItemOTO(
				new BCcgdForecastPlanningInstrumentInputItemOTO(),
				aForecastPlanningInstrumentInputEO,
				expanded,
				isLeaf,
				children,
				planningInstrumentInputModificationPermissionLevel,
				volumeForecastPlanCreationPermissionLevel);
	}

	private List<BCiPlanningTreeItemOTO> resolveForecastPlanningInstrumentInputChildrenList(
			BCiSessionUser aSessionUser,
			BCcDataId aForecastPlanningInstrumentInputId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = planningDAO.getForecastPlanningInstrumentInput(
				aForecastPlanningInstrumentInputId,
				LockMode.NONE);

		List<BCiPlanningTreeItemOTO> planningSheetItemList = resolvePlanningSheetList(
				aSessionUser,
				forecastPlanningInstrumentInputEO.getPlanningInstrumentInputId(),
				Set.of(BCnPlanningSheetType.VOLUME));
		return planningSheetItemList;
	}

	private List<BCiPlanningTreeItemOTO> resolvePlanningSheetList(
			BCiSessionUser aSessionUser,
			BCcDataId aPlanningInstrumentInputId,
			Set<BCnPlanningSheetType> aSupportedPlanningSheetTypeSet) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcPlanningSheetEO> planningSheetList = planningDAO.getPlanningSheetList(aPlanningInstrumentInputId);
		List<BCcPlanningSheetUserRelationEO> planningSheetUserRelationList = planningDAO.getPlanningSheetUserRelationList(
				aSessionUser.getUserId(),
				true,
				null,
				null);

		Set<BCcDataId> favouritePlanningSheetSet = planningSheetUserRelationList.stream().map(BCcPlanningSheetUserRelationEO::getPlanningSheetId).collect(
				Collectors.toSet());
		List<BCiPlanningTreeItemOTO> planningSheetItemList = new ArrayList<>();
		for (BCcPlanningSheetEO planningSheetEO : planningSheetList) {
			if (!aSupportedPlanningSheetTypeSet.contains(planningSheetEO.getPlanningSheetType())) {
				continue;
			}

			String planningSheetName = null;
			boolean isFavourite = favouritePlanningSheetSet.contains(planningSheetEO.getPlanningSheetId());
			BCnPermissionLevel viewPlanningSheetPermissionLevel = BCnPermissionLevel.HIDDEN;
			BCnPermissionLevel favouriteTogglingPermissionLevel = planningSecurityResolver.resolvePlanningSheetFavouriteFlagTogglingPermissionLevel(
					aSessionUser,
					planningSheetEO.getPlanningSheetId());

			BCnPlanningSheetType planningSheetType = planningSheetEO.getPlanningSheetType();
			BCiPlanningSheetItemOTO planningSheetItemOTO;
			if (BCnPlanningSheetType.POTENTIAL_VOLUME.equals(planningSheetType)) {
				planningSheetName = volumePlanningCoreService.resolvePotentialVolumePlanningSheetName(planningSheetEO.getPlanningSheetId());
				viewPlanningSheetPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanViewingPermissionLevel(
						aSessionUser,
						planningSheetEO.getPlanningSheetId());
			}
			else if (BCnPlanningSheetType.VOLUME.equals(planningSheetType) && isForecastPlanningSheet(planningSheetEO)) {
				viewPlanningSheetPermissionLevel = volumeForecastPlanningSecurityResolver.resolveVolumeForecastPlanViewingPermissionLevel(
						aSessionUser,
						planningSheetEO.getPlanningSheetId());
				planningSheetName = volumePlanningCoreService.resolveVolumePlanningSheetName(planningSheetEO.getPlanningSheetId());
			}

			planningSheetItemOTO = planningTOHelper.fillPlanningSheetItemOTO(
					new BCcgdPlanningSheetItemOTO(),
					planningSheetEO,
					planningSheetName,
					isFavourite,
					viewPlanningSheetPermissionLevel,
					favouriteTogglingPermissionLevel);

			planningSheetItemList.add(planningSheetItemOTO);
		}

		return planningSheetItemList;
	}

	private List<BCiPlanningSheetVisitHistoryItemOTO> resolvePlanningSheetVisitHistoryItems(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcPlanningSheetUserRelationEO> planningSheetUserRelationList = planningDAO.getPlanningSheetUserRelationList(
				aSessionUser.getUserId(),
				null,
				true,
				PLANNING_SHEET_VISIT_HISTORY_COUNT);

		List<BCiPlanningSheetVisitHistoryItemOTO> planningSheetVisitHistoryItemList = resolvePlanningSheetItemList(
				aSessionUser,
				planningSheetUserRelationList,
				planningTOHelper::fillPlanningSheetVisitHistoryItemOTO,
				BCcgdPlanningSheetVisitHistoryItemOTO::new,
				BCcPlanningSheetUserRelationEO::getPlanningSheet);

		return planningSheetVisitHistoryItemList;
	}

	private List<BCiFavouritePlanningSheetItemOTO> resolveFavouritePlanningSheetItems(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcPlanningSheetUserRelationEO> planningSheetUserRelationList = planningDAO.getPlanningSheetUserRelationList(
				aSessionUser.getUserId(),
				true,
				null,
				null);

		List<BCiFavouritePlanningSheetItemOTO> favouritePlanningSheetItemList = resolvePlanningSheetItemList(
				aSessionUser,
				planningSheetUserRelationList,
				planningTOHelper::fillFavouritePlanningSheetItem,
				BCcgdFavouritePlanningSheetItemOTO::new,
				BCcPlanningSheetUserRelationEO::getPlanningSheet);
		return favouritePlanningSheetItemList;
	}

	private List<BCiPublishedPlanningSheetItemOTO> resolvePublishedPlanningSheetItems(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCiPlanningSecurityCondition planningSecurityCondition = planningSecurityResolver.resolvePlanningSecurityCondition(aSessionUser);
		Set<BCnPlanningSheetType> planningSheetTypeSet = planningSecurityCondition.getPlanningSheetTypeSet();

		Stream<Pair<Date, BCcPlanningSheetEO>> potentialVolumePlanningSheetStream = Stream.empty();
		if (planningSheetTypeSet == null || planningSheetTypeSet.contains(BCnPlanningSheetType.POTENTIAL_VOLUME)) {
			List<BCcPotentialVolumePlanningSheetEO> potentialVolumePlanningSheetList = planningDAO.getPotentialVolumePlanningSheetList(
					null,
					null,
					BCnPotentialVolumePlanningSheetState.PUBLISHED,
					false,
					PUBLISHED_PLANNING_SHEET_COUNT);
			potentialVolumePlanningSheetStream = potentialVolumePlanningSheetList.stream()
					.map(e -> new ImmutablePair<>(e.getPotentialVolumePlanningSheetStateChangedAt(), e));
		}
		Stream<Pair<Date, BCcPlanningSheetEO>> volumePlanningSheetStream = Stream.empty();
		if (planningSheetTypeSet == null || planningSheetTypeSet.contains(BCnPlanningSheetType.VOLUME)) {
			List<BCcVolumePlanningSheetEO> volumePlanningSheetList = planningDAO.getVolumePlanningSheetList(
					null,
					planningSecurityCondition.getPlanningInstrumentTypeSet(),
					true,
					null,
					null,
					null,
					false,
					PUBLISHED_PLANNING_SHEET_COUNT);
			volumePlanningSheetStream = volumePlanningSheetList.stream()
					.map(e -> new ImmutablePair<>(e.getLastVolumePlanningSheetDwhTransmission().getDwhTransmissionDate(), e));
		}

		List<BCcPlanningSheetEO> planningSheetList = Stream.concat(potentialVolumePlanningSheetStream, volumePlanningSheetStream)
				.sorted(Comparator.comparing(Pair::getLeft, Comparator.reverseOrder()))
				.map(Pair::getRight)
				.limit(PUBLISHED_PLANNING_SHEET_COUNT)
				.collect(Collectors.toList());

		List<BCiPublishedPlanningSheetItemOTO> publishedPlanningSheetItemList = resolvePlanningSheetItemList(
				aSessionUser,
				planningSheetList,
				(aPlanningSheetItemOTO, aPlanningSheetRelatedData, aPlanningSheetFullName, aViewPlanningSheetPermissionLevel, aFavouriteTogglingPermissionLevel) -> {
					BCcPlanningSheetUserRelationEO planningSheetUserRelationEO = planningDAO.findPlanningSheetUserRelation(
							aSessionUser.getUserId(),
							aPlanningSheetRelatedData.getPlanningSheetId());

					return planningTOHelper.fillPublishedPlanningSheetItem(
							aPlanningSheetItemOTO,
							aPlanningSheetRelatedData,
							aPlanningSheetFullName,
							planningSheetUserRelationEO != null && planningSheetUserRelationEO.isFavourite(),
							aViewPlanningSheetPermissionLevel,
							aFavouriteTogglingPermissionLevel);
				},
				BCcgdPublishedPlanningSheetItemOTO::new,
				Function.identity());

		return publishedPlanningSheetItemList;
	}

	private <T extends BCiCommonPlanningSheetItemOTO, S extends T, R> List<T> resolvePlanningSheetItemList(
			BCiSessionUser aSessionUser,
			List<R> aPlanningSheetUserRelationList,
			BCiPlanningSheetItemResolver<T, S, R> aResolver,
			Supplier<S> aTOResolver,
			Function<R, BCcPlanningSheetEO> aPlanningSheetResolver) {

		BCiPlanningSecurityCondition planningSecurityCondition = planningSecurityResolver.resolvePlanningSecurityCondition(aSessionUser);
		Set<BCnPlanningSheetType> planningSheetTypeSet = planningSecurityCondition.getPlanningSheetTypeSet();

		List<T> planningSheetItemList = new ArrayList<>(aPlanningSheetUserRelationList.size());
		for (R planningSheetRelatedData : aPlanningSheetUserRelationList) {

			BCcPlanningSheetEO planningSheetEO = aPlanningSheetResolver.apply(planningSheetRelatedData);
			if (planningSheetTypeSet != null && !planningSheetTypeSet.contains(planningSheetEO.getPlanningSheetType())) {
				continue;
			}

			String planningSheetName = null;
			BCnPermissionLevel favouriteTogglingPermissionLevel = planningSecurityResolver.resolvePlanningSheetFavouriteFlagTogglingPermissionLevel(
					aSessionUser,
					planningSheetEO.getPlanningSheetId());
			BCnPermissionLevel viewPlanningSheetPermissionLevel = BCnPermissionLevel.HIDDEN;
			if (BCnPlanningSheetType.POTENTIAL_VOLUME.equals(planningSheetEO.getPlanningSheetType())) {
				planningSheetName = volumePlanningCoreService.resolvePotentialVolumePlanningSheetName(planningSheetEO.getPlanningSheetId());
				viewPlanningSheetPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanViewingPermissionLevel(
						aSessionUser,
						planningSheetEO.getPlanningSheetId());
			}
			else if (BCnPlanningSheetType.VOLUME.equals(planningSheetEO.getPlanningSheetType()) && isForecastPlanningSheet(planningSheetEO)) {
				viewPlanningSheetPermissionLevel = volumeForecastPlanningSecurityResolver.resolveVolumeForecastPlanViewingPermissionLevel(
						aSessionUser,
						planningSheetEO.getPlanningSheetId());
				planningSheetName = volumePlanningCoreService.resolveVolumePlanningSheetName(planningSheetEO.getPlanningSheetId());
			}

			T planningSheetItemOTO = aResolver.resolve(
					aTOResolver.get(),
					planningSheetRelatedData,
					planningSheetName,
					viewPlanningSheetPermissionLevel,
					favouriteTogglingPermissionLevel);

			planningSheetItemList.add(planningSheetItemOTO);
		}

		return planningSheetItemList;
	}

	private boolean isForecastPlanningSheet(BCcPlanningSheetEO aPlanningSheetEO) {
		BCcPlanningInstrumentInputEO planningInstrumentInputEO;
		if (aPlanningSheetEO.getPlanningInstrumentVersion() != null) {
			planningInstrumentInputEO = aPlanningSheetEO.getPlanningInstrumentVersion().getPlanningInstrumentInput();
		}
		else {
			planningInstrumentInputEO = aPlanningSheetEO.getPlanningInstrumentInput();
		}
		if (planningInstrumentInputEO == null) {
			return false;
		}

		BCcPlanningInstrumentEO planningInstrumentEO = planningInstrumentInputEO.getPlanningInstrument();
		return BCnPlanningInstrumentType.VOLUME_FORECAST.equals(planningInstrumentEO.getPlanningInstrumentType());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.CREATE_PLANNING_YEAR)
	public BCiPlanningYearItemOTO createNextPlanningYear(BCcDataId aPlanningTreeConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningTreeConfigurationEO planningTreeConfigurationEO = planningDAO.getPlanningTreeConfiguration(
				aPlanningTreeConfigurationId,
				LockMode.NONE);

		List<BCcPlanningYearEO> planningYearList = planningDAO.getPlanningYearList(null, null, null);

		OptionalInt lastYear = planningYearList.stream()
				.mapToInt(BCcPlanningYearEO::getYear)
				.max();

		Integer newYear;
		if (lastYear.isPresent()) {
			newYear = lastYear.getAsInt() + 1;
		}
		else {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			BCcDayMonthYear locDayMonthYearOfDate = BCsDateTimeUtils.createDayMonthYearOfDate(
					currentDate,
					sessionUser.getCurrentTimeZone(),
					sessionUser.getCurrentLocale());
			newYear = locDayMonthYearOfDate.getYear();
		}

		BCcPlanningYearEO planningYearEO = new BCcPlanningYearEO();
		planningYearEO.setYear(newYear);

		BCcPlanningYearEO reloadedPlanningYearEO = planningDAO.insertPlanningYear(planningYearEO);

		BCiPlanningInstrumentItemOTO potentialVolumePlanningInstrumentItemOTO = createPotentialVolumePlanningInstrument(
				reloadedPlanningYearEO,
				planningTreeConfigurationEO);
		BCiPlanningInstrumentItemOTO volumeForecastPlanningInstrumentItemOTO = createVolumeForecastPlanningInstrument(
				reloadedPlanningYearEO,
				planningTreeConfigurationEO);

		BCiPlanningYearItemOTO planningYearItemOTO = planningTOHelper.fillPlanningYearItemOTO(
				new BCcgdPlanningYearItemOTO(),
				reloadedPlanningYearEO,
				true,
				false,
				List.of(
						potentialVolumePlanningInstrumentItemOTO,
						volumeForecastPlanningInstrumentItemOTO));

		createPlanningTreeConfigurationItem(
				planningTreeConfigurationEO,
				BCcPlanningTreeItemEO::setPlanningYear,
				reloadedPlanningYearEO,
				true);

		budgetCoreService.generateBaselineBudgetContextsForPlanningYear(reloadedPlanningYearEO.getPlanningYearId());

		return planningYearItemOTO;
	}

	private BCiPlanningInstrumentItemOTO createPotentialVolumePlanningInstrument(
			BCcPlanningYearEO aPlanningYearEO,
			BCcPlanningTreeConfigurationEO aPlanningTreeConfigurationEO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningInstrumentEO planningInstrumentEO = new BCcPlanningInstrumentEO();
		planningInstrumentEO.setPlanningYear(aPlanningYearEO);
		planningInstrumentEO.setPlanningInstrumentType(BCnPlanningInstrumentType.POTENTIAL_BASED_VOLUME_PLANNING);

		BCcPlanningInstrumentEO reloadedPlanningInstrumentEO = planningDAO.insertPlanningInstrument(planningInstrumentEO);

		List<BCiPlanningTreeItemOTO> monthlyPlanningInstrumentItemList = new ArrayList<>(12);
		for (BCnPlanningMonth planningMonth : BCnPlanningMonth.values()) {

			BCcMonthlyPlanningInstrumentEO monthlyPlanningInstrumentEO = new BCcMonthlyPlanningInstrumentEO();
			monthlyPlanningInstrumentEO.setPlanningInstrument(reloadedPlanningInstrumentEO);
			monthlyPlanningInstrumentEO.setMonth(planningMonth);

			BCcMonthlyPlanningInstrumentEO reloadedMonthlyPlanningInstrumentEO
					= planningDAO.insertMonthlyPlanningInstrument(monthlyPlanningInstrumentEO);

			BCnPermissionLevel planningInstrumentInputCreationPermissionLevel = planningSecurityResolver.resolveMonthlyPlanningInstrumentInputCreationPermissionLevel(
					sessionUser,
					reloadedMonthlyPlanningInstrumentEO.getMonthlyPlanningInstrumentId());

			BCiMonthlyPlanningInstrumentItemOTO monthlyPlanningInstrumentItemOTO = planningTOHelper.fillMonthlyPlanningInstrumentItemOTO(
					new BCcgdMonthlyPlanningInstrumentItemOTO(),
					reloadedMonthlyPlanningInstrumentEO,
					false,
					true,
					Collections.emptyList(),
					planningInstrumentInputCreationPermissionLevel);
			monthlyPlanningInstrumentItemList.add(monthlyPlanningInstrumentItemOTO);
		}

		BCiPlanningInstrumentItemOTO planningInstrumentItemOTO = planningTOHelper.fillPlanningInstrumentItemOTO(
				new BCcgdPlanningInstrumentItemOTO(),
				reloadedPlanningInstrumentEO,
				true,
				false,
				monthlyPlanningInstrumentItemList);

		createPlanningTreeConfigurationItem(
				aPlanningTreeConfigurationEO,
				BCcPlanningTreeItemEO::setPlanningInstrument,
				reloadedPlanningInstrumentEO,
				true);

		return planningInstrumentItemOTO;
	}

	private BCiPlanningInstrumentItemOTO createVolumeForecastPlanningInstrument(
			BCcPlanningYearEO aPlanningYearEO,
			BCcPlanningTreeConfigurationEO aPlanningTreeConfigurationEO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningInstrumentEO planningInstrumentEO = new BCcPlanningInstrumentEO();
		planningInstrumentEO.setPlanningYear(aPlanningYearEO);
		planningInstrumentEO.setPlanningInstrumentType(BCnPlanningInstrumentType.VOLUME_FORECAST);

		BCcPlanningInstrumentEO reloadedPlanningInstrumentEO = planningDAO.insertPlanningInstrument(planningInstrumentEO);

		List<BCiPlanningTreeItemOTO> forecastPlanningInstrumentItemList = new ArrayList<>(12);
		for (BCnForecastPeriodType forecastPeriodType : BCnForecastPeriodType.values()) {

			BCcForecastPlanningInstrumentEO forecastPlanningInstrumentEO = new BCcForecastPlanningInstrumentEO();
			forecastPlanningInstrumentEO.setPlanningInstrument(reloadedPlanningInstrumentEO);
			forecastPlanningInstrumentEO.setForecastPeriodType(forecastPeriodType);

			BCcForecastPlanningInstrumentEO reloadedForecastPlanningInstrumentEO
					= planningDAO.insertForecastPlanningInstrument(forecastPlanningInstrumentEO);

			BCnPermissionLevel planningInstrumentInputCreationPermissionLevel = planningSecurityResolver.resolveForecastPlanningInstrumentInputCreationPermissionLevel(
					sessionUser,
					reloadedForecastPlanningInstrumentEO.getForecastPlanningInstrumentId());

			BCiForecastPlanningInstrumentItemOTO forecastPlanningInstrumentItemOTO = planningTOHelper.fillForecastPlanningInstrumentItemOTO(
					new BCcgdForecastPlanningInstrumentItemOTO(),
					reloadedForecastPlanningInstrumentEO,
					false,
					true,
					Collections.emptyList(),
					planningInstrumentInputCreationPermissionLevel);
			forecastPlanningInstrumentItemList.add(forecastPlanningInstrumentItemOTO);
		}

		BCiPlanningInstrumentItemOTO planningInstrumentItemOTO = planningTOHelper.fillPlanningInstrumentItemOTO(
				new BCcgdPlanningInstrumentItemOTO(),
				reloadedPlanningInstrumentEO,
				true,
				false,
				forecastPlanningInstrumentItemList);

		createPlanningTreeConfigurationItem(
				aPlanningTreeConfigurationEO,
				BCcPlanningTreeItemEO::setPlanningInstrument,
				reloadedPlanningInstrumentEO,
				true);

		return planningInstrumentItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.CREATE_MONTHLY_PLANNING_INSTRUMENT_INPUT, paramName = "aNewMonthlyPlanningInstrumentInputITO.monthlyPlanningInstrumentId")
	public BCiMonthlyPlanningInstrumentInputItemOTO createMonthlyPlanningInstrumentInput(
			BCiNewMonthlyPlanningInstrumentInputITO aNewMonthlyPlanningInstrumentInputITO,
			BCcDataId aPlanningTreeConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningTreeConfigurationEO planningTreeConfigurationEO = planningDAO.getPlanningTreeConfiguration(
				aPlanningTreeConfigurationId,
				LockMode.NONE);

		BCcMonthlyPlanningInstrumentEO monthlyPlanningInstrumentEO = planningDAO.getMonthlyPlanningInstrument(
				aNewMonthlyPlanningInstrumentInputITO.getMonthlyPlanningInstrumentId(),
				LockMode.NONE);

		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = new BCcMonthlyPlanningInstrumentInputEO();

		updateMonthlyPlanningInstrumentInputData(
				aNewMonthlyPlanningInstrumentInputITO,
				monthlyPlanningInstrumentInputEO);

		monthlyPlanningInstrumentInputEO.setMonthlyPlanningInstrument(monthlyPlanningInstrumentEO);
		monthlyPlanningInstrumentInputEO.setPlanningInstrument(monthlyPlanningInstrumentEO.getPlanningInstrument());
		monthlyPlanningInstrumentInputEO.setVolumeBasisVersion(null);
		monthlyPlanningInstrumentInputEO.setInputComment(null);
		monthlyPlanningInstrumentInputEO.setFinal(false);

		BCcMonthlyPlanningInstrumentInputEO reloadedMonthlyPlanningInstrumentInputEO = planningDAO.insertMonthlyPlanningInstrumentInput(
				monthlyPlanningInstrumentInputEO);

		BCnPermissionLevel planningInstrumentInputModificationPermissionLevel = planningSecurityResolver.resolveMonthlyPlanningInstrumentInputModificationPermissionLevel(
				sessionUser,
				reloadedMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId());
		BCnPermissionLevel potentialVolumePlanCreationPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanCreationPermissionLevel(
				sessionUser,
				reloadedMonthlyPlanningInstrumentInputEO.getPlanningInstrumentInputId());

		BCiMonthlyPlanningInstrumentInputItemOTO monthlyPlanningInstrumentInputItemOTO = planningTOHelper.fillMonthlyPlanningInstrumentInputItemOTO(
				new BCcgdMonthlyPlanningInstrumentInputItemOTO(),
				reloadedMonthlyPlanningInstrumentInputEO,
				true,
				true,
				Collections.emptyList(),
				planningInstrumentInputModificationPermissionLevel,
				potentialVolumePlanCreationPermissionLevel);

		createPlanningTreeConfigurationItem(
				planningTreeConfigurationEO,
				BCcPlanningTreeItemEO::setPlanningInstrumentInput,
				reloadedMonthlyPlanningInstrumentInputEO,
				true);

		return monthlyPlanningInstrumentInputItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.MODIFY_MONTHLY_PLANNING_INSTRUMENT_INPUT, paramName = "aChangedMonthlyPlanningInstrumentInputITO.monthlyPlanningInstrumentInputId")
	public BCiMonthlyPlanningInstrumentInputItemOTO modifyMonthlyPlanningInstrumentInput(
			BCiChangedMonthlyPlanningInstrumentInputITO aChangedMonthlyPlanningInstrumentInputITO,
			BCcDataId aPlanningTreeConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningTreeConfigurationEO planningTreeConfigurationEO = planningDAO.getPlanningTreeConfiguration(
				aPlanningTreeConfigurationId,
				LockMode.NONE);
		BCcPlanningTreeConfiguration planningTreeConfiguration = new BCcPlanningTreeConfiguration(planningTreeConfigurationEO);

		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = planningDAO.getMonthlyPlanningInstrumentInput(
				aChangedMonthlyPlanningInstrumentInputITO.getMonthlyPlanningInstrumentInputId(),
				LockMode.NONE);

		updateMonthlyPlanningInstrumentInputData(
				aChangedMonthlyPlanningInstrumentInputITO,
				monthlyPlanningInstrumentInputEO);

		monthlyPlanningInstrumentInputEO.setChangeTimestamp(aChangedMonthlyPlanningInstrumentInputITO.getChangeTimestamp());

		return resolveMonthlyPlanningInstrumentInputItem(
				sessionUser,
				planningTreeConfiguration,
				monthlyPlanningInstrumentInputEO,
				false);
	}

	private boolean updateMonthlyPlanningInstrumentInputData(
			BCiMonthlyPlanningInstrumentInputITO aMonthlyPlanningInstrumentInputITO,
			BCcMonthlyPlanningInstrumentInputEO aMonthlyPlanningInstrumentInputEO) {

		boolean changed = updateValue(
				aMonthlyPlanningInstrumentInputITO.getInputName(),
				aMonthlyPlanningInstrumentInputEO.getInputName(),
				aMonthlyPlanningInstrumentInputEO::setInputName,
				false);

		return changed;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.CREATE_FORECAST_PLANNING_INSTRUMENT_INPUT, paramName = "aNewForecastPlanningInstrumentInputITO.forecastPlanningInstrumentId")
	public BCiForecastPlanningInstrumentInputItemOTO createForecastPlanningInstrumentInput(
			BCiNewForecastPlanningInstrumentInputITO aNewForecastPlanningInstrumentInputITO,
			BCcDataId aPlanningTreeConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningTreeConfigurationEO planningTreeConfigurationEO = planningDAO.getPlanningTreeConfiguration(
				aPlanningTreeConfigurationId,
				LockMode.NONE);

		BCcForecastPlanningInstrumentEO forecastPlanningInstrumentEO = planningDAO.getForecastPlanningInstrument(
				aNewForecastPlanningInstrumentInputITO.getForecastPlanningInstrumentId(),
				LockMode.NONE);

		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = new BCcForecastPlanningInstrumentInputEO();

		updateForecastPlanningInstrumentInputData(
				aNewForecastPlanningInstrumentInputITO,
				forecastPlanningInstrumentInputEO);

		forecastPlanningInstrumentInputEO.setForecastPlanningInstrument(forecastPlanningInstrumentEO);
		forecastPlanningInstrumentInputEO.setPlanningInstrument(forecastPlanningInstrumentEO.getPlanningInstrument());
		forecastPlanningInstrumentInputEO.setVolumeBasisVersion(null);
		forecastPlanningInstrumentInputEO.setInputComment(null);
		forecastPlanningInstrumentInputEO.setFinal(false);

		planningDAO.insertForecastPlanningInstrumentInput(forecastPlanningInstrumentInputEO);

		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = new BCcPlanningInstrumentVersionEO();
		planningInstrumentVersionEO.setFinal(false);
		planningInstrumentVersionEO.setTransmittedToDwh(false);
		planningInstrumentVersionEO.setPlanningInstrumentInput(forecastPlanningInstrumentInputEO);
		planningInstrumentVersionEO.setVersionName(BCsLocalizator.getText(BCrgSDBPBundle.FACADE_PLANNING_DEFAULTINSTRUMENTVERSIONNAME));
		planningInstrumentVersionEO.setVersionComment(null);

		planningDAO.insertPlanningInstrumentVersion(planningInstrumentVersionEO);

		BCnPermissionLevel planningInstrumentInputModificationPermissionLevel = planningSecurityResolver.resolveForecastPlanningInstrumentInputModificationPermissionLevel(
				sessionUser,
				forecastPlanningInstrumentInputEO.getPlanningInstrumentInputId());
		BCnPermissionLevel forecastPlanCreationPermissionLevel = volumeForecastPlanningSecurityResolver.resolveVolumeForecastPlanCreationPermissionLevel(
				sessionUser,
				forecastPlanningInstrumentInputEO.getPlanningInstrumentInputId());

		BCiForecastPlanningInstrumentInputItemOTO forecastPlanningInstrumentInputItemOTO = planningTOHelper.fillForecastPlanningInstrumentInputItemOTO(
				new BCcgdForecastPlanningInstrumentInputItemOTO(),
				forecastPlanningInstrumentInputEO,
				true,
				true,
				Collections.emptyList(),
				planningInstrumentInputModificationPermissionLevel,
				forecastPlanCreationPermissionLevel);

		createPlanningTreeConfigurationItem(
				planningTreeConfigurationEO,
				BCcPlanningTreeItemEO::setPlanningInstrumentInput,
				forecastPlanningInstrumentInputEO,
				true);

		return forecastPlanningInstrumentInputItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.MODIFY_FORECAST_PLANNING_INSTRUMENT_INPUT, paramName = "aChangedForecastPlanningInstrumentInputITO.forecastPlanningInstrumentInputId")
	public BCiForecastPlanningInstrumentInputItemOTO modifyForecastPlanningInstrumentInput(
			BCiChangedForecastPlanningInstrumentInputITO aChangedForecastPlanningInstrumentInputITO,
			BCcDataId aPlanningTreeConfigurationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningTreeConfigurationEO planningTreeConfigurationEO = planningDAO.getPlanningTreeConfiguration(
				aPlanningTreeConfigurationId,
				LockMode.NONE);
		BCcPlanningTreeConfiguration planningTreeConfiguration = new BCcPlanningTreeConfiguration(planningTreeConfigurationEO);

		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = planningDAO.getForecastPlanningInstrumentInput(
				aChangedForecastPlanningInstrumentInputITO.getForecastPlanningInstrumentInputId(),
				LockMode.NONE);

		updateForecastPlanningInstrumentInputData(
				aChangedForecastPlanningInstrumentInputITO,
				forecastPlanningInstrumentInputEO);
		forecastPlanningInstrumentInputEO.setChangeTimestamp(aChangedForecastPlanningInstrumentInputITO.getChangeTimestamp());

		return resolveForecastPlanningInstrumentInputItem(
				sessionUser,
				planningTreeConfiguration,
				forecastPlanningInstrumentInputEO,
				false);
	}

	private boolean updateForecastPlanningInstrumentInputData(
			BCiForecastPlanningInstrumentInputITO aForecastPlanningInstrumentInputITO,
			BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO) {

		boolean changed = updateValue(
				aForecastPlanningInstrumentInputITO.getInputName(),
				aForecastPlanningInstrumentInputEO.getInputName(),
				aForecastPlanningInstrumentInputEO::setInputName,
				false);

		return changed;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.TOGGLE_PLANNING_SHEET_FAVOURITE_FLAG, paramName = "aPlanningSheetId")
	public void setPlanningSheetFavouriteFlag(BCcDataId aPlanningSheetId, boolean aFavourite) {

		BCiSessionUser sessionUser = getSessionUser();

		updatePlanningSheetUserRelation(
				aPlanningSheetId,
				sessionUser.getUserId(),
				aPlanningSheetUserRelationEO -> aPlanningSheetUserRelationEO.setFavourite(aFavourite));

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANNING_SECURITY_ACTION.VISIT_PLANNING_SHEET, paramName = "aPlanningSheetId")
	public List<BCiPlanningSheetVisitHistoryItemOTO> visitPlanningSheet(BCcDataId aPlanningSheetId) {

		BCiSessionUser sessionUser = getSessionUser();

		updatePlanningSheetUserRelation(aPlanningSheetId, sessionUser.getUserId(), aPlanningSheetUserRelationEO -> {
			aPlanningSheetUserRelationEO.setLastVisitDate(BCsDateTimeUtils.createCurrentDate());
			aPlanningSheetUserRelationEO.setLastVisited(true);
		});

		List<BCiPlanningSheetVisitHistoryItemOTO> planningSheetVisitHistoryItemOTOList = resolvePlanningSheetVisitHistoryItems(sessionUser);
		return planningSheetVisitHistoryItemOTOList;
	}

	private void updatePlanningSheetUserRelation(
			BCcDataId aPlanningSheetId, BCcDataId aUserId,
			Consumer<BCcPlanningSheetUserRelationEO> aPlanningSheetUserRelationUpdater) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcPlanningSheetUserRelationEO planningSheetUserRelationEO = planningDAO.findPlanningSheetUserRelation(
				aUserId,
				aPlanningSheetId);
		if (planningSheetUserRelationEO == null) {
			BCcPlanningSheetEO planningSheetEO = planningDAO.getPlanningSheet(aPlanningSheetId, LockMode.NONE);
			BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

			planningSheetUserRelationEO = new BCcPlanningSheetUserRelationEO();
			planningSheetUserRelationEO.setPlanningSheet(planningSheetEO);
			planningSheetUserRelationEO.setUser(userEO);
			planningSheetUserRelationEO.setFavourite(false);
			planningSheetUserRelationEO.setLastVisitDate(null);
			planningSheetUserRelationEO.setLastVisited(false);

			aPlanningSheetUserRelationUpdater.accept(planningSheetUserRelationEO);
			planningDAO.insertPlanningSheetUserRelationEO(planningSheetUserRelationEO);
		}
		else {
			aPlanningSheetUserRelationUpdater.accept(planningSheetUserRelationEO);
		}
	}

	private interface BCiPlanningSheetItemResolver<T extends BCiCommonPlanningSheetItemOTO, S extends T, R> {
		T resolve(
				S aPlanningSheetItemOTO,
				R aPlanningSheetRelatedData,
				String aPlanningSheetFullName,
				BCnPermissionLevel aViewPlanningSheetPermissionLevel,
				BCnPermissionLevel aFavouriteTogglingPermissionLevel);
	}

	private static final class BCcPlanningTreeConfiguration {

		private final BCcPlanningTreeConfigurationEO planningTreeConfigurationEO;
		private final Map<BCcDataId, BCcPlanningTreeItemEO> planningTreeItemMap;

		private BCcPlanningTreeConfiguration(BCcPlanningTreeConfigurationEO aPlanningTreeConfigurationEO) {
			planningTreeConfigurationEO = aPlanningTreeConfigurationEO;
			planningTreeItemMap = new HashMap<>();
			for (BCcPlanningTreeItemEO planningTreeItemEO : aPlanningTreeConfigurationEO.getPlanningTreeItemCollection()) {
				BCcDataId itemId;
				if (planningTreeItemEO.getPlanningYear() != null) {
					itemId = planningTreeItemEO.getPlanningYear().getPlanningYearId();
				}
				else if (planningTreeItemEO.getPlanningInstrument() != null) {
					itemId = planningTreeItemEO.getPlanningInstrument().getPlanningInstrumentId();
				}
				else if (planningTreeItemEO.getMonthlyPlanningInstrument() != null) {
					itemId = planningTreeItemEO.getMonthlyPlanningInstrument().getMonthlyPlanningInstrumentId();
				}
				else if (planningTreeItemEO.getForecastPlanningInstrument() != null) {
					itemId = planningTreeItemEO.getForecastPlanningInstrument().getForecastPlanningInstrumentId();
				}
				else if (planningTreeItemEO.getPlanningInstrumentInput() != null) {
					itemId = planningTreeItemEO.getPlanningInstrumentInput().getPlanningInstrumentInputId();
				}
				else {
					throw new IllegalStateException("At least one of the items from potential planning tree has to be filled");
				}
				planningTreeItemMap.put(itemId, planningTreeItemEO);

			}
		}

		public BCcPlanningTreeConfigurationEO getPlanningTreeConfigurationEO() {
			return planningTreeConfigurationEO;
		}

		public BCcPlanningTreeItemEO getPlanningTreeItemEO(BCcDataId aItemId) {
			return planningTreeItemMap.get(aItemId);
		}

	}
}