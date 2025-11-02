package com.bcpraha.prj.psafs.bl.facade.admin.finance.tooltip;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTooltipTestParameter}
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
 * @date 08.08.2022 17:10
 */
public class BCcFinancialApprovalTooltipTestParameter extends BCcCommonTestParameter
		implements BCiFinancialApprovalTooltipTestParameter {

	private final BCcDataId financialApprovalTooltipId;
	private final BCnFinancialApprovalFieldType financialApprovalFieldType;
	private final String tooltip;
	private final Integer expectedFinancialApprovalTooltipCount;
	private final BCiFinancialApprovalTooltipExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcFinancialApprovalTooltipTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aFinancialApprovalTooltipId financial approval field tooltip id
	 * @param aFinancialApprovalFieldType financial approval field
	 * @param aTooltip tooltip
	 * @param aExpectedFinancialApprovalTooltipCount expected financial approval field tooltip count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalTooltipTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aFinancialApprovalTooltipId,
			BCnFinancialApprovalFieldType aFinancialApprovalFieldType,
			String aTooltip,
			int aExpectedFinancialApprovalTooltipCount,
			BCiFinancialApprovalTooltipExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		financialApprovalTooltipId = aFinancialApprovalTooltipId;
		financialApprovalFieldType = aFinancialApprovalFieldType;
		tooltip = aTooltip;
		expectedFinancialApprovalTooltipCount = aExpectedFinancialApprovalTooltipCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getFinancialApprovalTooltipId() {
		return financialApprovalTooltipId;
	}

	@Override
	public BCnFinancialApprovalFieldType getFinancialApprovalFieldType() {
		return financialApprovalFieldType;
	}

	@Override
	public String getTooltip() {
		return tooltip;
	}

	@Override
	public int getExpectedFinancialApprovalTooltipCount() {
		return expectedFinancialApprovalTooltipCount;
	}

	@Override
	public BCiFinancialApprovalTooltipExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
