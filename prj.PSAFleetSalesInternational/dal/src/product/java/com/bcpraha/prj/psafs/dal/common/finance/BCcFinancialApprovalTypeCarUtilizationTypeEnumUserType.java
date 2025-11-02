package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType}
 * </p>
 * <p>
 * Description: Finance Approval Type Car Utilization Enum User Type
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
public class BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType
		extends BCcCommonEnumUserType<BCnFinancialApprovalTypeCarUtilizationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType}
	 */
	public BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType() {
		super(BCnFinancialApprovalTypeCarUtilizationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
