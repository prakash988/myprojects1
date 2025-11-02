package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalBuybackTypeEnumUserType}
 * </p>
 * <p>
 * Description: financial approval buyback type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.06.2022 15:03
 */
public class BCcFinancialApprovalBuybackTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalBuybackType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalBuybackTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalBuybackTypeEnumUserType}
	 */
	public BCcFinancialApprovalBuybackTypeEnumUserType() {
		super(BCnFinancialApprovalBuybackType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}