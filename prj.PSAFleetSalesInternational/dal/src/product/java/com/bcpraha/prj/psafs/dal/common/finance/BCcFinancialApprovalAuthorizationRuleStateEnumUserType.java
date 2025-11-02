package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleStateEnumUserType}
 * </p>
 * <p>
 * Description: Finance Approval Authorization Rule State Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.08.2022 17:06
 */
public class BCcFinancialApprovalAuthorizationRuleStateEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalAuthorizationRuleState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleStateEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationRuleStateEnumUserType}
	 */
	public BCcFinancialApprovalAuthorizationRuleStateEnumUserType() {
		super(BCnFinancialApprovalAuthorizationRuleState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
