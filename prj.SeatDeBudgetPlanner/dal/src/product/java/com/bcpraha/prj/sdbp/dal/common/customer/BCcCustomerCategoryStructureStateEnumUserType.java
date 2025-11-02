package com.bcpraha.prj.sdbp.dal.common.customer;

import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureStateEnumUserType}
 * </p>
 * <p>
 * Description: Data source type user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 8/1/2023 12:49 PM
 */
public class BCcCustomerCategoryStructureStateEnumUserType extends BCcCommonEnumUserType<BCnCustomerCategoryStructureState> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.customer.BCcCustomerCategoryStructureStateEnumUserType";

	/**
	 * Constructs {@link BCcCustomerCategoryStructureStateEnumUserType}
	 */
	public BCcCustomerCategoryStructureStateEnumUserType() {
		super(BCnCustomerCategoryStructureState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
