package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisCalculator}
 * </p>
 * <p>
 * Description: Budget analysis calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.05.2021 12:33
 */
public interface BCiBudgetAnalysisCalculator {

	/**
	 * Calculates budget analysis data
	 *
	 * @param aGroupingKeyList group key list
	 * @param aTotalGroupingKey grouping type
	 * @param aKpiType kpi type
	 * @param aMonthList month list
	 * @param aMonetaryBasisType monetary basis type
	 * @param aBaselineBudgetEO baseline budget
	 * @param aVolumePlanningSheetEO volume planning sheet
	 * @param aPenetrationPercentage penetration percentage
	 * @param aPromoteActionTypeBudgetGroupList group list
	 * @return calculated values
	 */
	Map<BCcBudgetAnalysisGroupingKey, BigDecimal> calculateValues(
			List<BCcBudgetAnalysisGroupingKey> aGroupingKeyList,
			BCcBudgetAnalysisGroupingKey aTotalGroupingKey,
			BCnBudgetAnalysisKpiType aKpiType,
			List<Integer> aMonthList,
			BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			BigDecimal aPenetrationPercentage,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList);

}
