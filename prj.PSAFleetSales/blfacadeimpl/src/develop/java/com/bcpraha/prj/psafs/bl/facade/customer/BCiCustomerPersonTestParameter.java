package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiCustomerPersonTestParameter}
 * </p>
 * <p>
 * Description: Customer person test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 28. 11. 2013 18:45:48
 * @version $Rev$
 */
public interface BCiCustomerPersonTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * Gets identifier of the customer's person
	 * 
	 * @return identifier of the customer's person
	 */
	BCcDataId getCustomerPersonId();

	/**
	 * Gets the customer filtering condition
	 * 
	 * @return the customer filtering condition
	 */
	BCcFilterBinaryCondition<?> getCustomerPersonFilterCondition();

	/**
	 * Gets expected number of found customer's person
	 * 
	 * @return expected number of found customer's person
	 */
	Integer getExpectedCustomerPersonCount();

	/**
	 * Gets expected information whether the customer person is referenced or not
	 * 
	 * @return <code>true</code> if the customer person is referenced or not
	 */
	boolean getExpectedIsCustomerPersonReferenced();
}
