package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationLevelEnumUserType}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Level Enum User Type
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
public class BCcFinancialApprovalAuthorizationLevelEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalAuthorizationLevel> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationLevelEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationLevelEnumUserType}
	 */
	public BCcFinancialApprovalAuthorizationLevelEnumUserType() {
		super(BCnFinancialApprovalAuthorizationLevel.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
