package com.bcpraha.prj.sdbp.dal.common.customer;

import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryIncentiveType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryIncentiveTypeEnumUserType}
 * </p>
 * <p>
 * Description: The customer category incentive type user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.10.2023 9:25
 */
public class BCcCustomerCategoryIncentiveTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerCategoryIncentiveType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.customer.BCcCustomerCategoryIncentiveTypeEnumUserType";

	/**
	 * Constructs {@link BCcCustomerCategoryIncentiveTypeEnumUserType}
	 */
	public BCcCustomerCategoryIncentiveTypeEnumUserType() {
		super(BCnCustomerCategoryIncentiveType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
