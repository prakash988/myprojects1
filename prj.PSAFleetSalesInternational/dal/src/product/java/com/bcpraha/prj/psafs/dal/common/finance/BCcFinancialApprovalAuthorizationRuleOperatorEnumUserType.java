package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleOperator;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleOperatorEnumUserType}
 * </p>
 * <p>
 * Description: Finance approval authorization rule operator Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23.05.2022 3:46
 */
public class BCcFinancialApprovalAuthorizationRuleOperatorEnumUserType
		extends BCcCommonEnumUserType<BCnFinancialApprovalAuthorizationRuleOperator> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleOperatorEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationRuleOperatorEnumUserType}
	 */
	public BCcFinancialApprovalAuthorizationRuleOperatorEnumUserType() {
		super(BCnFinancialApprovalAuthorizationRuleOperator.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
