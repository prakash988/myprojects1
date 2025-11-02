package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationGroupTypeEnumUserType}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Group Type Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 15.11.2022 11:38
 */
public class BCcFinancialApprovalAuthorizationGroupTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalAuthorizationGroupType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationGroupTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationGroupTypeEnumUserType}
	 */
	public BCcFinancialApprovalAuthorizationGroupTypeEnumUserType() {
		super(BCnFinancialApprovalAuthorizationGroupType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
