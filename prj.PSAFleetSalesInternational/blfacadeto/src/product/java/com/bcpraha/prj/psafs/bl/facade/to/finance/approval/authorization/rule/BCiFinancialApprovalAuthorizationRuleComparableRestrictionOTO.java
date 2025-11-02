package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.filter.BCnComparisonOperator;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleComparableRestrictionOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule comparable restriction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 11:49
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleComparableRestrictionOTO<T>
		extends BCiFinancialApprovalAuthorizationRuleCommonRestrictionOTO {

	/**
	 * @return operator
	 */
	BCnComparisonOperator getOperator();

	/**
	 * @return available operator list
	 */
	List<BCnComparisonOperator> getAvailableOperatorList();

	/**
	 * @return value
	 */
	T getValue();
}
