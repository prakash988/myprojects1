package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule big decimal restriction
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
public interface BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO
		extends BCiFinancialApprovalAuthorizationRuleComparableRestrictionITO<BigDecimal> {
}
