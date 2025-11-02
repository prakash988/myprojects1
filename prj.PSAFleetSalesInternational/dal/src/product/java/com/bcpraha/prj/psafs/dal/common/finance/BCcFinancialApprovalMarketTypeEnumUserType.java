package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalMarketType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalMarketTypeEnumUserType}
 * </p>
 * <p>
 * Description: financial approval market type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.06.2022 15:07
 */
public class BCcFinancialApprovalMarketTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalMarketType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalMarketTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalMarketTypeEnumUserType}
	 */
	public BCcFinancialApprovalMarketTypeEnumUserType() {
		super(BCnFinancialApprovalMarketType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
