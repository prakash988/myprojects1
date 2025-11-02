package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalSalesTypeEnumUserType}
 * </p>
 * <p>
 * Description: financial approval sales type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.06.2022 15:04
 */
public class BCcFinancialApprovalSalesTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalSalesType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalSalesTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalSalesTypeEnumUserType}
	 */
	public BCcFinancialApprovalSalesTypeEnumUserType() {
		super(BCnFinancialApprovalSalesType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
