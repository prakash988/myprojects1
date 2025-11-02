package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCustomerContractStateEnumUserType}</p>
 * <p>Description: User type for customer contract state enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev$
 *
 */
public class BCcCustomerContractStateEnumUserType extends BCcCommonEnumUserType<BCnCustomerContractState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractStateEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCustomerContractStateEnumUserType}
	 */
	public BCcCustomerContractStateEnumUserType() {
		super(BCnCustomerContractState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
