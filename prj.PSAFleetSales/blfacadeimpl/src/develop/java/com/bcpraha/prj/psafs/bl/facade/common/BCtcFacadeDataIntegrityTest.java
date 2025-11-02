package com.bcpraha.prj.psafs.bl.facade.common;

import java.lang.reflect.Method;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCcUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.news.BCiNewsItemOTO;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiAdminFacade;
import com.bcpraha.prj.psafs.bl.facade.contact.BCiContactFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerFacade;
import com.bcpraha.prj.psafs.bl.facade.news.BCiNewsFacade;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerContractDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsDetailOTO;

/**
 * <p>
 * Title: {@link BCtcFacadeDataIntegrityTest}
 * </p>
 * <p>
 * Description: Abstract facade data integrity test class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 28. 1. 2014 12:14:08
 */
@ContextConfiguration(locations = {
		"classpath*:application-facade-test-config.xml"
})
public class BCtcFacadeDataIntegrityTest extends AbstractTestNGSpringContextTests {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiCustomerFacade customerFacade;

	@Autowired
	private BCiDealerFacade dealerFacade;

	@Autowired
	private BCiDocumentFacade documentFacade;

	@Autowired
	private BCiCustomerContractFacade customerContractFacade;

	@Autowired
	private BCiNewsFacade newsFacade;

	@Autowired
	private BCiContactFacade contactFacade;

	@Autowired
	private BCiAdminFacade adminFacade;

	// @Autowired
	// private BCiDaoManager daoManager;

	// @Autowired
	// private BCiCustomerDAO customerDAO;

	@AutowiredLogger
	private Logger logger;

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> provideData() {

		List<Object[]> data = new LinkedList<>();

		data.add(new Object[] {
				new BCcUserTestParameter("bc", "bcp", BCnUserRole.SUPERVISOR, BCnMandant.PEUGEOT)
		});

		return data.iterator();
	}

	private final BCiUserTestParameter userTestParameter;
	private static final int RECORD_COUNT = 100;

	private double start;

	/**
	 * Constructs {@link BCtcFacadeDataIntegrityTest}
	 *
	 * @param aUserTestParameter ...
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcFacadeDataIntegrityTest(BCiUserTestParameter aUserTestParameter) {
		this.userTestParameter = aUserTestParameter;
	}

	/**
	 * @param aMethod ...
	 */
	@BeforeMethod
	public void login(Method aMethod) {

		start = System.currentTimeMillis();

		if (userTestParameter != null) {
			BCcDataId locUserId = sessionFacade.authenticateUser(userTestParameter.getLoginName(), userTestParameter.getPassword());
			sessionFacade.login(
					locUserId,
					userTestParameter.getUserRole(),
					userTestParameter.getMandant(),
					userTestParameter.getLocale(),
					userTestParameter.getTimeZone(),
					true);
		}
	}

	// @Test
	// public void tmp() {
	//
	// BCiSystemDAO systemDAO = daoManager.getSystemDAO();
	// BCcUserEO origEO = systemDAO.findUser("delete", false);
	// BCcUserEO newEO = systemDAO.findUser("wolf", false);
	// daoManager.getSystemDAO().mergeUsers(origEO.getUserId(), newEO.getUserId());
	// }

