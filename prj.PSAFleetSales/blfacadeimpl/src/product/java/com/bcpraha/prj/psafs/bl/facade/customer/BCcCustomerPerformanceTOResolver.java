package com.bcpraha.prj.psafs.bl.facade.customer;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPerformanceItemOTO;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCcgdCustomerPerformanceReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerPerformanceReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCcgdCustomerPerformanceChartValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCcgdCustomerPerformanceOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCcgdCustomerSalesTargetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceChartValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformaceRelevantDataType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceCustomerType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceOverviewType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesTargetEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerPerformanceTOResolver}
 * </p>
 * <p>
 * Description: Customer performance TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 25. 11. 2016 9:26:41
 */
@Service
public class BCcCustomerPerformanceTOResolver extends BCcCommonTOResolver implements BCiCustomerPerformanceTOResolver {

	private static final BCnCustomerType[] SUPPORTED_CUSTOMER_TYPES = new BCnCustomerType[] {
			BCnCustomerType.CUSTOMER, BCnCustomerType.FORMER_CUSTOMER
	};

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCcCustomerPerformanceTOHelper customerPerformanceTOHelper;

	@Override
	public BCiCustomerPerformanceOverviewOTO getCustomerPerformanceOverview(
			BCiSessionUser aSessionUser,
			BCcDataId aMandantId,
			BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			BCnCustomerPerformanceOverviewType aCustomerPerformanceOverviewType,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerClassificationId) {

		if (aCustomerPerformanceRelevantDataType == null) {
			throw new IllegalArgumentException("aCustomerPerformanceRelevantDataType cant be null !");
		}
		if (aCustomerPerformanceCustomerType == null) {
			throw new IllegalArgumentException("aCustomerPerformanceCustomerType cant be null !");
		}

		if (BCnCustomerPerformanceOverviewType.CUSTOMER.equals(aCustomerPerformanceOverviewType)) {
			if (aCustomerId == null) {
				throw new IllegalArgumentException("Customer id cant be null !");
			}
			if (aSalesAreaResponsibleKamUserId != null) {
				throw new IllegalArgumentException("Sales area responsible user id must be null !");
			}
			if (aCustomerContractTypeId != null) {
				throw new IllegalArgumentException("Customer contract type id must be null !");
			}
		}
		else if (BCnCustomerPerformanceOverviewType.CUSTOMER_CONTRACT_TYPE.equals(aCustomerPerformanceOverviewType)) {
			if (aCustomerContractTypeId == null) {
				throw new IllegalArgumentException("Customer contract type id cant be null !");
			}
			if (aCustomerId != null) {
				throw new IllegalArgumentException("Customer id mut be null !");
			}
			if (aSalesAreaResponsibleKamUserId != null) {
				throw new IllegalArgumentException("Sales area responsible user id must be null !");
			}
		}
		else if (BCnCustomerPerformanceOverviewType.KAM.equals(aCustomerPerformanceOverviewType)) {
			if (aSalesAreaResponsibleKamUserId == null) {
				throw new IllegalArgumentException("Sales area responsible user id cant be null !");
			}
			if (aCustomerContractTypeId != null) {
				throw new IllegalArgumentException("Customer contract type id mut be null !");
			}
			if (aCustomerId != null) {
				throw new IllegalArgumentException("Customer id mut be null !");
			}
		}
		else if (BCnCustomerPerformanceOverviewType.MANDANT.equals(aCustomerPerformanceOverviewType)) {
			if (aSalesAreaResponsibleKamUserId != null) {
				throw new IllegalArgumentException("Sales area responsible user id must be null !");
			}
			if (aCustomerContractTypeId != null) {
				throw new IllegalArgumentException("Customer contract type id mut be null !");
			}
			if (aCustomerId != null) {
				throw new IllegalArgumentException("Customer id mut be null !");
			}
		}

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(aSessionUser, false);

		List<BCiCustomerPerformanceChartValueOTO> customerPerformanceChartValueList = resolveMonthsCustomerPerformanceChartValueList(
				aSessionUser,
				aMandantId,
				aCustomerId,
				aSalesAreaResponsibleKamUserId,
				aCustomerContractTypeId,
				aCustomerClassificationId,
				aCustomerPerformanceRelevantDataType,
				aCustomerPerformanceCustomerType,
				customerSecurityCondition);

		List<BCiCustomerPerformanceChartValueOTO> quarterCustomerPerformanceChartValueList = resolveQuarterCustomerPerformanceChartValueList(
				aSessionUser,
				aMandantId,
				aCustomerId,
				aSalesAreaResponsibleKamUserId,
				aCustomerContractTypeId,
				aCustomerClassificationId,
				aCustomerPerformanceRelevantDataType,
				aCustomerPerformanceCustomerType,
				customerSecurityCondition);

		List<BCiCustomerPerformanceChartValueOTO> yearCustomerPerformanceChartValueList = resolveYearCustomerPerformanceChartValueList(
				aSessionUser,
				aMandantId,
				aCustomerId,
				aSalesAreaResponsibleKamUserId,
				aCustomerContractTypeId,
				aCustomerClassificationId,
				aCustomerPerformanceRelevantDataType,
				aCustomerPerformanceCustomerType,
				customerSecurityCondition);

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = aSalesAreaResponsibleKamUserId == null ? null : systemDAO.getUser(aSalesAreaResponsibleKamUserId, LockMode.NONE);
		BCcCustomerEO customerEO = aCustomerId == null ? null : customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcCustomerContractTypeEO customerContractTypeEO = aCustomerContractTypeId == null ? null
				: customerDAO.getCustomerContractType(aCustomerContractTypeId);

		BCiCustomerPerformanceOverviewOTO customerPerformanceOverviewOTO = customerPerformanceTOHelper.fillCustomerPerformanceOverviewOTO(
				new BCcgdCustomerPerformanceOverviewOTO(),
				aCustomerPerformanceRelevantDataType,
				aCustomerPerformanceCustomerType,
				aCustomerPerformanceOverviewType,
				userEO,
				customerEO,
				customerContractTypeEO,
				customerPerformanceChartValueList,
				quarterCustomerPerformanceChartValueList,
				yearCustomerPerformanceChartValueList);

		return customerPerformanceOverviewOTO;
	}

