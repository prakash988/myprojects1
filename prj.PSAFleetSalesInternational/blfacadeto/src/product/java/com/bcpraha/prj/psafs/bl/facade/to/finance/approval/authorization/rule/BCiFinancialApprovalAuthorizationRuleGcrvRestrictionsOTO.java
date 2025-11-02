package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule GCRV restrictions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 11:42
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO extends BCiOutputDataObject {

	/**
	 * @return gcrv amount restriction
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO getGcrvAmountRestriction();

	/**
	 * @return gcrv percentage restriction
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO getGcrvPercentageRestriction();

	/**
	 * @return gcrv gap restriction
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO getGcrvGapRestriction();

	/**
	 * @return passenger car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> getPassengerCarMandantRestrictionList();

	/**
	 * @return commercial car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> getCommercialCarMandantRestrictionList();

}
