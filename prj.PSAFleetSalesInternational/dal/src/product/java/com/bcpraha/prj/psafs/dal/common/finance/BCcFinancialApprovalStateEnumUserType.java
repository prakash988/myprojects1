package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalStateEnumUserType}
 * </p>
 * <p>
 * Description: Finance Approval State Enum User Type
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
public class BCcFinancialApprovalStateEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalStateEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalStateEnumUserType}
	 */
	public BCcFinancialApprovalStateEnumUserType() {
		super(BCnFinancialApprovalState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
