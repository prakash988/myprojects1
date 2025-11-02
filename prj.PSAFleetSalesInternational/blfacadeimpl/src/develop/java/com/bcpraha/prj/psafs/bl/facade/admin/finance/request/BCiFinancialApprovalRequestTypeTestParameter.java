package com.bcpraha.prj.psafs.bl.facade.admin.finance.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestTypeTestParameter}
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
 * @date 07.08.2022 2:01
 */
public interface BCiFinancialApprovalRequestTypeTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiFinancialApprovalRequestTypeExpectedExceptions> {

	/**
	 * @return financial approval request type id
	 */
	BCcDataId getFinancialApprovalRequestTypeId();

	/**
	 * @return financial approval request type name
	 */
	String getFinancialApprovalRequestTypeName();

	/**
	 * @return expected number of found financial approval request types
	 */
	int getExpectedFinancialApprovalRequestTypeCount();
}
