package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcCustomerPersonTestParameter}
 * </p>
 * <p>
 * Description: Customer person test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 28. 11. 2013 18:49:39
 * @version $Rev$
 */
public class BCcCustomerPersonTestParameter implements BCiCustomerPersonTestParameter {

	private final BCcDataId customerPersonId;
	private final BCcFilterBinaryCondition<?> customerPersonFilterCondition;
	private final Integer expectedCustomerPersonCount;
	private final boolean expectedIsCustomerPersonReferenced;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerPersonTestParameter}
	 * 
	 * @param aCustomerPersonId Identifier of the customer person
	 * @param aCustomerPersonFilterCondition filtering condition for customer person browse list
	 * @param aExpectedCustomerPersonCount Expected number of customer persons
	 * @param aExpectedIsCustomerPersonReferenced Expected information whether the customer person
	 *        is referenced or not
	 * @param aNoExpectedExceptions expected exceptions
	 */
	public BCcCustomerPersonTestParameter(
			BCcDataId aCustomerPersonId,
			BCcFilterBinaryCondition<?> aCustomerPersonFilterCondition,
			Integer aExpectedCustomerPersonCount,
			boolean aExpectedIsCustomerPersonReferenced,
			BCiExpectedExceptions aNoExpectedExceptions) {

		super();
		customerPersonId = aCustomerPersonId;
		customerPersonFilterCondition = aCustomerPersonFilterCondition;
		expectedCustomerPersonCount = aExpectedCustomerPersonCount;
		expectedIsCustomerPersonReferenced = aExpectedIsCustomerPersonReferenced;
		this.expectedExceptions = aNoExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerPersonId() {
		return customerPersonId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getCustomerPersonFilterCondition() {
		return customerPersonFilterCondition;
	}

	@Override
	public Integer getExpectedCustomerPersonCount() {
		return expectedCustomerPersonCount;
	}

	@Override
	public boolean getExpectedIsCustomerPersonReferenced() {
		return expectedIsCustomerPersonReferenced;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}
}
