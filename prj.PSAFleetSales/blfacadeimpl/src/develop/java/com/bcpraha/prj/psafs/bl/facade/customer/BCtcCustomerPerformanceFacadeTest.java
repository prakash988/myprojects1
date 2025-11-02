package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCcgdCustomerSalesTargetITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCcgdCustomerSalesTargetItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCigdCustomerSalesTargetITO;

/**
 * <p>
 * Title: {@link BCtcCustomerPerformanceFacadeTest}
 * </p>
 * <p>
 * Description: Customer performance facade test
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
 * @date 14. 11. 2016 16:08:24
 */
public class BCtcCustomerPerformanceFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerPerformanceFacade customerPerformanceFacade;

	private final BCiCustomerPerformanceTestParameter customerPerformanceTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.setTime(BCsDateTimeUtils.createCurrentDate());
		int currentYear = calendar.get(Calendar.YEAR);

		BCcCustomerPerformanceExpectedExceptions noExpectedExceptions = new BCcCustomerPerformanceExpectedExceptions(null);
		BCcCustomerPerformanceExpectedExceptions onlyForViewExpectedExceptions = new BCcCustomerPerformanceExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null, null);
		BCcCustomerPerformanceExpectedExceptions accessDeniedExpectedExceptions = new BCcCustomerPerformanceExpectedExceptions(
				AccessDeniedException.class);

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1L),
				currentYear,
				2, noExpectedExceptions));

		// [1]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				currentYear,
				0,
				noExpectedExceptions));

		// BACK OFFICE

		// [2]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1L),
				currentYear,
				2, noExpectedExceptions));

		// [3]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				currentYear,
				0,
				noExpectedExceptions));

		// HEAD OF B2B

		// [4]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1L),
				currentYear,
				2, onlyForViewExpectedExceptions));

		// [5]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				currentYear,
				0,
				onlyForViewExpectedExceptions));

		// B2B

		// [6]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1L),
				currentYear,
				2,
				accessDeniedExpectedExceptions));

		// [7]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				currentYear,
				0,
				accessDeniedExpectedExceptions));

		// KAM

		// [8]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1L),
				currentYear,
				2,
				noExpectedExceptions));

		// [9]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				currentYear,
				0,
				noExpectedExceptions));

		// HEAD OF KAM

		// [10]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1L),
				currentYear,
				2,
				noExpectedExceptions));

		// [11]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				currentYear,
				0,
				noExpectedExceptions));

		// MANAGEMENT

		// [12]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.TEKEDERELI_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1L),
				currentYear,
				2,
				onlyForViewExpectedExceptions));

		// [13]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.TEKEDERELI_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				currentYear,
				0,
				onlyForViewExpectedExceptions));

		// DEALER

		// [14]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1L),
				currentYear,
				1,
				accessDeniedExpectedExceptions));

		// [15]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				currentYear,
				0,
				accessDeniedExpectedExceptions));

		// CUSTOMER

		// [16]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1L),
				currentYear,
				1,
				accessDeniedExpectedExceptions));

		// [17]
		parameterBag.add(new BCcCustomerPerformanceTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(1001L),
				currentYear,
				0,
				accessDeniedExpectedExceptions));

		return parameterBag.getData();

	}

	/**
	 * Constructs {@link BCtcCustomerPerformanceFacadeTest}
	 *
	 * @param aCustomerPerformanceTestParameter test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcCustomerPerformanceFacadeTest(BCiCustomerPerformanceTestParameter aCustomerPerformanceTestParameter) {
		super();
		customerPerformanceTestParameter = aCustomerPerformanceTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return customerPerformanceTestParameter;
	}

	/**
	 * Tests {@link BCiCustomerPerformanceFacade#findCustomerPerformanceOverviewUsers(String)}
	 *
	 */
	@Test
	public void testFindCustomerPerformanceOverviewUsers() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerPerformanceFacade.findCustomerPerformanceOverviewUsers(""),
				customerPerformanceTestParameter.getExpectedExceptions().getExpectedCustomerPerformanceOverviewViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		List<BCiKeyValueOTO<BCcDataId, String>> result = methodCallResult.getResult();
		Assert.assertNotNull(result);

	}

	/**
	 * Tests
	 * {@link BCiCustomerPerformanceFacade#getCustomerPerformanceOverview(com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformaceRelevantDataType, com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceCustomerType, com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceOverviewType, BCcDataId, BCcDataId, BCcDataId)
	 * )}
	 *
	 */
	@Test
	public void testGetCustomerPerformanceOverview() {

		BCiMethodCallResult<BCiCustomerPerformanceOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerPerformanceFacade.getCustomerPerformanceOverview(null, null, null, null, null, null),
				customerPerformanceTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerPerformanceOverviewOTO customerPerformanceOverviewOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerPerformanceOverviewOTO);

	}

	/**
	 * Tests
	 * {@link BCiCustomerPerformanceFacade#getCustomerPerformanceBrowseView(com.bcpraha.common.common.filter.BCiDataFilterITO)
	 * )}
	 *
	 */
	@Test
	public void testGetCustomerPerformanceBrowseView() {

		BCsAssert.assertMethodCall(() -> {

			BCiDataFilterITO<?> filter = BCsFilterUtils.createFilter();
			assertDataBrowseViewMethodCall(
					() -> customerPerformanceFacade.getCustomerPerformanceBrowseView(filter),
					customerPerformanceTestParameter.getExpectedCustomerPerformanceCount());
		}, customerPerformanceTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

	}

	/**
	 * Tests {@link BCiCustomerPerformanceFacade#getCustomerSalesTargetDetail(BCcDataId, Integer)}
	 *
	 */
	@Test
	public void testGetCustomerSalesTargetDetail() {

		BCiMethodCallResult<BCiCustomerSalesTargetDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerPerformanceFacade.getCustomerSalesTargetDetail(
						customerPerformanceTestParameter.getCustomerId(),
						customerPerformanceTestParameter.getSelectedYear()),
				customerPerformanceTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerSalesTargetDetailOTO customerSalesTargetDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerSalesTargetDetailOTO);

	}

	/**
	 * Tests
	 * {@link BCiCustomerPerformanceFacade#modifyCustomerSalesTarget(com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetITO)}
	 *
	 */
	@Test
	public void testModifyCustomerSalesTarget() {

		BCiMethodCallResult<BCiCustomerSalesTargetDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerPerformanceFacade.getCustomerSalesTargetDetail(
						customerPerformanceTestParameter.getCustomerId(),
						customerPerformanceTestParameter.getSelectedYear()),
				customerPerformanceTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerSalesTargetDetailOTO customerSalesTargetDetailOTO = methodCallResult.getResult();

		BCigdCustomerSalesTargetITO customerSalesTargetITO = new BCcgdCustomerSalesTargetITO();
		customerSalesTargetITO.setSelectedYear(customerSalesTargetDetailOTO.getSelectedYear());
		customerSalesTargetITO.setCustomerId(customerSalesTargetDetailOTO.getCustomerId());

		List<BCiCustomerSalesTargetItemOTO> salesTargetList = customerSalesTargetDetailOTO.getSalesTargetList();
		List<BCiCustomerSalesTargetItemITO> salesTargetItemList = salesTargetList.stream().filter(item -> !item.getIsTotal()).map(item -> {

			BCcgdCustomerSalesTargetItemITO customerSalesTargetItemITO = new BCcgdCustomerSalesTargetItemITO();

			customerSalesTargetItemITO.setCustomerSalesTargetId(item.getCustomerSalesTargetId());
			customerSalesTargetItemITO.setChangeTimestamp(item.getChangeTimestamp());
			customerSalesTargetItemITO.setSelectedYearTarget(100);
			customerSalesTargetItemITO.setMonth(item.getMonth());
			return customerSalesTargetItemITO;
		}).collect(Collectors.toList());

		customerSalesTargetITO.setSalesTargetList(salesTargetItemList);

		BCsAssert.assertMethodCall(
				() -> customerPerformanceFacade.modifyCustomerSalesTarget(customerSalesTargetITO),
				customerPerformanceTestParameter.getExpectedExceptions().getExpectedModificationException());

	}

	/**
	 * Tests
	 * {@link BCiCustomerPerformanceFacade#calculateMonthlyCustomerSalesTargets(Integer, com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetITO)}
	 *
	 */
	@Test
	public void testCalculateMonthlyCustomerSalesTargets() {

		BCiMethodCallResult<BCiCustomerSalesTargetDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerPerformanceFacade.getCustomerSalesTargetDetail(
						customerPerformanceTestParameter.getCustomerId(),
						customerPerformanceTestParameter.getSelectedYear()),
				customerPerformanceTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerSalesTargetDetailOTO customerSalesTargetDetailOTO = methodCallResult.getResult();

		BCigdCustomerSalesTargetITO customerSalesTargetITO = new BCcgdCustomerSalesTargetITO();
		customerSalesTargetITO.setSelectedYear(customerSalesTargetDetailOTO.getSelectedYear());
		customerSalesTargetITO.setCustomerId(customerSalesTargetDetailOTO.getCustomerId());

		List<BCiCustomerSalesTargetItemOTO> salesTargetList = customerSalesTargetDetailOTO.getSalesTargetList();
		List<BCiCustomerSalesTargetItemITO> salesTargetItemList = salesTargetList.stream().filter(item -> !item.getIsTotal()).map(item -> {

			BCcgdCustomerSalesTargetItemITO customerSalesTargetItemITO = new BCcgdCustomerSalesTargetItemITO();

			customerSalesTargetItemITO.setCustomerSalesTargetId(item.getCustomerSalesTargetId());
			customerSalesTargetItemITO.setChangeTimestamp(item.getChangeTimestamp());
			customerSalesTargetItemITO.setSelectedYearTarget(100);
			customerSalesTargetItemITO.setMonth(item.getMonth());
			return customerSalesTargetItemITO;
		}).collect(Collectors.toList());

		customerSalesTargetITO.setSalesTargetList(salesTargetItemList);

		BCsAssert.assertMethodCall(() -> {

			customerPerformanceFacade.calculateMonthlyCustomerSalesTargets(1000, customerSalesTargetITO);

		}, customerPerformanceTestParameter.getExpectedExceptions().getExpectedModificationException());

	}

}
