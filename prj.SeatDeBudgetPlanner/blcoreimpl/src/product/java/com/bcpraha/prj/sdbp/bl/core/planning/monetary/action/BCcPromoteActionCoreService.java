package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.common.BCnTrafficLight;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionBudgetStrategyType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiCommonValueLevelData;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiValueLevelKey;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiVolumeLevelDataUpdater;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetPlanItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCustomerCategoryApprovalUserRoleEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionStatisticsItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionCoreService}
 * </p>
 * <p>
 * Description: Promote action core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/28/2020 12:55 PM
 */

@Service
public class BCcPromoteActionCoreService extends BCcCommonCoreService implements BCiPromoteActionCoreService {

	private static final Map<BCnPromoteActionVersionState, Integer> VERSION_STATE_PRIORITY_ORDER = Map.of(
			BCnPromoteActionVersionState.PUBLISHED, 0,
			BCnPromoteActionVersionState.NOT_PUBLISHED, 1,
			BCnPromoteActionVersionState.PREVIOUSLY_PUBLISHED, 2);

	private static final BigDecimal DELTA_AMOUNT_YELLOW_WARNING_THRESHOLD = BigDecimal.valueOf(50000);
	private static final BigDecimal DELTA_AMOUNT_RED_WARNING_THRESHOLD = BigDecimal.valueOf(200000);

	private static final BigDecimal DELTA_VOLUME_PERCENTAGE_YELLOW_WARNING_THRESHOLD = BigDecimal.valueOf(5);
	private static final BigDecimal DELTA_VOLUME_PERCENTAGE_RED_WARNING_THRESHOLD = BigDecimal.valueOf(20);

	@Autowired
	private BCiVolumeLevelDataUpdater volumeLevelDataUpdater;

