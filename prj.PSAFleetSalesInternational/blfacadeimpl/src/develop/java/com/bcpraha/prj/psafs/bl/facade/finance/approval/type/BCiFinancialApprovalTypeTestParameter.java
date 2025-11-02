package com.bcpraha.prj.psafs.bl.facade.finance.approval.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Type Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01.05.2022 14:59
 */
public interface BCiFinancialApprovalTypeTestParameter extends
		BCiExpectedExceptionsProvider<BCiFinancialApprovalTypeExpectedExceptions> {

	/**
	 * Gets the identifier of the financial approval type
	 *
	 * @return the identifier of the financial approval type
	 */
	BCcDataId getFinancialApprovalTypeId();

	/**
	 * Gets the identifier of the source financial approval type
	 *
	 * @return the identifier of the source financial approval type
	 */
	BCcDataId getSourceFinancialApprovalTypeId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * @return financial approval customer category id
	 */
	BCcDataId getFinancialApprovalCustomerCategoryId();

	/**
	 * Gets the financial approval type filtering condition
	 *
	 * @return the financial approval type filtering condition
	 */
	BCcFilterBinaryCondition<?> getFinancialApprovalTypeFilterCondition();

	/**
	 * Gets expected number of financial approval types
	 *
	 * @return expected number of financial approval types
	 */
	Integer getExpectedFinancialApprovalTypeCount();
}
