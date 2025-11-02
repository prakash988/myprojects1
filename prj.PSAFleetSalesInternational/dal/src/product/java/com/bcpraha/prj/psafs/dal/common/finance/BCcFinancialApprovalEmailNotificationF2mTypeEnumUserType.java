package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationF2mType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationF2mTypeEnumUserType}
 * </p>
 * <p>
 * Description: Finance approval email notification f2m type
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
public class BCcFinancialApprovalEmailNotificationF2mTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalEmailNotificationF2mType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalEmailNotificationF2mTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalEmailNotificationF2mTypeEnumUserType}
	 */
	public BCcFinancialApprovalEmailNotificationF2mTypeEnumUserType() {
		super(BCnFinancialApprovalEmailNotificationF2mType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
