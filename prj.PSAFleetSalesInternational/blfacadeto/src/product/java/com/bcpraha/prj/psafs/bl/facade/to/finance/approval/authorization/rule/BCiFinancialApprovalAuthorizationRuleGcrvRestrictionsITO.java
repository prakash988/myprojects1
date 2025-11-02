package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO}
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
public interface BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO extends BCiInputDataObject {

	/**
	 * @return gcrv amount restriction
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO getGcrvAmountRestriction();

	/**
	 * @return gcrv percentage restriction
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO getGcrvPercentageRestriction();

	/**
	 * @return gcrv gap restriction
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO getGcrvGapRestriction();

	/**
	 * @return passenger car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO> getPassengerCarMandantRestrictionList();

	/**
	 * @return commercial car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO> getCommercialCarMandantRestrictionList();

}
