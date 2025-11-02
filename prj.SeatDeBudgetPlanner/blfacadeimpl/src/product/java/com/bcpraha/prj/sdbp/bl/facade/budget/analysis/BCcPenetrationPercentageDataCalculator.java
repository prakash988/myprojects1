package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcPenetrationPercentageDataCalculator}
 * </p>
 * <p>
 * Description: Penetration percentage data calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.07.2021 14:48
 */
@Component
public class BCcPenetrationPercentageDataCalculator extends BCcAbstractBudgetAnalysisDataCalculator implements BCiBudgetAnalysisCalculator {

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateAverageAmountData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO) {
		throw new UnsupportedOperationException();
	}

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateTotalAmountData(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			List<Integer> aMonthList,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BCcBaselineBudgetEO aBaselineBudgetEO) {
		throw new UnsupportedOperationException();
	}

	@Override
	protected Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculatePenetrationData(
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

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> result = new HashMap<>();
		for (BCcBudgetAnalysisGroupingKey groupingKey : aGroupingKeyList) {
			BigDecimal carCount = carCountData.get(groupingKey);
			BigDecimal value = BCsCommonUtils.multiplyBigDecimals(carCount, aPenetrationPercentage, 2, true);
			result.put(groupingKey, value);
		}

		BigDecimal carCount = carCountData.get(aTotalGroupingKey);
		BigDecimal value = BCsCommonUtils.multiplyBigDecimals(carCount, aPenetrationPercentage, 2, true);
		result.put(aTotalGroupingKey, value);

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

		Map<BCcBudgetAnalysisGroupingKey, BigDecimal> result = new HashMap<>();
		for (BCcBudgetAnalysisGroupingKey groupingKey : aGroupingKeyList) {
			result.put(groupingKey, aPenetrationPercentage);
		}
		result.put(aTotalGroupingKey, aPenetrationPercentage);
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
		throw new UnsupportedOperationException();
	}
}
