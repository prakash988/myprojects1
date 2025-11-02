package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCustomerTypeEnumUserType}</p>
 * <p>Description: User type for customer type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev$
 *
 */
public class BCcCustomerTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCustomerTypeEnumUserType}
	 */
	public BCcCustomerTypeEnumUserType() {
		super(BCnCustomerType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
