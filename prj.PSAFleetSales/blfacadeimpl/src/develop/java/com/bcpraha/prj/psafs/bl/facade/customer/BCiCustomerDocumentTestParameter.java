package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiCustomerDocumentTestParameter}
 * </p>
 * <p>
 * Description: Customer document test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 28. 11. 2013 18:46:09
 * @version $Rev$
 *
 */
public interface BCiCustomerDocumentTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * Gets identifier of the customer's document
	 * 
	 * @return identifier of the customer's document
	 */
	BCcDataId getCustomerDocumentId();

	/**
	 * Gets the customer filtering condition
	 * 
	 * @return the customer filtering condition
	 */
	BCcFilterBinaryCondition<?> getCustomerDocumentFilterCondition();

	/**
	 * Gets expected number of found customer's document
	 * 
	 * @return expected number of found customer's document
	 */
	Integer getExpectedCustomerDocumentCount();
}
