package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestTestParameter}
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
 * @date 24.05.2022 11:46
 */
public interface BCiFinancialApprovalRequestTestParameter extends BCiExpectedExceptionsProvider<BCiFinancialApprovalRequestExpectedExceptions> {

	/**
	 * Gets the identifier of the financial approval
	 *
	 * @return the identifier of the financial approval
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * Gets the identifier of the financial approval request
	 *
	 * @return the identifier of the financial approval request
	 */
	BCcDataId getFinancialApprovalRequestId();

	/**
	 * Gets the identifier of the financial approval request type
	 *
	 * @return the identifier of the financial approval request type
	 */
	BCcDataId getFinancialApprovalRequestTypeId();

	/**
	 * Gets the financial approval filtering request condition
	 *
	 * @return the financial approval filtering request condition
	 */
	BCcFilterBinaryCondition<?> getFinancialApprovalRequestFilterCondition();

	/**
	 * Gets expected number of financial request approvals
	 *
	 * @return expected number of financial request approvals
	 */
	Integer getExpectedFinancialApprovalRequestCount();
}
