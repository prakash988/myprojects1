package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetActualItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionActualDataCalculator}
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
public class BCcPromoteActionActualDataCalculator extends BCcCommonPromoteActionDataCalculator implements BCiBudgetAnalysisCalculator {

	@Override
	protected Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionAmountData(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		Collection<BCcPromoteActionBudgetActualItemEO> promoteActionBudgetActualItemCollection = aPromoteActionSectionEO.getPromoteActionBudgetActualItemCollection();
		Map<BCcValueLevelKey, BigDecimal> valueMap = promoteActionBudgetActualItemCollection.stream()
				.filter(e -> e.getActualAmount() != null)
				.collect(Collectors.toMap(
						e -> new BCcValueLevelKey(e.getValueLevel()),
						e -> BCsCommonUtils.coalesce(e.getActualAmount(), BigDecimal.ZERO)));

		return valueMap;
	}

	@Override
	protected Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionCarCountData(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		Collection<BCcPromoteActionBudgetActualItemEO> promoteActionBudgetActualItemCollection = aPromoteActionSectionEO.getPromoteActionBudgetActualItemCollection();
		Map<BCcValueLevelKey, BigDecimal> valueMap = promoteActionBudgetActualItemCollection.stream()
				.filter(e -> e.getActualCarCount() != null)
				.collect(Collectors.toMap(
						e -> new BCcValueLevelKey(e.getValueLevel()),
						e -> new BigDecimal(e.getActualCarCount())));

		return valueMap;
	}

	@Override
	protected Map<BCcValueLevelKey, BigDecimal> resolvePromoteActionUpeData(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		Collection<BCcPromoteActionBudgetActualItemEO> promoteActionBudgetActualItemCollection = aPromoteActionSectionEO.getPromoteActionBudgetActualItemCollection();
		Map<BCcValueLevelKey, BigDecimal> valueMap = promoteActionBudgetActualItemCollection.stream()
				.filter(e -> e.getActualUpe() != null && e.getActualCarCount() != null)
				.collect(Collectors.toMap(
						e -> new BCcValueLevelKey(e.getValueLevel()),
						e -> e.getActualUpe().multiply(BigDecimal.valueOf(e.getActualCarCount()))));

		return valueMap;
	}
}