	// @Test(enabled = true)
	// public void tmp() {
	//
	// BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
	// filter.setStartIndex(0);
	// filter.setRecordCount(RECORD_COUNT);
	//
	// BCiCustomerBrowseViewOTO customerBrowseViewOTO = customerFacade.getCustomerBrowseView(filter);
	// List<BCiCustomerItemOTO> data = customerBrowseViewOTO.getCustomerBrowseData().getData();
	//
	// while (data != null && data.size() > 0) {
	//
	// for (BCiCustomerItemOTO customerItemOTO : data) {
	//
	// BCcDataId customerId = customerItemOTO.getCustomerId();
	// BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
	//
	// String street = customerEO.getStreet();
	// String streetNumber = customerEO.getStreetNumber();
	//
	// if (StringUtils.isEmpty(streetNumber) && StringUtils.isNotEmpty(street)) {
	// logger.warn("CustomerId: [" + customerId + "], street: [" + street + "], number: [" +
	// streetNumber + "]");
	// }
	//
	// Collection<BCcCustomerPersonEO> customerPersonCollection =
	// customerEO.getCustomerPersonCollection();
	// for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
	//
	// street = customerPersonEO.getStreet();
	// streetNumber = customerPersonEO.getStreetNumber();
	//
	// if (StringUtils.isEmpty(streetNumber) && StringUtils.isNotEmpty(street)) {
	// logger.warn("CustomerPersonId: [" + customerPersonEO.getCustomerPersonId() + "], street: [" +
	// street + "], number: [" + streetNumber + "]");
	// }
	// }
	// }
	//
	// double current = System.currentTimeMillis() - start;
	// start = System.currentTimeMillis();
	// System.out.println("[Contact] Page: " + (filter.getStartIndex() / RECORD_COUNT) + "  (" +
	// (((double) current) / 1000.0)
	// + " sec)");
	// filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
	// customerBrowseViewOTO = customerFacade.getCustomerBrowseView(filter);
	// data = customerBrowseViewOTO.getCustomerBrowseData().getData();
	// }
	// }

	/**
	 *
	 */
	@Test(enabled = false)
	public void testContactFacadeIntegrity() {

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();

		filter.setStartIndex(0);
		filter.setRecordCount(RECORD_COUNT);

		BCiContactBrowseViewOTO contactBrowseViewOTO = contactFacade.getContactBrowseView(null, null, null, filter);
		List<BCiContactItemOTO> data = contactBrowseViewOTO.getData();

		while (data != null && data.size() > 0) {

			for (BCiContactItemOTO contactItemOTO : data) {

				BCcDataId contactId = null;

				try {

					contactId = contactItemOTO.getContactId();
					// contactFacade.getContactReport(contactId);

					BCiContactDetailOTO contactDetailOTO = contactFacade.getContactDetail(contactId, true);

					for (BCiDataDocumentItemOTO dataDocumentItemOTO : contactDetailOTO.getContactDocumentList()) {
						BCcDataId dataDocumentId = dataDocumentItemOTO.getDataDocumentId();
						documentFacade.getDocument(dataDocumentId);
					}

					BCcDataId customerId = contactDetailOTO.getCustomerId();
					if (customerId != null) {
						customerFacade.getCustomerDetail(customerId);
						// testCustomerDataIntegrity(customerId);
					}

					BCcDataId dealerId = contactDetailOTO.getDealerId();
					if (dealerId != null) {
						dealerFacade.getDealerDetail(dealerId);
						// testDealerDataIntegrity(dealerId);
					}

					for (BCiContactParticipantOTO contactParticipantOTO : contactDetailOTO.getContactParticipantList()) {
						BCcDataId contactPersonId = contactParticipantOTO.getContactPersonId();
						if (customerId != null) {
							customerFacade.getCustomerPersonDetail(contactPersonId);
						}
						else if (dealerId != null) {
							dealerFacade.getDealerPersonDetail(contactPersonId);
						}
						else {
							Assert.fail("Either customerId or dealerId has to be present for a contact! [" + contactId.toString() + "]");
						}
					}
				}
				catch (Exception e) {
					logger.error("\ncontactId: [" + contactId + "], \ne: " + e.toString());
				}
			}

			double current = System.currentTimeMillis() - start;
			start = System.currentTimeMillis();
			System.out.println("[Contact] Page: " + (filter.getStartIndex() / RECORD_COUNT) + " / "
					+ (double) contactBrowseViewOTO.getTotalCount() / (double) RECORD_COUNT + "  ("
					+ (current / 1000.0) + " sec)");
			filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
			contactBrowseViewOTO = contactFacade.getContactBrowseView(null, null, null, filter);
			data = contactBrowseViewOTO.getData();
		}

		// BCcDataId responsibleUserId = contactDetailOTO.getResponsibleUser().getId();
		// contactFacade.getUserContactOverview(responsibleUserId);
	}

