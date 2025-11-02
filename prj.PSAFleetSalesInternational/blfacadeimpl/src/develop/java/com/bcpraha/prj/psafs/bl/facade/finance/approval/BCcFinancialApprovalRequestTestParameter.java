package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestTestParameter}
 * </p>
 * <p>
 * Description: financial approval request test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 24.05.2022 11:55
 */
public class BCcFinancialApprovalRequestTestParameter implements BCiFinancialApprovalRequestTestParameter{

	private final BCcDataId financialApprovalId;
	private final BCcDataId financialApprovalRequestId;
	private final BCcDataId financialApprovalRequestTypeId;
	private final BCcFilterBinaryCondition<?> financialApprovalRequestFilterCondition;
	private final Integer expectedFinancialApprovalRequestCount;
	private final BCiFinancialApprovalRequestExpectedExceptions expectedExceptions;

	/**
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aFinancialApprovalRequestId identifier of the financial approval request
	 * @param aFinancialApprovalRequestTypeId identifier of the financial approval request type
	 * @param aFinancialApprovalRequestFilterCondition financial approval request filter condition
	 * @param aExpectedFinancialApprovalRequestCount expected financial approval request count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalRequestTestParameter(
			BCcDataId aFinancialApprovalId,
			BCcDataId aFinancialApprovalRequestId,
			BCcDataId aFinancialApprovalRequestTypeId,
			BCcFilterBinaryCondition<?> aFinancialApprovalRequestFilterCondition,
			Integer aExpectedFinancialApprovalRequestCount,
			BCiFinancialApprovalRequestExpectedExceptions aExpectedExceptions) {
		financialApprovalId = aFinancialApprovalId;
		financialApprovalRequestId = aFinancialApprovalRequestId;
		financialApprovalRequestTypeId = aFinancialApprovalRequestTypeId;
		financialApprovalRequestFilterCondition = aFinancialApprovalRequestFilterCondition;
		expectedFinancialApprovalRequestCount = aExpectedFinancialApprovalRequestCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getFinancialApprovalId() {
		return financialApprovalId;
	}

	@Override
	public BCcDataId getFinancialApprovalRequestId() {
		return financialApprovalRequestId;
	}

	@Override
	public BCcDataId getFinancialApprovalRequestTypeId() {
		return financialApprovalRequestTypeId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getFinancialApprovalRequestFilterCondition() {
		return financialApprovalRequestFilterCondition;
	}

	@Override
	public Integer getExpectedFinancialApprovalRequestCount() {
		return expectedFinancialApprovalRequestCount;
	}

	@Override
	public BCiFinancialApprovalRequestExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