	private List<BCiCustomerPerformanceChartValueOTO> resolveMonthsCustomerPerformanceChartValueList(
			BCiSessionUser aSessionUser,
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerClassificationId,
			BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			BCiCustomerSecurityCondition aCustomerSecurityCondition) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		calendar.setTime(currentDate);

		int currentYear = calendar.get(Calendar.YEAR);
		Date startDateOfPreviousYear = BCsCommonUtils.resolveStartDateOfPreviousYear(
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		Date startDate;
		Date endDate;

		List<BCiCustomerPerformanceChartValueOTO> customerPerformanceChartValueList = new ArrayList<>();

		for (int month = 0; month < BCsDateTimeUtils.MONTHS_PER_YEAR; month++) {

			calendar.set(currentYear, month, 1);
			startDate = BCsDateTimeUtils.getStartOfMonth(calendar);
			endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

			String monthName = calendar.getDisplayName(Calendar.MONTH, Calendar.SHORT, aSessionUser.getCurrentLocale());

			BCiCustomerPerformanceChartValueOTO customerPerformanceChartValue = resolveCustomerPerformanceChartValue(
					aSessionUser,
					aMandantId,
					aCustomerId,
					aSalesAreaResponsibleKamUserId,
					aCustomerContractTypeId,
					aCustomerClassificationId,
					aCustomerPerformanceCustomerType.getIsNewCustomer(),
					startDateOfPreviousYear,
					startDate,
					endDate,
					aCustomerPerformanceRelevantDataType,
					aCustomerSecurityCondition,
					monthName);

			customerPerformanceChartValueList.add(customerPerformanceChartValue);
		}

		return customerPerformanceChartValueList;

	}

	private List<BCiCustomerPerformanceChartValueOTO> resolveQuarterCustomerPerformanceChartValueList(
			BCiSessionUser aSessionUser,
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerClassificationId,
			BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			BCiCustomerSecurityCondition aCustomerSecurityCondition) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		calendar.setTime(currentDate);

		int currentYear = calendar.get(Calendar.YEAR);
		int currentMonth = calendar.get(Calendar.MONTH);

		Integer quarter = BCsCommonUtils.resolveQuarter(currentMonth + 1);
		Integer[] quarterMonths = BCsCommonUtils.resolveQuarterMonths(quarter);
		int startMonth = quarterMonths[0];
		int endMonth = quarterMonths[quarterMonths.length - 1];