	/**
	 *
	 */
	@Test(enabled = false)
	public void testCustomerFacadeDataIntegrity() {

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		filter.setStartIndex(0);
		filter.setRecordCount(RECORD_COUNT);

		BCiCustomerBrowseViewOTO customerBrowseViewOTO = customerFacade.getCustomerBrowseView(filter);
		List<BCiCustomerItemOTO> data = customerBrowseViewOTO.getData();

		while (data != null && data.size() > 0) {

			for (BCiCustomerItemOTO customerItemOTO : data) {
				BCcDataId customerId = customerItemOTO.getCustomerId();

				// try {
				testCustomerDataIntegrity(customerId);
				// }
				// catch (Exception e) {
				// logger.error("\ncustomerId: [" + customerId + "], \ne: " + e.toString());
				// }
			}

			double current = System.currentTimeMillis() - start;
			start = System.currentTimeMillis();
			System.out.println(("[Customer] Page: " + filter.getStartIndex() / RECORD_COUNT) + " / "
					+ (double) customerBrowseViewOTO.getTotalCount() / (double) RECORD_COUNT + "  ("
					+ (current / 1000.0) + " sec)");
			filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
			customerBrowseViewOTO = customerFacade.getCustomerBrowseView(filter);
			data = customerBrowseViewOTO.getData();
		}
	}

	/**
	 *
	 */
	@Test(enabled = false)
	public void testCustomerContractFacadeDataIntegity() {

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		filter.setStartIndex(0);
		filter.setRecordCount(RECORD_COUNT);

		BCiCustomerContractBrowseViewOTO customerContractBrowseViewOTO = customerContractFacade.getCustomerContractBrowseView(filter);
		List<BCiCustomerContractItemOTO> data = customerContractBrowseViewOTO.getData();

		while (data != null && data.size() > 0) {

			for (BCiCustomerContractItemOTO customerContractItemOTO : data) {

				BCcDataId customerContractId = customerContractItemOTO.getCustomerContractId();

				try {
					BCiCustomerContractDetailOTO customerContractDetail = customerContractFacade.getCustomerContractDetail(customerContractId);

					BCcDataId customerId = customerContractDetail.getCustomerId();
					customerContractFacade.getCustomerContractData(customerId, customerContractId);
					// customerFacade.getCustomerDetail(customerId);

					// testCustomerDataIntegrity(customerId);

					// BCcDataId dealerId = customerContractDetail.getDealerId();
					// dealerFacade.getDealerDetail(dealerId);
					// testDealerDataIntegrity(dealerId);
				}
				catch (Exception e) {
					logger.error("\ncustomerContractId: [" + customerContractId + "], \ne: " + e.toString());
				}
			}

			double current = System.currentTimeMillis() - start;
			start = System.currentTimeMillis();
			System.out.println("[Customer contract] Page: " + (filter.getStartIndex() / RECORD_COUNT) + " / "
					+ (double) customerContractBrowseViewOTO.getTotalCount() / (double) RECORD_COUNT + "  ("
					+ (current / 1000.0) + " sec)");
			filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
			customerContractBrowseViewOTO = customerContractFacade.getCustomerContractBrowseView(filter);
			data = customerContractBrowseViewOTO.getData();
		}
		// customerContractFacade.getUserCustomerContractOverview(null, true);
	}

	/**
	 *
	 */
	@Test(enabled = false)
	public void testDealerFacadeDataIntegrity() {

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		filter.setStartIndex(0);
		filter.setRecordCount(RECORD_COUNT);

		BCiDealerBrowseViewOTO dealerBrowseViewOTO = dealerFacade.getDealerBrowseView(filter);
		List<BCiDealerItemOTO> data = dealerBrowseViewOTO.getData();

		while (data != null && data.size() > 0) {

			for (BCiDealerItemOTO dealerItemOTO : data) {

				BCcDataId dealerId = dealerItemOTO.getDealerId();

				try {
					testDealerDataIntegrity(dealerId);
				}
				catch (Exception e) {
					logger.error("\ndealerId: [" + dealerId + "], \ne: " + e.toString());
				}
			}

			double current = System.currentTimeMillis() - start;
			start = System.currentTimeMillis();
			System.out.println(("[Dealer] Page: " + filter.getStartIndex() / RECORD_COUNT) + " / "
					+ (double) dealerBrowseViewOTO.getTotalCount() / (double) RECORD_COUNT + "  ("
					+ (current / 1000.0) + " sec)");
			filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
			dealerBrowseViewOTO = dealerFacade.getDealerBrowseView(filter);
			data = dealerBrowseViewOTO.getData();
		}
	}

