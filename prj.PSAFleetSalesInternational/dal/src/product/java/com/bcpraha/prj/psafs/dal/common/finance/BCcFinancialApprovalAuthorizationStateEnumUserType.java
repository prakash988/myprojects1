package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationStateEnumUserType}
 * </p>
 * <p>
 * Description: Financial Approval Authorization State Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.06.2022 10:04
 */
public class BCcFinancialApprovalAuthorizationStateEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalAuthorizationState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationStateEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationLevelEnumUserType}
	 */
	public BCcFinancialApprovalAuthorizationStateEnumUserType() {
		super(BCnFinancialApprovalAuthorizationState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
