package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleTypeEnumUserType}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule Type Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 23.06.2022 7:52
 */
public class BCcFinancialApprovalAuthorizationRuleTypeEnumUserType
		extends BCcCommonEnumUserType<BCnFinancialApprovalAuthorizationRuleType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationRuleTypeEnumUserType}
	 */
	public BCcFinancialApprovalAuthorizationRuleTypeEnumUserType() {
		super(BCnFinancialApprovalAuthorizationRuleType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
