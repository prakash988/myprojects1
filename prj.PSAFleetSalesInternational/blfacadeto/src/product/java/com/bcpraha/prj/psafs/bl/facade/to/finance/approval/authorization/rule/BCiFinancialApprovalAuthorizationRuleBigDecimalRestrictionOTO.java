package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule integer restriction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 11:51
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO
		extends BCiFinancialApprovalAuthorizationRuleComparableRestrictionOTO<BigDecimal> {

	/**
	 * @return the minimal value
	 */
	BigDecimal getMinValue();

	/**
	 * @return the maximal value
	 */
	BigDecimal getMaxValue();
}
