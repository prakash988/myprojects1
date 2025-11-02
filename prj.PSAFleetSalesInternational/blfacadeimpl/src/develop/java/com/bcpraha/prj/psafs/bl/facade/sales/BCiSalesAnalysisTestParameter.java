package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiSalesAnalysisTestParameter}
 * </p>
 * <p>
 * Description: sales analysis test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/24/2021 11:35 PM
 */
public interface BCiSalesAnalysisTestParameter extends BCiExpectedExceptionsProvider<BCiSalesAnalysisExpectedExceptions> {

	/**
	 * Gets the sales analysis filtering condition
	 *
	 * @return the sales analysis filtering condition
	 */
	BCcFilterBinaryCondition<?> getSalesAnalysisFilterCondition();

	/**
	 * Gets expected number of found sales analysis
	 *
	 * @return expected number of found sales analysis
	 */
	Integer getExpectedSalesAnalysisCount();
}
