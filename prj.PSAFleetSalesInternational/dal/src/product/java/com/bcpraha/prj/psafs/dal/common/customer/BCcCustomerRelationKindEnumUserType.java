package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCustomerRelationKindEnumUserType}</p>
 * <p>Description: User type for customer relation kind enum</p>
 * <p>Copyright: Copyright (c) 2021 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.3.2021 19:40:39
 * @version $Rev$
 *
 */
public class BCcCustomerRelationKindEnumUserType extends BCcCommonEnumUserType<BCnCustomerRelationKind> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationKindEnumUserType";

	/**
	 * Constructs {@link BCcCustomerRelationKindEnumUserType}
	 */
	public BCcCustomerRelationKindEnumUserType() {
		super(BCnCustomerRelationKind.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
