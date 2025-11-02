package com.bcpraha.prj.psafs.bl.facade.admin.finance.tooltip;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTooltipTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Tooltip Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 08.08.2022 17:18
 */
public interface BCiFinancialApprovalTooltipTestParameter extends BCiCommonTestParameter,
		BCiExpectedExceptionsProvider<BCiFinancialApprovalTooltipExpectedExceptions> {

	/**
	 * @return financial approval tooltip id
	 */
	BCcDataId getFinancialApprovalTooltipId();

	/**
	 * @return financial approval field type
	 */
	BCnFinancialApprovalFieldType getFinancialApprovalFieldType();

	/**
	 * @return tooltip
	 */
	String getTooltip();

	/**
	 * @return expected number of found financial approval tooltips
	 */
	int getExpectedFinancialApprovalTooltipCount();
}
