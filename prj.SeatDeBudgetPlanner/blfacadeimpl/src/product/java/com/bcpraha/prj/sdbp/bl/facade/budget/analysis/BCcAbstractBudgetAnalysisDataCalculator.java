package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.common.BCiVolumePlanningSheetTOResolver;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcAbstractBudgetAnalysisDataCalculator}
 * </p>
 * <p>
 * Description: Abstract budget analysis calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.05.2021 14:03
 */
public abstract class BCcAbstractBudgetAnalysisDataCalculator implements BCiBudgetAnalysisCalculator {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiVolumePlanningSheetTOResolver volumePlanningSheetTOResolver;

	@Override
	public Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateValues(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			BCnBudgetAnalysisKpiType aKpiType,
			List<Integer> aMonthList,
			BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BigDecimal aPenetrationPercentage,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		if (BCnBudgetAnalysisKpiType.CAR_COUNT.equals(aKpiType)) {
			return calculateCarCountData(aGroupingKeyList, aTotalGroupingKey, aMonthList, aVolumePlanningSheetEO, new HashMap<>());
		}
		else if (BCnBudgetAnalysisKpiType.AVERAGE_AMOUNT.equals(aKpiType)) {
			return calculateAverageAmountData(
					aGroupingKeyList,
					aTotalGroupingKey,
					aMonthList,
					aVolumePlanningSheetEO,
					aBaselineBudgetEO
			);
		}
		else if (BCnBudgetAnalysisKpiType.TOTAL_AMOUNT.equals(aKpiType)) {
			return calculateTotalAmountData(
					aGroupingKeyList,
					aTotalGroupingKey,
					aMonthList,
					aVolumePlanningSheetEO,
					aBaselineBudgetEO
			);
		}
		else if (BCnBudgetAnalysisKpiType.PENETRATION_CAR_COUNT.equals(aKpiType)) {
			return calculatePenetrationData(
					aGroupingKeyList,
					aTotalGroupingKey,
					aMonthList,
					aVolumePlanningSheetEO,
					aBaselineBudgetEO,
					aPenetrationPercentage,
					aPromoteActionTypeBudgetGroupList);
		}
		else if (BCnBudgetAnalysisKpiType.PENETRATION_PERCENTAGE.equals(aKpiType)) {
			return calculatePenetrationPercentageData(
					aGroupingKeyList,
					aTotalGroupingKey,
					aMonthList,
					aVolumePlanningSheetEO,
					aBaselineBudgetEO,
					aPenetrationPercentage,
					aPromoteActionTypeBudgetGroupList);
		}
		else if (BCnBudgetAnalysisKpiType.UPE.equals(aKpiType)) {
			return calculateUpeData(
					aGroupingKeyList,
					aTotalGroupingKey,
					aMonthList,
					aVolumePlanningSheetEO,
					aBaselineBudgetEO,
					aPenetrationPercentage,
					aPromoteActionTypeBudgetGroupList);
		}

		else {
			throw new IllegalArgumentException("Unsuported kpi [" + aKpiType + "]");
		}
	}

