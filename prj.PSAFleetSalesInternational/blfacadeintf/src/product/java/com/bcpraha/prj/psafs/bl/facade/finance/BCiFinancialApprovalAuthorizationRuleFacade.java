package com.bcpraha.prj.psafs.bl.facade.finance;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalAuthorizationRuleGridViewType;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiChangedFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiNewFinancialApprovalAuthorizationRuleITO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleFacade}
 * </p>
 * <p>
 * Description: Financial approval authorization rule facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.06.2022 15:18
 */
@Validated
public interface BCiFinancialApprovalAuthorizationRuleFacade {

	/**
	 * Get list of currently filtered financial approval types and total count of available financial approval authorization rules.
	 *
	 * @param aDataFilter financial approval type data filter
	 * @return view for financial approval type data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationRuleBrowseViewOTO getFinancialApprovalAuthorizationRuleBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval type grid configuration according to the given view type.
	 *
	 * @param aViewType financial approval type view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO modifyFinancialApprovalAuthorizationRuleGridConfiguration(
			@NotNull BCnFinancialApprovalAuthorizationRuleGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getFinancialApprovalAuthorizationRuleBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets financial approval type detail
	 *
	 * @param aFinancialApprovalAuthorizationRuleId the identifier of the financial approval type
	 * @return financial approval type detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationRuleDetailOTO getFinancialApprovalAuthorizationRuleDetail(@NotNull BCcDataId aFinancialApprovalAuthorizationRuleId);

	/**
	 * Gets financial approval type detail
	 *
	 * @param aAuthorizationRuleType the authorization rule type
	 * @return financial approval type detail
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalAuthorizationRuleDetailOTO getFinancialApprovalAuthorizationRuleDetailForNew(@NotNull BCnFinancialApprovalAuthorizationRuleType aAuthorizationRuleType);

	/**
	 * Creates financial approval authorization rule
	 *
	 * @param aNewFinancialApprovalAuthorizationRuleITO data
	 * @param aForceUpdate force update
	 * @return result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationRuleModificationResultOTO createFinancialApprovalAuthorizationRule(
			@NotNull @Valid @ValidTO BCiNewFinancialApprovalAuthorizationRuleITO aNewFinancialApprovalAuthorizationRuleITO,
			boolean aForceUpdate);

	/**
	 * Modifies financial approval authorization rule
	 *
	 * @param aChangedFinancialApprovalAuthorizationRuleITO data
	 * @param aForceUpdate force update
	 * @return result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationRuleModificationResultOTO modifyFinancialApprovalAuthorizationRule(
			@NotNull @Valid @ValidTO BCiChangedFinancialApprovalAuthorizationRuleITO aChangedFinancialApprovalAuthorizationRuleITO,
			boolean aForceUpdate);

	/**
	 * Validates attributes
	 *
	 * @param aFinancialApprovalAuthorizationRuleId the identifier of the financial approval authorization rule
	 * @param aAuthorizationRuleType rule type
	 * @param aMarketIdList market id list
	 * @param aVolumeRestrictionsITO volume restrictions
	 * @param aGcrvRestrictionsITO gcrv restrictions
	 * @param aBuybackRestrictionsITO buyback restrictions
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationRuleValidationResultOTO validateFinancialApprovalAuthorizationRuleAttributes(
			BCcDataId aFinancialApprovalAuthorizationRuleId,
			@NotNull BCnFinancialApprovalAuthorizationRuleType aAuthorizationRuleType,
			@NotNull List<BCcDataId> aMarketIdList,
			@Valid @ValidTO BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO aVolumeRestrictionsITO,
			@Valid @ValidTO BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO aGcrvRestrictionsITO,
			@Valid @ValidTO BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO aBuybackRestrictionsITO);

	/**
	 * Deletes financial approval authorization rule
	 *
	 * @param aFinancialApprovalAuthorizationRuleId the identifier of the financial approval authorization rule
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteFinancialApprovalAuthorizationRule(@NotNull BCcDataId aFinancialApprovalAuthorizationRuleId, @NotNull Long aChangeTimestamp);

	/* Support methods */

	/**
	 * @return deal type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCustomerCategoryList();

	/**
	 * @return available market list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList();

	/**
	 * @return available financial approval customer category name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterFinancialApprovalCustomerCategoryNameList();

}
