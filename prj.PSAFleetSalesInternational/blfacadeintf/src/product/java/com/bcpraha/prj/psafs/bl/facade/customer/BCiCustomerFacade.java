package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerRrdiNumberRelationGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBusinessTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareTypeModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareTypeModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerReportValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberRelationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberRelationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaMandantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerTrafficLightOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerRrdiNumberRelationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewSimplifiedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiSimplifiedCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiCurrencyKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiCustomerFacade}
 * </p>
 * <p>
 * Description: News facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 13.9.2013 9:22:59
 */
@Validated
public interface BCiCustomerFacade {

	/**
	 * Finds customers according to search pattern. At least three characters has to be entered. The
	 * method tries to find the customer according to the number, name or city. The method works in
	 * the context of the current mandant
	 *
	 * @param aCustomerRelationTypes Additional filter criteria
	 * @param aSearchPattern Search pattern
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @return List of found customers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findCustomers(
			BCnCustomerRelationType[] aCustomerRelationTypes,
			String aSearchPattern,
			BCcDataId... aExcludedCustomerIds);

	/**
	 * Get list of currently filtered customers and their total count.
	 *
	 * @param aDataFilter customer data filter
	 * @return view for customer data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerBrowseViewOTO getCustomerBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get customer browse total count.
	 *
	 * @param aDataFilter data filter
	 * @return total count
	 */
	@NotNull
	Long getCustomerBrowseTotalCount(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify customer grid configuration according to given view type.
	 *
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @param aResponsibleKamUserName name of the kam responsible user
	 * @param aCustomerClassificationName name of the customer classification
	 * @param aOnlyDirectCustomerCare indicates whether customer has direct care or no
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerGridConfiguration(
			@NotNull BCnCustomerGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration,
			String aResponsibleKamUserName,
			String aCustomerClassificationName,
			Boolean aOnlyDirectCustomerCare);

	/**
	 * Creates the asynchronous process for exporting customer data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getCustomerBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Finds users for the customer overview portlet according to search pattern. At least three
	 * characters has to be entered. The method tries to find the user according to the first name or
	 * last name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findCustomerOverviewUsers(String aSearchPattern);

	/**
	 * Gets customer overview for currently logged user
	 *
	 * @param aResponsibleKamUserId Identifier of responsible kam user. If
	 * 		<code>null</code> is passed, all users are considered
	 * @param aOnlyDirectCustomerCare Indicates whether only customers with "Direct" customer care are
	 * 		considered
	 * @param aUseDefault Indicates that the default filter will be used
	 * @return customer overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerOverviewOTO getUserCustomerOverview(
			BCcDataId aResponsibleKamUserId,
			boolean aOnlyDirectCustomerCare,
			boolean aUseDefault);

	/**
	 * Gets customer info
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer info
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerInfoOTO getCustomerInfo(@NotNull BCcDataId aCustomerId);

	/**
	 * Gets customer detail
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerDetailOTO getCustomerDetail(@NotNull BCcDataId aCustomerId);

	/**
	 * Gets customer wizard for creation of the new customer
	 *
	 * @return customer wizard
	 */
	@NotNull
	@ValidTO
	BCiCustomerWizardOTO getCustomerWizardForNewCustomer();

	/**
	 * Creates new "customer "
	 *
	 * @param aNewCustomerITO New "customer " data
	 * @return Identifier of the new "customer "
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCreationResultOTO createCustomer(@NotNull @Valid @ValidTO BCiNewCustomerITO aNewCustomerITO);

	/**
	 * @return simplified customer creation data for new customer
	 */
	@NotNull
	@ValidTO
	BCiSimplifiedCustomerCreationDataOTO getSimplifiedCustomerCreationDataForNew();

	/**
	 * Creates new "customer"
	 *
	 * @param aNewSimplifiedCustomerITO new simplified customer ITO
	 * @return Identifier of the new "customer "
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCreationResultOTO createSimplifiedCustomer(@NotNull @Valid @ValidTO BCiNewSimplifiedCustomerITO aNewSimplifiedCustomerITO);

	/**
	 * Deletes existing "customer "
	 *
	 * @param aCustomerId Identifier of the "customer "
	 */
	void deleteCustomer(@NotNull BCcDataId aCustomerId);

	/**
	 * Schedules external system customer export.
	 *
	 * @param aCustomerId Identifier of the customer
	 */
	void scheduleExternalSystemCustomerDataExport(@NotNull BCcDataId aCustomerId);

	/* Customer report */

	/**
	 * Gets customer report detail
	 *
	 * @param aCustomerId the customer id
	 * @param aCustomerReportType customer report type
	 * @param aLeaserCustomerId leaser customer id
	 * @return customer report detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerReportDetailOTO getCustomerReportDetail(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerReportType aCustomerReportType,
			BCcDataId aLeaserCustomerId);

	/**
	 * @param aCustomerId customer id
	 * @return leasers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> getAvailableCustomerReportLeaserList(@NotNull BCcDataId aCustomerId);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aCustomerReportType customer report type
	 * @param aCustomerReportPartList customer report part list
	 * @param aLanguageId identifier if the language
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerReportValidationResultOTO validateCustomerReport(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList,
			BCcDataId aLanguageId);

	/**
	 * @param aCustomerId customer id
	 * @param aCustomerReportType customer report type
	 * @param aCustomerReportPartList customer report part list
	 * @return available customer business type list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerReportLanguageList(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList);

	/**
	 * Gets available protocol types for report
	 *
	 * @param aCustomerId customer id
	 * @param aCustomerReportType customer report type
	 * @param aSearchPattern search pattern
	 * @return available protocol types
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableProtocolTypeReportList(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerReportType aCustomerReportType,
			String aSearchPattern);

	/**
	 * Gets available protocol report info list
	 *
	 * @param aCustomerId the customer id
	 * @param aCustomerReportType customer report type
	 * @param aLeaserCustomerId leaser customer id
	 * @param aProtocolTypeId protocol type id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSelectedProtocolIdList selected protocol id list
	 * @return protocol report info list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolReportInfoItemOTO> getAvailableProtocolReportInfoList(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerReportType aCustomerReportType,
			BCcDataId aLeaserCustomerId,
			BCcDataId aProtocolTypeId, Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aSelectedProtocolIdList);

	/**
	 * Gets available bonus report info list
	 *
	 * @param aCustomerId the customer id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSelectedBonusIdList selected bonus id list
	 * @return bonus report info list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiBonusReportInfoItemOTO> getAvailableBonusReportInfoList(
			@NotNull BCcDataId aCustomerId,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aSelectedBonusIdList);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerReportITO the customer report parameters
	 * @return process ID
	 */
	@NotNull
	String getCustomerReportAsyncProcess(@NotNull @Valid @ValidTO BCiCustomerReportITO aCustomerReportITO);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerReportITO the customer report parameters
	 * @return process ID
	 */
	@NotNull
	String getCustomerLeaserProtocolCarModelVersionReportAsyncProcess(@NotNull @Valid @ValidTO BCiCustomerReportITO aCustomerReportITO);

	/**
	 * Gets customer address data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer address data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerAddressDataOTO getCustomerAddressData(@NotNull BCcDataId aCustomerId);

	/**
	 * Modify customer address data.
	 *
	 * @param aChangedCustomerAddressDataITO data to be modified
	 * @param aConfirmedMessageCodeList user confirmed messages
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProcessAwareModificationResultOTO modifyCustomerAddressData(
			@NotNull @Valid @ValidTO BCiChangedCustomerAddressDataITO aChangedCustomerAddressDataITO,
			List<String> aConfirmedMessageCodeList);

	/**
	 * Gets customer care data for new customer
	 *
	 * @param aCustomerCareType customer care type
	 * @param aZip the zip
	 * @return customer cared data
	 */
	@NotNull
	@ValidTO
	BCiCustomerCareDataOTO getCustomerCareDataForNewCustomer(
			@NotNull BCnCustomerMarketDependentCareType aCustomerCareType,
			String aZip);

	/**
	 * Gets customer care data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer care data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCareDataOTO getCustomerCareData(@NotNull BCcDataId aCustomerId);

	/**
	 * Modify customer care data.
	 *
	 * @param aChangedCustomerCareDataITO data to be modified
	 * @param aConfirmedMessageCodeList user confirmed messages
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProcessAwareModificationResultOTO modifyCustomerCareData(
			@NotNull @Valid @ValidTO BCiChangedCustomerCareDataITO aChangedCustomerCareDataITO,
			List<String> aConfirmedMessageCodeList);

	/**
	 * Gets customer care type modification data
	 *
	 * @param aCustomerId the customer id
	 * @return modification data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCareTypeModificationDataOTO getCustomerCareTypeModificationData(@NotNull BCcDataId aCustomerId);

	/**
	 * Modifies customer care type
	 *
	 * @param aCustomerCareTypeModificationDataITO data
	 */
	void modifyCustomerCareType(@NotNull @Valid @ValidTO BCiCustomerCareTypeModificationDataITO aCustomerCareTypeModificationDataITO);

	/**
	 * Gets customer profile data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aYear the year
	 * @return customer profile data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerProfileDataOTO getCustomerProfileData(@NotNull BCcDataId aCustomerId, Integer aYear);

	/**
	 * Modify customer profile data.
	 *
	 * @param aChangedCustomerProfileDataITO data to be modified
	 */
	void modifyCustomerProfileData(@NotNull @Valid @ValidTO BCiChangedCustomerProfileDataITO aChangedCustomerProfileDataITO);

	/**
	 * @param aCustomerId customer id
	 * @param aLeaserId leaser id
	 * @param aLeaserPersonId leaser person id
	 * @param aCarCount car count
	 * @return customer car pool profile item for new leaser
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCarPoolProfileLeaserItemOTO getCustomerCarPoolProfileItemForNewLeaser(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCcDataId aLeaserId,
			BCcDataId aLeaserPersonId,
			@NotNull Integer aCarCount);

	/**
	 * @param aCustomerId customer id
	 * @param aSearchPattern search pattern
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @return leasers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findLeasers(
			@NotNull BCcDataId aCustomerId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList);

	/**
	 * @param aCustomerId customer id
	 * @param aLeaserId leaser id
	 * @param aSearchPattern search pattern
	 * @return customer persons
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findLeaserPersons(
			@NotNull BCcDataId aCustomerId,
			BCcDataId aLeaserId,
			String aSearchPattern);

	/**
	 * Copies customer profiles for new year
	 */
	void copyCustomerProfilesForNewYear();

	/**
	 * Gets customer interest data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer interest data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerInterestDataOTO getCustomerInterestData(@NotNull BCcDataId aCustomerId);

	/**
	 * Modify customer interest data.
	 *
	 * @param aChangedCustomerInterestDataITO data to be modified
	 */
	void modifyCustomerInterestData(@NotNull @Valid @ValidTO BCiChangedCustomerInterestDataITO aChangedCustomerInterestDataITO);

	/**
	 * Gets customer subsidiary data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer subsidiary data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSubsidiaryDataOTO getCustomerSubsidiaryData(@NotNull BCcDataId aCustomerId);

	/**
	 * Gets customer subsidy info
	 *
	 * @param aCustomerRelationId customer relation id
	 * @param aCustomerId customer ID
	 * @param aSubsidiaryId subsidiary (slave customer) ID
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return subsidy info
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSubsidiaryItemOTO getCustomerSubsidiaryItem(
			BCcDataId aCustomerRelationId,
			@NotNull BCcDataId aCustomerId,
			@NotNull BCcDataId aSubsidiaryId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil);

	/**
	 * Modify customer subsidiary data.
	 *
	 * @param aChangedCustomerSubsidiaryDataITO data to be modified
	 */
	void modifyCustomerSubsidiaryData(@NotNull @Valid @ValidTO BCiChangedCustomerSubsidiaryDataITO aChangedCustomerSubsidiaryDataITO);

	/**
	 * @param aDocumentId the document id
	 * @return process ID
	 */
	@NotNull
	String getImportCustomerSubsidiaryGlobalDataAsyncProcess(@NotNull BCcDataId aDocumentId);

	/**
	 * Updates customers
	 */
	void updateCustomers();

	/* Customer person */

	/**
	 * Get list of currently filtered customer's person and total count of available customers.
	 *
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter customer data filter
	 * @return view for customer data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPersonBrowseViewOTO getCustomerPersonBrowseView(
			@NotNull BCcDataId aCustomerId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aViewType task view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerPersonGridConfiguration(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerPersonGridViewType aViewType,
			@Valid @ValidTO @NotNull BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerPersonBrowseExportAsyncProcess(
			@NotNull BCcDataId aCustomerId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Get detail of the customer's person.
	 *
	 * @param aCustomerPersonId identifier of the customer person
	 * @return detail of the customer's person
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPersonDetailOTO getCustomerPersonDetail(@NotNull BCcDataId aCustomerPersonId);

	/**
	 * Indicates whether the customer person is referenced or not
	 *
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return <code>true</code> if the customer person is referenced; otherwise <code>false</code>
	 */
	boolean getIsCustomerPersonReferenced(@NotNull BCcDataId aCustomerPersonId);

	/**
	 * Gets the default values for creation of the new "customer person"
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aIsCustomerPersonSecretary is the new person secretary
	 * @return detail of the "customer person"
	 */
	@NotNull
	@ValidTO
	BCiCustomerPersonDetailOTO getCustomerPersonDetailForNewCustomerPerson(BCcDataId aCustomerId, boolean aIsCustomerPersonSecretary);

	/**
	 * Creates new "customer person"
	 *
	 * @param aNewCustomerPersonITO New "customer person" data
	 * @return result data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCcDataId createCustomerPerson(@NotNull @Valid @ValidTO BCiNewCustomerPersonITO aNewCustomerPersonITO);

	/**
	 * Modify customer person data.
	 *
	 * @param aChangedCustomerPersonITO data to be modified
	 * @return message OTO
	 */
	@Valid
	@ValidTO
	BCiMessageOTO modifyCustomerPerson(@NotNull @Valid @ValidTO BCiChangedCustomerPersonITO aChangedCustomerPersonITO);

	/**
	 * Modify the email support type for the customer person
	 *
	 * @param aCustomerPersonId The identifier of the customer person
	 * @param aEmail Email
	 * @param aEmailSupportType New email support type
	 * @param aLinkTimeMillis Time the link has been created at [milliseconds]
	 */
	void modifyCustomerPersonEmailSupportType(
			@NotNull BCcDataId aCustomerPersonId,
			@NotNull String aEmail,
			@NotNull BCnEmailSupportType aEmailSupportType,
			Long aLinkTimeMillis);

	/**
	 * Gets the opt-in email body
	 *
	 * @param aCustomerPersonOptInEmailId opt-in email ID
	 * @return the body of the e-mail
	 */
	String getCustomerPersonOptInEmailBody(@NotNull BCcDataId aCustomerPersonOptInEmailId);

	/**
	 * Deletes existing "customer person"
	 *
	 * @param aCustomerPersonId Identifier of the "customer person"
	 * @param aOnlyDeactivate Indicates whether the customer person should be only deactivated
	 * @return message OTO
	 */
	@Valid
	@ValidTO
	BCiMessageOTO deleteCustomerPerson(@NotNull BCcDataId aCustomerPersonId, boolean aOnlyDeactivate);

	/**
	 * Invalidates the "customer person". If there is no reference, the customer person will be
	 * deleted, otherwise, all data will be invalidated
	 *
	 * @param aCustomerPersonId Identifier of the "customer person"
	 * @return invalidation information OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPersonInvalidationOTO invalidateCustomerPerson(@NotNull BCcDataId aCustomerPersonId);

	/**
	 * Finds responsible persons according to the user first name and last name
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aSearchPattern Search pattern
	 * @param aExcludedResponsiblePersonIds Array of excluded responsible persons
	 * @return List of found responsible persons
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiUserKeyValueOTO> findCustomerPersonResponsiblePersons(
			BCcDataId aCustomerId,
			String aSearchPattern,
			BCcDataId... aExcludedResponsiblePersonIds);

	/* Customer document */

	/**
	 * Get list of currently filtered customer's document and total count of available customer
	 * documents.
	 *
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter customer document data filter
	 * @return view for customer document data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerDocumentBrowseViewOTO getCustomerDocumentBrowseView(
			@NotNull BCcDataId aCustomerId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerDocumentGridConfiguration(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerDocumentGridViewType aViewType,
			@Valid @ValidTO @NotNull BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerDocumentBrowseExportAsyncProcess(
			@NotNull BCcDataId aCustomerId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Get detail of the customer's document.
	 *
	 * @param aCustomerDocumentId identifier of the customer document
	 * @return detail of the customer's document
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerDocumentDetailOTO getCustomerDocumentDetail(@NotNull BCcDataId aCustomerDocumentId);

	/**
	 * Gets the default values for creation of the new "customer document"
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return detail of the "customer document"
	 */
	@NotNull
	@ValidTO
	BCiCustomerDocumentDetailOTO getCustomerDocumentDetailForNewCustomerDocument(BCcDataId aCustomerId);

	/**
	 * Creates new "customer document"
	 *
	 * @param aNewCustomerDocumentITO New "customer document" data
	 * @return Identifier of the new "customer document"
	 */
	@NotNull
	BCcDataId createCustomerDocument(@NotNull @Valid @ValidTO BCiNewCustomerDocumentITO aNewCustomerDocumentITO);

	/**
	 * Modify customer document data.
	 *
	 * @param aChangedCustomerDocumentITO data to be modified
	 */
	void modifyCustomerDocument(@NotNull @Valid @ValidTO BCiChangedCustomerDocumentITO aChangedCustomerDocumentITO);

	/**
	 * Deletes existing "customer document"
	 *
	 * @param aCustomerDocumentId Identifier of the "customer document"
	 */
	void deleteCustomerDocument(@NotNull BCcDataId aCustomerDocumentId);

	/* Customer RRDI number relation */

	/**
	 * Get list of currently filtered customer's RRDI number relation and total count of available customer
	 * RRDI number relations.
	 *
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter customer RRDI number relation data filter
	 * @return view for customer RRDI number relation data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerRrdiNumberRelationBrowseViewOTO getCustomerRrdiNumberRelationBrowseView(
			@NotNull BCcDataId aCustomerId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerRrdiNumberRelationGridConfiguration(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCnCustomerRrdiNumberRelationGridViewType aViewType,
			@Valid @ValidTO @NotNull BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerRrdiNumberRelationBrowseExportAsyncProcess(
			@NotNull BCcDataId aCustomerId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets the detail for RRDI number relation
	 *
	 * @param aCustomerRrdiNumberId the identifier for the customer RRDI number
	 * @return the detail for RRDI number relation
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerRrdiNumberRelationDetailOTO getCustomerRrdiNumberRelationDetail(@NotNull BCcDataId aCustomerRrdiNumberId);

	/**
	 * Gets the detail for RRDI number relation for creation
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aMandantId the identifier of selected mandant (mandatory if the RRDI number is specified)
	 * @param aRrdiNumber the RRDI number to be connected to specified mandant
	 * @return the detail for RRDI number relation
	 */
	@NotNull
	@ValidTO
	BCiCustomerRrdiNumberRelationDetailOTO getCustomerRrdiNumberRelationDetailForNewRelation(
			@NotNull BCcDataId aCustomerId,
			BCcDataId aMandantId,
			String aRrdiNumber);

	/**
	 * Creates the customer RRDI number relation
	 *
	 * @param aNewCustomerRrdiNumberRelationITO the source data
	 * @return the identifier of new created relation
	 */
	@NotNull
	BCcDataId createCustomerRrdiNumberRelation(@NotNull @Valid @ValidTO BCiNewCustomerRrdiNumberRelationITO aNewCustomerRrdiNumberRelationITO);

	/**
	 * Deactivates the customer RRDI  number relation
	 *
	 * @param aCustomerRrdiNumberId the identifier of the customer RRDI number
	 * @param aChangeTimestamp the change timestamp
	 */
	void deactivateCustomerRrdiNumberRelation(@NotNull BCcDataId aCustomerRrdiNumberId, @NotNull Long aChangeTimestamp);

	/**
	 * Finds the list of particular RRDI numbers
	 *
	 * @param aCustomerId the customer identifier
	 * @param aMandantId the mandant identifier
	 * @param aSearchPattern the search pattern
	 * @return the list of particular RRDI numbers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerRrdiNumberKeyValueOTO> findRrdiNumbers(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCcDataId aMandantId,
			String aSearchPattern);


	/* Supportive methods */

	/**
	 * Gets list of all customer origins
	 *
	 * @param aCustomerId the customer identifier
	 * @param aCustomerCareType The identifier of the customer origin group
	 * @return list of all customer origins
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerOriginList(
			BCcDataId aCustomerId,
			@NotNull BCnCustomerMarketDependentCareType aCustomerCareType);

	/**
	 * Gets list of all customer classifications for the certain customer care type
	 *
	 * @param aCustomerId customer id
	 * @param aCustomerCareType Type of the customer care
	 * @return list of all customer classifications
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerClassificationList(
			BCcDataId aCustomerId,
			@NotNull BCnCustomerMarketDependentCareType aCustomerCareType);

	/**
	 * Gets list of all customer branches
	 *
	 * @param aCustomerId customer id
	 * @return list of all customer branches
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiGroupedKeyValueOTO<BCcDataId, String>> getCustomerBranchList(BCcDataId aCustomerId);

	/**
	 * @return available language list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiLanguageKeyValueOTO> getAvailableLanguageList();

	/**
	 * @param aCustomerId customer id
	 * @param aSearchPattern search pattern
	 * @return available kam district assigment list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKamDistrictAssigmentOTO> getAvailableKamDistrictAssigmentList(BCcDataId aCustomerId, String aSearchPattern);

	/**
	 * @param aMarketMandantId customer sales area id
	 * @param aSearchPattern search pattern
	 * @return available sales area assigment list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerSalesAreaAssigmentOTO> getAvailableCustomerSalesAreaAssigmentList(
			@NotNull BCcDataId aMarketMandantId,
			String aSearchPattern);

	/**
	 * @param aCustomerId the market id
	 * @param aExcludedMarketMandantIdList excluded market mandant id list
	 * @param aGenerateDefaultSalesArea generate default sales area
	 * @return available customer sales area list
	 */
	@ValidTO
	@NotNull @Valid
	List<BCiCustomerSalesAreaMandantOTO> getAvailableCustomerSalesAreaMandantList(
			BCcDataId aCustomerId,
			List<BCcDataId> aExcludedMarketMandantIdList,
			boolean aGenerateDefaultSalesArea);

	/**
	 * Gets available customers to assigned as a subsidiary to the given customer
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSearchPattern search pattern
	 * @return customer list
	 */
	@ValidTO
	@NotNull
	@Valid
	@Deprecated
	List<BCiCustomerSubsidiaryKeyValueOTO> getAvailableSubsidiaryList(
			@NotNull BCcDataId aCustomerId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			String aSearchPattern);

	/**
	 * @return available country list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCountryList();

	/**
	 * @return available currency list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCurrencyKeyValueOTO> getAvailableCurrencyList();

	/**
	 * @param aCustomerId customer id
	 * @param aCustomerCareType customer care type
	 * @return available customer business type list
	 */

	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerBusinessTypeOTO> getAvailableCustomerBusinessTypeList(
			BCcDataId aCustomerId,
			@NotNull BCnCustomerMarketDependentCareType aCustomerCareType);

	/**
	 * @param aCustomerId customer id
	 * @return available customer business classification list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerBusinessClassificationList(BCcDataId aCustomerId);

	/**
	 * @return available customer category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerCategoryList();

	/**
	 * @param aCustomerId customer id
	 * @return available customer traffic light list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerTrafficLightOTO> getAvailableCustomerTrafficLightList(BCcDataId aCustomerId);

	/**
	 * @param aCustomerId customer id
	 * @param aExcludedCustomerPersonId excluded customer person id
	 * @param aSearchPattern search pattern
	 * @return available customer person secretary list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCustomerPersonSecretaryList(
			@NotNull BCcDataId aCustomerId,
			BCcDataId aExcludedCustomerPersonId,
			String aSearchPattern);

	/**
	 * @param aCustomerId customer id
	 * @return available mandant list for new customer rrdi number relation
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMandantListForNewCustomerRrdiNumberRelation(@NotNull BCcDataId aCustomerId);

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	List<BCnMandant> getAvailableFilterMandantListForCustomerRrdiNumberRelation();

	/**
	 * @return available kam district name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterKamDistrictNameList();

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

	/**
	 * @return available customer business type list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterCustomerBusinessTypeNameList();

	/**
	 * @return available customer payment term lead type name list for filter
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterPaymentTermLeadTimeTypeNameList();

}
