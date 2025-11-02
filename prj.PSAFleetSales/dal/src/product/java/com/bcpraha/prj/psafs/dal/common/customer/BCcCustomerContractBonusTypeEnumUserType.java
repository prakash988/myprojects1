package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCustomerContractBonusTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for customer contract bonus type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 23.10.2015 12:16:39
 * @version $Rev: 320 $
 */
public class BCcCustomerContractBonusTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerContractBonusType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractBonusTypeEnumUserType";

	/**
	 * Constructs {@link BCcCustomerContractBonusTypeEnumUserType}
	 */
	public BCcCustomerContractBonusTypeEnumUserType() {
		super(BCnCustomerContractBonusType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
