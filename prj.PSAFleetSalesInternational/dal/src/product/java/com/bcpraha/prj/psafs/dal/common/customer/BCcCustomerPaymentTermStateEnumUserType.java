package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermStateEnumUserType}
 * </p>
 * <p>
 * Description: customer payment term state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.03.2023 12:47
 */
public class BCcCustomerPaymentTermStateEnumUserType extends BCcCommonEnumUserType<BCnCustomerPaymentTermState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerPaymentTermStateEnumUserType";

	/**
	 * Constructs {@link BCcCustomerPaymentTermStateEnumUserType}
	 */
	public BCcCustomerPaymentTermStateEnumUserType() {
		super(BCnCustomerPaymentTermState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
