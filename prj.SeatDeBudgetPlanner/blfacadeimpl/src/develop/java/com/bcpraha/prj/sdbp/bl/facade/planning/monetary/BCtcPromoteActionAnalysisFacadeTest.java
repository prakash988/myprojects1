package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCcDayMonthYear;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.analysis.BCcPromoteActionAnalysisExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.analysis.BCcPromoteActionAnalysisFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.analysis.BCiPromoteActionAnalysisFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCcgdPromoteActionAnalysisFilterBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCcgdPromoteActionAnalysisFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCnPromoteActionAnalysisType;

/**
 * <p>
 * Title: {@link BCtcPromoteActionAnalysisFacadeTest}
 * </p>
 * <p>
 * Description: Promote action analysis facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 31.3.2023
 */
public class BCtcPromoteActionAnalysisFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiPromoteActionAnalysisFacade promoteActionAnalysisFacade;

	private final BCiPromoteActionAnalysisFacadeTestParameter promoteActionAnalysisFacadeTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		//[0]
		parameterBag.add(new BCcPromoteActionAnalysisFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCnPromoteActionAnalysisType.PROMOTE_ACTION,
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 1, 2022), TimeZone.getDefault(), Locale.getDefault()),
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 3, 2022), TimeZone.getDefault(), Locale.getDefault()),
				2022,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				0,
				new BCcPromoteActionAnalysisExpectedExceptions(null, null)));

		//[1]
		parameterBag.add(new BCcPromoteActionAnalysisFacadeTestParameter(
				BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ,
				BCnPromoteActionAnalysisType.CAR_MODEL,
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 1, 2022), TimeZone.getDefault(), Locale.getDefault()),
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 3, 2022), TimeZone.getDefault(), Locale.getDefault()),
				2022,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				0,
				new BCcPromoteActionAnalysisExpectedExceptions(null, null)));

		//[2]
		parameterBag.add(new BCcPromoteActionAnalysisFacadeTestParameter(
				BCsTestUserHelper.PROMOTION_NOVAK,
				BCnPromoteActionAnalysisType.OVERALL_OVERVIEW,
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 1, 2019), TimeZone.getDefault(), Locale.getDefault()),
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 3, 2019), TimeZone.getDefault(), Locale.getDefault()),
				2019,
				null,
				null,
				null,
				null,
				BCsFacadeTestUtils.createPlanningSheetId(6001L),
				BCsFacadeTestUtils.createPlanningSheetId(6001L),
				Map.of(
						BCnCarBrand.SEAT,
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCnCarBrand.CUPRA,
						BCsFacadeTestUtils.createBaselineBudgetId(192L)),
				11,
				new BCcPromoteActionAnalysisExpectedExceptions(null, null)));

		//[3]
		parameterBag.add(new BCcPromoteActionAnalysisFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCnPromoteActionAnalysisType.PROMOTE_ACTION,
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 1, 2022), TimeZone.getDefault(), Locale.getDefault()),
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 3, 2022), TimeZone.getDefault(), Locale.getDefault()),
				2022,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				0,
				new BCcPromoteActionAnalysisExpectedExceptions(null, null)));

		//[4]
		parameterBag.add(new BCcPromoteActionAnalysisFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCnPromoteActionAnalysisType.CAR_MODEL,
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 1, 2022), TimeZone.getDefault(), Locale.getDefault()),
				BCsDateTimeUtils.convertDayMonthYearToDate(new BCcDayMonthYear(1, 3, 2022), TimeZone.getDefault(), Locale.getDefault()),
				2022,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				0,
				new BCcPromoteActionAnalysisExpectedExceptions(null, null)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcPromoteActionAnalysisFacadeTest}
	 *
	 * @param aPromoteActionAnalysisFacadeTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcPromoteActionAnalysisFacadeTest(BCiPromoteActionAnalysisFacadeTestParameter aPromoteActionAnalysisFacadeTestParameter) {
		super();
		promoteActionAnalysisFacadeTestParameter = aPromoteActionAnalysisFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return promoteActionAnalysisFacadeTestParameter;
	}

	/* Promote action analysis */

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getPromoteActionAnalysisFilter(BCnPromoteActionAnalysisType, BCiPromoteActionAnalysisFilterITO)}
	 */
	@Test
	public void testGetPromoteActionAnalysisFilter() {

		BCiPromoteActionAnalysisFilterITO promoteActionAnalysisFilterITO = resolveFilterITO(promoteActionAnalysisFacadeTestParameter);

		BCiMethodCallResult<BCiPromoteActionAnalysisFilterOTO> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getPromoteActionAnalysisFilter(
						promoteActionAnalysisFacadeTestParameter.getPromoteActionAnalysisType(),
						promoteActionAnalysisFilterITO
				),
				promoteActionAnalysisFacadeTestParameter.getPromoteActionAnalysisExpectedExceptions().getExpectedGetPromoteActionAnalysisReportException()
		);

		if (result.isTestSkipped()) {
			return;
		}

		BCiPromoteActionAnalysisFilterOTO promoteActionAnalysisFilterOTO = result.getResult();
		Assert.assertNotNull(promoteActionAnalysisFilterOTO);
		Assert.assertNotNull(promoteActionAnalysisFilterOTO.getBaselineBudgetList());
		Assert.assertFalse(promoteActionAnalysisFilterOTO.getBaselineBudgetList().isEmpty());
	}

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getPromoteActionAnalysisData(BCnPromoteActionAnalysisType, BCiPromoteActionAnalysisFilterITO)}
	 */
	@Test
	public void testGetPromoteActionAnalysisData() {

		BCiPromoteActionAnalysisFilterITO promoteActionAnalysisFilterITO = resolveFilterITO(promoteActionAnalysisFacadeTestParameter);

		BCiMethodCallResult<BCiPromoteActionAnalysisDataOTO> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getPromoteActionAnalysisData(
						promoteActionAnalysisFacadeTestParameter.getPromoteActionAnalysisType(),
						promoteActionAnalysisFilterITO
				),
				promoteActionAnalysisFacadeTestParameter.getPromoteActionAnalysisExpectedExceptions().getExpectedGetPromoteActionAnalysisReportException()
		);

		if (result.isTestSkipped()) {
			return;
		}

		BCiPromoteActionAnalysisDataOTO promoteActionAnalysisDataOTO = result.getResult();
		Assert.assertNotNull(promoteActionAnalysisDataOTO);
		Assert.assertNotNull(promoteActionAnalysisDataOTO.getTotalItem());
		Assert.assertNotNull(promoteActionAnalysisDataOTO.getItemList());
		Assert.assertEquals(
				promoteActionAnalysisDataOTO.getItemList().size(),
				promoteActionAnalysisFacadeTestParameter.getExpectedPromoteActionAnalysisItemCount());
	}

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getPromoteActionAnalysisReport(BCnPromoteActionAnalysisType, BCiPromoteActionAnalysisFilterITO)}
	 */
	@Test
	public void testGetPromoteActionAnalysisReport() {

		BCiPromoteActionAnalysisFilterITO promoteActionAnalysisFilterITO = resolveFilterITO(promoteActionAnalysisFacadeTestParameter);

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getPromoteActionAnalysisReport(
						promoteActionAnalysisFacadeTestParameter.getPromoteActionAnalysisType(),
						promoteActionAnalysisFilterITO
				),
				promoteActionAnalysisFacadeTestParameter.getPromoteActionAnalysisExpectedExceptions().getExpectedGetPromoteActionAnalysisReportException()
		);

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId documentId = result.getResult();
		Assert.assertNotNull(documentId);
	}

	private BCiPromoteActionAnalysisFilterITO resolveFilterITO(
			BCiPromoteActionAnalysisFacadeTestParameter aPromoteActionAnalysisTestParameter) {

		Map<BCnCarBrand, BCcDataId> baselineBudgetMap = aPromoteActionAnalysisTestParameter.getBaselineBudgetMap();
		List<BCiPromoteActionAnalysisFilterBaselineBudgetITO> baselineBudgetList;
		if (baselineBudgetMap == null) {
			baselineBudgetList = null;
		}
		else {
			baselineBudgetList = baselineBudgetMap.entrySet().stream()
					.map(e -> {
						BCcgdPromoteActionAnalysisFilterBaselineBudgetITO baselineBudgetITO = new BCcgdPromoteActionAnalysisFilterBaselineBudgetITO();
						baselineBudgetITO.setCarBrand(e.getKey());
						baselineBudgetITO.setBaselineBudgetId(e.getValue());
						return baselineBudgetITO;
					})
					.collect(Collectors.toList());
		}

		BCcgdPromoteActionAnalysisFilterITO promoteActionAnalysisFilterITO = new BCcgdPromoteActionAnalysisFilterITO();
		promoteActionAnalysisFilterITO.setPlanningSheetAId(aPromoteActionAnalysisTestParameter.getPlanningSheetAId());
		promoteActionAnalysisFilterITO.setPlanningSheetBId(aPromoteActionAnalysisTestParameter.getPlanningSheetBId());
		promoteActionAnalysisFilterITO.setBaselineBudgetList(baselineBudgetList);
		promoteActionAnalysisFilterITO.setCarModelIdList(aPromoteActionAnalysisTestParameter.getCarModelId() == null
				? null
				: List.of(aPromoteActionAnalysisTestParameter.getCarModelId()));
		promoteActionAnalysisFilterITO.setCustomerCategoryIdList(aPromoteActionAnalysisTestParameter.getCustomerCategoryId() == null
				? null
				: List.of(aPromoteActionAnalysisTestParameter.getCustomerCategoryId()));
		promoteActionAnalysisFilterITO.setDataSourceTypeList(aPromoteActionAnalysisTestParameter.getDataSourceType() == null
				? null
				: List.of(aPromoteActionAnalysisTestParameter.getDataSourceType()));
		promoteActionAnalysisFilterITO.setPromoteActionIdList(aPromoteActionAnalysisTestParameter.getPromoteActionId() == null
				? null
				: List.of(aPromoteActionAnalysisTestParameter.getPromoteActionId()));
		promoteActionAnalysisFilterITO.setPromoteActionTypeGroupIdList(null);
		promoteActionAnalysisFilterITO.setSelectedItemIdList(null);
		promoteActionAnalysisFilterITO.setShowOnlySelectedItems(false);
		promoteActionAnalysisFilterITO.setValidSince(aPromoteActionAnalysisTestParameter.getValidSince());
		promoteActionAnalysisFilterITO.setValidUntil(aPromoteActionAnalysisTestParameter.getValidUntil());

		return promoteActionAnalysisFilterITO;
	}

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getAvailablePlanningSheetList(Integer, List)}
	 */
	@Test
	public void testGetAvailablePlanningSheetList() {

		BCiMethodCallResult<List<BCiPlanningSheetKeyValueOTO>> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getAvailablePlanningSheetList(
						promoteActionAnalysisFacadeTestParameter.getYear(), null));

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiPlanningSheetKeyValueOTO> availablePlanningSheetList = result.getResult();
		Assert.assertNotNull(availablePlanningSheetList);
		if (BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(promoteActionAnalysisFacadeTestParameter.getPromoteActionAnalysisType())) {
			Assert.assertTrue(availablePlanningSheetList.size() > 0);
		}
	}

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getAvailableBaselineBudgetList(Integer, BCnCarBrand)}
	 */
	@Test
	public void testGetAvailableBaselineBudgetList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getAvailableBaselineBudgetList(
						promoteActionAnalysisFacadeTestParameter.getYear(),
						BCnCarBrand.SEAT));

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availableBaselineBudgetList = result.getResult();
		Assert.assertNotNull(availableBaselineBudgetList);
		if (BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(promoteActionAnalysisFacadeTestParameter.getPromoteActionAnalysisType())) {
			Assert.assertTrue(availableBaselineBudgetList.size() > 0);
		}
	}

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getAvailablePromoteActionList(Date, Date, List)}
	 */
	@Test
	public void testGetAvailablePromoteActionList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getAvailablePromoteActionList(
						promoteActionAnalysisFacadeTestParameter.getValidSince(),
						promoteActionAnalysisFacadeTestParameter.getValidUntil(),
						null));

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoteActionList = result.getResult();
		Assert.assertNotNull(availablePromoteActionList);
    /* HPTASK roman.kunovsky 18.05.2023 14:00 Validate the condition and the data */
