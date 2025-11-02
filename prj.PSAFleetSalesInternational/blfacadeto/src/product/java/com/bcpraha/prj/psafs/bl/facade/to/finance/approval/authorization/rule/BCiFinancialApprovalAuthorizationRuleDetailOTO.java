package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleDetailOTO}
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
@BlTO
public interface BCiFinancialApprovalAuthorizationRuleDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return financial approval authorization rule id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_NULLABLE)
	BCcDataId getFinancialApprovalAuthorizationRuleId();

	/**
	 * @return dela type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getFinancialApprovalCustomerCategory();

	/**
	 * @return authorization rule type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_TYPE_NULLABLE)
	BCnFinancialApprovalAuthorizationRuleType getAuthorizationRuleType();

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
	List<BCiKeyValueOTO<BCcDataId, String>> getMarketList();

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

	/**
	 * @return overlapping restrictions
	 */
	@Valid
	List<BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO> getOverlappingRestrictionList();

	/**
	 * @return the currency symbol
	 */
	@Nullable(false)
	String getCurrencySymbol();

	/**
	 * @return distance unit type
	 */
	@Nullable(false)
	BCnDistanceUnitType getDistanceUnitType();

	/* Permissions */

	/**
	 * Gets financial approval authorization rule modification permission level
	 *
	 * @return the financial approval authorization rule deletion modification level
	 */
	BCnPermissionLevel getFinancialApprovalAuthorizationRuleModificationPermissionLevel();

	/**
	 * Gets financial approval authorization rule deletion permission level.
	 *
	 * @return the financial approval authorization rule deletion permission level
	 */
	BCnPermissionLevel getFinancialApprovalAuthorizationRuleDeletionPermissionLevel();

}