	/* Car count */
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateCarCountData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			Map<BCcValueLevelKey, BigDecimal> aCache) {

		Map<BCcDataId, Integer> volumeValueMap = volumePlanningSheetTOResolver.getVolumeValueMap(
				aVolumePlanningSheetEO,
				BCnValueContextType.PLANNED_DATA,
				aMonthList);

		List<BCcDataId> carModelIdList = new ArrayList<>();

		BigDecimal totalValue = BigDecimal.ZERO;

		Map<BCcValueLevelKey, BigDecimal> cache = aCache == null ? new HashMap<>() : aCache;
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> result = new HashMap<>();
		for (BCcBudgetAnalysisGroupingKey groupingKey : aGroupingKeyList) {
			BigDecimal value = groupingKey.getCumulativeConditionSet().stream()
					.map(e -> new BCcValueLevelKey(
							e.getCarModelId(),
							e.getCustomerCategoryId()))
					.distinct()
					.map(e -> resolveVolumeValue(volumeValueMap, cache, e, () -> {
						if (carModelIdList.isEmpty() && !volumeValueMap.isEmpty()) {
							List<BCcCarModelEO> carModelList = getDaoManager().getPlanningDAO().getVolumePlanningSheetCarModelList(
									aVolumePlanningSheetEO.getPlanningSheetId());
							carModelIdList.addAll(carModelList.stream().map(BCcCarModelEO::getCarModelId).collect(Collectors.toList()));
						}

						return carModelIdList;
					}))
					.reduce(BigDecimal.ZERO, BigDecimal::add);
			result.put(groupingKey, value);

			totalValue = totalValue.add(value);
		}

		result.put(aTotalGroupingKey, totalValue);

		return result;
	}

	private BigDecimal resolveVolumeValue(
			Map<BCcDataId, Integer> aVolumeValueMap,
			Map<BCcValueLevelKey, BigDecimal> aVolumeValueCache,
			BCcValueLevelKey aValueLevelKey,
			Supplier<List<BCcDataId>> aCarModelIdListSupplier) {

		boolean alreadyCalculated = aVolumeValueCache.containsKey(aValueLevelKey);
		if (alreadyCalculated) {
			return aVolumeValueCache.get(aValueLevelKey);
		}

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BigDecimal result;
		if (aValueLevelKey.getCarModelId() == null && aValueLevelKey.getCustomerCategoryId() != null) {
			List<BCcDataId> carModelIdList = aCarModelIdListSupplier.get();

			List<BCcValueLevelEO> valueLevelList = planningDAO.getValueLevelList(
					carModelIdList,
					List.of(aValueLevelKey.getCustomerCategoryId()),
					false,
					false);

			int value = valueLevelList.stream()
					.mapToInt(e -> aVolumeValueMap.putIfAbsent(e.getValueLevelId(), 0))
					.sum();

			result = BigDecimal.valueOf(value);
		}
		else {
			BCcValueLevelEO valueLevelEO = planningDAO.getValueLevel(aValueLevelKey.getCarModelId(), aValueLevelKey.getCustomerCategoryId());
			Integer value = aVolumeValueMap.getOrDefault(valueLevelEO.getValueLevelId(), 0);

			result = BigDecimal.valueOf(value);
		}

		aVolumeValueCache.put(aValueLevelKey, result);
		return result;
	}

	/* Average amount data */
	protected abstract Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateAverageAmountData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO);

	protected final BigDecimal calculateAverageValue(
			Map<BCcBudgetAnalysisGroupingKey, BigDecimal> aAmountData,
			Function<BCcBudgetAnalysisGroupingKey, BigDecimal> aCarCountResolver,
			BCcBudgetAnalysisGroupingKey aKey) {

		BigDecimal totalAmount = aAmountData.get(aKey);
		BigDecimal carCount = aCarCountResolver.apply(aKey);

		return BCsCommonUtils.coalesce(BCsCommonUtils.divideBigDecimals(totalAmount, carCount, 2), BigDecimal.ZERO);

	}

	protected final BigDecimal calculatePercentageValue(
			Map<BCcBudgetAnalysisGroupingKey, BigDecimal> aPenetrationData,
			Map<BCcBudgetAnalysisGroupingKey, BigDecimal> aTotalData,
			BCcBudgetAnalysisGroupingKey aKey) {

		BigDecimal penetrationValue = aPenetrationData.get(aKey);
		BigDecimal totalValue = aTotalData.get(aKey);

		return BCsCommonUtils.coalesce(BCsCommonUtils.divideBigDecimalsAsPercentage(penetrationValue, totalValue), BigDecimal.ZERO);

	}

	protected abstract Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateTotalAmountData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO);

	protected abstract Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculatePenetrationData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BigDecimal aPenetrationPercentage,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList);

	protected abstract Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculatePenetrationPercentageData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BigDecimal aPenetrationPercentage, List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList);

	protected abstract Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateUpeData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BigDecimal aPenetrationPercentage, List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList);

	protected BigDecimal resolveUpeCarCount(
			Map<BCcBudgetAnalysisGroupingKey, BigDecimal> aCarCountData, BCcBudgetAnalysisGroupingKey aKey) {
		/* SEABP-1774: No correction of car count for the UPE, reverted */
		BigDecimal carCount = aCarCountData.get(aKey);
		return carCount;
	}

	protected BCiDaoManager getDaoManager() {
		return daoManager;
	}

	protected static class BCcValueLevelKey {
		private final BCcDataId carModelId;
		private final BCcDataId customerCategoryId;

		protected BCcValueLevelKey(BCcDataId aCarModelId, BCcDataId aCustomerCategoryId) {
			carModelId = aCarModelId;
			customerCategoryId = aCustomerCategoryId;
		}

		protected BCcValueLevelKey(BCcValueLevelEO aValueLevelEO) {
			carModelId = aValueLevelEO.getCarModel() != null ? aValueLevelEO.getCarModel().getCarModelId() : null;
			customerCategoryId = aValueLevelEO.getCustomerCategory() != null ? aValueLevelEO.getCustomerCategory().getCustomerCategoryId() : null;
		}

		public BCcDataId getCarModelId() {
			return carModelId;
		}

		public BCcDataId getCustomerCategoryId() {
			return customerCategoryId;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcValueLevelKey that = (BCcValueLevelKey) aO;
			return Objects.equals(carModelId, that.carModelId) && Objects.equals(customerCategoryId, that.customerCategoryId);
		}

		@Override
		public int hashCode() {
			return Objects.hash(carModelId, customerCategoryId);
		}
	}

}
