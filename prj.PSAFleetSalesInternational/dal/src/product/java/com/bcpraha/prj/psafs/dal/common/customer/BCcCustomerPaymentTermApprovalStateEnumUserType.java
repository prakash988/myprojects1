package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalStateEnumUserType}
 * </p>
 * <p>
 * Description: Customer payment term approval state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2023 9:46
 */
public class BCcCustomerPaymentTermApprovalStateEnumUserType extends BCcCommonEnumUserType<BCnCustomerPaymentTermApprovalState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerPaymentTermApprovalStateEnumUserType";

	/**
	 * Constructs {@link BCcCustomerPaymentTermApprovalAuthorizationStateEnumUserType}
	 */
	public BCcCustomerPaymentTermApprovalStateEnumUserType() {
		super(BCnCustomerPaymentTermApprovalState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}