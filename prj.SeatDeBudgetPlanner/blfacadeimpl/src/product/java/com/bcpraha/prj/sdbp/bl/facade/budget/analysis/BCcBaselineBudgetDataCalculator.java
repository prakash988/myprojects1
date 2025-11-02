package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetItemEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetDataCalculator}
 * </p>
 * <p>
 * Description: Budget analysis baseline calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.05.2021 14:13
 */
@Component
public class BCcBaselineBudgetDataCalculator extends BCcAbstractBudgetAnalysisDataCalculator implements BCiBudgetAnalysisCalculator {

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateAverageAmountData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO) {

		Map<BCcValueLevelKey, BigDecimal> cache = new HashMap<>();
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> carCountData = calculateCarCountData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aMonthList,
				aVolumePlanningSheetEO,
				cache);
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> amountData = calculateTotalAmountData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aBaselineBudgetEO,
				cache);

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

		Map<BCcValueLevelKey, BigDecimal> carCountData = new HashMap<>();
		calculateCarCountData(aGroupingKeyList, aTotalGroupingKey, aMonthList, aVolumePlanningSheetEO, carCountData);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> result = calculateTotalAmountData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aBaselineBudgetEO,
				carCountData);

		return result;
	}

	private Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateTotalAmountData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			Map<BCcValueLevelKey, BigDecimal> aCarCountData) {

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> result = calculateBaselineBudgetData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aBaselineBudgetEO,
				aCarCountData,
				BCcBaselineBudgetItemEO::getBudget);
		return result;
	}

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculatePenetrationData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BigDecimal aPenetrationPercentage, List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		Map<BCcValueLevelKey, BigDecimal> carCountData = new HashMap<>();
		calculateCarCountData(aGroupingKeyList, aTotalGroupingKey, aMonthList, aVolumePlanningSheetEO, carCountData);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> result = calculatePenetrationData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aBaselineBudgetEO,
				aPromoteActionTypeBudgetGroupList,
				carCountData);

		return result;
	}

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateUpeData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BigDecimal aPenetrationPercentage, List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		Map<BCcValueLevelKey, BigDecimal> cache = new HashMap<>();
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> carCountData = calculateCarCountData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aMonthList,
				aVolumePlanningSheetEO,
				cache);

		Function<BCcBudgetAnalysisGroupingKey, BigDecimal> carCountResolver = key -> resolveUpeCarCount(carCountData, key);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> result = calculateBaselineBudgetData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aBaselineBudgetEO,
				cache,
				BCcBaselineBudgetItemEO::getUpe);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> resultMap = aGroupingKeyList.stream()
				.collect(Collectors.toMap(e -> e, aKey -> calculateAverageValue(result, carCountResolver, aKey)));

		resultMap.put(aTotalGroupingKey, calculateAverageValue(result, carCountResolver, aTotalGroupingKey));

		return resultMap;
	}

	private Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculatePenetrationData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList,
			Map<BCcValueLevelKey, BigDecimal> aCarCountData) {

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> result = calculateBaselineBudgetData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aBaselineBudgetEO,
				aCarCountData,
				aBaselineBudgetItemEO -> {
					BigDecimal totalRate = BigDecimal.ZERO;
					boolean rateExist = false;
					for (BCcPromoteActionTypeBudgetGroupEO promoteActionTypeBudgetGroupEO : aPromoteActionTypeBudgetGroupList) {
						BigDecimal rate = resolveBaselineBudgetRate(promoteActionTypeBudgetGroupEO, aBaselineBudgetItemEO);
						if (rate != null) {
							rateExist = true;
						}
						totalRate = BCsCommonUtils.sumBigDecimals(totalRate, rate);
					}

					if (!rateExist) {
						return null;
					}

					BigDecimal percentageRate = BCsCommonUtils.divideBigDecimals(totalRate, 100, 4);
					return percentageRate;
				});
		return result;
	}

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculatePenetrationPercentageData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BigDecimal aPenetrationPercentage, List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList) {

		Map<BCcValueLevelKey, BigDecimal> cache = new HashMap<>();

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> carCountData = calculateCarCountData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aMonthList,
				aVolumePlanningSheetEO,
				cache);
		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> penetrationData = calculatePenetrationData(
				aGroupingKeyList,
				aTotalGroupingKey,
				aBaselineBudgetEO,
				aPromoteActionTypeBudgetGroupList,
				cache);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> resultMap = aGroupingKeyList.stream()
				.collect(Collectors.toMap(e -> e, aKey -> calculatePercentageValue(penetrationData, carCountData, aKey)));

		resultMap.put(aTotalGroupingKey, calculatePercentageValue(penetrationData, carCountData, aTotalGroupingKey));

		return resultMap;
	}

	private BigDecimal resolveBaselineBudgetRate(
			BCcPromoteActionTypeBudgetGroupEO aPromoteActionTypeBudgetGroupEO,
			BCcBaselineBudgetItemEO aBaselineBudgetItemEO) {

		String promoteActionTypeBudgetGroupCode = aPromoteActionTypeBudgetGroupEO.getPromoteActionTypeBudgetGroupCode();
		if (StringUtils.equalsIgnoreCase(
				BCsCommonDaoConsts.LEASING_PROMOTE_ACTION_TYPE_BUDGET_GROUP_CODE,
				promoteActionTypeBudgetGroupCode)) {
			return aBaselineBudgetItemEO.getLeasingRate();
		}
		if (StringUtils.equalsIgnoreCase(
				BCsCommonDaoConsts.SERVICE_PROMOTE_ACTION_TYPE_BUDGET_GROUP_CODE,
				promoteActionTypeBudgetGroupCode)) {
			return aBaselineBudgetItemEO.getServiceRate();
		}
		if (StringUtils.equalsIgnoreCase(
				BCsCommonDaoConsts.FINANCING_PROMOTE_ACTION_TYPE_BUDGET_GROUP_CODE,
				promoteActionTypeBudgetGroupCode)) {
			return aBaselineBudgetItemEO.getFinancingRate();
		}
		if (StringUtils.equalsIgnoreCase(
				BCsCommonDaoConsts.MAINTENANCE_PROMOTE_ACTION_TYPE_BUDGET_GROUP_CODE,
				promoteActionTypeBudgetGroupCode)) {
			return aBaselineBudgetItemEO.getMaintenanceRate();
		}
		return BigDecimal.ZERO;
	}

	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateBaselineBudgetData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			Map<BCcValueLevelKey, BigDecimal> aCarCountData,
			Function<BCcBaselineBudgetItemEO, BigDecimal> aValueResolver) {

		if (aBaselineBudgetEO == null) {
			return Collections.emptyMap();
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiBudgetDAO budgetDAO = getDaoManager().getBudgetDAO();

		Map<BCcValueLevelKey, BigDecimal> baselineBudgetDataMap = new HashMap<>();
		for (BCcBaselineBudgetItemEO baselineBudgetItemEO : aBaselineBudgetEO.getBaselineBudgetItemCollection()) {
			BCcValueLevelEO valueLevelEO = baselineBudgetItemEO.getValueLevel();
			BigDecimal value = aValueResolver.apply(baselineBudgetItemEO);

			baselineBudgetDataMap.put(new BCcValueLevelKey(valueLevelEO), value);
		}

		BCcBaselineBudgetCustomerCategoryContextEO defaultBaselineBudgetCustomerCategoryContextEO = budgetDAO.findDefaultBaselineBudgetCustomerCategoryContext(
				aBaselineBudgetEO.getPlanningYear().getPlanningYearId(),
				aBaselineBudgetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId());

		BCcCustomerCategoryParentCache customerCategoryParentCache = new BCcCustomerCategoryParentCache(
				customerDAO,
				aBaselineBudgetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId(),
				defaultBaselineBudgetCustomerCategoryContextEO != null
						? defaultBaselineBudgetCustomerCategoryContextEO.getCustomerCategory().getCustomerCategoryId()
						: null);

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> result = new HashMap<>();
		BigDecimal totalValue = BigDecimal.ZERO;
		for (BCcBudgetAnalysisGroupingKey groupingKey : aGroupingKeyList) {

			BigDecimal calculatedValue = groupingKey.getCumulativeConditionSet().stream()
					.map(e -> new BCcValueLevelKey(
							e.getCarModelId(),
							e.getCustomerCategoryId()))
					.distinct()
					.map(e -> {
						BigDecimal carCount = aCarCountData.get(e);
						if (carCount == null || BCsCommonUtils.bigDecimalsEqual(carCount, BigDecimal.ZERO)) {
							return BigDecimal.ZERO;
						}
						BigDecimal budget = resolveBaselineData(customerCategoryParentCache, baselineBudgetDataMap, e);
						return BCsCommonUtils.multiplyBigDecimals(budget, carCount, 2, false);

					})
					.reduce(BigDecimal.ZERO, BigDecimal::add);

			result.put(groupingKey, calculatedValue);
			totalValue = totalValue.add(calculatedValue);
		}

		result.put(aTotalGroupingKey, totalValue);
		return result;
	}

	private BigDecimal resolveBaselineData(
			BCcCustomerCategoryParentCache aCustomerCategoryParentCache,
			Map<BCcValueLevelKey, BigDecimal> aBaselineBudgetMap,
			BCcValueLevelKey aKey) {

		if (aKey.getCustomerCategoryId() == null) {
			return BigDecimal.ZERO;
		}

		BigDecimal value = aBaselineBudgetMap.get(aKey);
		if (value != null) {
			aBaselineBudgetMap.put(aKey, value);
			return value;
		}

		BCcDataId parentCustomerCategoryId = aCustomerCategoryParentCache.resolveParentCustomerCategoryId(aKey.getCustomerCategoryId());
		BCcValueLevelKey parentKey = new BCcValueLevelKey(
				aKey.getCarModelId(),
				parentCustomerCategoryId);

		value = resolveBaselineData(aCustomerCategoryParentCache, aBaselineBudgetMap, parentKey);
		aBaselineBudgetMap.put(aKey, value);

		return value;
	}

	private static final class BCcCustomerCategoryParentCache {

		private Map<BCcDataId, BCcDataId> customerCategoryParentMap = null;
		private final BCcDataId customerCategoryStructureId;
		private final BCcDataId defaultCustomerCategoryId;
		private final BCiCustomerDAO customerDAO;

		private BCcCustomerCategoryParentCache(
				BCiCustomerDAO aCustomerDAO,
				BCcDataId aCustomerCategoryStructureId, BCcDataId aDefaultCustomerCategoryId) {
			customerDAO = aCustomerDAO;
			customerCategoryStructureId = aCustomerCategoryStructureId;
			defaultCustomerCategoryId = aDefaultCustomerCategoryId;
		}

		private BCcDataId resolveParentCustomerCategoryId(BCcDataId aCustomerCategoryId) {
			if (BCsObjectUtils.objectsEqual(aCustomerCategoryId, defaultCustomerCategoryId)) {
				return null;
			}

			if (customerCategoryParentMap == null) {
				List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
						customerCategoryStructureId,
						null,
						null);

				customerCategoryParentMap = new HashMap<>();
				for (BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO : effectiveCustomerCategoryStructureList) {
					customerCategoryParentMap.put(
							effectiveCustomerCategoryStructureEO.getCustomerCategoryId(),
							effectiveCustomerCategoryStructureEO.getParentCustomerCategoryId());
				}
			}
			BCcDataId parentCustomerCategoryId = customerCategoryParentMap.get(aCustomerCategoryId);
			return parentCustomerCategoryId != null ? parentCustomerCategoryId : defaultCustomerCategoryId;
		}
	}

}
