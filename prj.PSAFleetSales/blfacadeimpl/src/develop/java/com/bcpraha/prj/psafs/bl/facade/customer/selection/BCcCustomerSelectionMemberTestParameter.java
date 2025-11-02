package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionMemberTestParameter}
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
public class BCcCustomerSelectionMemberTestParameter implements BCiCustomerSelectionMemberTestParameter {

	private final BCcFilterBinaryCondition<?> customerSelectionMemberFilterCondition;
	private final Integer expectedCustomerSelectionMemberCount;
	private final String customerPersonSearchPattern;
	private final BCcDataId customerSelectionMemberId;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerSelectionMemberTestParameter}
	 * 
	 * @param aCustomerSelectionMemberFilterCondition ...
	 * @param aExpectedCustomerSelectionMemberCount ...
	 * @param aCustomerPersonSearchPattern ...
	 * @param aCustomerSelectionMemberId ...
	 * @param aExpectedExceptions ...
	 */
	public BCcCustomerSelectionMemberTestParameter(
			BCcFilterBinaryCondition<?> aCustomerSelectionMemberFilterCondition,
			Integer aExpectedCustomerSelectionMemberCount,
			String aCustomerPersonSearchPattern,
			BCcDataId aCustomerSelectionMemberId,
			BCiExpectedExceptions aExpectedExceptions) {

		super();
		this.customerSelectionMemberFilterCondition = aCustomerSelectionMemberFilterCondition;
		this.expectedCustomerSelectionMemberCount = aExpectedCustomerSelectionMemberCount;
		this.customerPersonSearchPattern = aCustomerPersonSearchPattern;
		this.customerSelectionMemberId = aCustomerSelectionMemberId; 
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}

	@Override
	public BCcFilterBinaryCondition<?> getCustomerSelectionMemberFilterCondition() {
		return this.customerSelectionMemberFilterCondition;
	}

	@Override
	public Integer getExpectedCustomerSelectionMemberCount() {
		return this.expectedCustomerSelectionMemberCount;
	}

	@Override
	public String getCustomerPersonSearchPattern() {
		return this.customerPersonSearchPattern;
	}

	@Override
	public BCcDataId getCustomerSelectionMemberId() {
		return this.customerSelectionMemberId;
	}

}
