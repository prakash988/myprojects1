package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCnFinancialApprovalAuthorizationRequestFilterType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRequestTestParameter}
 * </p>
 * <p>
 * Description: Financial approval authorization request test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 13:56
 */
public interface BCiFinancialApprovalAuthorizationRequestTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets the identifier of the financial approval authorization
	 *
	 * @return the identifier of the financial approval authorization
	 */
	BCcDataId getFinancialApprovalAuthorizationId();

	/**
	 * @return filter
	 */
	BCnFinancialApprovalAuthorizationRequestFilterType getFilterType();

	/**
	 * @return expected count
	 */
	Integer getExpectedFinancialApprovalAuthorizationRequestCount();

	/**
	 * @return expected exceptions
	 */
	BCiFinancialApprovalAuthorizationRequestExpectedExceptions getExpectedExceptions();

}
