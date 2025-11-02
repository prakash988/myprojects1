package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCustomerContractExtensionTypeEnumUserType}</p>
 * <p>Description: User type for customer contract extension type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev: 320 $
 *
 */
public class BCcCustomerContractExtensionTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerContractExtensionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractExtensionTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCustomerContractExtensionTypeEnumUserType}
	 */
	public BCcCustomerContractExtensionTypeEnumUserType() {
		super(BCnCustomerContractExtensionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
