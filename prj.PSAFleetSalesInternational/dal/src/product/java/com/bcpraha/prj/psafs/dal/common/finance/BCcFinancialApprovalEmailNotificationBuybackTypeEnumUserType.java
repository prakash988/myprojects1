package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationBuybackType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationBuybackTypeEnumUserType}
 * </p>
 * <p>
 * Description: Finance approval email notification buyback type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.08.2022 11:24
 */
public class BCcFinancialApprovalEmailNotificationBuybackTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalEmailNotificationBuybackType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalEmailNotificationBuybackTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalEmailNotificationBuybackTypeEnumUserType}
	 */
	public BCcFinancialApprovalEmailNotificationBuybackTypeEnumUserType() {
		super(BCnFinancialApprovalEmailNotificationBuybackType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
