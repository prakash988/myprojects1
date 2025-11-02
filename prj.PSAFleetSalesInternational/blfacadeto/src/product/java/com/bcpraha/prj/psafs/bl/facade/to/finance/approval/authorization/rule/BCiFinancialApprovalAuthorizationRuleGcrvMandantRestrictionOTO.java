package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule mandant restiction OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 12:01
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO
		extends BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO {

	/**
	 * @return restriction type
	 */
	BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType getRestrictionType();

	/**
	 * @return available restriction type list
	 */
	List<BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType> getAvailableRestrictionTypeList();

	/**
	 * @return description
	 */
	String getRestrictionDescription();

}
