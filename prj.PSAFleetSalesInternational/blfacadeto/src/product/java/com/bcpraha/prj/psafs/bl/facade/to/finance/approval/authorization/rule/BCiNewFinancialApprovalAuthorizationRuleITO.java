package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewFinancialApprovalAuthorizationRuleITO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 15:14
 */
@PlTO
public interface BCiNewFinancialApprovalAuthorizationRuleITO extends BCiFinancialApprovalAuthorizationRuleITO {

	/**
	 * @return authorization rule type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_TYPE_NULLABLE)
	BCnFinancialApprovalAuthorizationRuleType getAuthorizationRuleType();

	/**
	 * @return dela type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	BCcDataId getFinancialApprovalCustomerCategoryId();

}
