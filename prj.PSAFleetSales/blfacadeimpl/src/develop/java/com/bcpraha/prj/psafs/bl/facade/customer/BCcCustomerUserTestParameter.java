package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerUserTestParameter}
 * </p>
 * <p>
 * Description: Customer user test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 5. 12. 2015 12:57:30
 */
public class BCcCustomerUserTestParameter extends BCcCommonTestParameter implements BCiCustomerUserTestParameter {

	private final BCcDataId customerId;
	private final BCcFilterBinaryCondition<?> customerUserFilterCondition;
	private final Integer expectedCustomerUserCount;
	private final BCcDataId customerUserId;
	private final int passwordMaxAge;
	private final BCiCustomerUserExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerUserTestParameter}
	 *
	 * @param aUserTestParameter User test parameter
	 * @param aCustomerId the identifier of the customer
	 * @param aCustomerUserFilterCondition the filter condition
	 * @param aExpectedCustomerUserCount Expected customer contract employee certificate count
	 * @param aCustomerUserId the identifier of the customer user
	 * @param aExpectedExceptions Expected exceptions
	 * @param aPasswordMaxAge password max age
	 */
	public BCcCustomerUserTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCustomerId,
			BCcFilterBinaryCondition<?> aCustomerUserFilterCondition,
			Integer aExpectedCustomerUserCount,
			BCcDataId aCustomerUserId,
			int aPasswordMaxAge,
			BCiCustomerUserExpectedExceptions aExpectedExceptions) {

		super(aUserTestParameter);
		this.customerId = aCustomerId;
		this.customerUserFilterCondition = aCustomerUserFilterCondition;
		this.expectedCustomerUserCount = aExpectedCustomerUserCount;
		this.customerUserId = aCustomerUserId;
		this.passwordMaxAge = aPasswordMaxAge;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCustomerUserExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getCustomerUserFilterCondition() {
		return customerUserFilterCondition;
	}

	@Override
	public Integer getExpectedCustomerUserCount() {
		return expectedCustomerUserCount;
	}

	@Override
	public BCcDataId getCustomerUserId() {
		return customerUserId;
	}

	@Override
	public int getPasswordMaxAge() {
		return passwordMaxAge;
	}

}
