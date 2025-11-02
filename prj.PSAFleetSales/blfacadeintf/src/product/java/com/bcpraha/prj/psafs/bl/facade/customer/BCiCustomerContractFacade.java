package com.bcpraha.prj.psafs.bl.facade.customer;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerContractDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCurrentCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractPeriodForModificationOTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractFacade}
 * </p>
 * <p>
 * Description: Customer contract facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 8. 1. 2014 11:40:22
 */
@Validated
public interface BCiCustomerContractFacade {

	/**
	 * Get list of currently filtered customer contracts and their total count.
	 *
	 * @param aDataFilter customer contract data filter
	 * @return view for customer contract data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractBrowseViewOTO getCustomerContractBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType news view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @param aResponsibleUserRole the customer contract responsible user role
	 * @param aResponsibleUserName name of the responsible user or <code>null</code>
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerContractGridConfiguration(
			@NotNull BCnCustomerContractGridViewType aViewType,
			@Valid @ValidTO @NotNull BCiGridConfigurationOTO aGridConfigurationOTO,
			BCnUserRole aResponsibleUserRole,
			String aResponsibleUserName);

	/**
	 * Creates the asynchronous process for exporting customer contract data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getCustomerContractBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Exports data from the customer contract browse grid
	 *
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerContractBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Finds users for the customer overview portlet according to search pattern. At least three
	 * characters has to be entered. The method tries to find the user according to the first name or
	 * last name
	 *
	 * @param aResponsibleUserRole the customer contract responsible user role
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findCustomerContractOverviewUsers(BCnUserRole aResponsibleUserRole, String aSearchPattern);

	/**
	 * Gets customer contract overview for currently logged user
	 *
	 * @param aResponsibleUserRole the customer contract responsible user role
	 * @param aSalesAreaResponsibleUserId Identifier of responsible user for the sales area. If
	 * 		<code>null</code> is passed, all users are considered
	 * @param aUseDefault Indicates that the default filter will be used
	 * @return customer contract overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractOverviewOTO getUserCustomerContractOverview(
			BCnUserRole aResponsibleUserRole,
			BCcDataId aSalesAreaResponsibleUserId,
			boolean aUseDefault);

	/**
	 * Gets customer contract data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerContractId Identifier of the customer contract or <code>null</code> (the
	 * 		default customer contract will be selected)
	 * @return customer contract data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractDataOTO getCustomerContractData(@NotNull BCcDataId aCustomerId, BCcDataId aCustomerContractId);

	/**
	 * Gets customer contract detail
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return customer contract detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractDetailOTO getCustomerContractDetail(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Gets the current customer contract detail for the customer users
	 *
	 * @return the current customer contract detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCurrentCustomerContractDetailOTO getCurrentCustomerContractDetail();

	/* Customer contract custom car model management */

	/**
	 * Gets car model detail for the car model in the context of the customer contract (period)
	 *
	 * @param aCustomerContractId customer contract id
	 * @param aCustomerContractPeriodId customer contract period id
	 * @param aCustomerContractConditionCarModelId customer contract condition car model id
	 * @return car model  detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelDetailOTO getCustomerContractCarModelDetail(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			@NotNull BCcDataId aCustomerContractConditionCarModelId);

	/**
	 * Gets car model detail for creation of a new car model in the context of the customer contract (period)
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @return car model detail
	 */
	@NotNull
	@ValidTO
	BCiCarModelDetailOTO getCustomerContractCarModelDetailForNew(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			@NotNull BCcDataId aCustomerContractConditionId);

