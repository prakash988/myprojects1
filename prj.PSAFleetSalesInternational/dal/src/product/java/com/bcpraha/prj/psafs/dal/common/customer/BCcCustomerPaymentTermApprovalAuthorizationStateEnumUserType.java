package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalAuthorizationStateEnumUserType}
 * </p>
 * <p>
 * Description: Customer payment term authorization State Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.06.2022 10:04
 */
public class BCcCustomerPaymentTermApprovalAuthorizationStateEnumUserType
		extends BCcCommonEnumUserType<BCnCustomerPaymentTermApprovalAuthorizationState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerPaymentTermApprovalAuthorizationStateEnumUserType";

	/**
	 * Constructs {@link BCcCustomerPaymentTermApprovalAuthorizationStateEnumUserType}
	 */
	public BCcCustomerPaymentTermApprovalAuthorizationStateEnumUserType() {
		super(BCnCustomerPaymentTermApprovalAuthorizationState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
