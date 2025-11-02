package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalCancellationReasonEnumUserType}
 * </p>
 * <p>
 * Description: Finance Approval Cancellation Reason Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 12.03.2024 21:04
 */
public class BCcFinancialApprovalCancellationReasonEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalCancellationReason> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalCancellationReasonEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalCancellationReasonEnumUserType}
	 */
	public BCcFinancialApprovalCancellationReasonEnumUserType() {
		super(BCnFinancialApprovalCancellationReason.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