		calendar.set(currentYear, startMonth - 1, 1);
		Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);

		calendar.set(currentYear, endMonth - 1, 1);
		Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		Date startDateOfPreviousYear = BCsCommonUtils.resolveStartDateOfPreviousYear(
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		BCiCustomerPerformanceChartValueOTO customerPerformanceChartValue = resolveCustomerPerformanceChartValue(
				aSessionUser,
				aMandantId,
				aCustomerId,
				aSalesAreaResponsibleKamUserId,
				aCustomerContractTypeId,
				aCustomerClassificationId,
				aCustomerPerformanceCustomerType.getIsNewCustomer(),
				startDateOfPreviousYear,
				startDate,
				endDate,
				aCustomerPerformanceRelevantDataType,
				aCustomerSecurityCondition,
				startMonth + "-" + endMonth);

		List<BCiCustomerPerformanceChartValueOTO> customerPerformanceChartValueList = Stream.of(customerPerformanceChartValue)
				.collect(Collectors.toList());

		return customerPerformanceChartValueList;
	}

	private List<BCiCustomerPerformanceChartValueOTO> resolveYearCustomerPerformanceChartValueList(
			BCiSessionUser aSessionUser,
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerClassificationId,
			BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			BCiCustomerSecurityCondition aCustomerSecurityCondition) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		calendar.setTime(currentDate);

		int currentYear = calendar.get(Calendar.YEAR);

		calendar.set(currentYear, Calendar.JANUARY, 1);
		Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);

		calendar.set(currentYear, Calendar.DECEMBER, 1);
		Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		Date startDateOfPreviousYear = BCsCommonUtils.resolveStartDateOfPreviousYear(
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		BCiCustomerPerformanceChartValueOTO customerPerformanceChartValue = resolveCustomerPerformanceChartValue(
				aSessionUser,
				aMandantId,
				aCustomerId,
				aSalesAreaResponsibleKamUserId,
				aCustomerContractTypeId,
				aCustomerClassificationId,
				aCustomerPerformanceCustomerType.getIsNewCustomer(),
				startDateOfPreviousYear,
				startDate,
				endDate,
				aCustomerPerformanceRelevantDataType,
				aCustomerSecurityCondition,
				String.valueOf(currentYear));

		List<BCiCustomerPerformanceChartValueOTO> customerPerformanceChartValueList = Stream.of(customerPerformanceChartValue)
				.collect(Collectors.toList());

		return customerPerformanceChartValueList;
	}

	private BCiCustomerPerformanceChartValueOTO resolveCustomerPerformanceChartValue(
			BCiSessionUser aSessionUser,
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerClassificationId,
			Boolean aIsNewCustomer,
			Date aStartDateOfPreviousYear,
			Date aStartDate,
			Date aEndDate,
			BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			BCiCustomerSecurityCondition aCustomerSecurityCondition,
			String aLabel) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		boolean useFirstRegistrationDate = BCnCustomerPerformaceRelevantDataType.FIRST_REGISTRATION_DATE.equals(
				aCustomerPerformanceRelevantDataType);
		boolean useSaleContractDate = BCnCustomerPerformaceRelevantDataType.SALES_CONTRACT_DATE.equals(aCustomerPerformanceRelevantDataType);

		List<Integer> monthList = resolveMonthList(aSessionUser, aStartDate, aEndDate);
		Integer[] months = monthList.toArray(new Integer[0]);
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.setTime(aStartDate);

		int year = calendar.get(Calendar.YEAR);

		Integer actualTotalCount = BCsCommonUtils.coalesce(carDAO.countCarBonusApplications(
				aMandantId,
				aCustomerSecurityCondition.getDealerIds(),
				aCustomerSecurityCondition.getIsDealerBroker(),
				aCustomerSecurityCondition.getExcludedCustomerIds(),
				aCustomerSecurityCondition.getCustomerDealerConditions(),
				null,
				aCustomerId,
				aSalesAreaResponsibleKamUserId,
				SUPPORTED_CUSTOMER_TYPES,
				aCustomerClassificationId,
				aIsNewCustomer,
				aCustomerContractTypeId,
				aStartDateOfPreviousYear,
				null,
				null,
				null,
				useSaleContractDate ? aStartDate : null,
				useSaleContractDate ? aEndDate : null,
				useSaleContractDate,
				useFirstRegistrationDate ? aStartDate : null,
				useFirstRegistrationDate ? aEndDate : null,
				false,
				null), 0L).intValue();

		Integer actualCount = BCsCommonUtils.coalesce(carDAO.countCarBonusApplications(
				aMandantId,
				aCustomerSecurityCondition.getDealerIds(),
				aCustomerSecurityCondition.getIsDealerBroker(),
				aCustomerSecurityCondition.getExcludedCustomerIds(),
				aCustomerSecurityCondition.getCustomerDealerConditions(),
				null,
				aCustomerId,
				aSalesAreaResponsibleKamUserId,
				SUPPORTED_CUSTOMER_TYPES,
				aCustomerClassificationId,
				aIsNewCustomer,
				aCustomerContractTypeId,
				aStartDateOfPreviousYear,
				true,
				year,
				months,
				useSaleContractDate ? aStartDate : null,
				useSaleContractDate ? aEndDate : null,
				useSaleContractDate,
				useFirstRegistrationDate ? aStartDate : null,
				useFirstRegistrationDate ? aEndDate : null,
				false,
				null), 0L).intValue();

		Integer targetsCount = BCsCommonUtils.coalesce(customerDAO.countCustomerSalesTargets(
				aMandantId,
				aCustomerSecurityCondition.getDealerIds(),
				aCustomerSecurityCondition.getIsDealerBroker(),
				aCustomerSecurityCondition.getExcludedCustomerIds(),
				aCustomerSecurityCondition.getCustomerDealerConditions(),
				aCustomerId,
				SUPPORTED_CUSTOMER_TYPES,
				aCustomerClassificationId,
				aIsNewCustomer,
				aCustomerContractTypeId,
				aStartDateOfPreviousYear,
				aSalesAreaResponsibleKamUserId == null ? null : new BCcDataId[] {
						aSalesAreaResponsibleKamUserId
				},
				year,
				months), 0L).intValue();

		BCiCustomerPerformanceChartValueOTO customerPerformanceChartValueOTO = customerPerformanceTOHelper.fillCustomerPerformanceChartValueOTO(
				new BCcgdCustomerPerformanceChartValueOTO(),
				targetsCount,
				actualCount,
				actualTotalCount,
				aLabel);

		return customerPerformanceChartValueOTO;
	}

	private List<Integer> resolveMonthList(BCiSessionUser aSessionUser, Date aStartDate, Date aEndDate) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		calendar.setTime(aStartDate);
		int startMonth = calendar.get(Calendar.MONTH);
		int startYear = calendar.get(Calendar.YEAR);

		calendar.setTime(aEndDate);
		int endMonth = calendar.get(Calendar.MONTH);
		int endYear = calendar.get(Calendar.YEAR);

		if (startYear != endYear) {
			throw new IllegalStateException("Invalid years!");
		}

		List<Integer> monthList = new ArrayList<>();
		for (int i = startMonth; i <= endMonth; i++) {
			monthList.add(i + 1);
		}

		return monthList;
	}

	@Override
	public List<BCiCustomerSalesTargetItemOTO> resolveCustomerSalesTargetList(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Integer aYear) {

		List<BCiCustomerSalesTargetItemOTO> customerSalesTargetList = resolveCustomerSalesTargetList(
				aSessionUser,
				aCustomerId,
				aYear,
				(aSalesTarget, aMonth) -> aSalesTarget == null ? null : aSalesTarget.getSalesTarget());

		return customerSalesTargetList;
	}

	private List<BCiCustomerSalesTargetItemOTO> resolveCustomerSalesTargetList(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Integer aYear,
			BiFunction<BCcCustomerSalesTargetEO, Integer, Integer> aCalculateFunction) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		int previousYear = aYear - 1;

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		List<BCcCustomerSalesTargetEO> customerSalesTargetList = customerDAO.getCustomerSalesTargetList(
				customerEO.getCustomerId(),
				previousYear,
				aYear);

		Map<Integer, Map<Integer, BCcCustomerSalesTargetEO>> monthMap = customerSalesTargetList.stream()
				.collect(Collectors.groupingBy(
						BCcCustomerSalesTargetEO::getMonth,
						Collectors.toMap(BCcCustomerSalesTargetEO::getYear, e -> e)));

		int sumPreviousYearTarget = 0;
		int sumYearTarget = 0;
		int sumPreviousYearActual = 0;
		int sumYearActual = 0;

		List<BCiCustomerSalesTargetItemOTO> customerSaleTargetItemList = new ArrayList<>();
		for (int month = 1; month <= BCsDateTimeUtils.MONTHS_PER_YEAR; month++) {
			Map<Integer, BCcCustomerSalesTargetEO> yearMap = monthMap.get(month);
			yearMap = yearMap == null ? Collections.emptyMap() : yearMap;

			BCcCustomerSalesTargetEO customerSalesTargetEO = yearMap.get(aYear);
			BCcCustomerSalesTargetEO previousCustomerSalesTargetEO = yearMap.get(previousYear);

			calendar.set(previousYear, month - 1, 1);
			Integer previousYearActual = BCsCommonUtils.coalesce(carDAO.countCarBonusApplications(
					null,
					null,
					null,
					null,
					null,
					null,
					customerEO.getCustomerId(),
					null,
					SUPPORTED_CUSTOMER_TYPES,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					BCsDateTimeUtils.getStartOfMonth(calendar),
					BCsDateTimeUtils.getEndOfMonth(calendar),
					true,
					null,
					null,
					false,
					null), 0L).intValue();

			calendar.set(aYear, month - 1, 1);
			Integer yearActual = BCsCommonUtils.coalesce(carDAO.countCarBonusApplications(
					null,
					null,
					null,
					null,
					null,
					null,
					customerEO.getCustomerId(),
					null,
					SUPPORTED_CUSTOMER_TYPES,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					BCsDateTimeUtils.getStartOfMonth(calendar),
					BCsDateTimeUtils.getEndOfMonth(calendar),
					true,
					null,
					null,
					false,
					null), 0L).intValue();

			Integer salesTarget = aCalculateFunction.apply(customerSalesTargetEO, month);

			String monthName = calendar.getDisplayName(Calendar.MONTH, Calendar.LONG, aSessionUser.getCurrentLocale());
			BCiCustomerSalesTargetItemOTO customerSalesTargetItemOTO = customerPerformanceTOHelper.fillCustomerSalesTargetItemOTO(
					new BCcgdCustomerSalesTargetItemOTO(),
					previousCustomerSalesTargetEO,
					customerSalesTargetEO,
					salesTarget,
					previousYearActual,
					yearActual,
					month, monthName);
			customerSaleTargetItemList.add(customerSalesTargetItemOTO);

			sumPreviousYearActual += previousYearActual;
			sumYearActual += yearActual;

			sumPreviousYearTarget += previousCustomerSalesTargetEO == null ? 0 : previousCustomerSalesTargetEO.getSalesTarget();
			sumYearTarget += salesTarget == null ? 0 : salesTarget;
		}

		BCiCustomerSalesTargetItemOTO summaryItemOTO = customerPerformanceTOHelper.fillCustomerSalesTargetTotalItemOTO(
				new BCcgdCustomerSalesTargetItemOTO(),
				sumYearTarget,
				sumPreviousYearTarget,
				sumPreviousYearActual,
				sumYearActual);

		customerSaleTargetItemList.add(summaryItemOTO);

		return customerSaleTargetItemList;
	}

	@Override
	public List<BCiCustomerSalesTargetItemOTO> calculateMonthlyCustomerSalesTargets(
			BCiSessionUser aSessionUser,
			Integer aYearTarget,
			BCiCustomerSalesTargetITO aCustomerSalesTargetITO) {

		List<BCiCustomerSalesTargetItemITO> salesTargetList = aCustomerSalesTargetITO.getSalesTargetList();

		BigDecimal curveFunctionValue = new BigDecimal(1).divide(new BigDecimal(12), 4, RoundingMode.HALF_UP);
		BigDecimal[] curveFunction = new BigDecimal[BCsDateTimeUtils.MONTHS_PER_YEAR];
		Integer[] values = new Integer[BCsDateTimeUtils.MONTHS_PER_YEAR];
		for (int i = 0; i < BCsDateTimeUtils.MONTHS_PER_YEAR; i++) {
			curveFunction[i] = curveFunctionValue;
			values[i] = 0;

		}
		Integer[] spreadValues = spreadValues(values, aYearTarget, curveFunction);

		Map<Integer, Long> changeTimestampMap = salesTargetList.stream()
				.filter(item -> item.getChangeTimestamp() != null)
				.collect(Collectors.toMap(BCiCustomerSalesTargetItemITO::getMonth, BCiCustomerSalesTargetItemITO::getChangeTimestamp));

		List<BCiCustomerSalesTargetItemOTO> customerSalesTargetList = resolveCustomerSalesTargetList(
				aSessionUser,
				aCustomerSalesTargetITO.getCustomerId(),
				aCustomerSalesTargetITO.getSelectedYear(),
				(aCustomerSalesTarget, aMonth) -> {

					Long originalTimestamp = changeTimestampMap.get(aMonth);
					if (!BCsObjectUtils.objectsEqual(
							originalTimestamp,
							aCustomerSalesTarget == null ? null : aCustomerSalesTarget.getChangeTimestamp())) {
						throw new OptimisticLockingFailureException("The record [" + aCustomerSalesTarget
								+ "] was update or deleted by another transaction!");
					}

					return spreadValues[aMonth - 1];
				});

		return customerSalesTargetList;
	}

	/**
	 * Spreads volume values
	 *
	 * @param aVolumeValues Array of volume values to spread
	 * @param aDelta Delta
	 * @param aSeasonalCurveFunction seasonal curve
	 * @return Array of new volume values
	 */
	private Integer[] spreadValues(
			Integer[] aVolumeValues,
			int aDelta,
			BigDecimal[] aSeasonalCurveFunction) {

		if (aVolumeValues == null) {
			throw new IllegalArgumentException("Array of volume values must be specified [null]!");
		}

		for (int i = 0; i < aVolumeValues.length; i++) {
			if (aVolumeValues[i] == null) {
				throw new IllegalArgumentException("Array of volume values must be filled with not null items. The item[" + i + "] is null!");
			}
		}

		BigDecimal[] locDistributedDeltaIntValues = new BigDecimal[aVolumeValues.length];

		/*
		 * if this function doesn't contain all months, this subset will be recalculated to
		 * corresponding ratio. example: function (5, 10 , 15, 15, 10, 2, 3, 8, 8, 8, 8, 8) for last
		 * seven months holds values (2, 3, 8, 8, 8, 8, 8), which will be transformed to (4.444, 6.666,
		 * 17.777, 17.777, 17.777, 17.777, 17.777)
		 */
		BigDecimal locSum = new BigDecimal(0);
		BigDecimal locSum2 = new BigDecimal(0);
		BigDecimal[] locNewSeasonalCurveFunction = new BigDecimal[aVolumeValues.length];
		for (int i = 12 - aVolumeValues.length, j = 0; i < aSeasonalCurveFunction.length; i++, j++) {
			locSum = locSum.add(aSeasonalCurveFunction[i]);
			locNewSeasonalCurveFunction[j] = aSeasonalCurveFunction[i];
		}
		for (int i = 0; i < aVolumeValues.length; i++) {
			locNewSeasonalCurveFunction[i] = locNewSeasonalCurveFunction[i].divide(locSum, 10, RoundingMode.HALF_EVEN);
			locSum2 = locSum2.add(locNewSeasonalCurveFunction[i]);
		}

		// distributes delta
		BigDecimal locDelta = new BigDecimal(aDelta);
		BCcDistributedDeltaValue[] locDistributedDeltaDoubleValues = new BCcDistributedDeltaValue[aVolumeValues.length];
		BigDecimal locSumOfDistributedValues = new BigDecimal(0);
		for (int i = 0; i < aVolumeValues.length; i++) {
			BigDecimal locDoubleValue = locNewSeasonalCurveFunction[i].multiply(locDelta);
			BigDecimal locFlooredValue = locDoubleValue.setScale(0, RoundingMode.FLOOR);
			locDistributedDeltaDoubleValues[i] = new BCcDistributedDeltaValue(i, locDoubleValue.subtract(locFlooredValue).doubleValue());
			locDistributedDeltaIntValues[i] = locFlooredValue;
			locSumOfDistributedValues = locSumOfDistributedValues.add(locDistributedDeltaIntValues[i]);
		}

		/*
		 * Here will be decided, how have to be distributed all staying values. Algorithm description:
		 * values from the interval [0, 1) are descending sorted in the array. When N values leave for
		 * next distribution's step, distributed value will be incremented, if it belongs between first
		 * N items in the array with the maximal rest values. In the case of the same rest values, are
		 * the staying values distributed fully randomly.
		 */
		int locSumToDistribute = Math.abs(aDelta - locSumOfDistributedValues.intValue());
		if (locSumToDistribute != 0) {
			Arrays.sort(locDistributedDeltaDoubleValues, new BCcDistributedDeltaValueComparator());
			for (int i = 0; i < locSumToDistribute; i++) {
				int locIndex = locDistributedDeltaDoubleValues[i].getIndex();
				locDistributedDeltaIntValues[locIndex] = locDistributedDeltaIntValues[locIndex].add(new BigDecimal(1));
			}
		}

		Integer[] locResultVolumeValues = new Integer[aVolumeValues.length];
		for (int i = 0; i < aVolumeValues.length; i++) {
			Integer locValue = locDistributedDeltaIntValues[i].intValue() + aVolumeValues[i];
			locResultVolumeValues[i] = locValue;
		}

		return locResultVolumeValues;
	}

	@Override
	public BCiCustomerPerformanceReportDataOTO getCustomerPerformanceReportData(
			BCiSessionUser aSessionUser,
			Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcDataId mandantId = aSessionUser.getCurrentMandantId();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(aSessionUser, false);
		Date startDateOfPreviousYear = BCsCommonUtils.resolveStartDateOfPreviousYear(
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		/* Customer performance */

		BCiDataFilterITO<?> filter = BCsFilterUtils.createFilter(null, null, -1, -1);

		List<BCiCustomerPerformanceItemOTO> customerPerformanceItemList = customerDAO.getCustomerPerformanceItemList(
				mandantId,
				customerSecurityCondition.getDealerIds(),
				customerSecurityCondition.getIsDealerBroker(),
				customerSecurityCondition.getExcludedCustomerIds(),
				customerSecurityCondition.getCustomerDealerConditions(),
				SUPPORTED_CUSTOMER_TYPES,
				null,
				startDateOfPreviousYear,
				filter,
				true);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		int currentMonth = calendar.get(Calendar.MONTH);
		int currentYear = calendar.get(Calendar.YEAR);
		Integer currentQuarter = BCsCommonUtils.resolveQuarter(currentMonth + 1);

		/* Car bonus application */
		calendar.set(aYear, Calendar.JANUARY, 1);
		Date yearStart = BCsDateTimeUtils.getStartOfMonth(calendar);

		calendar.set(Calendar.MONTH, Calendar.DECEMBER);
		Date yearEnd = BCsDateTimeUtils.getEndOfMonth(calendar);

		List<BCiCarBonusApplicationExternalCarItemOTO> carBonusApplicationList = carDAO.getCarBonusApplicationExternalCarItemList(
				mandantId,
				yearStart,
				yearEnd);

		BCiCustomerPerformanceReportDataOTO customerPerformanceReportDataOTO = customerPerformanceTOHelper.fillCustomerPerformanceReportData(
				new BCcgdCustomerPerformanceReportDataOTO(),
				aSessionUser.getCurrentMandant(),
				aYear,
				customerPerformanceItemList,
				currentQuarter,
				currentYear,
				carBonusApplicationList);

		return customerPerformanceReportDataOTO;
	}

	/**
	 * <p>
	 * Title: {@link BCcDistributedDeltaValue}
	 * </p>
	 * <p>
	 * Description: Supportive class
	 * </p>
	 */
	private static class BCcDistributedDeltaValue {

		private final int index;
		private final double value;

		/**
		 * Constructs {@link BCcDistributedDeltaValue}
		 *
		 * @param aIndex the index
		 * @param aValue the value
		 */
		BCcDistributedDeltaValue(int aIndex, double aValue) {
			super();
			index = aIndex;
			value = aValue;
		}

		public int getIndex() {
			return index;
		}

		public double getValue() {
			return value;
		}

	}

	/**
	 * <p>
	 * Title: {@link BCcDistributedDeltaValueComparator}
	 * </p>
	 * <p>
	 * Description: Supportive comparator class
	 * </p>
	 */
	private static class BCcDistributedDeltaValueComparator implements Comparator<BCcDistributedDeltaValue> {

		@Override
		public int compare(BCcDistributedDeltaValue aO1, BCcDistributedDeltaValue aO2) {
			if (aO1.getValue() < aO2.getValue()) {
				return 1;
			}
			else if (aO1.getValue() > aO2.getValue()) {
				return -1;
			}
			return 0;
		}
	}

}
