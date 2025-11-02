package com.bcpraha.prj.psafs.bl.facade.finance.approval.rule;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleTestParameter}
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
 * @date 30.06.2022 6:49
 */
public interface BCiFinancialApprovalAuthorizationRuleTestParameter extends
		BCiExpectedExceptionsProvider<BCiFinancialApprovalAuthorizationRuleExpectedExceptions> {

	/**
	 * Gets the identifier of the financial approval authorization rule
	 *
	 * @return the identifier of the financial approval authorization rule
	 */
	BCcDataId getFinancialApprovalAuthorizationRuleId();

	/**
	 * Gets the financial approval authorization rule type
	 *
	 * @return the financial approval authorization rule type
	 */
	BCnFinancialApprovalAuthorizationRuleType getFinancialApprovalAuthorizationRuleType();

	/**
	 * @return market id list
	 */
	List<BCcDataId> getMarketIdList();

	/**
	 * @return passenger mandant id list
	 */
	List<BCcDataId> getPassengerMandantIdList();

	/**
	 * @return commercial mandant id list
	 */
	List<BCcDataId> getCommercialMandantIdList();

	/**
	 * @return financial approval customer category id
	 */
	BCcDataId getFinancialApprovalCustomerCategoryId();

	/**
	 * @return is force update
	 */
	boolean isForceUpdate();

	/**
	 * Gets the financial approval authorization rule filtering condition
	 *
	 * @return the financial approval authorization rule filtering condition
	 */
	BCcFilterBinaryCondition<?> getFinancialApprovalAuthorizationRuleFilterCondition();

	/**
	 * Gets expected number of financial approval authorization rules
	 *
	 * @return expected number of financial approval authorization rules
	 */
	Integer getExpectedFinancialApprovalAuthorizationRuleCount();
}