	/**
	 *
	 */
	@Test(enabled = false)
	public void testNewsFacadeDataIntegrity() {

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		filter.setStartIndex(0);
		filter.setRecordCount(RECORD_COUNT);

		BCiNewsBrowseViewOTO newsBrowseViewOTO = newsFacade.getNewsBrowseView(filter);
		List<BCiNewsItemOTO> data = newsBrowseViewOTO.getData();

		while (data != null && data.size() > 0) {

			for (BCiNewsItemOTO newsItemOTO : data) {

				BCcDataId newsId = newsItemOTO.getNewsId();

				try {
					BCiNewsDetailOTO newsDetail = newsFacade.getNewsDetail(newsId);
					newsDetail.getDocument();

					if (newsItemOTO.getIsDocumentAttached()) {
						newsFacade.getNewsDocumentId(newsId);
					}

				}
				catch (Exception e) {
					logger.error("\nnewsId: [" + newsId + "], \ne: " + e.toString());
				}
			}

			double current = System.currentTimeMillis() - start;
			start = System.currentTimeMillis();
			System.out.println(("[News] Page: " + filter.getStartIndex() / RECORD_COUNT) + " / "
					+ (double) newsBrowseViewOTO.getTotalCount() / (double) RECORD_COUNT + "  (" + (current / 1000.0)
					+ " sec)");
			filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
			newsBrowseViewOTO = newsFacade.getNewsBrowseView(filter);
			data = newsBrowseViewOTO.getData();
		}

		// newsFacade.getNewsOverview();
	}

	/**
	 *
	 */
	@Test(enabled = false)
	public void testCustomerOriginGroup() {

		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginGroupList = customerFacade.getCustomerOriginGroupList();
		for (BCiKeyValueOTO<BCcDataId, String> keyValueOTO : customerOriginGroupList) {
			BCcDataId id = keyValueOTO.getId();
			customerFacade.getCustomerOriginList(id);
		}

		// BCnContactTargetType contactTargetType = contactDetailOTO.getContactTargetType();
		// contactFacade.getContactCategoryList(contactTargetType);
	}

	/**
	 *
	 */
	@Test(enabled = false)
	public void testAdminFacadeDataIntegrity() {

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		filter.setStartIndex(0);
		filter.setRecordCount(RECORD_COUNT);

		BCiUserBrowseViewOTO userBrowseViewOTO = adminFacade.getUserBrowseView(filter);
		List<BCiUserItemOTO> data = userBrowseViewOTO.getData();

		while (data != null && data.size() > 0) {

			for (BCiUserItemOTO userItemOTO : data) {

				BCcDataId userId = userItemOTO.getUserId();

				try {
					adminFacade.getUserDetail(userId);
				}
				catch (Exception e) {
					logger.error("\nuserId: [" + userId + "], \ne: " + e.toString());
				}
			}

			System.out.println("[Admin] Page: " + filter.getStartIndex() / RECORD_COUNT);
			filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
			userBrowseViewOTO = adminFacade.getUserBrowseView(filter);
			data = userBrowseViewOTO.getData();
		}

	}

