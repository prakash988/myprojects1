package com.bcpraha.prj.psafs.bl.facade.contact;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.contact.report.BCiContactFrequencyPerCustomerReportQuarterDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.report.BCiContactFrequencyReportMonthDataOTO;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCcgdContactInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactFrequencyPerCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactFrequencyPerCustomerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactFrequencyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdContactFrequencyReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdCustomerContactReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCcgdCustomerContactReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyPerCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyPerCustomerReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyPerCustomerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiCustomerContactReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiCustomerContactReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiCustomerContactReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyPerCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyPerCustomerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyReportItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcContactTOResolver}
 * </p>
 * <p>
 * Description: The contact TO resolver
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
 * @date 24. 7. 2014 12:37:48
 */
@Service
public class BCcContactTOResolver extends BCcCommonTOResolver implements BCiContactTOResolver {

	@Autowired
	private BCcContactTOHelper contactTOHelper;

	@Autowired
	private BCiContactSecurityResolver contactSecurityResolver;

	@Autowired
	private BCiDealerTOResolver dealerTOResolver;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Override
	public BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> getOtherMandantContactLinks(BCiSessionUser aSessionUser, BCcDataId aContactId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnPermissionLevel contactOtherMandantViewingPermissionLevel = contactSecurityResolver.resolveContactOtherMandantViewingPermissionLevel(
				aSessionUser,
				aContactId);

		List<BCiOtherMandantDataLinkOTO<BCiContactInfoOTO>> otherMandantContactLinkList = new ArrayList<>();

		if (BCnPermissionLevel.ENABLED.equals(contactOtherMandantViewingPermissionLevel)) {
			List<BCcContactEO> linkedContactList = contactDAO.getLinkedContactList(aContactId);
			if (linkedContactList.isEmpty()) {
				throw new BCxDataNotFoundException("The linked contact was not found!");
			}

			for (BCcContactEO linkedContactEO : linkedContactList) {

				BCcDataId linkedContactId;
				String linkedContactLabel;
				BCiContactInfoOTO linkedContactInfoOTO;
				BCnMandant linkedMandant;

				linkedContactId = linkedContactEO.getContactId();
				linkedMandant = linkedContactEO.getMandant().getMandant();

				BCnContactTargetType contactTargetType = linkedContactEO.getContactTargetType();
				BCcUserEO linkedSalesAreaResponsibleKamUserEO;
				if (BCnContactTargetType.DEALER.equals(contactTargetType)) {
					linkedSalesAreaResponsibleKamUserEO = dealerTOResolver.findSalesAreaResponsibleKamUser(linkedContactEO.getDealer());
				}
				else if (BCnContactTargetType.CUSTOMER.equals(contactTargetType)) {
					linkedSalesAreaResponsibleKamUserEO = customerTOResolver.findSalesAreaResponsibleKamUser(linkedContactEO.getCustomer());
				}
				else {
					throw new IllegalArgumentException("Unknown contact target type [" + contactTargetType + "]!");
				}

				linkedContactInfoOTO = contactTOHelper.fillContactInfoOTO(
						new BCcgdContactInfoOTO(),
						linkedContactEO,
						systemDAO.getChangeEntityUser(linkedContactEO),
						linkedSalesAreaResponsibleKamUserEO);

				linkedContactLabel = linkedContactInfoOTO.getContactNumber();

				BCiOtherMandantDataLinkOTO<BCiContactInfoOTO> otherMandantContactLinkOTO = contactTOHelper.fillOtherMandantDataLinkOTO(
						new BCcgdOtherMandantDataLinkOTO<>(),
						aSessionUser,
						linkedContactId,
						linkedContactLabel,
						linkedContactInfoOTO,
						linkedMandant,
						contactOtherMandantViewingPermissionLevel);

				otherMandantContactLinkList.add(otherMandantContactLinkOTO);
			}
		}

		BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> otherMandantContactLinksOTO = contactTOHelper.fillOtherMandantDataLinksOTO(
				new BCcgdOtherMandantDataLinksOTO<>(),
				otherMandantContactLinkList,
				contactOtherMandantViewingPermissionLevel);

		return otherMandantContactLinksOTO;
	}

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> findContactReportUsers(BCiSessionUser aSessionUser, String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemTOResolver.findUsers(
				aSessionUser.getCurrentMandantId(),
				null,
				new BCnUserRole[] {
						BCnUserRole.KEY_ACCOUNT_MANAGER
				},
				null,
				null,
				aSearchPattern);

		return userList;
	}

