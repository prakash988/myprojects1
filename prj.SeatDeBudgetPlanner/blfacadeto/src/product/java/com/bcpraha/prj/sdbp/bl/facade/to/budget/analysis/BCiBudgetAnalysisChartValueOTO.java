package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisChartValueOTO}
 * </p>
 * <p>
 * Description: Budget analysis chart value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.04.2021 15:15
 */
@PlTO
public interface BCiBudgetAnalysisChartValueOTO extends BCiOutputDataObject {

	/**
	 * @return the label
	 */
	String getLabel();

	/**
	 * @return reference value
	 */
	BigDecimal getTargetValue();

	/**
	 * @return value
	 */
	BigDecimal getSourceValue();

}
