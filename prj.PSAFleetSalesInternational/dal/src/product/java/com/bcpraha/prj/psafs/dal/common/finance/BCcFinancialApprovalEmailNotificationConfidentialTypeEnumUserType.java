package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationConfidentialType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationConfidentialTypeEnumUserType}
 * </p>
 * <p>
 * Description: Finance approval email notification confidential type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 09.01.2024 8:48
 */
public class BCcFinancialApprovalEmailNotificationConfidentialTypeEnumUserType extends
		BCcCommonEnumUserType<BCnFinancialApprovalEmailNotificationConfidentialType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalEmailNotificationConfidentialTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalEmailNotificationConfidentialTypeEnumUserType}
	 */
	public BCcFinancialApprovalEmailNotificationConfidentialTypeEnumUserType() {
		super(BCnFinancialApprovalEmailNotificationConfidentialType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