	@Override
	public BCiCustomerContactReportDataOTO resolveCustomerContactListReportData(
			BCiSessionUser aSessionUser,
			BCiCustomerContactReportFilterITO aCustomerContactReportFilterITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId responsibleUserId = aCustomerContactReportFilterITO.getResponsibleUserId();
		BCcDataId customerClassificationId = aCustomerContactReportFilterITO.getCustomerClassificationId();
		Boolean isDirectCustomerCare = aCustomerContactReportFilterITO.getIsDirectCustomerCare();
		List<BCnContactType> contactTypeList = aCustomerContactReportFilterITO.getContactTypes();

		BCcDataId mandantId = aSessionUser.getCurrentMandantId();

		BCcDataId[] responsibleUserIds = resolveContactReportResponsibleUserIds(aSessionUser, responsibleUserId);

		Date dateFrom = aCustomerContactReportFilterITO.getDateFrom();
		if (dateFrom != null) {
			dateFrom = BCsDateTimeUtils.resolveStartOfDay(dateFrom, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		}
		Date dateTo = aCustomerContactReportFilterITO.getDateTo();
		if (dateTo != null) {
			dateTo = BCsDateTimeUtils.resolveEndOfDay(dateTo, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		}

		List<BCcContactEO> contactList = contactDAO.getContactList(
				mandantId,
				BCnContactState.CLOSED,
				responsibleUserIds,
				BCnContactTargetType.CUSTOMER,
				contactTypeList.toArray(new BCnContactType[0]),
				customerClassificationId,
				isDirectCustomerCare,
				dateFrom,
				dateTo);

		List<BCiCustomerContactReportItemOTO> customerContactReportDataList = new LinkedList<>();

		for (BCcContactEO contactEO : contactList) {
			BCiCustomerContactReportItemOTO customerContactReportItemOTO = contactTOHelper.fillCustomerContactReportItemOTO(
					new BCcgdCustomerContactReportItemOTO(),
					contactEO);
			customerContactReportDataList.add(customerContactReportItemOTO);
		}

		BCcUserEO responsibleUserEO = null;
		if (responsibleUserId != null) {
			responsibleUserEO = systemDAO.getUser(responsibleUserId, LockMode.NONE);
		}

		BCcCustomerClassificationEO customerClassificationEO = null;
		if (customerClassificationId != null) {
			customerClassificationEO = customerDAO.getCustomerClassification(customerClassificationId);
		}

		BCiCustomerContactReportDataOTO customerContactReportDataOTO = contactTOHelper.fillCustomerContactReportDataOTO(
				new BCcgdCustomerContactReportDataOTO(),
				responsibleUserEO,
				customerClassificationEO,
				isDirectCustomerCare,
				contactTypeList,
				dateFrom,
				dateTo,
				customerContactReportDataList);

		return customerContactReportDataOTO;
	}

	@Override
	public BCiContactFrequencyReportDataOTO resolveContactFrequencyReportData(
			BCiSessionUser aSessionUser,
			BCiContactFrequencyReportFilterITO aContactFrequencyReportFilterITO) {

		BCiDaoManager daoManager = getDaoManager();

		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCnContactType> contactTypeList = aContactFrequencyReportFilterITO.getContactTypes();
		Boolean isDirectCustomerCare = aContactFrequencyReportFilterITO.getIsDirectCustomerCare();
		BCnContactTargetType contactTargetType = aContactFrequencyReportFilterITO.getContactTargetType();
		Integer year = aContactFrequencyReportFilterITO.getYear();
		BCcDataId responsibleUserId = aContactFrequencyReportFilterITO.getResponsibleUserId();
		BCcDataId customerClassificationId = aContactFrequencyReportFilterITO.getCustomerClassificationId();

		BCcDataId[] userIds = resolveContactReportResponsibleUserIds(aSessionUser, responsibleUserId);

		Calendar calendar = Calendar.getInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.set(Calendar.YEAR, year);

		Map<String, Integer> monthMap = new LinkedHashMap<>();
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.JANUARY, Calendar.JANUARY);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.FEBRUARY, Calendar.FEBRUARY);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.MARCH, Calendar.MARCH);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.APRIL, Calendar.APRIL);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.MAY, Calendar.MAY);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.JUNE, Calendar.JUNE);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.JULY, Calendar.JULY);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.AUGUST, Calendar.AUGUST);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.SEPTEMBER, Calendar.SEPTEMBER);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.OCTOBER, Calendar.OCTOBER);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.NOVEMBER, Calendar.NOVEMBER);
		monthMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_REPORT_ITEM_OTO.DECEMBER, Calendar.DECEMBER);

		Map<BCcDataId, Map<String, Integer>> userMonthDataMap = new HashMap<>();
		Map<BCcDataId, String> userIdNameTranslateMap = new HashMap<>();

		for (Entry<String, Integer> month : monthMap.entrySet()) {

			Date[] fromToDates = resolveFromToDate(aSessionUser, calendar, month.getValue(), month.getValue());

			List<BCiContactFrequencyReportMonthDataOTO> contactFrequencyReportMonthData = contactDAO.getContactFrequencyReportDataList(
					aSessionUser.getCurrentMandantId(),
					userIds,
					contactTargetType,
					contactTypeList.toArray(new BCnContactType[0]),
					customerClassificationId,
					isDirectCustomerCare,
					fromToDates[0],
					fromToDates[1]);

			for (BCiContactFrequencyReportMonthDataOTO contactFrequencyReportMonthDataOTO : contactFrequencyReportMonthData) {

				BCcDataId userId = contactFrequencyReportMonthDataOTO.getResponsibleUserId();
				String userName = BCsCommonUtils.resolveDisplayName(
						contactFrequencyReportMonthDataOTO.getResponsibleUserFirstName(),
						contactFrequencyReportMonthDataOTO.getResponsibleUserLastName());
				Long count = contactFrequencyReportMonthDataOTO.getContactCount();

				userIdNameTranslateMap.put(userId, userName);

				Map<String, Integer> monthCountMap = userMonthDataMap.computeIfAbsent(userId, k -> new HashMap<>());
				monthCountMap.put(month.getKey(), count == null ? 0 : count.intValue());
			}

		}

		List<BCiContactFrequencyReportItemOTO> contactFrequencyReportDataList = new LinkedList<>();

		for (Entry<BCcDataId, Map<String, Integer>> userMonthCount : userMonthDataMap.entrySet()) {

			BCigdContactFrequencyReportItemOTO contactFrequencyReportItemOTO = contactTOHelper.fillContactFrequencyReportItemOTO(
					new BCcgdContactFrequencyReportItemOTO(),
					userIdNameTranslateMap.get(userMonthCount.getKey()),
					userMonthCount.getValue(),
					monthMap.keySet());

			contactFrequencyReportDataList.add(contactFrequencyReportItemOTO);
		}

		BCcUserEO responsibleUserEO = null;
		if (responsibleUserId != null) {
			responsibleUserEO = systemDAO.getUser(responsibleUserId, LockMode.NONE);
		}

		BCcCustomerClassificationEO customerClassificationEO = null;
		if (customerClassificationId != null) {
			customerClassificationEO = customerDAO.getCustomerClassification(customerClassificationId);
		}

		BCigdContactFrequencyReportDataOTO contactFrequencyReportDataOTO = contactTOHelper.fillContactFrequencyReportDataOTO(
				new BCcgdContactFrequencyReportDataOTO(),
				responsibleUserEO,
				customerClassificationEO,
				isDirectCustomerCare,
				contactTypeList,
				contactTargetType,
				year,
				contactFrequencyReportDataList);

		return contactFrequencyReportDataOTO;
	}

	@Override
	public BCiContactFrequencyPerCustomerReportDataOTO resolveContactFrequencyPerCustomerReportData(
			BCiSessionUser aSessionUser,
			BCiContactFrequencyPerCustomerReportFilterITO aContactFrequencyPerCustomerReportFilterITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId responsibleUserId = aContactFrequencyPerCustomerReportFilterITO.getResponsibleUserId();
		BCcDataId customerClassificationId = aContactFrequencyPerCustomerReportFilterITO.getCustomerClassificationId();
		Boolean isDirectCustomerCare = aContactFrequencyPerCustomerReportFilterITO.getIsDirectCustomerCare();
		List<BCnContactType> contactTypeList = aContactFrequencyPerCustomerReportFilterITO.getContactTypes();
		Integer vehicleTargetCount = aContactFrequencyPerCustomerReportFilterITO.getVehicleCount();
		BCnComparisonOperator vehicleCountComparisonOperator = aContactFrequencyPerCustomerReportFilterITO.getVehicleCountComparisonOperator();
		BCnComparisonOperator carBonusApplicationCountComparisonOperator = aContactFrequencyPerCustomerReportFilterITO.getCarBonusApplicationCountComparisonOperator();
		Integer carBonusApplicationTargetCount = aContactFrequencyPerCustomerReportFilterITO.getCarBonusApplicationCount();
		Integer year = aContactFrequencyPerCustomerReportFilterITO.getYear();

		BCcDataId[] userIds = resolveContactReportResponsibleUserIds(aSessionUser, responsibleUserId);

		Calendar calendar = Calendar.getInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.set(Calendar.YEAR, year);

		Map<String, Integer[]> quarterMap = new LinkedHashMap<>();
		quarterMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q1_COUNT, new Integer[] {
				Calendar.JANUARY, Calendar.MARCH
		});
		quarterMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q2_COUNT, new Integer[] {
				Calendar.APRIL, Calendar.JUNE
		});
		quarterMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q3_COUNT, new Integer[] {
				Calendar.JULY, Calendar.SEPTEMBER
		});
		quarterMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q4_COUNT, new Integer[] {
				Calendar.OCTOBER, Calendar.DECEMBER
		});

		Map<String, String> quarterTranslateMap = new LinkedHashMap<>();
		quarterTranslateMap.put(
				BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q1_COUNT,
				BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q1_CAR_BONUS_APPLICATION_COUNT);
		quarterTranslateMap.put(
				BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q2_COUNT,
				BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q2_CAR_BONUS_APPLICATION_COUNT);
		quarterTranslateMap.put(
				BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q3_COUNT,
				BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q3_CAR_BONUS_APPLICATION_COUNT);
		quarterTranslateMap.put(
				BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q4_COUNT,
				BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q4_CAR_BONUS_APPLICATION_COUNT);

		Map<String, Integer> quarterOrdTranslateMap = new LinkedHashMap<>();
		quarterOrdTranslateMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q1_COUNT, 1);
		quarterOrdTranslateMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q2_COUNT, 2);
		quarterOrdTranslateMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q3_COUNT, 3);
		quarterOrdTranslateMap.put(BCcgFacadeTOMetadata.CONTACT_REPORT_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT_ITEM_OTO.Q4_COUNT, 4);

		Set<BCcDataId> uselessCustomerIdSet = new HashSet<>();
		Map<BCcDataId, BCcCustomerEO> applicableCustomerMap = new HashMap<>();
		Map<BCcDataId, Integer> customerVehicleCountMap = new HashMap<>();

		Map<BCcDataId, Map<String, Integer>> customerQuarterCarBonusApplicationCountMap = new HashMap<>();
		Map<String, Map<String, Integer>> customerQuarterContactCountMap = new HashMap<>();

		Map<String, BCcDataId> customerKeyIdTranslateMap = new HashMap<>();
		Map<String, String> userKeyNameTranslateMap = new HashMap<>();

		for (Entry<String, Integer[]> quarter : quarterMap.entrySet()) {

			Date[] fromToDates = resolveFromToDate(aSessionUser, calendar, quarter.getValue()[0], quarter.getValue()[1]);

			List<BCiContactFrequencyPerCustomerReportQuarterDataOTO> contactFrequencyPerCustomerReportDataList = contactDAO.getContactFrequencyPerCustomerReportDataList(
					aSessionUser.getCurrentMandantId(),
					userIds,
					contactTypeList.toArray(new BCnContactType[0]),
					customerClassificationId,
					isDirectCustomerCare,
					fromToDates[0],
					fromToDates[1]);

			for (BCiContactFrequencyPerCustomerReportQuarterDataOTO contactFrequencyPerCustomerReportQuarterDataOTO : contactFrequencyPerCustomerReportDataList) {

				BCcDataId customerId = contactFrequencyPerCustomerReportQuarterDataOTO.getCustomerId();

				if (uselessCustomerIdSet.contains(customerId)) {
					continue;
				}

				BCcCustomerEO customerEO = applicableCustomerMap.get(customerId);
				if (customerEO == null) {

					// Check required counts

					Integer vehicleCount = null;
					Integer vehicleEstimate = null;

					customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);

					Collection<BCcCustomerVehicleSegmentEO> customerVehicleSegmentCollection = customerEO.getCustomerVehicleSegmentCollection();
					for (BCcCustomerVehicleSegmentEO customerVehicleSegmentEO : customerVehicleSegmentCollection) {

						BCcVehicleSegmentEO vehicleSegment = customerVehicleSegmentEO.getVehicleSegment();
						if (vehicleSegment.isEstimatedTotal()) {
							vehicleEstimate = customerVehicleSegmentEO.getTotalVehicleCount();
						}
						else {
							vehicleCount = BCsCommonUtils.sumIntegers(vehicleCount, customerVehicleSegmentEO.getTotalVehicleCount());
						}
					}

					vehicleCount = vehicleCount == null ? vehicleEstimate : vehicleCount;

					if (vehicleCountComparisonOperator != null && vehicleTargetCount != null) {
						if (!numberSuffices(vehicleCountComparisonOperator, vehicleCount, vehicleTargetCount)) {
							uselessCustomerIdSet.add(customerId);
							continue;
						}
					}

					int cbaTotalCount = 0;

					Map<Integer, Long> carBonusApplicationsPerQuarterCountMap = daoManager.getCarDAO().countCarBonusApplicationsPerQuarter(
							aSessionUser.getCurrentMandantId(),
							customerId,
							BCnCarBonusApplicationState.PAID,
							year);

					HashMap<String, Integer> quarterCbaCountMap = new HashMap<>();

					for (String cQuarter : quarterMap.keySet()) {

						Integer quarterOrd = quarterOrdTranslateMap.get(cQuarter);
						Long cbaQuarterCount = carBonusApplicationsPerQuarterCountMap.get(quarterOrd);
						Integer count = cbaQuarterCount == null ? 0 : cbaQuarterCount.intValue();

						quarterCbaCountMap.put(cQuarter, count);
						cbaTotalCount += count;
					}

					if (carBonusApplicationCountComparisonOperator != null && carBonusApplicationTargetCount != null) {
						if (!numberSuffices(carBonusApplicationCountComparisonOperator, cbaTotalCount, carBonusApplicationTargetCount)) {
							uselessCustomerIdSet.add(customerId);
							continue;
						}
					}

					// This entry passed the testing; cache it for later usage

					applicableCustomerMap.put(customerId, customerEO);
					customerVehicleCountMap.put(customerId, vehicleCount);
					customerQuarterCarBonusApplicationCountMap.put(customerId, quarterCbaCountMap);
				}

				// Flatten the fetched data

				BCcDataId userId = contactFrequencyPerCustomerReportQuarterDataOTO.getResponsibleUserId();
				String userName = BCsCommonUtils.resolveDisplayName(
						contactFrequencyPerCustomerReportQuarterDataOTO.getResponsibleUserFirstName(),
						contactFrequencyPerCustomerReportQuarterDataOTO.getResponsibleUserLastName());
				Long contactCount = contactFrequencyPerCustomerReportQuarterDataOTO.getContactCount();

				String aggregationKey = customerId.toString() + userId.toString();

				customerKeyIdTranslateMap.put(aggregationKey, customerId);
				userKeyNameTranslateMap.put(aggregationKey, userName);

				Map<String, Integer> quarterContactCountMap = customerQuarterContactCountMap.computeIfAbsent(aggregationKey, k -> new HashMap<>());
				quarterContactCountMap.put(quarter.getKey(), contactCount == null ? 0 : contactCount.intValue());
			}
		}

		List<BCiContactFrequencyPerCustomerReportItemOTO> contactFrequencyPerCustomerReportDataList = new LinkedList<>();

		for (Entry<String, Map<String, Integer>> entry : customerQuarterContactCountMap.entrySet()) {

			String aggregationKey = entry.getKey();
			BCcDataId customerId = customerKeyIdTranslateMap.get(aggregationKey);

			BCigdContactFrequencyPerCustomerReportItemOTO contactFrequencyPerCustomerReportItemOTO = contactTOHelper.fillContactFrequencyPerCustomerReportItemOTO(
					new BCcgdContactFrequencyPerCustomerReportItemOTO(),
					applicableCustomerMap.get(customerId),
					customerVehicleCountMap.get(customerId),
					userKeyNameTranslateMap.get(aggregationKey),
					entry.getValue(),
					customerQuarterCarBonusApplicationCountMap.get(customerId),
					quarterMap.keySet(),
					quarterTranslateMap);

			contactFrequencyPerCustomerReportDataList.add(contactFrequencyPerCustomerReportItemOTO);
		}

		BCcUserEO responsibleUserEO = null;
		if (responsibleUserId != null) {
			responsibleUserEO = systemDAO.getUser(responsibleUserId, LockMode.NONE);
		}

		BCcCustomerClassificationEO customerClassificationEO = null;
		if (customerClassificationId != null) {
			customerClassificationEO = customerDAO.getCustomerClassification(customerClassificationId);
		}

		BCigdContactFrequencyPerCustomerReportDataOTO contactFrequencyPerCustomerReportDataOTO = contactTOHelper.fillContactFrequencyPerCustomerReportDataOTO(
				new BCcgdContactFrequencyPerCustomerReportDataOTO(),
				responsibleUserEO,
				customerClassificationEO,
				isDirectCustomerCare,
				contactTypeList,
				vehicleTargetCount,
				vehicleCountComparisonOperator,
				carBonusApplicationTargetCount,
				carBonusApplicationCountComparisonOperator,
				year,
				contactFrequencyPerCustomerReportDataList);

		return contactFrequencyPerCustomerReportDataOTO;
	}

	private BCcDataId[] resolveContactReportResponsibleUserIds(BCiSessionUser aSessionUser, BCcDataId aResponsibleUserId) {

		BCcDataId[] responsibleUserIds;
		if (aResponsibleUserId == null) {
			List<BCiKeyValueOTO<BCcDataId, String>> customerContactListReportUsers = findContactReportUsers(aSessionUser, null);
			responsibleUserIds = new BCcDataId[customerContactListReportUsers.size()];
			for (int i = 0; i < responsibleUserIds.length; i++) {
				responsibleUserIds[i] = customerContactListReportUsers.get(i).getId();
			}
		}
		else {
			responsibleUserIds = new BCcDataId[] {
					aResponsibleUserId
			};
		}

		return responsibleUserIds;
	}

	private Date[] resolveFromToDate(BCiSessionUser aSessionUser, Calendar aCalendar, int aMonthFrom, int aMonthTo) {

		aCalendar.set(Calendar.MONTH, aMonthFrom);
		aCalendar.set(Calendar.DAY_OF_MONTH, aCalendar.getActualMinimum(Calendar.DAY_OF_MONTH));
		Date date = aCalendar.getTime();
		Date dateFrom = BCsDateTimeUtils.resolveStartOfDay(date, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		aCalendar.set(Calendar.MONTH, aMonthTo);
		aCalendar.set(Calendar.DAY_OF_MONTH, aCalendar.getActualMaximum(Calendar.DAY_OF_MONTH));
		date = aCalendar.getTime();
		Date dateTo = BCsDateTimeUtils.resolveEndOfDay(date, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		return new Date[] {
				dateFrom, dateTo
		};
	}

	private boolean numberSuffices(BCnComparisonOperator aOperator, Integer aActual, Integer aTarget) {

		if (aActual == null || aTarget == null) {
			return false;
		}

		switch (aOperator) {
		case GREATER_THAN:
			return aActual > aTarget;
		case GREATER_THAN_OR_EQUALS:
			return aActual >= aTarget;
		case EQUALS:
			return aActual.equals(aTarget);
		case LESS_THAN:
			return aActual < aTarget;
		case LESS_THAN_OR_EQUALS:
			return aActual <= aTarget;
		default:
			throw new IllegalArgumentException("Unexpected comparison operator! [" + aOperator.toString() + "]");
		}
	}

}
