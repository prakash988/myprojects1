package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCustomerReportTypeEnumUserType}</p>
 * <p>Description: User type for customer report type enum</p>
 * <p>Copyright: Copyright (c) 2021 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 8.12.2021 17:20:39
 */
public class BCcCustomerReportTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerReportType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerReportTypeEnumUserType";

	/**
	 * Constructs {@link BCcCustomerReportTypeEnumUserType}
	 */
	public BCcCustomerReportTypeEnumUserType() {
		super(BCnCustomerReportType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
