package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalFieldTypeEnumUserType}
 * </p>
 * <p>
 * Description: financial approval field type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.10.2022 14:06
 */
public class BCcFinancialApprovalFieldTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalFieldType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalFieldTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalFieldTypeEnumUserType}
	 */
	public BCcFinancialApprovalFieldTypeEnumUserType() {
		super(BCnFinancialApprovalFieldType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}