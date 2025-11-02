package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcCommonPromoteActionDataCalculator}
 * </p>
 * <p>
 * Description: Common promote action data calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.05.2021 16:13
 */
public abstract class BCcCommonPromoteActionDataCalculator extends BCcAbstractBudgetAnalysisDataCalculator {

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateAverageAmountData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO) {

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> carCountData = calculateCarCountData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aMonthList,
				aVolumePlanningSheetEO,
				new HashMap<>());
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> amountData = calculateTotalAmountData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aMonthList,
				aVolumePlanningSheetEO,
				aBaselineBudgetEO);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> resultMap = aGroupingKeyList.stream()
				.collect(Collectors.toMap(e -> e, aKey -> calculateAverageValue(amountData, carCountData::get, aKey)));

		resultMap.put(aTotalGroupingKey, calculateAverageValue(amountData, carCountData::get, aTotalGroupingKey));

		return resultMap;
	}

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateTotalAmountData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO) {

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> resultMap = calculatePromoteActionAnalysisData(
				aGroupingKeyList,
				aTotalGroupingKey,
				this::resolvePromoteActionAmountData);

		return resultMap;
	}

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculatePenetrationData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BigDecimal aPenetrationPercentage, List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> resultMap = calculatePromoteActionAnalysisData(
				aGroupingKeyList,
				aTotalGroupingKey,
				this::resolvePromoteActionCarCountData);

		return resultMap;
	}

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculatePenetrationPercentageData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BigDecimal aPenetrationPercentage, List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> carCountData = calculateCarCountData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aMonthList,
				aVolumePlanningSheetEO,
				new HashMap<>());
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> penetrationData = calculatePenetrationData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aMonthList,
				aVolumePlanningSheetEO,
				aBaselineBudgetEO,
				aPenetrationPercentage,
				aPromoteActionTypeBudgetGroupList);
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> resultMap = aGroupingKeyList.stream()
				.collect(Collectors.toMap(e -> e, aKey -> calculatePercentageValue(penetrationData, carCountData, aKey)));

		resultMap.put(aTotalGroupingKey, calculatePercentageValue(penetrationData, carCountData, aTotalGroupingKey));

		return resultMap;
	}

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateUpeData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BigDecimal aPenetrationPercentage, List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> carCountData = calculatePromoteActionAnalysisData(
				aGroupingKeyList,
				aTotalGroupingKey,
				this::resolvePromoteActionCarCountData);

		Function<BCcBudgetAnalysisGroupingKey, BigDecimal> carCountResolver = key -> resolveUpeCarCount(carCountData, key);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> data = calculatePromoteActionAnalysisData(
				aGroupingKeyList,
				aTotalGroupingKey,
				this::resolvePromoteActionUpeData);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> resultMap = aGroupingKeyList.stream()
				.collect(Collectors.toMap(e -> e, aKey -> calculateAverageValue(data, carCountResolver, aKey)));

		resultMap.put(aTotalGroupingKey, calculateAverageValue(data, carCountResolver, aTotalGroupingKey));

		return resultMap;
	}

	private Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculatePromoteActionAnalysisData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			Function<BCcPromoteActionSectionEO, Map<BCcValueLevelKey, BigDecimal>> aDataResolver) {
		Map<BCcDataId, Map<BCcValueLevelKey, BigDecimal>> valueCache = new HashMap<>();

		BigDecimal totalValue = BigDecimal.ZERO;
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> resultMap = new HashMap<>();
		for (BCcBudgetAnalysisGroupingKey groupingKey : aGroupingKeyList) {
			BigDecimal value = groupingKey.getCumulativeConditionSet().stream()
					.map(e -> resolveValue(valueCache, e, aDataResolver))
					.filter(Objects::nonNull)
					.reduce(BigDecimal.ZERO, BigDecimal::add);

			resultMap.put(groupingKey, value);
			totalValue = totalValue.add(value);
		}

		resultMap.put(aTotalGroupingKey, totalValue);

		return resultMap;
	}

	private BigDecimal resolveValue(
			Map<BCcDataId, Map<BCcValueLevelKey, BigDecimal>> aPromoteActionCache,
			BCcBudgetAnalysisCondition aCondition,
			Function<BCcPromoteActionSectionEO, Map<BCcValueLevelKey, BigDecimal>> aDataResolver) {

		BCcDataId promoteActionVersionId = aCondition.getPromoteActionVersionId();
		if (promoteActionVersionId == null) {
			return BigDecimal.ZERO;
		}

		Map<BCcValueLevelKey, BigDecimal> valueMap = aPromoteActionCache.get(promoteActionVersionId);
		if (valueMap == null) {

			BCiDaoManager daoManager = getDaoManager();
			BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

			BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(promoteActionVersionId, LockMode.NONE);
			BCcPromoteActionSectionEO promoteActionSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.BUDGET);

			if (promoteActionSectionEO == null) {
				valueMap = Collections.emptyMap();
			}
			else {
				valueMap = aDataResolver.apply(promoteActionSectionEO);
			}
			aPromoteActionCache.put(promoteActionVersionId, valueMap);
		}
		BigDecimal value = valueMap.get(new BCcValueLevelKey(aCondition.getCarModelId(), aCondition.getCustomerCategoryId()));
		return value;
	}

	protected abstract Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionAmountData(BCcPromoteActionSectionEO aPromoteActionSectionEO);

	protected abstract Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionCarCountData(BCcPromoteActionSectionEO aPromoteActionSectionEO);

	protected abstract Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionUpeData(BCcPromoteActionSectionEO aPromoteActionSectionEO);

}
