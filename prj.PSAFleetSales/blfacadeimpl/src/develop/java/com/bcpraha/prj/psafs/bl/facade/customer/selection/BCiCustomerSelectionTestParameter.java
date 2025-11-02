package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionTestParameter}
 * </p>
 * <p>
 * Description: Customer contract facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 15. 1. 2014 10:43:51
 * @version $Rev$
 */
public interface BCiCustomerSelectionTestParameter extends BCiExpectedExceptionsProvider<BCiCustomerSelectionExpectedExceptions> {

	/**
	 * Gets the customer selection filter condition
	 * 
	 * @return the customer selection filter condition
	 */
	BCcFilterBinaryCondition<?> getCustomerSelectionFilterCondition();

	/**
	 * Gets expected number of customer selections
	 * 
	 * @return expected number of customer selections
	 */
	Integer getExpectedCustomerSelectionCount();

	/**
	 * @return the identifier of the customer selection
	 */
	BCcDataId getCustomerSelectionId();

	/**
	 * Gets expected number of customers in the selection
	 * 
	 * @return expected number of customers in the selection
	 */
	Integer getExpectedCustomerCount();

	/**
	 * Gets expected number of customer persons in the selection
	 * 
	 * @return expected number of customer persons in the selection
	 */
	Integer getExpectedCustomerPersonCount();
	
}
