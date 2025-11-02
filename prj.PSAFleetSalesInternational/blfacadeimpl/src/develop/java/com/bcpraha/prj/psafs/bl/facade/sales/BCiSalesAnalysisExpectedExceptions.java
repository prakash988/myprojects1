package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSalesAnalysisExpectedExceptions}
 * </p>
 * <p>
 * Description: sales analysis expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/24/2021 11:38 PM
 */
public interface BCiSalesAnalysisExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedSalesAnalysisDataUpdatingException();
}
