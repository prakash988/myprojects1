package com.bcpraha.prj.psafs.bl.facade.contact;

import java.util.Date;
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
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnContactGridViewType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiChangedContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiChangedContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDataCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyPerCustomerReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiCustomerContactReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiContactFacade}
 * </p>
 * <p>
 * Description: Contact facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 28.4.2013 21:12:20
 */
@Validated
public interface BCiContactFacade {

	/**
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aContactId contact identifier
	 * @param aDataFilter data filter the contact position is detected with respect to
	 * @return position description. If the given contact does not match the defined filter, set
	 * 		{@link BCiRecordPositionInResultSetOTO#getIsRecordFound()} to <code>false</code> and
	 * 		values {@link BCiRecordPositionInResultSetOTO#getPage()} and
	 * 		{@link BCiRecordPositionInResultSetOTO#getRowIndex()} to <code>-1</code>.
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiRecordPositionInResultSetOTO getContactPositionByFilter(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCcDataId aContactId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of currently filtered news and total count of available contacts.
	 *
	 *
	 * @param aContactId The identifier of the contact
	 * @param aDealerId The identifier of the dealer
	 * @param aCustomerId The identifier of the customer
	 * @param aDataFilter contact data filter
	 * @return view for contact data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiContactBrowseViewOTO getContactBrowseView(
			BCcDataId aContactId,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify contact grid configuration according to given view type.
	 *
	 * @param aDealerId The identifier of the dealer
	 * @param aCustomerId The identifier of the customer
	 * @param aViewType news view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @param aResponsibleUserName Responsible user name
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyContactGridConfiguration(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			@NotNull BCnContactGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration,
			String aResponsibleUserName);

	/**
	 * @param aDealerId The identifier of the dealer
	 * @param aCustomerId The identifier of the customer
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getContactBrowseExportAsyncProcess(BCcDataId aDealerId, BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aDealerId The identifier of the dealer
	 * @param aCustomerId The identifier of the customer
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getContactBrowseExport(BCcDataId aDealerId, BCcDataId aCustomerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Finds users for the contact overview portlet according to search pattern. The method tries to
	 * find the user according to the first name or last name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findContactOverviewUsers(String aSearchPattern);

	/**
	 * Gets contact overview for currently logged user
	 *
	 * @param aResponsibleUserId Identifier of responsible user. If <code>null</code> is passed, the
	 * 		currently logged user is used.
	 * @return contact overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiContactOverviewOTO getUserContactOverview(BCcDataId aResponsibleUserId);

	/**
	 * Gets the detail of the "contact"
	 *
	 * @param aContactId Identifier of the contact
	 * @param aResolveOtherMandantCustomerLink Indicates whether other mandant customer link will be
	 * 		resolved
	 * @return detail of the "contact"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiContactDetailOTO getContactDetail(@NotNull BCcDataId aContactId, boolean aResolveOtherMandantCustomerLink);

	/**
	 * Gets data for the new contact
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aContactState the contact state
	 * @param aContactStartDate the contact start date
	 * @param aContactEndDate the contact end date
	 * @return the new contact for modification
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiNewContactForModificationOTO getNewContactForModification(
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			BCnContactState aContactState,
			Date aContactStartDate,
			Date aContactEndDate);

	/**
	 * Gets data for the new planned contact
	 *
	 * @param aContactId Identifier of the closed contact
	 * @return the new planned contact for modification
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiNewContactForModificationOTO getNewPlannedContactForModification(BCcDataId aContactId);

	/**
	 * Finds dealers according to search pattern for the contact. The method tries to find the dealer
	 * according to the number, short name or short city
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found dealers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findContactDealers(String aSearchPattern);

	/**
	 * Finds customers according to search pattern for the contact. The method tries to find the
	 * customer according to the number, name or city
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found customers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findContactCustomers(String aSearchPattern);

	/**
	 * Creates new contact
	 *
	 * @param aNewContactITO The data for the new contact
	 * @return Identifier of the new contact
	 */
	@NotNull
	BCcDataId createContact(@NotNull @Valid @ValidTO BCiNewContactITO aNewContactITO);

	/**
	 * Modifies existing contact
	 *
	 * @param aChangedContactITO The data of the existing contact
	 * @return result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiContactModificationResultOTO modifyContact(@NotNull @Valid @ValidTO BCiChangedContactITO aChangedContactITO);

	/**
	 * Deletes existing contact
	 *
	 * @param aContactId The identifier of the contact
	 */
	void deleteContact(@NotNull BCcDataId aContactId);

