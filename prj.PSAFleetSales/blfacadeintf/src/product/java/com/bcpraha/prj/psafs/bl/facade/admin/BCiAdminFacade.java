package com.bcpraha.prj.psafs.bl.facade.admin;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractPeriodSplitStrategyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractConditionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerInterestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemLogGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerContractConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerContractConditionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemLogBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiAdminFacade}
 * </p>
 * <p>
 * Description: Admin facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.10.2013 13:12:14
 */

@Validated
public interface BCiAdminFacade {

	/* User management */

	/**
	 * @return admin management permission OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiAdminManagementPermissionOTO getAdminViewsPermissionLevel();

	/**
	 * Gets browse view for the users
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the users
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserBrowseViewOTO getUserBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify user grid configuration according to given view type.
	 *
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyUserGridConfiguration(
			@NotNull BCnUserGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getUserBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getUserBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail of the user
	 *
	 * @param aUserId Identifier of the user
	 * @return user detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserDetailOTO getUserDetail(@NotNull BCcDataId aUserId);

	/**
	 * Creates new user
	 *
	 * @param aNewUserITO Source data
	 * @return Identifier of new created user
	 */
	@NotNull
	BCcDataId createUser(@NotNull @Valid @ValidTO BCiNewUserITO aNewUserITO);

	/**
	 * Modifies user data
	 *
	 * @param aChangedUserITO Changed user data
	 */
	void modifyUser(@NotNull @Valid @ValidTO BCiChangedUserITO aChangedUserITO);

	/**
	 * Deletes user
	 *
	 * @param aUserId identifier of the user
	 */
	void deleteUser(@NotNull BCcDataId aUserId);

	/**
	 * Merges two users
	 *
	 * @param aSourceUserId the user to be overridden
	 * @param aTargetUserId the target user
	 */
	void mergeUsers(@NotNull BCcDataId aSourceUserId, @NotNull BCcDataId aTargetUserId);

	/**
	 * Changes the user password.
	 *
	 * @param aUserId identifier of the user
	 * @param aNewPassword the new password
	 */
	void changeUserPassword(@NotNull BCcDataId aUserId, @NotNull String aNewPassword);

	/**
	 * Finds users according to search pattern. At least three characters have to be entered. The
	 * method tries to find the user according to the first name or last name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findUsers(String aSearchPattern);

	/**
	 * Gets list of available sales areas for the mandant
	 *
	 * @param aMandant the mandant
	 * @param aUserRole user role
	 * @param aExcludedSalesAreaIds Array of sales areas which will be excluded
	 * @return list of available sales areas for the mandant
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesAreaList(
			@NotNull BCnMandant aMandant,
			@NotNull BCnUserRole aUserRole,
			BCcDataId... aExcludedSalesAreaIds);

	/**
	 * Gets all available user role list for user
	 *
	 * @param aMandant Mandant
	 * @param aUserId User id
	 * @return list of allowable user roles
	 */
	@NotNull
	List<BCnUserRole> getAvailableUserRoleList(@NotNull BCnMandant aMandant, @NotNull BCcDataId aUserId);

	/**
	 * Gets all allowable user role list for user
	 *
	 * @return list of visible user roles
	 */
	@NotNull
	List<BCnUserRole> getVisibleUserRoleList();

	/* Customer interest management */

	/**
	 * Gets browse view for the customer interests
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the customer interests
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerInterestBrowseViewOTO getCustomerInterestBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType task view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerInterestConfiguration(
			@NotNull BCnCustomerInterestGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerInterestBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerInterestBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail of the customer interest
	 *
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return customer interest detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerInterestDetailOTO getCustomerInterestDetail(@NotNull BCcDataId aCustomerInterestId);

	/**
	 * Creates new customer interest
	 *
	 * @param aNewCustomerInterestITO Source data
	 * @return Identifier of new created customer interest
	 */
	@NotNull
	BCcDataId createCustomerInterest(@NotNull @Valid @ValidTO BCiNewCustomerInterestITO aNewCustomerInterestITO);

	/**
	 * Modifies customer interest data
	 *
	 * @param aChangedCustomerInterestITO Changed customer interest data
	 */
	void modifyCustomerInterest(@NotNull @Valid @ValidTO BCiChangedCustomerInterestITO aChangedCustomerInterestITO);

	/**
	 * Deletes customer interest
	 *
	 * @param aCustomerInterestId identifier of the customer interest
	 */
	void deleteCustomerInterest(@NotNull BCcDataId aCustomerInterestId);

	/**
	 * Gets the list of customer interest groups
	 *
	 * @param aCustomerInterestType The customer interest type
	 * @return the list of customer interest groups
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerInterestGroupList(@NotNull BCnCustomerInterestType aCustomerInterestType);

	/* Data import/export */

	/**
	 * @return process identifier.
	 */
	@NotNull
	String getImportArcadDataAsyncProcess();

	/**
	 * @return process identifier.
	 */
	@NotNull
	String getImportSsoDataAsyncProcess();

	/**
	 * @return process identifier.
	 */
	@NotNull
	String getExportBkoDataAsyncProcess();

	/* The Essor external system */

