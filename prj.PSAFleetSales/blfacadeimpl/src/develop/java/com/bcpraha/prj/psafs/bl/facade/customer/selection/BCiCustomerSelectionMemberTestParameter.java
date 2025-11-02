package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionMemberTestParameter}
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
public interface BCiCustomerSelectionMemberTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * Gets the customer selection member filter condition
	 * 
	 * @return the customer selection member filter condition
	 */
	BCcFilterBinaryCondition<?> getCustomerSelectionMemberFilterCondition();

	/**
	 * Gets expected number of customer selection members
	 * 
	 * @return expected number of customer selection members
	 */
	Integer getExpectedCustomerSelectionMemberCount();

	/**
	 * @return the customer person search pattern
	 */
	String getCustomerPersonSearchPattern();

	/**
	 * @return the identifier of the customer selection member
	 */
	BCcDataId getCustomerSelectionMemberId();

}
