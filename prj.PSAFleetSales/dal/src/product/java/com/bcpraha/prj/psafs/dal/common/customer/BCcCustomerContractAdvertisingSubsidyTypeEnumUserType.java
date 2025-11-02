package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCustomerContractAdvertisingSubsidyTypeEnumUserType}</p>
 * <p>Description: User type for customer contract advertising subsidy type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev: 320 $
 *
 */
public class BCcCustomerContractAdvertisingSubsidyTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerContractAdvertisingSubsidyType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractAdvertisingSubsidyTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCustomerContractAdvertisingSubsidyTypeEnumUserType}
	 */
	public BCcCustomerContractAdvertisingSubsidyTypeEnumUserType() {
		super(BCnCustomerContractAdvertisingSubsidyType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
