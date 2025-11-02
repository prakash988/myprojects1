package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsBudgetAnalysisFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: budget analysis facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/12/2021 1:03 PM
 */
public final class BCsBudgetAnalysisFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcBudgetAnalysisExpectedExceptions accessDeniedExpectedExceptions = new BCcBudgetAnalysisExpectedExceptions(AccessDeniedException.class);

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcBudgetAnalysisTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createBudgetAnalysisId(191L),
				BCsFacadeTestUtils.createPromoteActionId(7L),
				BCsFacadeTestUtils.createPromoteActionVersionId(71L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(50002000L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
				null,
				null,
				BCsFacadeTestUtils.createPlanningYearId(19L),
				parseDate("2019-01-01 00:00:00.000"),
				parseDate("2019-09-01 01:01:01.000"),
				true,
				true,
				BCnCarBrand.SEAT,
				BCnBudgetAnalysisPromoteActionVersionSelectionType.LAST,
				BCnDataSourceType.SOLD_DEMO_CARS,
				BCsFacadeTestUtils.createBaselineBudgetId(191L),
				BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET,
				null,
				BCnDataSourceType.WHOLESALE,
				BCsFacadeTestUtils.createBaselineBudgetId(191L),
				BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET,
				null,
				parseDate("2010-01-01 00:00:00.000"),
				parseDate("2020-01-01 01:01:01.000"),
				BCnBudgetAnalysisType.MONETARY,
				BCnBudgetAnalysisGroupingType.PROMOTE_ACTION,
				BCnBudgetAnalysisKpiType.TOTAL_AMOUNT,
				5,
				0,
				3,
				1,
				4,
				3,
				0,
				11,
				11,
				1,
				3,
				3,
				BCsCommonConsts.IS_BUDGET_ANALYSIS_ENABLED ? new BCcBudgetAnalysisExpectedExceptions(null) : accessDeniedExpectedExceptions)
		);

		// [1]
		parameterBag.add(new BCcBudgetAnalysisTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createBudgetAnalysisId(192L),
				BCsFacadeTestUtils.createPromoteActionId(7L),
				BCsFacadeTestUtils.createPromoteActionVersionId(71L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(100601L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(220001L),
				BCsFacadeTestUtils.createCarModelId(5L),
				BCsFacadeTestUtils.createCustomerCategoryId(11L),
				BCsFacadeTestUtils.createPlanningYearId(20L),
				parseDate("2019-01-10 00:00:00.000"),
				parseDate("2019-10-10 00:00:00.000"),
				true,
				false,
				BCnCarBrand.CUPRA,
				BCnBudgetAnalysisPromoteActionVersionSelectionType.PUBLISHED,
				BCnDataSourceType.DELIVERY_TO_CUSTOMER,
				null,
				BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE,
				BigDecimal.valueOf(20),
				BCnDataSourceType.PRODUCTION,
				null,
				BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE,
				BigDecimal.valueOf(20),
				parseDate("2012-08-01 00:00:00.000"),
				parseDate("2016-08-01 00:00:00.000"),
				BCnBudgetAnalysisType.PENETRATION,
				BCnBudgetAnalysisGroupingType.PROMOTE_ACTION,
				BCnBudgetAnalysisKpiType.PENETRATION_CAR_COUNT,
				5,
				0,
				3,
				1,
				4,
				0,
				3,
				0,
				11,
				0,
				3,
				3,
				BCsCommonConsts.IS_BUDGET_ANALYSIS_ENABLED ? new BCcBudgetAnalysisExpectedExceptions(null) : accessDeniedExpectedExceptions)
		);

		// [2]
		parameterBag.add(new BCcBudgetAnalysisTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createBudgetAnalysisId(192L),
				BCsFacadeTestUtils.createPromoteActionId(7L),
				BCsFacadeTestUtils.createPromoteActionVersionId(71L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(33301L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(50010000L),
				BCsFacadeTestUtils.createCarModelId(66L),
				null,
				BCsFacadeTestUtils.createPlanningYearId(21L),
				parseDate("2012-08-01 00:00:00.000"),
				parseDate("2020-12-31 23:59:59.000"),
				false,
				true,
				BCnCarBrand.CUPRA,
				BCnBudgetAnalysisPromoteActionVersionSelectionType.LAST,
				BCnDataSourceType.SOLD_DEMO_CARS,
				null,
				BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE,
				BigDecimal.valueOf(20),
				BCnDataSourceType.WHOLESALE,
				null,
				BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE,
				BigDecimal.valueOf(20),
				parseDate("2019-08-01 00:00:00.000"),
				BCsDateTimeUtils.createCurrentDate(),
				BCnBudgetAnalysisType.PENETRATION,
				BCnBudgetAnalysisGroupingType.PROMOTE_ACTION,
				BCnBudgetAnalysisKpiType.PENETRATION_PERCENTAGE,
				5,
				0,
				3,
				1,
				4,
				0,
				2,
				0,
				11,
				1,
				3,
				3,
				BCsCommonConsts.IS_BUDGET_ANALYSIS_ENABLED ? new BCcBudgetAnalysisExpectedExceptions(
						null,
						null,
						null,
						IllegalArgumentException.class,  // validSince, validUntil dates are for wrong years
						IllegalArgumentException.class,
						null,
						null,
						null,
						null,
						IllegalArgumentException.class) : accessDeniedExpectedExceptions)
		);

		// [3]
		parameterBag.add(new BCcBudgetAnalysisTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createBudgetAnalysisId(192L),
				BCsFacadeTestUtils.createPromoteActionId(7L),
				BCsFacadeTestUtils.createPromoteActionVersionId(71L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(33502L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(33502L),
				null,
				BCsFacadeTestUtils.createCustomerCategoryId(43L),
				BCsFacadeTestUtils.createPlanningYearId(20L),
				parseDate("2019-09-01 00:00:00.000"),
				parseDate("2019-09-01 00:00:00.000"),
				false,
				true,
				BCnCarBrand.SEAT,
				BCnBudgetAnalysisPromoteActionVersionSelectionType.PUBLISHED,
				BCnDataSourceType.PRODUCTION,
				null,
				BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE,
				BigDecimal.valueOf(20),
				BCnDataSourceType.PRODUCTION,
				null,
				BCnBudgetAnalysisMonetaryBasisType.PENETRATION_PERCENTAGE,
				BigDecimal.valueOf(20),
				parseDate("2019-09-01 00:00:00.000"),
				parseDate("2019-12-31 23:59:59.000"),
				BCnBudgetAnalysisType.PENETRATION,
				BCnBudgetAnalysisGroupingType.CAR_MODEL,
				BCnBudgetAnalysisKpiType.PENETRATION_CAR_COUNT,
				5,
				0,
				3,
				1,
				4,
				0,
				0,
				8,
				11,
				1,
				3,
				3,
				BCsCommonConsts.IS_BUDGET_ANALYSIS_ENABLED ? new BCcBudgetAnalysisExpectedExceptions(null) : accessDeniedExpectedExceptions));

		// [4]
		parameterBag.add(new BCcBudgetAnalysisTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createBudgetAnalysisId(194L),
				null,
				BCsFacadeTestUtils.createPromoteActionVersionId(71L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(33502L),
				BCsFacadeTestUtils.createPlanningInstrumentVersionId(33502L),
				null,
				BCsFacadeTestUtils.createCustomerCategoryId(43L),
				BCsFacadeTestUtils.createPlanningYearId(20L),
				parseDate("2019-09-01 00:00:00.000"),
				parseDate("2019-09-01 00:00:00.000"),
				false,
				false,
				BCnCarBrand.SEAT,
				BCnBudgetAnalysisPromoteActionVersionSelectionType.PUBLISHED,
				BCnDataSourceType.PRODUCTION,
				null,
				BCnBudgetAnalysisMonetaryBasisType.PROMOTE_ACTION_ACTUAL,
				null,
				BCnDataSourceType.PRODUCTION,
				null,
				BCnBudgetAnalysisMonetaryBasisType.PROMOTE_ACTION_ACTUAL,
				null,
				parseDate("2019-09-01 00:00:00.000"),
				parseDate("2019-12-31 23:59:59.000"),
				BCnBudgetAnalysisType.UPE,
				BCnBudgetAnalysisGroupingType.PROMOTE_ACTION,
				BCnBudgetAnalysisKpiType.UPE,
				5,
				0,
				3,
				1,
				4,
				0,
				0,
				8,
				11,
				1,
				3,
				3,
				BCsCommonConsts.IS_BUDGET_ANALYSIS_ENABLED ? new BCcBudgetAnalysisExpectedExceptions(null) : accessDeniedExpectedExceptions)
		);

		return parameterBag.getData();
	}

	private static Date parseDate(String aDateTimeString) {
		Date date;
		try {
			date = BCsDateTimeUtils.parseDatetimeStringInDefaultFormat(aDateTimeString);
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}
		return date;
	}

}
