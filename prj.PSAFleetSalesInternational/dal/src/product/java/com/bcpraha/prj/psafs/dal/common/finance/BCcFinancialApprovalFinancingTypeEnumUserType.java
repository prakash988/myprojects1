package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalFinancingTypeEnumUserType}
 * </p>
 * <p>
 * Description: Financial Approval Financing Type Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 27.07.2022 16:32
 */
public class BCcFinancialApprovalFinancingTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalFinancingType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalFinancingTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalFinancingTypeEnumUserType}
	 */
	public BCcFinancialApprovalFinancingTypeEnumUserType() {
		super(BCnFinancialApprovalFinancingType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
