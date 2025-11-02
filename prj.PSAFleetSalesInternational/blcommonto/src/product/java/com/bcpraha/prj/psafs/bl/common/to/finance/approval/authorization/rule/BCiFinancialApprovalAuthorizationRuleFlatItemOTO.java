package com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleFlatItemOTO}
 * </p>
 * <p>
 * Description: financial approval authorization rule flat item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 27.07.2022 15:14
 */
@BlTO
public interface BCiFinancialApprovalAuthorizationRuleFlatItemOTO extends BCiOutputDataObject {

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
	 * @return customer category name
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
	Map<String, BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> getRestrictionValueMap();
}