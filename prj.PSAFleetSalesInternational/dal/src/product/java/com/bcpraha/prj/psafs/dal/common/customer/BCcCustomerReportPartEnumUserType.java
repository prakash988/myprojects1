package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCustomerReportPartEnumUserType}</p>
 * <p>Description: User type for customer report part enum</p>
 * <p>Copyright: Copyright (c) 2021 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 1.6.2021 22:14:39
 * @version $Rev$
 *
 */
public class BCcCustomerReportPartEnumUserType extends BCcCommonEnumUserType<BCnCustomerReportPart> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerReportPartEnumUserType";

	/**
	 * Constructs {@link BCcCustomerReportPartEnumUserType}
	 */
	public BCcCustomerReportPartEnumUserType() {
		super(BCnCustomerReportPart.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
