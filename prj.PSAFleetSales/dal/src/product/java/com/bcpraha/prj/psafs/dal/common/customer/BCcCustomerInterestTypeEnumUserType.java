package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCustomerInterestTypeEnumUserType}</p>
 * <p>Description: User type for customer relation type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev: 244 $
 *
 */
public class BCcCustomerInterestTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerInterestType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerInterestTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCustomerInterestTypeEnumUserType}
	 */
	public BCcCustomerInterestTypeEnumUserType() {
		super(BCnCustomerInterestType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
