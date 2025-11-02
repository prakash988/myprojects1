package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCustomerLeaserTypeEnumUserType}</p>
 * <p>Description: User type for customer leaser type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev$
 *
 */
public class BCcCustomerLeaserTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerLeaserType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerLeaserTypeEnumUserType";

	/**
	 * Constructs {@link BCcCustomerLeaserTypeEnumUserType}
	 */
	public BCcCustomerLeaserTypeEnumUserType() {
		super(BCnCustomerLeaserType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
