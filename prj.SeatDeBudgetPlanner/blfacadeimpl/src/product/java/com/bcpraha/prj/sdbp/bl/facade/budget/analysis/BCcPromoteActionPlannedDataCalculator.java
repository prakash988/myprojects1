package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetPlanItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionPlannedDataCalculator}
 * </p>
 * <p>
 * Description: Budget analysis promote action plan calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.05.2021 15:40
 */
@Component
public class BCcPromoteActionPlannedDataCalculator extends BCcCommonPromoteActionDataCalculator implements BCiBudgetAnalysisCalculator {

	@Override
	protected Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionAmountData(BCcPromoteActionSectionEO aPromoteActionSectionEO) {

		Collection<BCcPromoteActionBudgetPlanItemEO> promoteActionBudgetPlanItemCollection = aPromoteActionSectionEO.getPromoteActionBudgetPlanItemCollection();
		Map<BCcValueLevelKey, BigDecimal> valueMap = promoteActionBudgetPlanItemCollection.stream()
				.filter(e -> e.getPlannedBudget() != null)
				.collect(Collectors.toMap(
						e -> new BCcValueLevelKey(e.getValueLevel()),
						BCcPromoteActionBudgetPlanItemEO::getPlannedBudget));

		return valueMap;
	}

	@Override
	protected Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionCarCountData(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		Collection<BCcPromoteActionBudgetPlanItemEO> promoteActionBudgetPlanItemCollection = aPromoteActionSectionEO.getPromoteActionBudgetPlanItemCollection();
		Map<BCcValueLevelKey, BigDecimal> valueMap = promoteActionBudgetPlanItemCollection.stream()
				.filter(e -> e.getPlannedVolumeValue() != null)
				.collect(Collectors.toMap(
						e -> new BCcValueLevelKey(e.getValueLevel()),
						e -> new BigDecimal(e.getPlannedVolumeValue())));

		return valueMap;
	}

	@Override
	protected Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionUpeData(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		Collection<BCcPromoteActionBudgetPlanItemEO> promoteActionBudgetPlanItemCollection = aPromoteActionSectionEO.getPromoteActionBudgetPlanItemCollection();
		Map<BCcValueLevelKey, BigDecimal> valueMap = promoteActionBudgetPlanItemCollection.stream()
				.filter(e -> e.getUpe() != null && e.getPlannedVolumeValue() != null)
				.collect(Collectors.toMap(
						e -> new BCcValueLevelKey(e.getValueLevel()),
						e -> e.getUpe().multiply(BigDecimal.valueOf(e.getPlannedVolumeValue()))));

		return valueMap;
	}
}
