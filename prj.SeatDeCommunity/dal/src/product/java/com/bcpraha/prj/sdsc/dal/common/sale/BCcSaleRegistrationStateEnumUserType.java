package com.bcpraha.prj.sdsc.dal.common.sale;

import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for the sale registration state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 05.03.2020 14:33:00
 */
public class BCcSaleRegistrationStateEnumUserType extends BCcCommonEnumUserType<BCnSaleRegistrationState> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.sale.BCcSaleRegistrationStateEnumUserType";

	/**
	 * Construct {@link BCcSaleRegistrationStateEnumUserType}
	 */
	public BCcSaleRegistrationStateEnumUserType() {
		super(BCnSaleRegistrationState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
