package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule mandant restriction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 12:02
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO
		extends BCiFinancialApprovalAuthorizationRuleCommonRestrictionOTO {

	/**
	 * @return mandant id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();

	/**
	 * @return mandant code
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.MANDANT_ID_NULLABLE)
	String getMandantName();

	/**
	 * @return criterion ident
	 */
	@Nullable(false)
	String getFieldIdent();

}
