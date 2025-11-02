package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcCustomerTestParameter}
 * </p>
 * <p>
 * Description: Customer test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 28. 11. 2013 18:47:59
 * @version $Rev$
 */
public class BCcCustomerTestParameter implements BCiCustomerTestParameter {

	private final BCcDataId customerId;
	private final BCcDataId[] expectedLinkedCustomerIds;
	private final BCcDataId[] linkCustomerIds;
	private final BCcFilterBinaryCondition<?> customerFilterCondition;
	private final Integer expectedCustomerCount;
	private final BCcDataId newDealerId;
	private final boolean newCustomerContractIncluded;
	private final BCiCustomerExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerTestParameter}
	 * 
	 * @param aCustomerId customer id
	 * @param aExpectedLinkedCustomerIds Expected identifier of the linked customer
	 * @param aLinkCustomerIds Identifier of the customer for linking
	 * @param aCustomerFilterCondition filtering condition for customer browse list
	 * @param aExpectedCustomerCount Expected number of found dealers
	 * @param aNewDealerId Identifier of the dealer for the new customer
	 * @param aNewCustomerContractIncluded Indicates whether the new customer is created with the customer contract
	 * @param aCustomerExpectedExceptions expected exceptions
	 */
	public BCcCustomerTestParameter(
			BCcDataId aCustomerId,
			BCcDataId[] aExpectedLinkedCustomerIds,
			BCcDataId[] aLinkCustomerIds,
			BCcFilterBinaryCondition<?> aCustomerFilterCondition,
			Integer aExpectedCustomerCount,
			BCcDataId aNewDealerId,
			boolean aNewCustomerContractIncluded,
			BCiCustomerExpectedExceptions aCustomerExpectedExceptions) {

		super();
		this.customerId = aCustomerId;
		this.expectedLinkedCustomerIds = aExpectedLinkedCustomerIds;
		this.linkCustomerIds = aLinkCustomerIds;
		this.customerFilterCondition = aCustomerFilterCondition;
		this.expectedCustomerCount = aExpectedCustomerCount;
		this.newDealerId = aNewDealerId;
		this.newCustomerContractIncluded = aNewCustomerContractIncluded;
		this.expectedExceptions = aCustomerExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerId() {
		return this.customerId;
	}

	@Override
	public BCcDataId[] getExpectedLinkedCustomerIds() {
		return this.expectedLinkedCustomerIds;
	}

	@Override
	public BCcDataId[] getLinkCustomerIds() {
		return this.linkCustomerIds;
	}

	@Override
	public BCcFilterBinaryCondition<?> getCustomerFilterCondition() {
		return this.customerFilterCondition;
	}

	@Override
	public Integer getExpectedCustomerCount() {
		return this.expectedCustomerCount;
	}

	@Override
	public BCcDataId getNewDealerId() {
		return this.newDealerId;
	}

	@Override
	public boolean isNewCustomerContractIncluded() {
		return this.newCustomerContractIncluded;
	}

	@Override
	public BCiCustomerExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}
}