	/**
	 * Get identifier to the exported affected lcdv codes.
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionCarModelId customer contract condition car model id
	 * @return the identifier of the document
	 */
	BCcDataId getCustomerContractCarModelAffectedLcdvCodesReport(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			@NotNull BCcDataId aCustomerContractConditionCarModelId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionCarModelId customer contract condition car model id
	 * @return the identifier of the process
	 */
	String getCustomerContractCarModelAffectedLcdvCodesReportAsyncProcess(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			@NotNull BCcDataId aCustomerContractConditionCarModelId);

	/**
	 * Gets the customer contract car model bonus data for the new car model
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @param aCarModelITO the new car model data
	 * @param aCustomerContractAdvertisingSubsidyDataITO The information about the current advertising
	 * 		subsidy setting
	 * @return the customer contract car model bonus data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractCarModelBonusOTO getCustomerContractCarModelBonusForNewCarModel(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			@NotNull BCcDataId aCustomerContractConditionId,
			@NotNull @Valid @ValidTO BCiCarModelITO aCarModelITO,
			@NotNull @Valid @ValidTO BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO);

	/**
	 * Gets the customer contract car model bonus data for the assigned car model ()
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @param aCarModelId Identifier of the car model
	 * @param aCustomerContractAdvertisingSubsidyDataITO The information about the current advertising
	 * 		subsidy setting
	 * @return the customer contract car model bonus data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractCarModelBonusOTO getCustomerContractCarModelBonusForAssignedCarModel(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			@NotNull BCcDataId aCustomerContractConditionId,
			@NotNull BCcDataId aCarModelId,
			@NotNull @Valid @ValidTO BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO);

	/**
	 * Gets array with customer contract bonuses
	 *
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @return the array contains customer contract bonuses
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractBonusOTO getCustomerContractBonus(@NotNull BCcDataId aCustomerContractPeriodId);

	/**
	 * Gets list with customer contract bonus
	 *
	 * @param aCustomerContractId the identifier of the customer contract
	 * @param aCustomerContractPeriodIds identifiers of the customer contract periods. There are
	 * 		return all customerContractPeriods for specific contract if aCustomerContractPeriodIds
	 * 		is <code>null</code>.
	 * @return the list contains customer contract bonuses
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerContractBonusOTO> getCustomerContractBonusList(
			@NotNull BCcDataId aCustomerContractId,
			BCcDataId... aCustomerContractPeriodIds);

	/**
	 * Gets the default values for creation of the new "customer contract"
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return detail of the "customer contract"
	 */
	@NotNull
	@ValidTO
	BCiCustomerContractDetailOTO getCustomerContractDetailForNewCustomerContract(BCcDataId aCustomerId);

	/**
	 * Gets a new customer contract period for modification
	 *
	 * @param aCustomerContractBonusITO customer contract bonus ITO
	 * @param aCustomerContractAdvertisingSubsidyDataITO The current customer contract advertising
	 * 		subsidy data
	 * @return OTO for modification
	 */
	@Valid
	@ValidTO
	BCiNewCustomerContractPeriodForModificationOTO getNewCustomerContractPeriodForModification(
			@NotNull @Valid @ValidTO BCiCustomerContractBonusITO aCustomerContractBonusITO,
			@NotNull @Valid @ValidTO BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO);

	/**
	 * Creates new "customer contract"
	 *
	 * @param aNewCustomerContractITO New "customer contract" data
	 * @return Identifier of the new "customer contract"
	 */
	@NotNull
	BCcDataId createCustomerContract(@NotNull @Valid @ValidTO BCiNewCustomerContractITO aNewCustomerContractITO);

	/**
	 * Modify customer contract data.
	 *
	 * @param aChangedCustomerContractITO data to be modified
	 * @return The message for the user or <code>null</code>
	 */
	@Valid
	@ValidTO
	BCiMessageOTO modifyCustomerContract(@NotNull @Valid @ValidTO BCiChangedCustomerContractITO aChangedCustomerContractITO);

	/**
	 * Deletes existing "customer contract"
	 *
	 * @param aCustomerContractId Identifier of the "customer contract"
	 */
	void deleteCustomerContract(@NotNull BCcDataId aCustomerContractId);

	/* Supportive methods */

	/**
	 * Validates the customer contract attributes
	 *
	 * @param aDealerId The identifier of the dealer. The dealer or customer has to be specified
	 * @param aCustomerId The identifier of the customer. The dealer or customer has to be specified
	 * @param aCustomerContractId The identifier of the customer contract (<code>null</code> if the
	 * 		new contract is being created)
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aCustomerContractConditionId Identifier of the current customer contract condition
	 * @param aCustomerContractState The current customer contract state
	 * @param aCustomerContractAdvertisingSubsidyDataITO The current customer contract advertising
	 * 		subsidy data
	 * @return The result of the validation
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractValidationResultOTO validateCustomerContractAttributes(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerContractConditionId,
			BCnCustomerContractState aCustomerContractState,
			@NotNull @Valid @ValidTO BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO);

	/**
	 * Validates the new customer business number of the given customer
	 *
	 * @param aCustomerId Identifier of the customer or <code>null</code> if the customer still
	 * 		doesn't exist
	 * @param aBusinessCustomerNumber Tested customer business number
	 * @return The error message or <code>null</code> if everything is OK
	 */
	String validateBusinessCustomerNumber(BCcDataId aCustomerId, @NotNull String aBusinessCustomerNumber);

	/**
	 * Validates the new dealer number for the given customer
	 *
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aCustomerId Identifier of the customer or <code>null</code> if the customer still
	 * 		doesn't exist
	 * @param aDealerNumberForCustomer Tested the dealer number for the customer
	 * @return The error message or <code>null</code> if everything is OK
	 */
	String validateDealerNumberForCustomer(
			@NotNull BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerId,
			@NotNull String aDealerNumberForCustomer);

	/**
	 * Gets list of available customer contract types. Either dealer or customer has to be specified.
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerContractValidSince customer contract valid since
	 * @return the list of available customer contract types
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerContractTypeOTO> getAvailableCustomerContractTypeList(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Date aCustomerContractValidSince);

	/**
	 * Gets list of available customer contract types.
	 *
	 * @param aOnlyActive Indicates whether only active contract types are considered or not
	 * @return the list of available customer contract types
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerContractTypeOTO> getAvailableCustomerContractTypeFilterList(boolean aOnlyActive);

	/**
	 * Gets list of available customer contract states
	 *
	 * @param aDealerId The identifier of the dealer. The dealer or customer has to be specified.
	 * @param aCustomerKamSalesAreaId The identifier of the customer KAM sales area. If the customer
	 * 		is specified and the sales area is <code>null</code> the customer's KAM sales area is
	 * 		considered
	 * @param aCustomerCareType The customer care type. The value has to be specified if the customer
	 * 		doesn't exist
	 * @param aCustomerId The identifier of the customer. The dealer or customer has to be specified.
	 * @param aCustomerContractId The identifier of the customer contract or <code>null</code> if the
	 * 		customer contract still doesn't exist
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aAdvertisingSubsidySupported Indicates whether teh advertising subsidy is supported or
	 * 		not
	 * @return list of available customer contract states
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerContractStateOTO> getAvailableCustomerContractStateList(
			BCcDataId aDealerId,
			BCcDataId aCustomerKamSalesAreaId,
			BCnCustomerCareType aCustomerCareType,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull BCcDataId aCustomerContractTypeId,
			boolean aAdvertisingSubsidySupported);

	/**
	 * Gets the list of available customer contract states for filter
	 *
	 * @return the list of available customer contract states
	 */
	@NotNull
	List<BCnCustomerContractState> getAvailableCustomerContractStateFilterList();

	/**
	 * Gets list of available contract usage types
	 *
	 * @param aOnlyActive Indicates whether only active contract types are considered or not
	 * @return the list of available contract usage types
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableContractUsageTypeList(boolean aOnlyActive);

	/**
	 * Calculates the customer contract bonus for given car model and discount
	 *
	 * @param aCustomerContractConditionCarModelId Identifier of the customer contract contract car
	 * 		model
	 * @param aDiscount Discount
	 * @return Calculated bonus
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractConditionBonusOTO calculateCustomerContractBonus(BCcDataId aCustomerContractConditionCarModelId, BigDecimal aDiscount);

	/**
	 * Calculates the default customer contract bonus for given car model
	 *
	 * @param aCustomerContractConditionCarModelId Identifier of the customer contract contract car
	 * 		model
	 * @return Calculated default discount and bonus
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractConditionBonusOTO calculateDefaultCustomerContractBonus(BCcDataId aCustomerContractConditionCarModelId);

	/* Customer contract reports */

	/**
	 * Get identifier to the generated customer contract report.
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCustomerContractReport(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return process ID
	 */
	@NotNull
	String getCustomerContractReportAsyncProcess(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier to the generated customer contract bonus report.
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCustomerContractBonusReport(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return process ID
	 */
	@NotNull
	String getCustomerContractBonusReportAsyncProcess(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier to the generated customer contract report (Appendix 1).
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCustomerContractAppendix1Report(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return process ID
	 */
	@NotNull
	String getCustomerContractAppendix1ReportAsyncProcess(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier to the generated customer contract report (Appendix A).
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCustomerContractAppendixAReport(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return process ID
	 */
	@NotNull
	String getCustomerContractAppendixAReportAsyncProcess(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier to the generated customer contract report (Appendix A).
	 *
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCurrentCustomerContractAppendixAReport();

	/**
	 * Get identifier of a generation process.
	 *
	 * @return process ID
	 */
	@NotNull
	String getCurrentCustomerContractAppendixAReportAsyncProcess();

	/**
	 * Get identifier to the generated customer contract report (Appendix B).
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCustomerContractAppendixBReport(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return process ID
	 */
	@NotNull
	String getCustomerContractAppendixBReportAsyncProcess(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier to the generated customer contract report (Fleet certificate).
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCustomerContractFleetCertificateReport(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContractId the customer contract identifier
	 * @return process ID
	 */
	@NotNull
	String getCustomerContractFleetCertificateReportAsyncProcess(@NotNull BCcDataId aCustomerContractId);

	/**
	 * Gets available car model list
	 *
	 * @param aCustomerContractConditionId the customer contract condition id
	 * @param aCustomerContractPeriodId the customer contract period id
	 * @param aOnlyOpenCarModels only open car models
	 * @param aOnlySignificantCarModels only significant car models
	 * @param aExcludedCustomerContractConditionCarModelList excluded customer contract condition car model ids
	 * @param aSearchPattern the search pattern
	 * @return car model list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			@NotNull BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractPeriodId,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			List<BCcDataId> aExcludedCustomerContractConditionCarModelList,
			String aSearchPattern);

}
