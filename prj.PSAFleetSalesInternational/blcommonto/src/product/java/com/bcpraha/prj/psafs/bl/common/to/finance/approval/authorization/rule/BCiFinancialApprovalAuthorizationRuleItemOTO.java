package com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleItemOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 14:34
 */
@BlTO
@PlTO(idProperty = "financialApprovalAuthorizationRuleId")
public interface BCiFinancialApprovalAuthorizationRuleItemOTO extends BCiOutputDataObject {

	/**
	 * @return financial approval authorization rule id
	 */
	BCcDataId getFinancialApprovalAuthorizationRuleId();

	/**
	 * @return authorization rule name
	 */
	String getAuthorizationRuleName();

	/**
	 * @return authorization rule type
	 */
	BCnFinancialApprovalAuthorizationRuleType getAuthorizationRuleType();

	/**
	 * @return authorization rule state
	 */
	BCnFinancialApprovalAuthorizationRuleState getAuthorizationRuleState();

	/**
	 * @return deal type name
	 */
	String getCustomerCategoryName();

	/**
	 * @return financing type
	 */
	BCnFinancialApprovalFinancingType getFinancingType();

	/**
	 * @return market codes
	 */
	String getMarketCodes();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return restriction value map
	 */
	Map<String, BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO> getRestrictionValueMap();
}