	private void testDealerDataIntegrity(BCcDataId aDealerId) {

		BCiDealerInfoOTO dealerInfoOTO = dealerFacade.getDealerInfo(aDealerId);

		BCiKeyValueOTO<BCcDataId, String> mainDealer = dealerInfoOTO.getMainDealer();
		if (mainDealer != null) {
			testDealerDataIntegrity(mainDealer.getId());
		}

		BCiDealerDetailOTO dealerDetailOTO = dealerFacade.getDealerDetail(aDealerId);

		mainDealer = dealerDetailOTO.getMainDealer();
		if (mainDealer != null) {
			testDealerDataIntegrity(mainDealer.getId());
		}

		BCiOtherMandantDataLinksOTO<BCiDealerInfoOTO> otherMandantDataLinksOTO = dealerDetailOTO.getOtherMandantDealerLinks();
		Assert.assertNotNull(otherMandantDataLinksOTO);

		List<BCiOtherMandantDataLinkOTO<BCiDealerInfoOTO>> otherMandantDataLinkList = otherMandantDataLinksOTO.getOtherMandantDataLinkList();
		for (BCiOtherMandantDataLinkOTO<BCiDealerInfoOTO> otherMandantDataLinkOTO : otherMandantDataLinkList) {
			testDealerDataIntegrity(otherMandantDataLinkOTO.getLinkedDataId());
		}

//		List<BCiDataDocumentItemOTO> dealerDocumentList = dealerFacade.getDealerDocumentList();
//		for (BCiDataDocumentItemOTO dataDocumentItemOTO : dealerDocumentList) {
//			BCiKeyValueOTO<BCcDataId, String> documentOTO = dataDocumentItemOTO.getDocument();
//			documentFacade.getDocument(documentOTO.getId());
//		}

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		filter.setStartIndex(0);
		filter.setRecordCount(RECORD_COUNT);

		BCiDealerPersonBrowseViewOTO dealerPersonBrowseViewOTO = dealerFacade.getDealerPersonBrowseView(aDealerId, filter);
		List<BCiDealerPersonItemOTO> data = dealerPersonBrowseViewOTO.getData();

		while (data != null && data.size() > 0) {

			for (BCiDealerPersonItemOTO dealerPersonItemOTO : data) {
				BCcDataId dealerPersonId = dealerPersonItemOTO.getDealerPersonId();
				dealerFacade.getDealerPersonDetail(dealerPersonId);
			}

			filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
			dealerPersonBrowseViewOTO = dealerFacade.getDealerPersonBrowseView(aDealerId, filter);
			data = dealerPersonBrowseViewOTO.getData();
		}
	}

