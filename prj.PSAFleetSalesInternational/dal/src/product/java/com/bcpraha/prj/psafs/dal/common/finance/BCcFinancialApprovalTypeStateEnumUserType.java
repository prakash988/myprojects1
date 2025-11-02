package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeStateEnumUserType}
 * </p>
 * <p>
 * Description: Finance Approval Type State Enum User Type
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
public class BCcFinancialApprovalTypeStateEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalTypeState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalTypeStateEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalTypeStateEnumUserType}
	 */
	public BCcFinancialApprovalTypeStateEnumUserType() {
		super(BCnFinancialApprovalTypeState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