	/**
	 * Duplicates the contact for the other mandant and links the contacts.
	 *
	 * @param aContactId The identifier of the contact
	 * @return the result of the copy and link operation
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiContactCopyingAndLinkingResultOTO copyAndLinkContactWithOtherMandant(@NotNull BCcDataId aContactId);

	/**
	 * Duplicates the contact data for the other mandant .
	 *
	 * @param aContactId The identifier of the contact
	 * @param aContactParticipantList contact participants to copy
	 * @param aContactProtocolList contact protocols to copy
	 * @param aContactDocumentList contact documents to copy
	 * @return the result of the copy and link operation
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiContactDataCopyingAndLinkingResultOTO copyAndLinkContactDataWithOtherMandant(
			@NotNull BCcDataId aContactId,
			@NotNull List<BCcDataId> aContactParticipantList,
			@NotNull List<BCcDataId> aContactProtocolList,
			@NotNull List<BCcDataId> aContactDocumentList);

	/**
	 * Get identifier to the generated dealer contact report.
	 *
	 * @param aContactId the contact identifier
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getContactReport(@NotNull BCcDataId aContactId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aContactId contact identifier
	 * @return process ID
	 */
	@NotNull
	String getContactReportAsyncProcess(@NotNull BCcDataId aContactId);

	/**
	 * Finds users for the contact reports according to search pattern. The method tries to find the
	 * user according to the first name or last name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findContactReportUsers(String aSearchPattern);

	/**
	 * Get identifier to the generated dealer contact report.
	 *
	 * @param aCustomerContactReportFilterITO the report filter
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getCustomerContactListReport(@NotNull @Valid @ValidTO BCiCustomerContactReportFilterITO aCustomerContactReportFilterITO);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aCustomerContactReportFilterITO the report filter
	 * @return process ID
	 */
	@NotNull
	String getCustomerContactListReportAsyncProcess(@NotNull @Valid @ValidTO BCiCustomerContactReportFilterITO aCustomerContactReportFilterITO);

	/**
	 * Get identifier to the generated contact frequency report.
	 *
	 * @param aContactFrequencyReportFilterITO the report filter
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getContactFrequencyReport(@NotNull @Valid @ValidTO BCiContactFrequencyReportFilterITO aContactFrequencyReportFilterITO);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aContactFrequencyReportFilterITO the report filter
	 * @return process ID
	 */
	@NotNull
	String getContactFrequencyReportAsyncProcess(@NotNull @Valid @ValidTO BCiContactFrequencyReportFilterITO aContactFrequencyReportFilterITO);

	/**
	 * Get identifier to the generated contact frequency per customer report.
	 *
	 * @param aContactFrequencyPerCustomerReportFilterITO the report filter
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getContactFrequencyPerCustomerReport(
			@NotNull @Valid @ValidTO BCiContactFrequencyPerCustomerReportFilterITO aContactFrequencyPerCustomerReportFilterITO);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aContactFrequencyPerCustomerReportFilterITO the report filter
	 * @return process ID
	 */
	@NotNull
	String getContactFrequencyPerCustomerReportAsyncProcess(
			@NotNull @Valid @ValidTO BCiContactFrequencyPerCustomerReportFilterITO aContactFrequencyPerCustomerReportFilterITO);

	/* Contact person */

	/**
	 * Get detail of the contact's person.
	 *
	 * @param aContactPersonId identifier of the contact person
	 * @return detail of the contact's person
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiContactPersonDetailOTO getContactPersonDetail(@NotNull BCcDataId aContactPersonId);

	/**
	 * Gets the default values for creation of the new "contact person"
	 *
	 * @param aContactId identifier of the contact
	 * @return detail of the contact person
	 */
	@NotNull
	@ValidTO
	BCiContactPersonDetailOTO getContactPersonDetailForNewContactPerson(@NotNull BCcDataId aContactId);

	/**
	 * Creates new "contact person"
	 *
	 * @param aNewContactPersonITO New "contact person" data
	 * @return Identifier of the new "contact person"
	 */
	@NotNull
	BCcDataId createContactPerson(@NotNull @Valid @ValidTO BCiNewContactPersonITO aNewContactPersonITO);

	/**
	 * Modify contact person data.
	 *
	 * @param aChangedContactPersonITO data to be modified
	 */
	void modifyContactPerson(@NotNull @Valid @ValidTO BCiChangedContactPersonITO aChangedContactPersonITO);

	/* Supportive methods */

	/**
	 * Gets list of all contact categories
	 *
	 * @param aContactTargetType Contact target type
	 * @return list of all contact categories
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getContactCategoryList(@NotNull BCnContactTargetType aContactTargetType);

}
