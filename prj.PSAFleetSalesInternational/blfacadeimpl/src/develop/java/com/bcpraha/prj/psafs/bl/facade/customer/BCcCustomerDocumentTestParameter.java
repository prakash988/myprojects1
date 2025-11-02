package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcCustomerDocumentTestParameter}
 * </p>
 * <p>
 * Description: Customer document test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 28. 11. 2013 18:50:30
 * @version $Rev$
 */
public class BCcCustomerDocumentTestParameter implements BCiCustomerDocumentTestParameter {

	private final BCcDataId customerDocumentId;
	private final BCcFilterBinaryCondition<?> customerDocumentFilterCondition;
	private final Integer expectedCustomerDocumentCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerDocumentTestParameter}
	 * 
	 * @param aCustomerDocumentId Identifier of the customer document
	 * @param aCustomerDocumentFilterCondition filtering condition for customer document browse list
	 * @param aExpectedCustomerDocumentCount Expected number of customer documents
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCustomerDocumentTestParameter(
			BCcDataId aCustomerDocumentId,
			BCcFilterBinaryCondition<?> aCustomerDocumentFilterCondition,
			Integer aExpectedCustomerDocumentCount,
			BCiExpectedExceptions aExpectedExceptions) {

		super();
		customerDocumentId = aCustomerDocumentId;
		customerDocumentFilterCondition = aCustomerDocumentFilterCondition;
		expectedCustomerDocumentCount = aExpectedCustomerDocumentCount;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerDocumentId() {
		return customerDocumentId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getCustomerDocumentFilterCondition() {
		return customerDocumentFilterCondition;
	}

	@Override
	public Integer getExpectedCustomerDocumentCount() {
		return expectedCustomerDocumentCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}
}