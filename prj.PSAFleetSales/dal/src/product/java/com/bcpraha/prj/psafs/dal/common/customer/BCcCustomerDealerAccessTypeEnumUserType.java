package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerDealerAccessType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCustomerDealerAccessTypeEnumUserType}</p>
 * <p>Description: User type for customer dealer access type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev: 320 $
 *
 */
public class BCcCustomerDealerAccessTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerDealerAccessType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerDealerAccessTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCustomerDealerAccessTypeEnumUserType}
	 */
	public BCcCustomerDealerAccessTypeEnumUserType() {
		super(BCnCustomerDealerAccessType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