	private void testCustomerDataIntegrity(BCcDataId aCustomerId) {

		customerFacade.getCustomerBranchList();
		customerFacade.getCustomerDetail(aCustomerId);
		customerFacade.getCustomerProfileData(aCustomerId);
		customerFacade.getCustomerWizard(aCustomerId);

		BCiCustomerAddressDataOTO customerAddressData = customerFacade.getCustomerAddressData(aCustomerId);

		String businessCustomerNumber = customerAddressData.getBusinessCustomerNumber();

		BCiCustomerContractDataOTO customerContractData = customerContractFacade.getCustomerContractData(aCustomerId, null);
		List<BCiKeyValueOTO<BCcDataId, String>> availableCustomerContractList = customerContractData.getAvailableCustomerContractList();

		// if (availableCustomerContractList.isEmpty() && businessCustomerNumber != null) {
		// logger.error("When there is a business customer number present there also should be a contract for this customer! CustomerId: "
		// + aCustomerId);
		// }

		if (!availableCustomerContractList.isEmpty() && businessCustomerNumber == null) {
			logger.error("When there is a contract for a customer, they have to have a business customer number set! CustomerId: " + aCustomerId);
		}

		Date start, end = null;

		for (BCiKeyValueOTO<BCcDataId, String> cc : availableCustomerContractList) {

			BCcDataId ccId = cc.getId();
			BCiCustomerContractDetailOTO customerContractDetail = customerContractFacade.getCustomerContractDetail(ccId);
			BCnCustomerContractState contractState = customerContractDetail.getContractState();
			start = customerContractDetail.getValidSince();
			Assert.assertNotNull(start);

			if (start != null && end != null && !BCnCustomerContractState.REFUSED.equals(contractState)
					&& !BCnCustomerContractState.CANCELED.equals(contractState)) {

				if (end.compareTo(start) <= 0) {
					logger.error("There are two customer contracts that overlap! CustomerId: " + aCustomerId);
				}
			}

			end = customerContractDetail.getValidUntil();
			Assert.assertNotNull(end);

			Date startOfDay = BCsDateTimeUtils.resolveStartOfDay(
					customerContractDetail.getValidSince(),
					userTestParameter.getTimeZone(),
					userTestParameter.getLocale());

			if (!start.equals(startOfDay)) {
				logger.error("The contract valid since date is wrongly aligned! validSince: " + start + ", customerContractId: " + ccId);
			}

			Date endOfDay = BCsDateTimeUtils.resolveEndOfDay(
					customerContractDetail.getValidUntil(),
					userTestParameter.getTimeZone(),
					userTestParameter.getLocale());

			if (!end.equals(endOfDay)) {
				logger.error("The contract valid until date is wrongly aligned! validUntil: " + end + ", customerContractId: " + ccId);
			}
		}

		BCiCustomerCareDataOTO customerCareDataOTO = customerFacade.getCustomerCareData(aCustomerId);

		boolean isMandantDealer = customerCareDataOTO.isMandantDealer();
		BCiKeyValueOTO<BCcDataId, String> responsibleDealerPerson = customerCareDataOTO.getResponsibleDealerPerson();
		BCnCustomerCareType customerCareType = customerCareDataOTO.getCustomerCareType();
		BCiKeyValueOTO<BCcDataId, String> customerClassification = customerCareDataOTO.getCustomerClassification();

		if (isMandantDealer && responsibleDealerPerson != null) {
			logger.error("For a customer under a mandant dealer there has to be no responsible dealer person set! CustomerId: " + aCustomerId
					+ ", responsibleDealerPersonId: " + responsibleDealerPerson.getId());
		}
		// else if (isMandantDealer &&
		// !BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
		// logger.error("For a customer under a mandant dealer the care type has to be set to KAM! CustomerId: "
		// + aCustomerId
		// + ", careType: " + customerCareType.getName());
		// }
		// else if (!isMandantDealer && responsibleDealerPerson == null) {
		// logger.error("For a customer under non-mandant dealer there should be a responsible dealer person set! CustomerId: "
		// + aCustomerId);
		// }

		if (BCnCustomerCareType.DEALER.equals(customerCareType) && customerClassification != null) {
			logger.error("For a customer with customer care type of DEALER the classification has to be null! CustomerId: " + aCustomerId
					+ ", customerClassificationId: " + customerClassification.getId());
		}
		else if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType) && customerClassification == null) {
			logger.error("For a customer with customer care type of KAM the classification cannot be null! CustomerId: " + aCustomerId);
		}

		BCiKeyValueOTO<BCcDataId, String> dealer = customerCareDataOTO.getDealer();
		BCcDataId dealerId = dealer.getId();

		if (responsibleDealerPerson != null) {
			BCcDataId responsibleDPId = responsibleDealerPerson.getId();

			try {
				dealerFacade.getDealerPersonDetail(responsibleDPId);
			}
			catch (Exception e) {
				logger.error("The responsible dealer person is not amongst this dealer's dealer persons! DealerId: " + dealerId
						+ ", responsibleDealerPersonId: " + responsibleDPId + ", customerId: " + aCustomerId);
			}
		}

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		filter.setStartIndex(0);
		filter.setRecordCount(RECORD_COUNT);

		BCiCustomerDocumentBrowseViewOTO dataDocumentBrowseViewOTO = customerFacade.getCustomerDocumentBrowseView(aCustomerId, filter);
		List<BCiCustomerDocumentItemOTO> data = dataDocumentBrowseViewOTO.getData();

		while (data != null && data.size() > 0) {

			for (com.bcpraha.prj.psafs.bl.common.to.resource.BCiDataDocumentItemOTO dataDocumentItemOTO : data) {
				BCcDataId documentId = dataDocumentItemOTO.getDataDocumentId();
				customerFacade.getCustomerDocumentDetail(documentId);
			}

			filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
			dataDocumentBrowseViewOTO = customerFacade.getCustomerDocumentBrowseView(aCustomerId, filter);
			data = dataDocumentBrowseViewOTO.getData();
		}

		filter = BCsFilterUtils.createFilter();
		filter.setStartIndex(0);
		filter.setRecordCount(RECORD_COUNT);

		BCiCustomerPersonBrowseViewOTO customerPersonBrowseViewOTO = customerFacade.getCustomerPersonBrowseView(aCustomerId, filter);
		List<BCiCustomerPersonItemOTO> data2 = customerPersonBrowseViewOTO.getData();

		while (data != null && data.size() > 0) {

			for (BCiCustomerPersonItemOTO customerPersonItemOTO : data2) {
				BCcDataId customerPersonId = customerPersonItemOTO.getCustomerPersonId();
				customerFacade.getCustomerPersonDetail(customerPersonId);
			}

			filter.setStartIndex(filter.getStartIndex() + RECORD_COUNT);
			customerPersonBrowseViewOTO = customerFacade.getCustomerPersonBrowseView(aCustomerId, filter);
			data2 = customerPersonBrowseViewOTO.getData();
		}
	}
}
