package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO}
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
public interface BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO extends BCiInputDataObject {

	/**
	 * @return minimal retention in months
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBooleanRestrictionITO getBuyback();

	/**
	 * @return minimal retention in months
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO getMinimalRetentionInMonths();

	/**
	 * @return maximal mileage
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO getMaximalMileage();

	/**
	 * @return phev car count
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO getTotalCarCount();

	/**
	 * @return ice car count
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO getIceCarCount();

	/**
	 * @return bev car count
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO getLevCarCount();

	/**
	 * @return passenger car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO> getPassengerCarMandantRestrictionList();

	/**
	 * @return commercial car mandant restriction list
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO> getCommercialCarMandantRestrictionList();

}
