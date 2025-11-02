package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleValidationResultOTO}
 * </p>
 * <p>
 * Description: Validation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 16:14
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleValidationResultOTO extends BCiOutputDataObject {

	/**
	 * @return volume restrictions
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO getVolumeRestrictions();

	/**
	 * @return gcrv restrictions
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO getGcrvRestrictions();

	/**
	 * @return buyback restrictions
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO getBuybackRestrictions();

}
