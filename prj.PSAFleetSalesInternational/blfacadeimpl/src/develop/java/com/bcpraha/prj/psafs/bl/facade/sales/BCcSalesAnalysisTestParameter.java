package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcSalesAnalysisTestParameter}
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
 * @date 2/24/2021 11:40 PM
 */
public class BCcSalesAnalysisTestParameter implements BCiSalesAnalysisTestParameter {

	private final BCcFilterBinaryCondition<?> salesAnalysisFilterCondition;
	private final Integer expectedSalesAnalysisCount;
	private final BCiSalesAnalysisExpectedExceptions expectedExceptions;

	/**
	 * @param aSalesAnalysisFilterCondition sales analysis filter condition
	 * @param aExpectedSalesAnalysisCount expected sales analysis count
	 * @param aExpectedExceptions expected exception
	 */
	public BCcSalesAnalysisTestParameter(
			BCcFilterBinaryCondition<?> aSalesAnalysisFilterCondition,
			Integer aExpectedSalesAnalysisCount, BCiSalesAnalysisExpectedExceptions aExpectedExceptions) {
		salesAnalysisFilterCondition = aSalesAnalysisFilterCondition;
		expectedSalesAnalysisCount = aExpectedSalesAnalysisCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcFilterBinaryCondition<?> getSalesAnalysisFilterCondition() {
		return salesAnalysisFilterCondition;
	}

	@Override
	public Integer getExpectedSalesAnalysisCount() {
		return expectedSalesAnalysisCount;
	}

	@Override
	public BCiSalesAnalysisExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
