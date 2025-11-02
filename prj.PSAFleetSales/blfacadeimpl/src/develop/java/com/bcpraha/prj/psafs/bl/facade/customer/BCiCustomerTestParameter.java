package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiCustomerTestParameter}
 * </p>
 * <p>
 * Description: Customer test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 28. 11. 2013 18:45:10
 * @version $Rev$
 *
 */
public interface BCiCustomerTestParameter extends BCiExpectedExceptionsProvider<BCiCustomerExpectedExceptions> {

	/**
	 * Gets the customer id
	 * 
	 * @return the customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * Gets the array of identifiers of the expected linked customers
	 * 
	 * @return identifier of the expected linked customers
	 */
	BCcDataId[] getExpectedLinkedCustomerIds();

	/**
	 * Gets identifiers of the customers to be linked
	 * 
	 * @return identifiers of the customers for linking
	 */
	BCcDataId[] getLinkCustomerIds();

	/**
	 * Gets the customer filtering condition
	 * 
	 * @return the customer filtering condition
	 */
	BCcFilterBinaryCondition<?> getCustomerFilterCondition();

	/**
	 * Gets expected number of found customers
	 * 
	 * @return expected number of found customers
	 */
	Integer getExpectedCustomerCount();

	/**
	 * Gets the identifier of the dealer for the new customer
	 * 
	 * @return the identifier of the dealer
	 */
	BCcDataId getNewDealerId();

	/**
	 * Indicates whether the new customer is created with the customer contract
	 * @return <code>true</code> if the customer is created with the customer contract; <code>false</code> otherwise
	 */
	boolean isNewCustomerContractIncluded();
}
