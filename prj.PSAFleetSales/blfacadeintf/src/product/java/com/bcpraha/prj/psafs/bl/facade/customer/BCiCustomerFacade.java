package com.bcpraha.prj.psafs.bl.facade.customer;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerUserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserManagementDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerWizardDataITO;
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
	 * Finds customers according to search pattern. At least three characters has to be entered. The
	 * method tries to find the customer according to the number, name or city
	 *
	 * @param aMandant Mandant
	 * @param aCustomerRelationTypes Additional filter criteria
	 * @param aSearchPattern Search pattern
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @return List of found customers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findCustomers(
			BCnMandant aMandant,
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
	BCiCustomerBrowseViewOTO getCustomerBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify customer grid configuration according to given view type.
	 *
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @param aSalesAreaResponsibleUserName name of the sales area responsible user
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
			String aSalesAreaResponsibleUserName,
			String aCustomerClassificationName,
			Boolean aOnlyDirectCustomerCare);

	/**
	 * Creates the asynchronous process for exporting customer data
	 *
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getCustomerBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Exports data from the customer browse grid
	 *
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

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
	 * @param aSalesAreaResponsibleUserId Identifier of responsible user for the sales area. If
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
			BCcDataId aSalesAreaResponsibleUserId,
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
	 * Gets customer wizard
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer wizard
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerWizardOTO getCustomerWizard(@NotNull BCcDataId aCustomerId);

	/**
	 * Gets customer wizard for creation of the new customer
	 *
	 * @param aNewCustomerWizardDataITO The data for the wizard
	 * @return customer wizard
	 */
	@NotNull
	@ValidTO
	BCiCustomerWizardOTO getCustomerWizardForNewCustomer(BCiNewCustomerWizardDataITO aNewCustomerWizardDataITO);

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
	 * Modifies existing "customer "
	 *
	 * @param aChangedCustomerITO Changed "customer" data
	 */
	void modifyCustomer(@NotNull @Valid @ValidTO BCiChangedCustomerITO aChangedCustomerITO);

	/**
	 * Deletes existing "customer "
	 *
	 * @param aCustomerId Identifier of the "customer "
	 */
	void deleteCustomer(@NotNull BCcDataId aCustomerId);

	/**
	 * Link the "customer" with the other customer of the other mandant
	 *
	 * @param aCustomerId Identifier of the "customer"
	 * @param aLinkedCustomerIds the array of identifiers of the "linked" customers
	 */
	void linkCustomerWithOtherMandant(@NotNull BCcDataId aCustomerId, @NotNull BCcDataId[] aLinkedCustomerIds);

	/**
	 * Unlink the "customer" from the other customer of the other mandant
	 *
	 * @param aCustomerId Identifier of the "customer"
	 */
	void unlinkCustomerFromOtherMandant(@NotNull BCcDataId aCustomerId);

	/**
	 * Gets the list of available mandants for linking customers
	 *
	 * @param aCustomerId the identifier of the customer
	 * @return the list of available mandants
	 */
	@NotNull
	List<BCnMandant> getAvailableOtherMandantList(@NotNull BCcDataId aCustomerId);

	/**
	 * Duplicates the customer for the other mandant and links the customers.
	 *
	 * @param aCustomerId The identifier of the contact
	 * @return the result data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerCopyingAndLinkingResultOTO copyAndLinkCustomerWithOtherMandant(@NotNull BCcDataId aCustomerId);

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
	 */
	void modifyCustomerAddressData(@NotNull @Valid @ValidTO BCiChangedCustomerAddressDataITO aChangedCustomerAddressDataITO);

	/**
	 * Modify the email support type for the customer
	 *
	 * @param aCustomerId The identifier of the customer
	 * @param aEmail Email
	 * @param aEmailSupportType New email support type
	 * @param aLinkTimeMillis Time the link has been created at [milliseconds]
	 */
	void modifyCustomerEmailSupportType(
			@NotNull BCcDataId aCustomerId,
			@NotNull String aEmail,
			@NotNull BCnEmailSupportType aEmailSupportType,
			Long aLinkTimeMillis);

	/**
	 * Gets the opt-in email body
	 *
	 * @param aCustomerOptInEmailId opt-in email ID
	 * @return the body of the e-mail
	 */
	String getCustomerOptInEmailBody(@NotNull BCcDataId aCustomerOptInEmailId);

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
	 */
	void modifyCustomerCareData(@NotNull @Valid @ValidTO BCiChangedCustomerCareDataITO aChangedCustomerCareDataITO);

	/**
	 * Finds dealers for the customer according to search pattern.
	 *
	 * @param aMainDealerId Resolves the dealers only for this main dealer
	 * @param aIncludeMainDealer If the main dealer is specified then this flag indicates whether also
	 * 		the main dealer is part of this list
	 * @param aOnlyMainDealer Indicates whether only main dealers are considered
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findCustomerDealers(
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			String aSearchPattern);

	/**
	 * Gets customer profile data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer profile data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerProfileDataOTO getCustomerProfileData(@NotNull BCcDataId aCustomerId);

	/**
	 * Modify customer profile data.
	 *
	 * @param aChangedCustomerProfileDataITO data to be modified
	 */
	void modifyCustomerProfileData(@NotNull @Valid @ValidTO BCiChangedCustomerProfileDataITO aChangedCustomerProfileDataITO);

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
	 * Gets customer dealer access data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer dealer access data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerDealerAccessDataOTO getCustomerDealerAccessData(@NotNull BCcDataId aCustomerId);

	/**
	 * Modify customer dealer access data.
	 *
	 * @param aChangedCustomerDealerAccessDataITO data to be modified
	 */
	void modifyCustomerDealerAccessData(@NotNull @Valid @ValidTO BCiChangedCustomerDealerAccessDataITO aChangedCustomerDealerAccessDataITO);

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
	 * @param aCustomerId customer ID
	 * @return subsidy info
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerSubsidiaryInfoOTO getCustomerSubsidyInfo(@NotNull BCcDataId aCustomerId);

	/**
	 * Modify customer subsidiary data.
	 *
	 * @param aChangedCustomerSubsidiaryDataITO data to be modified
	 */
	void modifyCustomerSubsidiaryData(@NotNull @Valid @ValidTO BCiChangedCustomerSubsidiaryDataITO aChangedCustomerSubsidiaryDataITO);

	/**
	 * Gets customer user management data
	 *
	 * @param aCustomerId the identifier of the customer
	 * @return customer user management data OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerUserManagementDataOTO getCustomerUserManagementData(@NotNull BCcDataId aCustomerId);

	/**
	 * Gets customer user data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer user data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerUserDataOTO getCustomerUserData(@NotNull BCcDataId aCustomerId);

	/**
	 * Modify customer user data.
	 *
	 * @param aChangedCustomerUserDataITO data to be modified
	 */
	void modifyCustomerUserData(@NotNull @Valid @ValidTO BCiChangedCustomerUserDataITO aChangedCustomerUserDataITO);

	/**
	 * Updates customers
	 *
	 * @param aMandant mandant
	 */
	void updateCustomers(@NotNull BCnMandant aMandant);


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
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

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
	String getCustomerPersonBrowseExportAsyncProcess(@NotNull BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerPersonBrowseExport(@NotNull BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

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
	 * @return detail of the "customer person"
	 */
	@NotNull
	@ValidTO
	BCiCustomerPersonDetailOTO getCustomerPersonDetailForNewCustomerPerson(BCcDataId aCustomerId);

	/**
	 * Creates new "customer person"
	 *
	 * @param aNewCustomerPersonITO New "customer person" data
	 * @return result data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPersonCreationResultOTO createCustomerPerson(@NotNull @Valid @ValidTO BCiNewCustomerPersonITO aNewCustomerPersonITO);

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
	 * @param aCustomerPersonId customer person id
	 * @return result data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerPersonCopyingAndLinkingResultOTO copyAndLinkCustomerPersonWithOtherMandant(@NotNull BCcDataId aCustomerPersonId);

	/**
	 * Finds responsible persons according to the user first name and last name
	 *
	 * @param aSearchPattern Search pattern
	 * @param aExcludedResponsiblePersonIds Array of excluded responsible persons
	 * @return List of found responsible persons
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiUserKeyValueOTO> findCustomerPersonResponsiblePersons(String aSearchPattern, BCcDataId... aExcludedResponsiblePersonIds);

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
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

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
	String getCustomerDocumentBrowseExportAsyncProcess(@NotNull BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCustomerDocumentBrowseExport(@NotNull BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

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

	/* Supportive methods */

	/**
	 * Gets list of all customer origin groups
	 *
	 * @return list of all customer origin groups
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerOriginGroupList();

	/**
	 * Gets list of all customer origins
	 *
	 * @param aCustomerOriginGroupId The identifier of the customer origin group
	 * @return list of all customer origins
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerOriginList(@NotNull BCcDataId aCustomerOriginGroupId);

	/**
	 * Gets list of all customer classifications for the certain customer care type
	 *
	 * @param aCustomerCareType Type of the customer care
	 * @return list of all customer classifications
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerClassificationList(@NotNull BCnCustomerCareType aCustomerCareType);

	/**
	 * Gets list of all customer branches
	 *
	 * @return list of all customer branches
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiGroupedKeyValueOTO<BCcDataId, String>> getCustomerBranchList();

	/**
	 * Gets the list of available customer care type
	 *
	 * @param aDealerId The identifier of the dealer
	 * @return the list of available customer care type
	 */
	@NotNull
	List<BCnCustomerCareType> getAvailableCustomerCareTypeList(@NotNull BCcDataId aDealerId);
}
