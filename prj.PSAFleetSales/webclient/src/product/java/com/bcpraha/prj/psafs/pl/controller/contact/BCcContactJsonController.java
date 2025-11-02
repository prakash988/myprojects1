package com.bcpraha.prj.psafs.pl.controller.contact;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnContactGridViewType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.contact.BCiContactFacade;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdChangedContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdChangedContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdNewContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdNewContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDataCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactFrequencyPerCustomerReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactFrequencyReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdCustomerContactReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.pl.controller.dealer.BCcDealerJsonController;
import com.bcpraha.prj.psafs.pl.to.dashboard.BCcgdPortletCountCodeOTO;
import com.bcpraha.prj.psafs.pl.to.dashboard.BCigdPortletCountCodeOTO;
import com.bcpraha.prj.psafs.pl.to.dashboard.contact.BCcgdContactPortletDataOTO;
import com.bcpraha.prj.psafs.pl.to.dashboard.contact.BCigdContactPortletDataOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcDealerJsonController}
 * </p>
 * <p>
 * Description: Json controller for contact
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
 * @date 11.10.2013 13:23:57
 */

@Controller
@RequestMapping(value = "/contact")
public class BCcContactJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiContactFacade contactFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* CONTACT BROWSE */

	/**
	 * Read contacts.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the dealer or <code>null</code>
	 * @param aCustomerId identifier of the customer or <code>null</code>
	 * @param aContactId identifier of the contact or <code>null</code>
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readContactBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = false) BCcDataId aDealerId,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "contactId", required = false) BCcDataId aContactId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiContactBrowseViewOTO contactBrowseView = this.contactFacade.getContactBrowseView(aContactId, aDealerId, aCustomerId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, contactBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the dealer or <code>null</code>
	 * @param aCustomerId identifier of the customer or <code>null</code>
	 * @param aContactId identifier of the contact or <code>null</code>
	 * @param aResponsibleUserName responsible user name or <code>null</code>
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readContactBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = false) final BCcDataId aDealerId,
			@RequestParam(value = "customerId", required = false) final BCcDataId aCustomerId,
			@RequestParam(value = "contactId", required = false) BCcDataId aContactId,
			@RequestParam(value = "responsibleUserName", required = false) final String aResponsibleUserName,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnContactGridViewType viewType = BCnContactGridViewType.valueOf(aConfigCode);
		BCigdGridConfigurationOTO configuration = (BCigdGridConfigurationOTO) this.configurationManager.loadSimpleConfiguration(viewType);
		contactFacade.modifyContactGridConfiguration(aDealerId, aCustomerId, viewType, configuration, aResponsibleUserName);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		// if a contact is passed, we need to detect a position
		if (aContactId != null) {

			// find contact position by given filter
			BCiRecordPositionInResultSetOTO contactPosition = this.contactFacade.getContactPositionByFilter(
					aDealerId,
					aCustomerId,
					aContactId,
					BCsGridUtils.convert2DataFilterITO(mergedConfiguration));
			if (!contactPosition.getIsRecordFound()) {
				configuration.setSimpleCriteria(null);
				configuration.setAdvancedCriteria(null);
			}
		}

		getJsonSerializer().fillConvertedBasicData(aModelMap, configuration);
	}

	/**
	 * Read contact data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the dealer or <code>null</code>
	 * @param aCustomerId identifier of the customer or <code>null</code>
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readContactBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = false) final BCcDataId aDealerId,
			@RequestParam(value = "customerId", required = false) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.contactFacade.getContactBrowseExportAsyncProcess(aDealerId, aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Get contact detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aDataId data ID identifying a required contact
	 * @param aResolveOtherMandantCustomerLink indicates whether detail will be contain data about
	 * 		other mandant link
	 */
	@RequestMapping(value = "/readContactDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactDetail(
			ModelMap aModelMap,
			@RequestParam("dataId") BCcDataId aDataId,
			@RequestParam(value = "resolveOtherMandantCustomerLink", required = false) boolean aResolveOtherMandantCustomerLink) {
		BCiContactDetailOTO contactDetailOTO = this.contactFacade.getContactDetail(aDataId, aResolveOtherMandantCustomerLink);
		getJsonSerializer().fillConvertedBasicData(aModelMap, contactDetailOTO);
	}

	/**
	 * Update contact by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedContact data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateContact" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateContact(ModelMap aModelMap, @Valid BCcgdChangedContactITO aChangedContact, BindingResult aBindingResult) {
		BCiContactModificationResultOTO contactModificationResultOTO = this.contactFacade.modifyContact(aChangedContact);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, contactModificationResultOTO);
	}

	/**
	 * Create contact.
	 *
	 * @param aModelMap map with output data
	 * @param aNewContact data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createContact" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createContact(ModelMap aModelMap, @Valid BCcgdNewContactITO aNewContact, BindingResult aBindingResult) {
		BCcDataId contactId = this.contactFacade.createContact(aNewContact);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, contactId);
	}

	/**
	 * Delete contact.
	 *
	 * @param aModelMap map with output data
	 * @param aContactId identifier of the contact
	 */
	@RequestMapping(value = "/deleteContact" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteContact(ModelMap aModelMap, @RequestParam("contactId") BCcDataId aContactId) {

		this.contactFacade.deleteContact(aContactId);
	}

	/**
	 * Copy contact.
	 *
	 * @param aModelMap map with output data
	 * @param aContactId identifier of the contact
	 */
	@RequestMapping(value = "/copyContact" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void copyContact(ModelMap aModelMap, @RequestParam("contactId") BCcDataId aContactId) {
		BCiContactCopyingAndLinkingResultOTO contactCopyingAndLinkingResultOTO = this.contactFacade.copyAndLinkContactWithOtherMandant(
				aContactId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, contactCopyingAndLinkingResultOTO);
	}

	/**
	 * Copy contact data.
	 *
	 * @param aModelMap map with output data
	 * @param aContactId identifier of the contact
	 * @param aContactParticipantList contact participant list
	 * @param aContactProtocolList contact protocol list
	 * @param aContactDocumentList contact document list
	 */
	@RequestMapping(value = "/copyContactData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void copyContactData(
			ModelMap aModelMap,
			@RequestParam("contactId") BCcDataId aContactId,
			@RequestParam("contactParticipantList") List<BCcDataId> aContactParticipantList,
			@RequestParam("contactProtocolList") List<BCcDataId> aContactProtocolList,
			@RequestParam("contactDocumentList") List<BCcDataId> aContactDocumentList) {
		BCiContactDataCopyingAndLinkingResultOTO contactDataCopyingAndLinkingResultOTO = this.contactFacade.copyAndLinkContactDataWithOtherMandant(
				aContactId,
				aContactParticipantList,
				aContactProtocolList,
				aContactDocumentList);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, contactDataCopyingAndLinkingResultOTO);
	}

	/**
	 * Read contact template for a new contact.
	 *
	 * @param aModelMap map with output data
	 * @param aContactId identifier of the contact
	 * @param aDealerId identifier of the dealer
	 * @param aCustomerId identifier of the customer
	 * @param aContactState the state of the contact
	 * @param aContactStartDate contact start date
	 * @param aContactEndDate contact end date
	 */
	@RequestMapping(value = "/readContactForModification" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactForModification(
			ModelMap aModelMap,
			@RequestParam(value = "contactId", required = false) BCcDataId aContactId,
			@RequestParam(value = "dealerId", required = false) BCcDataId aDealerId,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "contactState", required = false) BCnContactState aContactState,
			@RequestParam(value = "contactStartDate", required = false) Date aContactStartDate,
			@RequestParam(value = "contactEndDate", required = false) Date aContactEndDate) {

		BCiNewContactForModificationOTO contactForModificationOTO;

		if (aContactId != null) {
			contactForModificationOTO = this.contactFacade.getNewPlannedContactForModification(aContactId);
		}
		else {
			contactForModificationOTO = this.contactFacade.getNewContactForModification(
					aDealerId,
					aCustomerId,
					aContactState,
					aContactStartDate,
					aContactEndDate);
		}
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, contactForModificationOTO);
	}

	/**
	 * Read contact category list by a given search pattern and contact target type.
	 *
	 * @param aModelMap map with output data
	 * @param aContactTargetType contact target type
	 */
	@RequestMapping(value = "/readContactCategoryList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactCategoryList(
			ModelMap aModelMap,
			@RequestParam(value = "contactTargetType") BCnContactTargetType aContactTargetType) {

		List<BCiKeyValueOTO<BCcDataId, String>> contactCategoryList = this.contactFacade.getContactCategoryList(aContactTargetType);
		getJsonSerializer().fillConvertedList(aModelMap, contactCategoryList);
	}

	/**
	 * Information for contact portlet.
	 *
	 * @param aModelMap map with output data
	 * @param aUserId identifier of the user
	 */
	@RequestMapping(value = "/readContactPortletData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactPortletData(ModelMap aModelMap, @RequestParam(value = "userId", required = false) BCcDataId aUserId) {

		BCiContactOverviewOTO userContactOverviewTO = contactFacade.getUserContactOverview(aUserId);
		BCiContactOverviewItemOTO totalContactOverviewItemTO = userContactOverviewTO.getTotalContacts();
		BCiContactOverviewItemOTO greenContactOverviewItemTO = userContactOverviewTO.getGreenContacts();
		BCiContactOverviewItemOTO yellowContactOverviewItemTO = userContactOverviewTO.getYellowContacts();
		BCiContactOverviewItemOTO redContactOverviewItemTO = userContactOverviewTO.getRedContacts();
		BCnPermissionLevel contactOverviewForOtherUsersPermissionLevel = userContactOverviewTO.getContactOverviewForOtherUsersPermissionLevel();

		BCigdContactPortletDataOTO<BCnContactGridViewType> portletData = new BCcgdContactPortletDataOTO<>();

		BCigdPortletCountCodeOTO<BCnContactGridViewType> allCountCode = new BCcgdPortletCountCodeOTO<>();
		allCountCode.setCount(totalContactOverviewItemTO.getContactCount());
		allCountCode.setGridConfigCode(totalContactOverviewItemTO.getContactGridViewType());
		portletData.setAllContacts(allCountCode);

		BCigdPortletCountCodeOTO<BCnContactGridViewType> redCountCode = new BCcgdPortletCountCodeOTO<>();
		redCountCode.setCount(redContactOverviewItemTO.getContactCount());
		redCountCode.setGridConfigCode(redContactOverviewItemTO.getContactGridViewType());
		portletData.setRedContacts(redCountCode);

		BCigdPortletCountCodeOTO<BCnContactGridViewType> yellowCountCode = new BCcgdPortletCountCodeOTO<>();
		yellowCountCode.setCount(yellowContactOverviewItemTO.getContactCount());
		yellowCountCode.setGridConfigCode(yellowContactOverviewItemTO.getContactGridViewType());
		portletData.setYellowContacts(yellowCountCode);

		BCigdPortletCountCodeOTO<BCnContactGridViewType> greenCountCode = new BCcgdPortletCountCodeOTO<>();
		greenCountCode.setCount(greenContactOverviewItemTO.getContactCount());
		greenCountCode.setGridConfigCode(greenContactOverviewItemTO.getContactGridViewType());
		portletData.setGreenContacts(greenCountCode);

		portletData.setContactOverviewForOtherUsersPermissionLevel(contactOverviewForOtherUsersPermissionLevel);

		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}

	/**
	 * Generate contact report.
	 *
	 * @param aModelMap model map to fill in
	 * @param aContactId contact ID
	 */
	@RequestMapping(value = "/generateContactReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateContactReport(ModelMap aModelMap, @RequestParam(value = "contactId", required = true) final BCcDataId aContactId) {
		String processId = this.contactFacade.getContactReportAsyncProcess(aContactId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Find users by search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readContactOverviewUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUsers(ModelMap aModelMap, @RequestParam(value = "query", required = true) String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = this.contactFacade.findContactOverviewUsers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * Read dealers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern search pattern for matching dealers
	 */
	@RequestMapping(value = "/readContactDealers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactDealers(ModelMap aModelMap, @RequestParam(value = "query") String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> dealers = this.contactFacade.findContactDealers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, dealers);
	}

	/**
	 * Read customers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern search pattern for matching customers
	 */
	@RequestMapping(value = "/readContactCustomers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactCustomers(ModelMap aModelMap, @RequestParam(value = "query") String aSearchPattern) {

		List<BCiCustomerKeyValueOTO> customers = this.contactFacade.findContactCustomers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, customers);
	}

	/**
	 * Read customer's person detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aContactPersonId identifier of the contact person
	 */
	@RequestMapping(value = "/readContactPersonDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactPersonDetail(
			ModelMap aModelMap,
			@RequestParam(value = "contactPersonId", required = true) final BCcDataId aContactPersonId) {
		BCiContactPersonDetailOTO contactPersonDetailOTO = this.contactFacade.getContactPersonDetail(aContactPersonId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, contactPersonDetailOTO);
	}

	/**
	 * Read other contact person template for creation.
	 *
	 * @param aModelMap map with output data
	 * @param aContactId identifier of the contact
	 */
	@RequestMapping(value = "/readContactPersonForTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPersonForTemplate(ModelMap aModelMap, @RequestParam(value = "contactId") BCcDataId aContactId) {
		BCiContactPersonDetailOTO contactPersonTemplate = this.contactFacade.getContactPersonDetailForNewContactPerson(aContactId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, contactPersonTemplate);
	}

	/**
	 * Update contact person by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedContactPersonITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateContactPerson" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerPersonDetail(
			ModelMap aModelMap,
			@Valid BCcgdChangedContactPersonITO aChangedContactPersonITO,
			BindingResult aBindingResult) {
		this.contactFacade.modifyContactPerson(aChangedContactPersonITO);
	}

	/**
	 * Create contact person.
	 *
	 * @param aModelMap map with output data
	 * @param aNewContactPersonITO data for creating process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createContactPerson" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createContactPerson(ModelMap aModelMap, @Valid BCcgdNewContactPersonITO aNewContactPersonITO, BindingResult aBindingResult) {
		BCcDataId contactPersonId = this.contactFacade.createContactPerson(aNewContactPersonITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, contactPersonId);
	}

	/**
	 * Find users by search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readCustomerContactListReportUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContactListReportUsers(ModelMap aModelMap, @RequestParam(value = "query", required = true) String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = this.contactFacade.findContactReportUsers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * Generate customer contact report
	 *
	 * @param aModelMap model map
	 * @param aCustomerContactReportFilterITO customer contact report filter ITO
	 */
	@RequestMapping(value = "/generateCustomerContactReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCustomerContactReport(ModelMap aModelMap, @Valid BCcgdCustomerContactReportFilterITO aCustomerContactReportFilterITO) {

		String processId = contactFacade.getCustomerContactListReportAsyncProcess(aCustomerContactReportFilterITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate contact frequency report
	 *
	 * @param aModelMap model map
	 * @param aContactFrequencyReportFilterITO contact frequency report filter ITO
	 */
	@RequestMapping(value = "/generateContactFrequencyReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateContactFrequencyReport(
			ModelMap aModelMap,
			@Valid BCcgdContactFrequencyReportFilterITO aContactFrequencyReportFilterITO) {

		String processId = contactFacade.getContactFrequencyReportAsyncProcess(aContactFrequencyReportFilterITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate contact frequency per customer report
	 *
	 * @param aModelMap model map
	 * @param aContactFrequencyPerCustomerReportFilterITO contact frequency per customer report filter
	 * 		ITO
	 */
	@RequestMapping(value = "/generateContactFrequencyPerCustomerReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateContactFrequencyPerCustomerReport(
			ModelMap aModelMap,
			@Valid BCcgdContactFrequencyPerCustomerReportFilterITO aContactFrequencyPerCustomerReportFilterITO) {

		String processId = contactFacade.getContactFrequencyPerCustomerReportAsyncProcess(aContactFrequencyPerCustomerReportFilterITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
}
