package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO}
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
public interface BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO extends BCiOutputDataObject {

	/**
	 * @return minimal retention in months
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO getBuyback();

	/**
	 * @return minimal retention in months
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO getMinimalRetentionInMonths();

	/**
	 * @return maximal mileage
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO getMaximalMileage();

	/**
	 * @return phev car count
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO getTotalCarCount();

	/**
	 * @return ice car count
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO getIceCarCount();

	/**
	 * @return bev car count
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO getLevCarCount();

	/**
	 * @return passenger car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> getPassengerCarMandantRestrictionList();

	/**
	 * @return commercial car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> getCommercialCarMandantRestrictionList();

}
