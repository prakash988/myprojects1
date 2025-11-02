package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCustomerCareTypeEnumUserType}</p>
 * <p>Description: User type for customer care type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev$
 *
 */
public class BCcCustomerCareTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerCareType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerCareTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCustomerCareTypeEnumUserType}
	 */
	public BCcCustomerCareTypeEnumUserType() {
		super(BCnCustomerCareType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
