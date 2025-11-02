package com.bcpraha.prj.psafs.dal.common.customer;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractReportType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCustomerContractReportTypeEnumUserType}</p>
 * <p>Description: User type for the customer contract report type enum</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 30.5.2018 17:30:39
 * @version $Rev$
 *
 */
public class BCcCustomerContractReportTypeEnumUserType extends BCcCommonEnumUserType<BCnCustomerContractReportType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractReportTypeEnumUserType";

	/**
	 * Constructs {@link BCcCustomerContractReportTypeEnumUserType}
	 */
	public BCcCustomerContractReportTypeEnumUserType() {
		super(BCnCustomerContractReportType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
