package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerPerformanceTestParameter}
 * </p>
 * <p>
 * Description: Customer performance test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14. 11. 2016 16:17:29
 * @version $Rev$
 */
public interface BCiCustomerPerformanceTestParameter extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiCustomerPerformanceExpectedExceptions> {

	/**
	 * @return Identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * @return selected year
	 */
	Integer getSelectedYear();

	/**
	 * @return Expected customer performance count
	 */
	Integer getExpectedCustomerPerformanceCount();

}
