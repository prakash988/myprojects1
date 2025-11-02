package com.bcpraha.prj.psafs.bl.facade.finance.approval.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeTestParameter}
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
 * @date 01.05.2022 14:53
 */
public class BCcFinancialApprovalTypeTestParameter implements BCiFinancialApprovalTypeTestParameter {

	private final BCcDataId financialApprovalTypeId;
	private final BCcDataId sourceFinancialApprovalTypeId;
	private final BCcDataId mandantId;
	private final BCcDataId financialApprovalCustomerCategoryId;
	private final BCcFilterBinaryCondition<?> financialApprovalTypeFilterCondition;
	private final Integer expectedFinancialApprovalTypeCount;
	private final BCiFinancialApprovalTypeExpectedExceptions expectedExceptions;

	/**
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aSourceFinancialApprovalTypeId source financial approval type id
	 * @param aMandantId mandant id
	 * @param aFinancialApprovalCustomerCategoryId category id
	 * @param aFinancialApprovalTypeFilterCondition financial approval type filter condition
	 * @param aExpectedFinancialApprovalTypeCount expected financial approval type count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalTypeTestParameter(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aSourceFinancialApprovalTypeId,
			BCcDataId aMandantId,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			BCcFilterBinaryCondition<?> aFinancialApprovalTypeFilterCondition,
			Integer aExpectedFinancialApprovalTypeCount,
			BCiFinancialApprovalTypeExpectedExceptions aExpectedExceptions) {
		financialApprovalTypeId = aFinancialApprovalTypeId;
		sourceFinancialApprovalTypeId = aSourceFinancialApprovalTypeId;
		mandantId = aMandantId;
		financialApprovalCustomerCategoryId = aFinancialApprovalCustomerCategoryId;
		financialApprovalTypeFilterCondition = aFinancialApprovalTypeFilterCondition;
		expectedFinancialApprovalTypeCount = aExpectedFinancialApprovalTypeCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getFinancialApprovalTypeId() {
		return financialApprovalTypeId;
	}

	@Override
	public BCcDataId getSourceFinancialApprovalTypeId() {
		return sourceFinancialApprovalTypeId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public BCcDataId getFinancialApprovalCustomerCategoryId() {
		return financialApprovalCustomerCategoryId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getFinancialApprovalTypeFilterCondition() {
		return financialApprovalTypeFilterCondition;
	}

	@Override
	public Integer getExpectedFinancialApprovalTypeCount() {
		return expectedFinancialApprovalTypeCount;
	}

	@Override
	public BCiFinancialApprovalTypeExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
