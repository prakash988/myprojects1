package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetActualItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionTotalDataCalculator}
 * </p>
 * <p>
 * Description: Promote action actual and forecast data calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.05.2021 16:19
 */

@Component
public class BCcPromoteActionTotalDataCalculator extends BCcCommonPromoteActionDataCalculator
		implements BCiBudgetAnalysisCalculator {

	@Override
	protected Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionAmountData(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		Collection<BCcPromoteActionBudgetActualItemEO> promoteActionBudgetActualItemCollection = aPromoteActionSectionEO.getPromoteActionBudgetActualItemCollection();
		Map<BCcValueLevelKey, BigDecimal> valueMap = promoteActionBudgetActualItemCollection.stream()
				.filter(e -> e.getTotalAmount() != null)
				.collect(Collectors.toMap(
						e -> new BCcValueLevelKey(e.getValueLevel()),
						BCcPromoteActionBudgetActualItemEO::getTotalAmount));

		return valueMap;
	}

	@Override
	protected Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionCarCountData(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		Collection<BCcPromoteActionBudgetActualItemEO> promoteActionBudgetActualItemCollection = aPromoteActionSectionEO.getPromoteActionBudgetActualItemCollection();
		Map<BCcValueLevelKey, BigDecimal> valueMap = promoteActionBudgetActualItemCollection.stream()
				.filter(e -> e.getTotalCarCount() != null)
				.collect(Collectors.toMap(
						e -> new BCcValueLevelKey(e.getValueLevel()),
						e -> new BigDecimal(e.getTotalCarCount())));
		return valueMap;
	}

	@Override
	protected Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionUpeData(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		Collection<BCcPromoteActionBudgetActualItemEO> promoteActionBudgetActualItemCollection = aPromoteActionSectionEO.getPromoteActionBudgetActualItemCollection();
		Map<BCcValueLevelKey, BigDecimal> valueMap = promoteActionBudgetActualItemCollection.stream()
				.filter(e -> e.getTotalUpe() != null && e.getTotalCarCount() != null)
				.collect(Collectors.toMap(
						e -> new BCcValueLevelKey(e.getValueLevel()),
						e -> e.getTotalUpe().multiply(BigDecimal.valueOf(e.getTotalCarCount()))));

		return valueMap;
	}
}