	@Override
	public BCiPromoteActionPlannedData resolvePromoteActionPlannedData(BCcDataId aPromoteActionVersionId) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);
		BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		BCnPromoteActionBudgetStrategyType promoteActionBudgetStrategyType = promoteActionTypeEO.getPromoteActionBudgetStrategyType();

		if (BCnPromoteActionBudgetStrategyType.NONE.equals(promoteActionBudgetStrategyType)) {
			return new BCcPromoteActionPlannedData(
					null,
					null,
					null);
		}
		else if (BCnPromoteActionBudgetStrategyType.SIMPLE.equals(promoteActionBudgetStrategyType)
				|| BCnPromoteActionBudgetStrategyType.PLANNING_SHEET.equals(promoteActionBudgetStrategyType)) {

			BCcPromoteActionSectionEO budgetPromoteActionSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.BUDGET);
			if (BCnPromoteActionBudgetStrategyType.SIMPLE.equals(promoteActionBudgetStrategyType)) {
				return new BCcPromoteActionPlannedData(
						budgetPromoteActionSectionEO.getPlannedVolumeValue(),
						budgetPromoteActionSectionEO.getPlannedBudget(),
						BCsCommonUtils.divideBigDecimals(
								budgetPromoteActionSectionEO.getPlannedBudget(),
								budgetPromoteActionSectionEO.getPlannedVolumeValue(),
								2));
			}
			else {

				BCcDataId promoteActionSectionId = budgetPromoteActionSectionEO.getPromoteActionSectionId();
				BCcPromoteActionBudgetPlanItemEO promoteActionBudgetPlanItemEO = promoteActionDAO.findPromoteActionBudgetPlanItem(
						promoteActionSectionId,
						null,
						null);

				BCiPromoteActionPlannedData promoteActionPlannedData;
				if (promoteActionBudgetPlanItemEO == null) {
					promoteActionPlannedData = new BCcPromoteActionPlannedData(null, null, null);
				}
				else {
					promoteActionPlannedData = new BCcPromoteActionPlannedData(
							promoteActionBudgetPlanItemEO.getPlannedVolumeValue(),
							promoteActionBudgetPlanItemEO.getPlannedBudget(),
							promoteActionBudgetPlanItemEO.getPlannedBudgetPerCar());
				}

				return promoteActionPlannedData;
			}
		}
		else {
			throw new IllegalStateException("Promote action budget strategy type [" + promoteActionBudgetStrategyType + "] is not supported!");
		}

	}

	@Override
	public <T extends BCiCommonValueLevelData> void updatePromoteActionBudgetData(
			Map<BCiValueLevelKey, T> aData,
			BCcDataId aPromoteActionVersionId,
			Supplier<T> aTemporaryItemSupplier,
			BiFunction<T, T, T> aTemporaryItemMerger,
			Consumer<T> aOutputItemConsumer) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);
		BCcVolumePlanningSheetEO volumePlanningSheetEO = resolveVolumePlanningSheet(promoteActionVersionEO);
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = volumePlanningSheetEO.getCustomerCategoryStructure();

		Map<BCcDataId, BCcCarModelEO> carModelMap = resolveCarModelCodeCarModelMap(promoteActionVersionEO);
		Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureMap = resolveCustomerCategoryCodeEffectiveCustomerCategoryStructureMap(
				customerCategoryStructureEO);

		Map<Map.Entry<BCcEffectiveCustomerCategoryStructureEO, BCcCarModelEO>, T> convertedData = aData.entrySet().stream()
				.collect(Collectors.toMap(
						e -> {
							BCcDataId carModelId = e.getKey().getCarModelId();
							BCcDataId customerCategoryId = e.getKey().getCustomerCategoryId();

							BCcEffectiveCustomerCategoryStructureEO customerCategory = effectiveCustomerCategoryStructureMap.get(customerCategoryId);
							BCcCarModelEO carModelEO = carModelMap.get(carModelId);

							return new AbstractMap.SimpleEntry<>(customerCategory, carModelEO);
						},
						Map.Entry::getValue
				));

		volumeLevelDataUpdater.update(
				convertedData,
				customerCategoryStructureEO,
				aTemporaryItemSupplier,
				aTemporaryItemMerger,
				aOutputItemConsumer);
	}

	private BCcVolumePlanningSheetEO resolveVolumePlanningSheet(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		BCcVolumePlanningSheetEO volumePlanningSheetEO = aPromoteActionVersionEO.getVolumePlanningSheet();
		if (volumePlanningSheetEO == null) {
			throw new IllegalStateException(
					"The volume planning sheet is not specified! Invalid promote action version ["
							+ aPromoteActionVersionEO.getPromoteActionVersionId() + "]!");
		}

		return volumePlanningSheetEO;
	}

	private Map<BCcDataId, BCcCarModelEO> resolveCarModelCodeCarModelMap(BCcPromoteActionVersionEO aPromoteActionVersionEO) {
		return aPromoteActionVersionEO.getPromoteActionCarModelCollection().stream()
				.map(BCcPromoteActionCarModelEO::getCarModel).collect(Collectors.toMap(BCcCarModelEO::getCarModelId, e -> e));
	}

	private Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> resolveCustomerCategoryCodeEffectiveCustomerCategoryStructureMap(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				null,
				null);

		Map<BCcDataId, BCcEffectiveCustomerCategoryStructureEO> ret = effectiveCustomerCategoryStructureList.stream()
				.collect(Collectors.toMap(
						BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId,
						e -> e));
		return ret;
	}

	@Override
	public void updateCurrentPromoteActionVersion(BCcDataId aPromoteActionId) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionEO.getPromoteActionVersionCollection().stream().min((a, b) -> {
			Integer stateAPriorityOrder = VERSION_STATE_PRIORITY_ORDER.get(a.getPromoteActionVersionState());
			Integer stateBPriorityOrder = VERSION_STATE_PRIORITY_ORDER.get(b.getPromoteActionVersionState());

			if (BCsObjectUtils.objectsEqual(stateAPriorityOrder, stateBPriorityOrder, true)) {
				return Integer.compare(b.getVersionNumber(), a.getVersionNumber());
			}
			else {
				if (stateAPriorityOrder == null) {
					stateAPriorityOrder = stateBPriorityOrder + 1;
				}
				if (stateBPriorityOrder == null) {
					stateBPriorityOrder = stateAPriorityOrder + 1;
				}

				return Integer.compare(stateAPriorityOrder, stateBPriorityOrder);
			}
		}).orElseThrow(() -> new IllegalStateException("Can not decide the current version!"));

		promoteActionEO.setCurrentPromoteActionVersion(promoteActionVersionEO);
	}

	@Override
	public void updatePromoteActionStatistics(BCcDataId aPromoteActionId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);

		BCcPromoteActionVersionEO currentPromoteActionVersionEO = promoteActionEO.getCurrentPromoteActionVersion();
		if (currentPromoteActionVersionEO == null) {
			return;
		}

		Integer forecastWithPrognosisPlannedCarCount = null;
		Integer forecastWithPrognosisActualCarCount = null;
		BCnTrafficLight carTrafficLight = null;

		BigDecimal forecastWithPrognosisPlannedBudget = null;
		BigDecimal forecastWithPrognosisActualAmount = null;
		BCnTrafficLight amountTrafficLight = null;

		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		BCcPromoteActionTypeGroupEO promoteActionTypeGroupEO = promoteActionTypeEO.getPromoteActionTypeGroup();

		if (BCnPromoteActionVersionState.PUBLISHED.equals(currentPromoteActionVersionEO.getPromoteActionVersionState())) {

			if (promoteActionTypeGroupEO.isCarRelated()) {

				BCcPromoteActionStatisticsItemEO promoteActionStatisticsItemEO = promoteActionDAO.findPromoteActionStatistic(
						currentPromoteActionVersionEO.getPromoteActionVersionId(),
						null,
						null,
						null);

				if (promoteActionStatisticsItemEO != null) {

					forecastWithPrognosisPlannedCarCount = BCsCommonUtils.coalesce(promoteActionStatisticsItemEO.getPlannedCarCount(), 0);
					BigDecimal originalForecastWithPrognosisActualCarCount = BCsCommonUtils.coalesce(
							promoteActionStatisticsItemEO.getForecastWithPrognosisActualCarCount(),
							BigDecimal.ZERO);
					forecastWithPrognosisActualCarCount = originalForecastWithPrognosisActualCarCount.setScale(0, RoundingMode.HALF_UP).intValue();

					forecastWithPrognosisPlannedBudget = BCsCommonUtils.coalesce(
							promoteActionStatisticsItemEO.getPlannedAmount(),
							BigDecimal.ZERO);
					forecastWithPrognosisActualAmount =  BCsCommonUtils.coalesce(
							promoteActionStatisticsItemEO.getForecastWithPrognosisActualAmount(),
							BigDecimal.ZERO);

					BigDecimal deltaAmount = BCsCommonUtils.subtractBigDecimals(
							forecastWithPrognosisActualAmount,
							forecastWithPrognosisPlannedBudget);
					deltaAmount = deltaAmount == null ? BigDecimal.ZERO : deltaAmount.abs();

					if (deltaAmount.compareTo(DELTA_AMOUNT_YELLOW_WARNING_THRESHOLD) >= 0) {

						if (deltaAmount.compareTo(DELTA_AMOUNT_RED_WARNING_THRESHOLD) >= 0) {
							amountTrafficLight = BCnTrafficLight.RED;
						}
						else {
							amountTrafficLight = BCnTrafficLight.YELLOW;
						}
					}
					else {
						amountTrafficLight = BCnTrafficLight.GREEN;
					}

					BigDecimal deltaVolumePercentage = BCsCommonUtils.divideIntegersAsPercentage(
							forecastWithPrognosisActualCarCount,
							forecastWithPrognosisPlannedCarCount);
					deltaVolumePercentage =
							deltaVolumePercentage == null ? BigDecimal.ZERO : deltaVolumePercentage.subtract(BigDecimal.valueOf(100)).abs();

					if (deltaVolumePercentage.compareTo(DELTA_VOLUME_PERCENTAGE_YELLOW_WARNING_THRESHOLD) >= 0) {

						if (deltaVolumePercentage.compareTo(DELTA_VOLUME_PERCENTAGE_RED_WARNING_THRESHOLD) >= 0) {
							carTrafficLight = BCnTrafficLight.RED;
						}
						else {
							carTrafficLight = BCnTrafficLight.YELLOW;
						}
					}
					else {
						carTrafficLight = BCnTrafficLight.GREEN;
					}
				}
			}
			else {
				BCcPromoteActionSectionEO budgetPromoteActionSectionEO = currentPromoteActionVersionEO.getPromoteActionSectionCollection().stream()
						.filter(e -> BCnPromoteActionSectionType.BUDGET.equals(e.getPromoteActionSectionType()))
						.findFirst()
						.orElse(null);

				if (budgetPromoteActionSectionEO != null) {
					forecastWithPrognosisPlannedCarCount = budgetPromoteActionSectionEO.getPlannedVolumeValue();
					forecastWithPrognosisActualCarCount = budgetPromoteActionSectionEO.getActualVolumeValue();

					forecastWithPrognosisPlannedBudget = budgetPromoteActionSectionEO.getPlannedBudget();
					forecastWithPrognosisActualAmount = budgetPromoteActionSectionEO.getActualBudget();
				}
			}
		}

		currentPromoteActionVersionEO.setForecastWithPrognosisPlannedCarCount(forecastWithPrognosisPlannedCarCount);
		currentPromoteActionVersionEO.setForecastWithPrognosisActualCarCount(forecastWithPrognosisActualCarCount);
		currentPromoteActionVersionEO.setForecastWithPrognosisCarTrafficLight(carTrafficLight);

		currentPromoteActionVersionEO.setForecastWithPrognosisPlannedBudget(forecastWithPrognosisPlannedBudget);
		currentPromoteActionVersionEO.setForecastWithPrognosisActualAmount(forecastWithPrognosisActualAmount);
		currentPromoteActionVersionEO.setForecastWithPrognosisAmountTrafficLight(amountTrafficLight);

	}

	@Override
	public void generatePromoteActionParametersForCustomerCategoryStructure(BCcDataId aCustomerCategoryStructureId, BCcDataId aOriginalCustomerCategoryStructureId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcPromoteActionCustomerCategoryApprovalUserRoleEO> promoteActionCustomerCategoryApprovalUserRoleList = promoteActionDAO.getPromoteActionCustomerCategoryApprovalUserRoleList(
				null,
				aCustomerCategoryStructureId,
				null);
		if (!promoteActionCustomerCategoryApprovalUserRoleList.isEmpty()) {
			/* The settings already exists */
			return;
		}

		List<BCcPromoteActionCustomerCategoryApprovalUserRoleEO> originalPromoteActionCustomerCategoryApprovalUserRoleList = promoteActionDAO.getPromoteActionCustomerCategoryApprovalUserRoleList(
				null,
				aOriginalCustomerCategoryStructureId,
				null);

		for (BCcPromoteActionCustomerCategoryApprovalUserRoleEO originalPromoteActionCustomerCategoryApprovalUserRoleEO : originalPromoteActionCustomerCategoryApprovalUserRoleList ) {

			BCcCustomerCategoryStructureItemEO originalCustomerCategoryStructureItemEO = originalPromoteActionCustomerCategoryApprovalUserRoleEO.getCustomerCategoryStructureItem();
			BCcCustomerCategoryEO originalCustomerCategoryEO = originalCustomerCategoryStructureItemEO.getCustomerCategory();

			BCcCustomerCategoryStructureItemEO customerCategoryStructureItemEO = customerDAO.findCustomerCategoryStructureItem(
					aCustomerCategoryStructureId,
					originalCustomerCategoryEO.getCustomerCategoryId());
			if (customerCategoryStructureItemEO == null) {
				getLog().warn("The customer category [" + originalCustomerCategoryEO.getCustomerCategoryId() + "] was not found within the customer category structure [" + aCustomerCategoryStructureId + "]!");
				continue;
			}

			BCcPromoteActionCustomerCategoryApprovalUserRoleEO newPromoteActionCustomerCategoryApprovalUserRoleEO = new BCcPromoteActionCustomerCategoryApprovalUserRoleEO();
			newPromoteActionCustomerCategoryApprovalUserRoleEO.setPromoteActionParameter(originalPromoteActionCustomerCategoryApprovalUserRoleEO.getPromoteActionParameter());
			newPromoteActionCustomerCategoryApprovalUserRoleEO.setCustomerCategoryStructureItem(customerCategoryStructureItemEO);
			newPromoteActionCustomerCategoryApprovalUserRoleEO.setUserRoleDefinition(originalPromoteActionCustomerCategoryApprovalUserRoleEO.getUserRoleDefinition());

			promoteActionDAO.insertPromoteActionCustomerCategoryApprovalUserRoleEO(newPromoteActionCustomerCategoryApprovalUserRoleEO);

		}
	}

	private static final class BCcPromoteActionPlannedData implements BCiPromoteActionPlannedData {

		private final Integer plannedVolumeValue;
		private final BigDecimal plannedBudget;
		private final BigDecimal plannedBudgetPerCar;

		/**
		 * Constructs {@link BCcPromoteActionPlannedData}
		 *
		 * @param aPlannedVolumeValue planned volume value
		 * @param aPlannedBudget planned budget
		 * @param aPlannedBudgetPerCar planned budget per car
		 */
		private BCcPromoteActionPlannedData(Integer aPlannedVolumeValue, BigDecimal aPlannedBudget, BigDecimal aPlannedBudgetPerCar) {
			plannedVolumeValue = aPlannedVolumeValue;
			plannedBudget = aPlannedBudget;
			plannedBudgetPerCar = aPlannedBudgetPerCar;
		}

		@Override
		public Integer getPlannedVolumeValue() {
			return plannedVolumeValue;
		}

		@Override
		public BigDecimal getPlannedBudget() {
			return plannedBudget;
		}

		@Override
		public BigDecimal getPlannedBudgetPerCar() {
			return plannedBudgetPerCar;
		}
	}

}
