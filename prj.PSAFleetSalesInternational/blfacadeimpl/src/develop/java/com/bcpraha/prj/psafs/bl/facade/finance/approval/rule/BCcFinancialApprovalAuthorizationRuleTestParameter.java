package com.bcpraha.prj.psafs.bl.facade.finance.approval.rule;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 30.06.2022 7:01
 */
public class BCcFinancialApprovalAuthorizationRuleTestParameter implements BCiFinancialApprovalAuthorizationRuleTestParameter {

	private final BCcDataId financialApprovalAuthorizationRuleId;
	private final BCnFinancialApprovalAuthorizationRuleType financialApprovalAuthorizationRuleType;
	private final BCcDataId financialApprovalCustomerCategoryId;
	private final List<BCcDataId> marketIdList;
	private final List<BCcDataId> passengerMandantIdList;
	private final List<BCcDataId> commercialMandantIdList;
	private final boolean isForceUpdate;
	private final BCcFilterBinaryCondition<?> financialApprovalAuthorizationRuleFilterCondition;
	private final Integer expectedFinancialApprovalAuthorizationRuleCount;
	private final BCiFinancialApprovalAuthorizationRuleExpectedExceptions expectedExceptions;

	/**
	 * @param aFinancialApprovalAuthorizationRuleId identifier of the financial approval authorization rule
	 * @param aFinancialApprovalAuthorizationRuleType the financial approval authorization rule type
	 * @param aFinancialApprovalCustomerCategoryId the customer category id
	 * @param aMarketIdList market id list
	 * @param aPassengerMandantIdList passenger mandant id list
	 * @param aCommercialMandantIdList commercial mandant id list
	 * @param aIsForceUpdate is force update
	 * @param aFinancialApprovalAuthorizationRuleFilterCondition financial approval authorization rule filter condition
	 * @param aExpectedFinancialApprovalAuthorizationRuleCount expected financial approval authorization rule count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalAuthorizationRuleTestParameter(
			BCcDataId aFinancialApprovalAuthorizationRuleId,
			BCnFinancialApprovalAuthorizationRuleType aFinancialApprovalAuthorizationRuleType,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			List<BCcDataId> aMarketIdList,
			List<BCcDataId> aPassengerMandantIdList,
			List<BCcDataId> aCommercialMandantIdList,
			boolean aIsForceUpdate,
			BCcFilterBinaryCondition<?> aFinancialApprovalAuthorizationRuleFilterCondition,
			Integer aExpectedFinancialApprovalAuthorizationRuleCount,
			BCiFinancialApprovalAuthorizationRuleExpectedExceptions aExpectedExceptions) {
		financialApprovalAuthorizationRuleId = aFinancialApprovalAuthorizationRuleId;
		financialApprovalAuthorizationRuleType = aFinancialApprovalAuthorizationRuleType;
		financialApprovalCustomerCategoryId = aFinancialApprovalCustomerCategoryId;
		marketIdList = aMarketIdList;
		passengerMandantIdList = aPassengerMandantIdList;
		commercialMandantIdList = aCommercialMandantIdList;
		isForceUpdate = aIsForceUpdate;
		financialApprovalAuthorizationRuleFilterCondition = aFinancialApprovalAuthorizationRuleFilterCondition;
		expectedFinancialApprovalAuthorizationRuleCount = aExpectedFinancialApprovalAuthorizationRuleCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getFinancialApprovalAuthorizationRuleId() {
		return financialApprovalAuthorizationRuleId;
	}

	@Override
	public BCnFinancialApprovalAuthorizationRuleType getFinancialApprovalAuthorizationRuleType() {
		return financialApprovalAuthorizationRuleType;
	}

	@Override
	public BCcDataId getFinancialApprovalCustomerCategoryId() {
		return financialApprovalCustomerCategoryId;
	}

	@Override
	public List<BCcDataId> getMarketIdList() {
		return marketIdList;
	}

	@Override
	public List<BCcDataId> getPassengerMandantIdList() {
		return passengerMandantIdList;
	}

	@Override
	public List<BCcDataId> getCommercialMandantIdList() {
		return commercialMandantIdList;
	}

	@Override
	public boolean isForceUpdate() {
		return isForceUpdate;
	}

	@Override
	public BCcFilterBinaryCondition<?> getFinancialApprovalAuthorizationRuleFilterCondition() {
		return financialApprovalAuthorizationRuleFilterCondition;
	}

	@Override
	public Integer getExpectedFinancialApprovalAuthorizationRuleCount() {
		return expectedFinancialApprovalAuthorizationRuleCount;
	}

	@Override
	public BCiFinancialApprovalAuthorizationRuleExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