//		if (BCnPromoteActionAnalysisType.CAR_MODEL.equals(promoteActionAnalysisFacadeTestParameter.getPromoteActionAnalysisType())) {
//			Assert.assertTrue(availablePromoteActionList.size() > 0);
//		}
	}

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getAvailableCarModelList(Integer)}
	 */
	@Test
	public void testGetAvailableCarModelList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getAvailableCarModelList(promoteActionAnalysisFacadeTestParameter.getYear()));

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoteActionList = result.getResult();
		Assert.assertNotNull(availablePromoteActionList);
		Assert.assertTrue(availablePromoteActionList.size() > 0);

	}

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getAvailableCustomerCategoryList(Integer)}
	 */
	@Test
	public void testGetAvailableCustomerCategoryList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getAvailableCustomerCategoryList(promoteActionAnalysisFacadeTestParameter.getYear()));

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoteActionList = result.getResult();
		Assert.assertNotNull(availablePromoteActionList);
		Assert.assertTrue(availablePromoteActionList.size() > 0);

	}

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getAvailablePromoteActionTypeGroupList()}
	 */
	@Test
	public void testGetAvailablePromoteActionTypeGroupList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getAvailablePromoteActionTypeGroupList());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoteActionList = result.getResult();
		Assert.assertNotNull(availablePromoteActionList);
		Assert.assertTrue(availablePromoteActionList.size() > 0);

	}

	/**
	 * Tests {@link BCiPromoteActionAnalysisFacade#getAvailableDataSourceTypeList()}
	 */
	@Test
	public void testGetAvailableDataSourceTypeList() {

		BCiMethodCallResult<List<BCnDataSourceType>> result = BCsAssert.assertMethodCall(
				() -> promoteActionAnalysisFacade.getAvailableDataSourceTypeList());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCnDataSourceType> availablePromoteActionList = result.getResult();
		Assert.assertNotNull(availablePromoteActionList);
		Assert.assertTrue(availablePromoteActionList.size() > 0);

	}
}
