package com.bcpraha.prj.psafs.bl.facade.admin.finance.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestTypeTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Request Type Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07.08.2022 2:00
 */
public class BCcFinancialApprovalRequestTypeTestParameter extends BCcCommonTestParameter
		implements BCiFinancialApprovalRequestTypeTestParameter {

	private final BCcDataId financialApprovalRequestTypeId;
	private final String financialApprovalRequestTypeName;
	private final Integer expectedFinancialApprovalRequestTypeCount;
	private final BCiFinancialApprovalRequestTypeExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcFinancialApprovalRequestTypeTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aFinancialApprovalRequestTypeId financial approval request type id
	 * @param aFinancialApprovalRequestTypeName financial approval request type name
	 * @param aExpectedFinancialApprovalRequestTypeCount expected financial approval request type count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalRequestTypeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aFinancialApprovalRequestTypeId,
			String aFinancialApprovalRequestTypeName,
			int aExpectedFinancialApprovalRequestTypeCount,
			BCiFinancialApprovalRequestTypeExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		financialApprovalRequestTypeId = aFinancialApprovalRequestTypeId;
		financialApprovalRequestTypeName = aFinancialApprovalRequestTypeName;
		expectedFinancialApprovalRequestTypeCount = aExpectedFinancialApprovalRequestTypeCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getFinancialApprovalRequestTypeId() {
		return financialApprovalRequestTypeId;
	}

	@Override
	public String getFinancialApprovalRequestTypeName() {
		return financialApprovalRequestTypeName;
	}

	@Override
	public int getExpectedFinancialApprovalRequestTypeCount() {
		return expectedFinancialApprovalRequestTypeCount;
	}

	@Override
	public BCiFinancialApprovalRequestTypeExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
