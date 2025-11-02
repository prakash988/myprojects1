package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCustomerBuyPhaseStateEnumUserType}</p>
 * <p>Description: User type for customer buy phase state enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev$
 *
 */
public class BCcCustomerBuyPhaseStateEnumUserType extends BCcCommonEnumUserType<BCnCustomerBuyPhaseState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerBuyPhaseStateEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCustomerBuyPhaseStateEnumUserType}
	 */
	public BCcCustomerBuyPhaseStateEnumUserType() {
		super(BCnCustomerBuyPhaseState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
