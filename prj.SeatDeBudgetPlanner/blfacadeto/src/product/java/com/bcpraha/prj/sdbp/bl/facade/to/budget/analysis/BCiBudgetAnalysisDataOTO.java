package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisDataOTO}
 * </p>
 * <p>
 * Description: Budget analysis data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.04.2021 13:46
 */
@PlTO
public interface BCiBudgetAnalysisDataOTO extends BCiOutputDataObject {

	/**
	 * @return reference value type
	 */
	BCnBudgetAnalysisTargetType getTargetType();

	/**
	 * @return the total value
	 */
	BCiBudgetAnalysisChartValueOTO getTotalValue();

	/**
	 * @return the value list
	 */
	List<BCiBudgetAnalysisChartValueOTO> getValueList();

}
