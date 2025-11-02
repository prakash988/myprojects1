package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalPropertyTypeEnumUserType}
 * </p>
 * <p>
 * Description: financial approval property type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.03.2023 10:02
 */
public class BCcFinancialApprovalPropertyTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalPropertyType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalPropertyTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalPropertyTypeEnumUserType}
	 */
	public BCcFinancialApprovalPropertyTypeEnumUserType() {
		super(BCnFinancialApprovalPropertyType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
