package com.bcpraha.prj.psafs.bl.facade.contact;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCcgdDataFilterITO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdDataDocumentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdDataDocumentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdChangedContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdChangedContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactParticipantITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactProtocolItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdNewContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdNewContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiChangedContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiChangedContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDataCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactProtocolItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdChangedContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdChangedContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactParticipantITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactProtocolItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdNewContactITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdNewContactPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCnContactParticipantType;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactFrequencyPerCustomerReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactFrequencyReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdCustomerContactReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyPerCustomerReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdCustomerContactReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;

/**
 * <p>
 * Title: {@link BCtcContactFacadeTest}
 * </p>
 * <p>
 * Description: Contact facade test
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
 * @date 5.2.2013 22:08:04
 */
public class BCtcContactFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiContactFacade contactFacade;

	private final BCiContactFacadeTestParameter contactFacadeTestParameter;

	/**
	 * Constructs {@link BCtcContactFacadeTest}
	 *
	 * @param aContactFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsContactFacadeTestParameterProvider.class)
	public BCtcContactFacadeTest(BCiContactFacadeTestParameter aContactFacadeTestParameter) {
		super();
		contactFacadeTestParameter = aContactFacadeTestParameter;
	}

	/**
	 * Tests
	 * {@link BCiContactFacade#getContactPositionByFilter(BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetContactPositionByFilter() {

		List<BCiGridConfigFieldITO> fieldList = Collections.emptyList();
		List<BCiGridConfigSortITO> sortList = Collections.emptyList();

		final BCigdDataFilterITO<String> dataFilterITO = new BCcgdDataFilterITO<>();
		dataFilterITO.setAdvancedCriteria(null);
		dataFilterITO.setFields(fieldList);
		dataFilterITO.setGridConfigCode(null);
		dataFilterITO.setIdGridConfig(0L);
		dataFilterITO.setName("test");
		dataFilterITO.setRecordCount(2);
		dataFilterITO.setSimpleCriteria(null);
		dataFilterITO.setSort(sortList);
		dataFilterITO.setStartIndex(0);

		BCiMethodCallResult<BCiRecordPositionInResultSetOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {

					BCiRecordPositionInResultSetOTO recordPositionByFilterOTO = contactFacade.getContactPositionByFilter(
							contactFacadeTestParameter.getContactTestParameter().getDealerId(),
							contactFacadeTestParameter.getContactTestParameter().getCustomerId(),
							contactFacadeTestParameter.getContactTestParameter().getContactId(),
							dataFilterITO);
					return recordPositionByFilterOTO;
				},
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiRecordPositionInResultSetOTO recordPositionByFilterOTO = methodCallResult.getResult();

		Assert.assertNotNull(recordPositionByFilterOTO);
	}

	/**
	 * Tests {@link BCiContactFacade#getContactBrowseView(BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetContactBrowseView() {

		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(
				() -> assertDataBrowseViewMethodCall(
						() -> {
							BCiContactBrowseViewOTO contactBrowseViewOTO = contactFacade.getContactBrowseView(
									null, contactFacadeTestParameter.getContactTestParameter().getDealerId(),
									contactFacadeTestParameter.getContactTestParameter().getCustomerId(),
									dataFilterITO);
							Assert.assertNotNull(contactBrowseViewOTO);

							return contactBrowseViewOTO;

						},
						contactFacadeTestParameter.getContactTestParameter().getExpectedContactCount()),
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiContactFacade#getContactBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetContactBrowseExportAsyncProcess() {

		BCsAssert.assertMethodCall(
				() -> {

					final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
							BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_ID, BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_NAME
					}, null);

					assertDataGenerationAsyncProcessMethodCall(
							() -> {
								String pId = contactFacade.getContactBrowseExportAsyncProcess(
										contactFacadeTestParameter.getContactTestParameter().getDealerId(),
										contactFacadeTestParameter.getContactTestParameter().getCustomerId(),
										filter);
								return pId;
							},
							ASYNC_PROCESS_TIMEOUT_MILLIS);
				},
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiContactFacade#getContactBrowseExport(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetContactBrowseExport() {

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_ID, BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_NAME
			}, null);

			assertDataGenerationMethodCall(() -> contactFacade.getContactBrowseExport(
					contactFacadeTestParameter.getContactTestParameter().getDealerId(),
					contactFacadeTestParameter.getContactTestParameter().getCustomerId(),
					filter));

		}, contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiContactFacade#findContactOverviewUsers(String)}
	 *
	 */
	@Test
	public void testFindContactOverviewUsers() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {

					List<BCiKeyValueOTO<BCcDataId, String>> userContactOverviewTO = contactFacade.findContactOverviewUsers(null);
					return userContactOverviewTO;
				},
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedViewPortletException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> userList = methodCallResult.getResult();
		Assert.assertNotNull(userList);
	}

	/**
	 * Tests {@link BCiContactFacade#getUserContactOverview(BCcDataId)}
	 *
	 */
	@Test
	public void testGetUserContactOverview() {

		BCiMethodCallResult<BCiContactOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(() -> {

			BCiContactOverviewOTO userContactOverviewTO = contactFacade.getUserContactOverview(null);
			return userContactOverviewTO;
		}, contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedViewPortletException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiContactOverviewOTO userContactOverviewTO = methodCallResult.getResult();
		Assert.assertNotNull(userContactOverviewTO);

		BCiContactOverviewItemOTO totalContactOverviewItemOTO = userContactOverviewTO.getTotalContacts();
		Assert.assertEquals(
				totalContactOverviewItemOTO.getContactCount(),
				contactFacadeTestParameter.getContactTestParameter().getExpectedContactOverviewCount());
	}

	/**
	 * Tests {@link BCiContactFacade#getContactDetail(BCcDataId, boolean)}
	 *
	 */
	@Test
	public void testGetContactDetail() {

		final BCcDataId contactId = contactFacadeTestParameter.getContactTestParameter().getContactId();
		if (contactId == null) {
			return;
		}

		BCiMethodCallResult<BCiContactDetailOTO> contactDetailResult = BCsAssert.assertMethodCall(() -> {
			BCiContactDetailOTO contactDetailOTO = contactFacade.getContactDetail(contactId, false);
			return contactDetailOTO;
		}, contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (contactDetailResult.isTestSkipped()) {
			return;
		}

		BCiContactDetailOTO contactDetailOTO = contactDetailResult.getResult();
		Assert.assertNotNull(contactDetailOTO);
	}

	/**
	 * Tests {@link BCiContactFacade#getNewContactForModification(BCcDataId, BCcDataId, BCnContactState, Date, Date)}
	 *
	 */
	@Test
	public void testGetNewContactForModification() {

		final BCcDataId dealerId = contactFacadeTestParameter.getContactTestParameter().getDealerId();
		final BCcDataId customerId = contactFacadeTestParameter.getContactTestParameter().getCustomerId();

		final Date contactStartDate = BCsDateTimeUtils.createCurrentDate();
		final Date contactEndDate = BCsDateTimeUtils.createCurrentDate();

		BCiMethodCallResult<BCiNewContactForModificationOTO> newContactForModificationResult = BCsAssert.assertMethodCall(
				() -> {
					BCiNewContactForModificationOTO newContactForModificationOTO = contactFacade.getNewContactForModification(
							dealerId,
							customerId,
							null,
							contactStartDate,
							contactEndDate);
					return newContactForModificationOTO;
				},
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (newContactForModificationResult.isTestSkipped()) {
			return;
		}

		BCiNewContactForModificationOTO newContactForModificationOTO = newContactForModificationResult.getResult();
		Assert.assertNotNull(newContactForModificationOTO);

		BCiKeyValueOTO<BCcDataId, String> dealerOTO = newContactForModificationOTO.getDealer();
		if (dealerId == null) {
			Assert.assertNull(dealerOTO);
		}
		else {
			Assert.assertNotNull(dealerOTO);
			Assert.assertEquals(dealerOTO.getId(), dealerId);
		}

		BCiKeyValueOTO<BCcDataId, String> customerOTO = newContactForModificationOTO.getCustomer();
		if (customerId == null) {
			Assert.assertNull(customerOTO);
		}
		else {
			Assert.assertNotNull(customerOTO);
			Assert.assertEquals(customerOTO.getId(), customerId);
		}

		Assert.assertEquals(newContactForModificationOTO.getContactType(), BCnContactType.PERSONALLY);
		Assert.assertEquals(newContactForModificationOTO.getContactState(), BCnContactState.CLOSED);
		Assert.assertEquals(newContactForModificationOTO.getContactStartDate(), contactStartDate);
		Assert.assertEquals(newContactForModificationOTO.getContactEndDate(), contactEndDate);
	}

	/**
	 * Tests {@link BCiContactFacade#getNewPlannedContactForModification(BCcDataId)}
	 *
	 */
	@Test
	public void testGetNewPlannedContactForModification() {

		final BCcDataId contactId = contactFacadeTestParameter.getContactTestParameter().getContactId();
		if (contactId == null) {
			return;
		}

		BCiContactDAO contactDAO = getDaoManager().getContactDAO();
		BCcContactEO contactEO = contactDAO.getContact(contactId, LockMode.NONE);
		if (!BCnContactState.CLOSED.equals(contactEO.getContactState())) {
			return;
		}

		BCcDataId dealerId = contactEO.getDealerId();
		BCcDataId customerId = contactEO.getCustomerId();

		BCiMethodCallResult<BCiNewContactForModificationOTO> newContactForModificationResult = BCsAssert.assertMethodCall(
				() -> {
					BCiNewContactForModificationOTO newContactForModificationOTO = contactFacade.getNewPlannedContactForModification(contactId);
					return newContactForModificationOTO;
				},
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (newContactForModificationResult.isTestSkipped()) {
			return;
		}

		BCiNewContactForModificationOTO newContactForModificationOTO = newContactForModificationResult.getResult();
		Assert.assertNotNull(newContactForModificationOTO);

		BCiKeyValueOTO<BCcDataId, String> dealerOTO = newContactForModificationOTO.getDealer();
		if (dealerId == null) {
			Assert.assertNull(dealerOTO);
		}
		else {
			Assert.assertNotNull(dealerOTO);
			Assert.assertEquals(dealerOTO.getId(), dealerId);
		}

		BCiKeyValueOTO<BCcDataId, String> customerOTO = newContactForModificationOTO.getCustomer();
		if (customerId == null) {
			Assert.assertNull(customerOTO);
		}
		else {
			Assert.assertNotNull(customerOTO);
			Assert.assertEquals(customerOTO.getId(), customerId);
		}

		Assert.assertEquals(newContactForModificationOTO.getContactType(), contactEO.getContactType());
		Assert.assertEquals(newContactForModificationOTO.getContactState(), BCnContactState.PLANNED);
	}

	/**
	 * Tests {@link BCiContactFacade#findContactDealers(String)
	 */
	@Test
	public void testFindContractDealers() {

		List<BCiKeyValueOTO<BCcDataId, String>> customerList = contactFacade.findContactDealers(null);
		Assert.assertNotNull(customerList);
	}

	/**
	 * Tests {@link BCiContactFacade#findContactCustomers(String)
	 */
	@Test
	public void testFindContractCustomers() {

		List<BCiCustomerKeyValueOTO> customerList = contactFacade.findContactCustomers(null);
		Assert.assertNotNull(customerList);
	}

	/**
	 * Tests {@link BCiContactFacade#createContact(BCiNewContactITO)}
	 *
	 */
	@Test
	public void testCreateContact() {

		final BCcDataId dealerId = contactFacadeTestParameter.getContactTestParameter().getDealerId();
		final BCcDataId customerId = contactFacadeTestParameter.getContactTestParameter().getCustomerId();

		if ((dealerId == null) && (customerId == null)) {
			return;
		}

		final Date contactStartDate = BCsDateTimeUtils.createCurrentDate();
		final Date contactEndDate = BCsDateTimeUtils.createCurrentDate();

		BCiMethodCallResult<BCcDataId> createContactResult = BCsAssert.assertMethodCall(
				() -> {

					List<BCiKeyValueOTO<BCcDataId, String>> contactCategoryList = contactFacade.getContactCategoryList(
							dealerId != null ? BCnContactTargetType.DEALER
									: BCnContactTargetType.CUSTOMER);
					if (contactCategoryList.isEmpty()) {
						throw new IllegalStateException("The contact can't be created because of missing contact category!");
					}
					BCiKeyValueOTO<BCcDataId, String> contactCategoryOTO = contactCategoryList.get(0);
					BCcDataId contactCategoryId = contactCategoryOTO.getId();

					BCiSessionUser sessionUser = getSessionUser();

					BCigdNewContactITO newContactITO = new BCcgdNewContactITO();
					newContactITO.setDealerId(dealerId);
					newContactITO.setCustomerId(customerId);
					newContactITO.setContactState(BCnContactState.CLOSED);
					newContactITO.setContactType(BCnContactType.PERSONALLY);
					newContactITO.setContactCategoryId(contactCategoryId);
					newContactITO.setContactStartDate(contactStartDate);
					newContactITO.setContactEndDate(contactEndDate);
					newContactITO.setResponsibleUserId(sessionUser.getUserId());

					BCcDataId contactId = contactFacade.createContact(newContactITO);

					return contactId;
				},
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (createContactResult.isTestSkipped()) {
			return;
		}

		BCcDataId contactId = createContactResult.getResult();

		BCiContactDetailOTO contactDetailOTO = contactFacade.getContactDetail(contactId, false);
		Assert.assertNotNull(contactDetailOTO);

		Assert.assertEquals(contactDetailOTO.getContactState(), BCnContactState.CLOSED);
		Assert.assertEquals(contactDetailOTO.getContactType(), BCnContactType.PERSONALLY);
		Assert.assertEquals(contactDetailOTO.getContactStartDate(), contactStartDate);
		Assert.assertEquals(contactDetailOTO.getContactEndDate(), contactEndDate);
	}

	/**
	 * Tests
	 * {@link BCiContactFacade#modifyContact(BCiChangedContactITO)}
	 *
	 */
	@Test
	public void testModifyContact() {

		if (contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedViewDetailException() != null) {
			return;
		}

		final BCcDataId contactId = contactFacadeTestParameter.getContactTestParameter().getContactId();
		if (contactId == null) {
			return;
		}

		final BCigdNewContactPersonITO newContactPersonITO = new BCcgdNewContactPersonITO();
		newContactPersonITO.setContactId(contactId);
		newContactPersonITO.setSalutationId(null);
		newContactPersonITO.setFirstName("Petr");
		newContactPersonITO.setLastName("Novák");
		newContactPersonITO.setEmail("petr.novak@test.com");
		newContactPersonITO.setPhone("123 456 789");

		BCiMethodCallResult<BCcDataId> createContactPersonResult = BCsAssert.assertMethodCall(() -> {

			BCcDataId contactPersonId = contactFacade.createContactPerson(newContactPersonITO);
			return contactPersonId;
		}, contactFacadeTestParameter.getContactPersonTestParameter().getExpectedExceptions().getExpectedCreationException());

		BCiContactDetailOTO contactDetailOTO = contactFacade.getContactDetail(contactId, false);

		ArrayList<BCiContactParticipantITO> contactParticipantITOList = new ArrayList<>();
		List<BCiContactParticipantOTO> contactParticipantList = contactDetailOTO.getContactParticipantList();
		for (BCiContactParticipantOTO contactParticipantOTO : contactParticipantList) {
			BCigdContactParticipantITO contactParticipantITO = new BCcgdContactParticipantITO();
			contactParticipantITO.setContactPersonId(contactParticipantOTO.getContactPersonId());
			contactParticipantITO.setContactParticipantType(contactParticipantOTO.getContactParticipantType());

			contactParticipantITOList.add(contactParticipantITO);
		}

		if (!createContactPersonResult.isTestSkipped()) {
			BCigdContactParticipantITO contactParticipantITO = new BCcgdContactParticipantITO();
			contactParticipantITO.setContactPersonId(createContactPersonResult.getResult());
			contactParticipantITO.setContactParticipantType(BCnContactParticipantType.CONTACT_PERSON);

			contactParticipantITOList.add(contactParticipantITO);
		}

		BCigdContactProtocolItemITO contactProtocolItemITO = new BCcgdContactProtocolItemITO();
		contactProtocolItemITO.setContactProtocolId(null);
		contactProtocolItemITO.setKeyword("test");
		contactProtocolItemITO.setDescription("test");
		contactProtocolItemITO.setDecision("we need this");
		contactProtocolItemITO.setResponsibility("KAM");
		contactProtocolItemITO.setDeadline("tomorrow");

		ArrayList<BCiContactProtocolItemITO> contactProtocolItemList = new ArrayList<>();
		contactProtocolItemList.add(contactProtocolItemITO);

		ArrayList<BCiDataDocumentItemITO> contactDocumentItemList = new ArrayList<>();

		BCigdDataDocumentItemITO contactDocumentItemITO = new BCcgdDataDocumentItemITO();
		contactDocumentItemITO.setDataDocumentId(null);
		contactDocumentItemITO.setKeyword("test");
		contactDocumentItemITO.setDescription("test");
		contactDocumentItemITO.setDocumentId(null);
		contactDocumentItemList.add(contactDocumentItemITO);

		final BCigdChangedContactITO changedContactITO = new BCcgdChangedContactITO();
		changedContactITO.setContactId(contactDetailOTO.getContactId());
		changedContactITO.setContactType(contactDetailOTO.getContactType());
		changedContactITO.setContactState(contactDetailOTO.getContactState());
		changedContactITO.setContactCategoryId(contactDetailOTO.getContactCategory().getId());
		changedContactITO.setContactStartDate(contactDetailOTO.getContactStartDate());
		changedContactITO.setContactEndDate(contactDetailOTO.getContactEndDate());
		changedContactITO.setResponsibleUserId(contactDetailOTO.getResponsibleUser().getId());
		changedContactITO.setIsConfidential(contactDetailOTO.getIsConfidential());
		changedContactITO.setContactParticipantList(contactParticipantITOList);
		changedContactITO.setContactProtocolList(contactProtocolItemList);
		changedContactITO.setContactDocumentList(contactDocumentItemList);
		changedContactITO.setChangeTimestamp(contactDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiContactModificationResultOTO> modifyContactResult = BCsAssert.assertMethodCall(
				() -> contactFacade.modifyContact(changedContactITO),
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedModificationException());

		if (modifyContactResult.isTestSkipped()) {
			return;
		}

		final BCiContactModificationResultOTO contactModificationResultOTO = modifyContactResult.getResult();

		BCiContactDetailOTO changedContactDetailOTO = contactFacade.getContactDetail(contactId, false);

		List<BCiContactParticipantOTO> changedContactParticipantList = changedContactDetailOTO.getContactParticipantList();
		Assert.assertEquals(changedContactParticipantList.size(), contactParticipantITOList.size());

		for (BCiContactParticipantOTO contactParticipantOTO : changedContactParticipantList) {
			Assert.assertTrue(contactParticipantOTO.isParticipating());
		}

		List<BCiContactProtocolItemOTO> changedContactProtocolList = changedContactDetailOTO.getContactProtocolList();
		Assert.assertEquals(changedContactProtocolList.size(), contactProtocolItemList.size());

		List<BCiDataDocumentItemOTO> changedContactDocumentList = changedContactDetailOTO.getContactDocumentList();
		Assert.assertEquals(changedContactDocumentList.size(), contactDocumentItemList.size());

		Class<?> expectedCopyContactDataException = AccessDeniedException.class;

		if (BCnPermissionLevel.ENABLED.equals(contactModificationResultOTO.getCopyAndLinkContactDataWithOtherMandantPermissionLevel())) {
			expectedCopyContactDataException = null;
		}

		BCsAssert.assertMethodCall(
				() -> {
					BCiContactDataCopyingAndLinkingResultOTO contactDataCopyingAndLinkingResultOTO = contactFacade.copyAndLinkContactDataWithOtherMandant(
							contactId,
							contactModificationResultOTO.getNewContactParticipantIdList(),
							contactModificationResultOTO.getNewContactProtocolIdList(),
							contactModificationResultOTO.getNewContactDocumentIdList());
					return contactDataCopyingAndLinkingResultOTO;
				},
				expectedCopyContactDataException);

	}

	/**
	 * Tests {@link BCiContactFacade#deleteContact(BCcDataId)}
	 *
	 */
	@Test
	public void testDeleteContact() {

		final BCcDataId contactId = contactFacadeTestParameter.getContactTestParameter().getContactId();
		if (contactId == null) {
			return;
		}

		BCiMethodCallResult<Void> deleteContactResult = BCsAssert.assertMethodCall(
				() -> contactFacade.deleteContact(contactId),
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedDeletionException());
		if (deleteContactResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			BCiContactDetailOTO contactDetailOTO = contactFacade.getContactDetail(contactId, false);
			return contactDetailOTO;
		}, BCxDataNotFoundException.class);

	}

	/**
	 * Tests {@link BCiContactFacade#copyAndLinkContactWithOtherMandant(BCcDataId)}
	 *
	 */
	@Test
	public void testCopyAndLinkContactWithOtherMandant() {

		final BCcDataId contactId = contactFacadeTestParameter.getContactTestParameter().getContactId();
		if (contactId == null) {
			return;
		}

		BCiMethodCallResult<BCiContactCopyingAndLinkingResultOTO> linkContactWithOtherMandantResult = BCsAssert.assertMethodCall(
				() -> contactFacade.copyAndLinkContactWithOtherMandant(contactId),
				contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedContactOtherMandantLinkingException());

		if (linkContactWithOtherMandantResult.isTestSkipped()) {
			return;
		}

		BCiContactCopyingAndLinkingResultOTO contactCopyingAndLinkingResultOTO = linkContactWithOtherMandantResult.getResult();

		BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> otherMandantContactLinksOTO = contactCopyingAndLinkingResultOTO.getOtherMandantContactLinks();
		Assert.assertNotNull(otherMandantContactLinksOTO);

		Assert.assertFalse(otherMandantContactLinksOTO.getOtherMandantDataLinkList().isEmpty());
	}

	/**
	 * Tests {@link BCiContactFacade#getContactCategoryList(BCnContactTargetType)}
	 */
	@Test
	public void testGetContactCategoryList() {
		List<BCiKeyValueOTO<BCcDataId, String>> contactCategoryList = contactFacade.getContactCategoryList(
				contactFacadeTestParameter.getContactTestParameter().getDealerId() != null ? BCnContactTargetType.DEALER
						: BCnContactTargetType.CUSTOMER);
		Assert.assertNotNull(contactCategoryList);
	}

	/**
	 * Tests contact report generation
	 *
	 */
	@Test(enabled = true)
	public void testGetContactReport() {

		final BCcDataId contactId = this.contactFacadeTestParameter.getContactTestParameter().getContactId();
		if (contactId == null) {
			return;
		}

		BCsAssert.assertMethodCall(() -> assertDataGenerationMethodCall(() -> {

			BCcDataId reportDataId = contactFacade.getContactReport(contactId);
			return reportDataId;
		}), this.contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedReportGenerationException());
	}

	/**
	 * Tests contact report generation
	 *
	 */
	@Test(enabled = false)
	public void testGetContactReportAsyncProcess() {

		final BCcDataId contactId = this.contactFacadeTestParameter.getContactTestParameter().getContactId();
		if (contactId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(() -> {
					String pId = contactFacade.getContactReportAsyncProcess(contactId);
					return pId;
				}, ASYNC_PROCESS_TIMEOUT_MILLIS),
				this.contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedReportGenerationException());

	}

	/**
	 * Tests contact report generation
	 *
	 */
	@Test(enabled = true)
	public void testFindContactReportUsers() {

		final String contactReportUsersSearchPattern = contactFacadeTestParameter.getContactTestParameter().getContactReportUsersSearchPattern();
		Integer expectedContactReportUsersCount = contactFacadeTestParameter.getContactTestParameter().getExpectedContactReportUsersCount();
		if (contactReportUsersSearchPattern == null || expectedContactReportUsersCount == null) {
			return;
		}

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiKeyValueOTO<BCcDataId, String>> reportUsers = contactFacade.findContactReportUsers(contactReportUsersSearchPattern);
					return reportUsers;
				},
				(Class<?>) null);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> result = methodCallResult.getResult();
		Assert.assertNotNull(result);
		Assert.assertEquals(result.size(), expectedContactReportUsersCount.intValue());
	}

	/**
	 * Tests contact report generation
	 *
	 */
	@Test(enabled = true)
	public void testGetCustomerContactListReport() {

		Date today = new Date();
		List<BCnContactType> contactTypeList = new ArrayList<>(2);
		contactTypeList.add(BCnContactType.PERSONALLY);
		contactTypeList.add(BCnContactType.PERSONALLY_BY_DEALER);

		final BCigdCustomerContactReportFilterITO contactReportFilterITO = new BCcgdCustomerContactReportFilterITO();
		contactReportFilterITO.setContactTypes(contactTypeList);
		contactReportFilterITO.setCustomerClassificationId(null);
		contactReportFilterITO.setDateFrom(new Date(today.getTime() - BCsDateTimeUtils.MILLISECONDS_PER_DAY * 30L));
		contactReportFilterITO.setDateTo(today);
		contactReportFilterITO.setIsDirectCustomerCare(null);
		contactReportFilterITO.setResponsibleUserId(null);

		BCsAssert.assertMethodCall(() -> assertDataGenerationMethodCall(() -> {

			BCcDataId reportDataId = contactFacade.getCustomerContactListReport(contactReportFilterITO);
			return reportDataId;
		}), this.contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedKamReportGenerationException());
	}

	/**
	 * Tests contact report generation
	 *
	 */
	@Test(enabled = false)
	public void testGetCustomerContactListReportAsyncProcess() {

		Date today = new Date();
		List<BCnContactType> contactTypeList = new ArrayList<>(2);
		contactTypeList.add(BCnContactType.PERSONALLY);
		contactTypeList.add(BCnContactType.PERSONALLY_BY_DEALER);

		final BCigdCustomerContactReportFilterITO contactReportFilterITO = new BCcgdCustomerContactReportFilterITO();
		contactReportFilterITO.setContactTypes(contactTypeList);
		contactReportFilterITO.setCustomerClassificationId(null);
		contactReportFilterITO.setDateFrom(new Date(today.getTime() - BCsDateTimeUtils.MILLISECONDS_PER_DAY * 30));
		contactReportFilterITO.setDateTo(today);
		contactReportFilterITO.setIsDirectCustomerCare(null);
		contactReportFilterITO.setResponsibleUserId(null);

		BCsAssert.assertMethodCall(() -> assertDataGenerationAsyncProcessMethodCall(() -> {

			String pId = contactFacade.getCustomerContactListReportAsyncProcess(contactReportFilterITO);
			return pId;
		}, ASYNC_PROCESS_TIMEOUT_MILLIS), this.contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedKamReportGenerationException());

	}

	/**
	 * Tests contact report generation
	 *
	 */
	@Test(enabled = true)
	public void testGetContactFrequencyReport() {

		List<BCnContactType> contactTypeList = new ArrayList<>(2);
		contactTypeList.add(BCnContactType.PERSONALLY);
		contactTypeList.add(BCnContactType.PERSONALLY_BY_DEALER);

		final BCigdContactFrequencyReportFilterITO contactReportFilterITO = new BCcgdContactFrequencyReportFilterITO();
		contactReportFilterITO.setContactTargetType(null);
		contactReportFilterITO.setContactTypes(contactTypeList);
		contactReportFilterITO.setCustomerClassificationId(null);
		contactReportFilterITO.setIsDirectCustomerCare(null);
		contactReportFilterITO.setResponsibleUserId(null);
		contactReportFilterITO.setYear(2014);

		BCsAssert.assertMethodCall(() -> assertDataGenerationMethodCall(() -> {

			BCcDataId reportDataId = contactFacade.getContactFrequencyReport(contactReportFilterITO);
			return reportDataId;
		}), this.contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedKamReportGenerationException());
	}

	/**
	 * Tests contact report generation
	 *
	 */
	@Test(enabled = false)
	public void testGetContactFrequencyReportAsyncProcess() {

		List<BCnContactType> contactTypeList = new ArrayList<>(2);
		contactTypeList.add(BCnContactType.PERSONALLY);
		contactTypeList.add(BCnContactType.PERSONALLY_BY_DEALER);

		final BCigdContactFrequencyReportFilterITO contactReportFilterITO = new BCcgdContactFrequencyReportFilterITO();
		contactReportFilterITO.setContactTargetType(null);
		contactReportFilterITO.setContactTypes(contactTypeList);
		contactReportFilterITO.setCustomerClassificationId(null);
		contactReportFilterITO.setIsDirectCustomerCare(null);
		contactReportFilterITO.setResponsibleUserId(null);
		contactReportFilterITO.setYear(2014);

		BCsAssert.assertMethodCall(() -> assertDataGenerationAsyncProcessMethodCall(() -> {

			String pId = contactFacade.getContactFrequencyReportAsyncProcess(contactReportFilterITO);
			return pId;
		}, ASYNC_PROCESS_TIMEOUT_MILLIS), this.contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedKamReportGenerationException());

	}

	/**
	 * Tests contact report generation
	 *
	 */
	@Test(enabled = true)
	public void testGetContactFrequencyPerCustomerReport() {

		List<BCnContactType> contactTypeList = new ArrayList<>(2);
		contactTypeList.add(BCnContactType.PERSONALLY);
		contactTypeList.add(BCnContactType.PERSONALLY_BY_DEALER);

		final BCigdContactFrequencyPerCustomerReportFilterITO contactReportFilterITO = new BCcgdContactFrequencyPerCustomerReportFilterITO();
		contactReportFilterITO.setCarBonusApplicationCount(null);
		contactReportFilterITO.setCarBonusApplicationCountComparisonOperator(null);
		contactReportFilterITO.setContactTypes(contactTypeList);
		contactReportFilterITO.setCustomerClassificationId(null);
		contactReportFilterITO.setIsDirectCustomerCare(null);
		contactReportFilterITO.setResponsibleUserId(null);
		contactReportFilterITO.setVehicleCount(null);
		contactReportFilterITO.setVehicleCountComparisonOperator(null);
		contactReportFilterITO.setYear(2014);

		BCsAssert.assertMethodCall(() -> assertDataGenerationMethodCall(() -> {

			BCcDataId reportDataId = contactFacade.getContactFrequencyPerCustomerReport(contactReportFilterITO);
			return reportDataId;
		}), this.contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedKamReportGenerationException());
	}

	/**
	 * Tests contact report generation
	 *
	 */
	@Test(enabled = false)
	public void testGetContactFrequencyPerCustomerReportAsyncProcess() {

		List<BCnContactType> contactTypeList = new ArrayList<>(2);
		contactTypeList.add(BCnContactType.PERSONALLY);
		contactTypeList.add(BCnContactType.PERSONALLY_BY_DEALER);

		final BCigdContactFrequencyPerCustomerReportFilterITO contactReportFilterITO = new BCcgdContactFrequencyPerCustomerReportFilterITO();
		contactReportFilterITO.setCarBonusApplicationCount(null);
		contactReportFilterITO.setCarBonusApplicationCountComparisonOperator(null);
		contactReportFilterITO.setContactTypes(contactTypeList);
		contactReportFilterITO.setCustomerClassificationId(null);
		contactReportFilterITO.setIsDirectCustomerCare(null);
		contactReportFilterITO.setResponsibleUserId(null);
		contactReportFilterITO.setVehicleCount(null);
		contactReportFilterITO.setVehicleCountComparisonOperator(null);
		contactReportFilterITO.setYear(2014);

		BCsAssert.assertMethodCall(() -> assertDataGenerationAsyncProcessMethodCall(() -> {

			String pId = contactFacade.getContactFrequencyPerCustomerReportAsyncProcess(contactReportFilterITO);
			return pId;
		}, ASYNC_PROCESS_TIMEOUT_MILLIS), this.contactFacadeTestParameter.getContactTestParameter().getExpectedExceptions().getExpectedKamReportGenerationException());

	}

	/**
	 * Tests {@link BCiContactFacade#getContactPersonDetail(BCcDataId)}
	 *
	 */
	@Test
	public void testGetContactPersonDetail() {

		final BCcDataId contactPersonId = contactFacadeTestParameter.getContactPersonTestParameter().getContactPersonId();
		if (contactPersonId == null) {
			return;
		}

		BCiMethodCallResult<BCiContactPersonDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiContactPersonDetailOTO contactPersonDetailOTO = contactFacade.getContactPersonDetail(contactPersonId);
					return contactPersonDetailOTO;
				},
				contactFacadeTestParameter.getContactPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiContactPersonDetailOTO contactPersonDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(contactPersonDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiContactFacade#createContactPerson(com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactPersonITO)}
	 *
	 */
	@Test
	public void testCreateContactPerson() {

		BCcDataId contactId = contactFacadeTestParameter.getContactTestParameter().getContactId();
		if (contactId == null) {
			return;
		}

		final BCigdNewContactPersonITO newContactPersonITO = new BCcgdNewContactPersonITO();
		newContactPersonITO.setContactId(contactId);
		newContactPersonITO.setSalutationId(null);
		newContactPersonITO.setFirstName("Petr");
		newContactPersonITO.setLastName("Novák");
		newContactPersonITO.setEmail("petr.novak@test.com");
		newContactPersonITO.setPhone("123 456 789");

		BCiMethodCallResult<BCcDataId> createContactPersonResult = BCsAssert.assertMethodCall(() -> {

			BCcDataId contactPersonId = contactFacade.createContactPerson(newContactPersonITO);
			return contactPersonId;
		}, contactFacadeTestParameter.getContactPersonTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (createContactPersonResult.isTestSkipped()) {
			return;
		}

		final BCcDataId contactPersonId = createContactPersonResult.getResult();

		BCiMethodCallResult<BCiContactPersonDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {

					BCiContactPersonDetailOTO contactPersonDetailOTO = contactFacade.getContactPersonDetail(contactPersonId);
					return contactPersonDetailOTO;
				},
				this.contactFacadeTestParameter.getContactPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiContactPersonDetailOTO contactPersonDetailOTO = methodCallResult.getResult();

		Assert.assertNotNull(contactPersonDetailOTO);
		Assert.assertNotNull(contactPersonDetailOTO.getContactPersonId());
		Assert.assertNull(contactPersonDetailOTO.getSalutation());
		Assert.assertEquals(contactPersonDetailOTO.getFirstName(), newContactPersonITO.getFirstName());
		Assert.assertEquals(contactPersonDetailOTO.getLastName(), newContactPersonITO.getLastName());
		Assert.assertEquals(contactPersonDetailOTO.getEmail(), newContactPersonITO.getEmail());
		Assert.assertEquals(contactPersonDetailOTO.getPhone(), newContactPersonITO.getPhone());
	}

	/**
	 * Tests {@link BCiContactFacade#modifyContactPerson(BCiChangedContactPersonITO)}
	 *
	 */
	@Test
	public void testModifyContactPerson() {

		BCcDataId contactPersonId = contactFacadeTestParameter.getContactPersonTestParameter().getContactPersonId();
		if (contactPersonId == null
				|| contactFacadeTestParameter.getContactPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException() != null) {
			return;
		}

		BCiContactPersonDetailOTO contactPersonDetail = contactFacade.getContactPersonDetail(contactPersonId);
		Assert.assertNotNull(contactPersonDetail);

		final String testEmail = "test@test.com";
		final String testPhone = "123 456 789";

		BCiKeyValueOTO<BCcDataId, String> salutation = contactPersonDetail.getSalutation();

		final BCigdChangedContactPersonITO changedContactPersonITO = new BCcgdChangedContactPersonITO();
		changedContactPersonITO.setContactPersonId(contactPersonDetail.getContactPersonId());
		changedContactPersonITO.setSalutationId(salutation == null ? null : salutation.getId());
		changedContactPersonITO.setFirstName(contactPersonDetail.getFirstName());
		changedContactPersonITO.setLastName(contactPersonDetail.getLastName());
		changedContactPersonITO.setEmail(testEmail);
		changedContactPersonITO.setPhone(testPhone);
		changedContactPersonITO.setChangeTimestamp(contactPersonDetail.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyContactPersonResult = BCsAssert.assertMethodCall(
				() -> contactFacade.modifyContactPerson(changedContactPersonITO),
				contactFacadeTestParameter.getContactPersonTestParameter().getExpectedExceptions().getExpectedModificationException());

		if (modifyContactPersonResult.isTestSkipped()) {
			return;
		}

		BCiContactPersonDetailOTO contactPersonModifiedDetail = contactFacade.getContactPersonDetail(contactFacadeTestParameter.getContactPersonTestParameter().getContactPersonId());
		Assert.assertNotNull(contactPersonModifiedDetail);
		Assert.assertEquals(contactPersonModifiedDetail.getEmail(), testEmail);
		Assert.assertEquals(contactPersonModifiedDetail.getPhone(), testPhone);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return contactFacadeTestParameter;
	}

}
