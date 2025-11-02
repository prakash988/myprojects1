package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationTypeEnumUserType}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Type Enum User Type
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
public class BCcFinancialApprovalAuthorizationTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalAuthorizationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationLevelEnumUserType}
	 */
	public BCcFinancialApprovalAuthorizationTypeEnumUserType() {
		super(BCnFinancialApprovalAuthorizationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
