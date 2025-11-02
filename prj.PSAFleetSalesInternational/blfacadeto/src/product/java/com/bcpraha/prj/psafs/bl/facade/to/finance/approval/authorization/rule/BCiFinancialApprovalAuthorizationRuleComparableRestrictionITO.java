package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.filter.BCnComparisonOperator;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleComparableRestrictionITO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule comparable restriction ITO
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
public interface BCiFinancialApprovalAuthorizationRuleComparableRestrictionITO<T> extends BCiInputDataObject {

	/**
	 * @return operator
	 */
	@Nullable(false)
	BCnComparisonOperator getOperator();

	/**
	 * @return value
	 */
	@Nullable(false)
	T getValue();
}
