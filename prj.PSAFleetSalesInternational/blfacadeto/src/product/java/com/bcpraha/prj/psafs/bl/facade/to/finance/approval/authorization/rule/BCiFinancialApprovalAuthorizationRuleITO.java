package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleITO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.06.2022 15:55
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleITO extends BCiInputDataObject {

	/**
	 * @return authorization rule name
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_NAME_LENGTH)
	String getAuthorizationRuleName();

	/**
	 * @return financing type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.AUTHORIZATION_RULE_STATE_NULLABLE)
	BCnFinancialApprovalAuthorizationRuleState getAuthorizationRuleState();

	/**
	 * @return financing type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCING_TYPE_NULLABLE)
	BCnFinancialApprovalFinancingType getFinancingType();

	/**
	 * @return authorization rule name
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.DESCRIPTION_NULLABLE)
	String getDescription();

	/**
	 * @return market list
	 */
	@NotNull
	List<BCcDataId> getMarketIdList();

	/**
	 * @return volume restrictions
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO getVolumeRestrictions();

	/**
	 * @return gcrv restrictions
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO getGcrvRestrictions();

	/**
	 * @return buyback restrictions
	 */
	@Valid
	BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO getBuybackRestrictions();

}