	/**
	 * Gets browse view for the external system logs
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the external system logs
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiExternalSystemLogBrowseViewOTO getEssorExportLogBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType View type
	 * @param aGridConfiguration grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyEssorExportLogGridConfiguration(
			@NotNull BCnExternalSystemLogGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getEssorExportLogBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getEssorExportLogBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets available data export types for given external system
	 *
	 * @param aExternalSystemId The identifier of the external system
	 * @return available data export types for given external system
	 */
	@NotNull
	List<BCnExternalSystemDataExportType> getAvailableExternalSystemDataExportTypeList(@NotNull BCcDataId aExternalSystemId);

	/**
	 * @return process identifier.
	 */
	@NotNull
	String getExportEssorCarBonusApplicationDataAsyncProcess();

	/**
	 * @return process identifier.
	 */
	@NotNull
	String getExportEssorSpecialBonusDataAsyncProcess();

	/**
	 * @return process identifier.
	 */
	@NotNull
	String getExportEssorAdvertisingSubsidyInitialPaymentDataAsyncProcess();

	/**
	 * @return process identifier
	 */
	@NotNull
	String getExportEssorAdvertisingSubsidyAdditionalPaymentDataAsyncProcess();

	/**
	 * @return process identifier.
	 */
	@NotNull
	String getImportEssorDataAsyncProcess();

	/**
	 * Gets the first login date of any user of the provided user role
	 *
	 * @param aUserRole user role
	 * @return user login statistics config OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserLoginStatisticsConfigOTO getUserLoginStatisticsConfig(BCnUserRole aUserRole);

	/**
	 * @param aUserLoginStatisticsDataITO user login statistics data ITO
	 * @return document ID
	 */
	@NotNull
	BCcDataId getUserLoginStatisticsReport(@Valid @ValidTO BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsDataITO);

	/**
	 * @param aUserLoginStatisticsDataITO user login statistics data ITO
	 * @return process ID
	 */
	@NotNull
	@Valid
	@ValidTO
	String getUserLoginStatisticsReportAsyncProcess(@Valid @ValidTO BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsDataITO);

	/* Customer contract condition */

	/**
	 * Gets browse view for the customer contract conditions
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the customer contract conditions
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerContractConditionBrowseViewOTO getCustomerContractConditionBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType View type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerContractConditionGridConfiguration(
			@NotNull BCnCustomerContractConditionGridViewType aViewType, @NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerContractConditionBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerContractConditionBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Get identifier to the generated customer contract condition data export
	 *
	 * @param aCustomerContractConditionId the identifier of the customer contract condition
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCustomerContractConditionDataExport(@NotNull BCcDataId aCustomerContractConditionId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContractConditionId the identifier of the customer contract condition
	 * @return process ID
	 */
	@NotNull
	String getCustomerContractConditionDataExportAsyncProcess(@NotNull BCcDataId aCustomerContractConditionId);

	/**
	 * Validates customer contract condition data and provides a file with comparison result.
	 *
	 * @param aCustomerContractConditionImportFilterITO customer contract condition import filter ITO
	 * @return ID of the generated result
	 */
	@NotNull
	BCcDataId getCustomerContractConditionImportValidationReport(@NotNull @Valid @ValidTO BCiCustomerContractConditionImportDataITO aCustomerContractConditionImportFilterITO);

	/**
	 * Validates customer contract condition data and provides a file with comparison result.
	 *
	 * @param aCustomerContractConditionImportFilterITO customer contract condition import filter ITO
	 * @return process ID
	 */
	@NotNull
	String getCustomerContractConditionImportValidationReportAsyncProcess(@NotNull @Valid @ValidTO BCiCustomerContractConditionImportDataITO aCustomerContractConditionImportFilterITO);

	/**
	 * Imports customer contract condition data.
	 *
	 * @param aCustomerContractConditionImportFilterITO customer contract condition import filter ITO
	 */
	void importCustomerContractConditions(@NotNull @Valid @ValidTO BCiCustomerContractConditionImportDataITO aCustomerContractConditionImportFilterITO);

	/**
	 * Gets a number of customer contract periods that have to be split in order to maintain
	 * consistency.
	 *
	 * @param aCustomerContractTypeId customer contract type id
	 * @return number of customer contract periods that have to be split in order to maintain
	 * 		consistency.
	 */
	int getCustomerContractPeriodsToSplitCount(BCcDataId aCustomerContractTypeId);

	/**
	 * Splits all customer contract periods that need splitting.
	 *
	 * @param aCustomerContractTypeId customer contract type id
	 * @param aCustomerContractPeriodSplitStrategyType customer contract period split strategy type
	 * @param aCarModelMapping car model mapping
	 */
	void splitCustomerContractPeriods(
			BCcDataId aCustomerContractTypeId,
			@NotNull BCnCustomerContractPeriodSplitStrategyType aCustomerContractPeriodSplitStrategyType,
			String aCarModelMapping);

	/**
	 * Splits all customer contract periods that need splitting.
	 *
	 * @param aCustomerContractTypeId customer contract type id
	 * @param aCustomerContractPeriodSplitStrategyType customer contract period split strategy type
	 * @param aCarModelMapping car model mapping
	 * @return process ID
	 */
	String getSplitCustomerContractPeriodsAsyncProcess(
			BCcDataId aCustomerContractTypeId,
			@NotNull BCnCustomerContractPeriodSplitStrategyType aCustomerContractPeriodSplitStrategyType,
			String aCarModelMapping);

	/**
	 * Gets the list of available customer contract type
	 *
	 * @return the list of available customer contract type
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerContractTypeList();

}