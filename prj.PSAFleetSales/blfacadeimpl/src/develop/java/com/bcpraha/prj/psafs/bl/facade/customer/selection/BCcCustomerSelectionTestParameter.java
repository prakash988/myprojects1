package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionTestParameter}
 * </p>
 * <p>
 * Description: Customer contract facade test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 15. 1. 2014 10:46:43
 * @version $Rev$
 */
public class BCcCustomerSelectionTestParameter implements BCiCustomerSelectionTestParameter {

	private final BCcFilterBinaryCondition<?> customerSelectionFilterCondition;
	private final Integer expectedCustomerSelectionCount;
	private final BCcDataId customerSelectionId;
	private final Integer expectedCustomerCount;
	private final Integer expectedCustomerPersonCount;
	private final BCiCustomerSelectionExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerSelectionTestParameter}
	 * 
	 * @param aCustomerSelectionFilterCondition ...
	 * @param aExpectedCustomerSelectionCount ...
	 * @param aCustomerSelectionId ...
	 * @param aExpectedCustomerCount ...
	 * @param aExpectedCustomerPersonCount ...
	 * @param aExpectedExceptions ...
	 */
	public BCcCustomerSelectionTestParameter(
			BCcFilterBinaryCondition<?> aCustomerSelectionFilterCondition,
			Integer aExpectedCustomerSelectionCount,
			BCcDataId aCustomerSelectionId,
			Integer aExpectedCustomerCount,
			Integer aExpectedCustomerPersonCount,
			BCiCustomerSelectionExpectedExceptions aExpectedExceptions) {

		super();
		this.customerSelectionFilterCondition = aCustomerSelectionFilterCondition;
		this.expectedCustomerSelectionCount = aExpectedCustomerSelectionCount;
		this.customerSelectionId = aCustomerSelectionId;
		this.expectedCustomerCount = aExpectedCustomerCount;
		this.expectedCustomerPersonCount = aExpectedCustomerPersonCount;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCustomerSelectionExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}

	@Override
	public BCcFilterBinaryCondition<?> getCustomerSelectionFilterCondition() {
		return this.customerSelectionFilterCondition;
	}

	@Override
	public Integer getExpectedCustomerSelectionCount() {
		return this.expectedCustomerSelectionCount;
	}

	@Override
	public BCcDataId getCustomerSelectionId() {
		return this.customerSelectionId;
	}

	@Override
	public Integer getExpectedCustomerCount() {
		return this.expectedCustomerCount;
	}

	@Override
	public Integer getExpectedCustomerPersonCount() {
		return this.expectedCustomerPersonCount;
	}

}
