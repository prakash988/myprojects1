package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleRestrictionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleRestrictionTypeEnumUserType}
 * </p>
 * <p>
 * Description: Finance approval authorization rule restriction enum user type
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
public class BCcFinancialApprovalAuthorizationRuleRestrictionTypeEnumUserType
		extends BCcCommonEnumUserType<BCnFinancialApprovalAuthorizationRuleRestrictionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleRestrictionTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationRuleRestrictionTypeEnumUserType}
	 */
	public BCcFinancialApprovalAuthorizationRuleRestrictionTypeEnumUserType() {
		super(BCnFinancialApprovalAuthorizationRuleRestrictionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
