package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCigdExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.competition.sales.BCcSalesExpectedExceptions;
import com.bcpraha.prj.sdsc.bl.facade.competition.sales.BCcSalesTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.competition.sales.BCiSalesTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.BCiCompetitionSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;

/**
 * <p>
 * Title: {@link BCtcSalesFacadeTest}
 * </p>
 * <p>
 * Description: Test Sales facade.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/10/2019 4:55 PM
 */
public class BCtcSalesFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiSalesTestParameter salesTestParameter;

	@Autowired
	private BCiSalesFacade salesFacade;

	/**
	 * @param aBCiSalesTestParameter test parameter.
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSalesFacadeTest(BCiSalesTestParameter aBCiSalesTestParameter) {
		super();
		salesTestParameter = aBCiSalesTestParameter;
	}

	/**
	 * Data provider.
	 *
	 * @return list of data to test.
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnWidgetType> expectedSalesWidgetListForAdministrators = Stream.of(
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
				BCnWidgetType.SALES_RATING_OVERVIEW).collect(
				Collectors.toList());

		List<BCnWidgetType> expectedSalesWidgetListForSalesman = Stream.of(BCnWidgetType.SALES_RATING_OVERVIEW).collect(Collectors.toList());

		// [0]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
						BCsFacadeTestUtils.createCompetitionId(56L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(540012L),
						BCsFacadeTestUtils.createDistrictId(1L),
						BCsFacadeTestUtils.createRegionId(2L),
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.DISTRICT,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForAdministrators,
						new BCcSalesExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null)
				)
		);

		// [1]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
						BCsFacadeTestUtils.createCompetitionId(56L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(540012L),
						BCsFacadeTestUtils.createDistrictId(1L),
						BCsFacadeTestUtils.createRegionId(2L),
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.REGION,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForAdministrators,
						new BCcSalesExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null)
				)
		);

		// [2]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
						BCsFacadeTestUtils.createCompetitionId(56L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(540012L),
						BCsFacadeTestUtils.createDistrictId(1L),
						BCsFacadeTestUtils.createRegionId(2L),
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
				)
		);

		// [3]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
				)
		);

		// [4]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
				)
		);

		// [5]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
				)
		);

		// [6]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
				)
		);

		// [7]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.SERVICE_MANAGER_HASLER,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)
				)
		);

		// [8]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)
				)
		);

		// [9]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)
				)
		);

		// [10]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)
				)
		);

		// [11]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)
				)
		);

		// [12]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.SPARE_PARTS_HASTIE,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)
				)
		);

		// [13]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
						BCsFacadeTestUtils.createCompetitionId(56L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.SALESMAN,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForSalesman,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)
				)
		);

		// [14]
		parameterBag.add(new BCcSalesTestParameter(
						BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
						BCsFacadeTestUtils.createCompetitionId(56L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(540012L),
						BCsFacadeTestUtils.createDistrictId(1L),
						BCsFacadeTestUtils.createRegionId(2L),
						BCsFacadeTestUtils.createSaleRegistrationId(11L),
						BCnSalesRatingType.CUMULATIVE,
						BCnSalesRatingFilterType.REGION,
						"2018", "2019",
						12,
						0,
						expectedSalesWidgetListForAdministrators,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)
				)
		);

		return parameterBag.getData();
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return salesTestParameter;
	}

	/**
	 * Test the output of the function.
	 */
	@Test
	public void testGetSalesRatingOverview() {

		BCiMethodCallResult<BCiSalesRatingOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {

					BCiSalesRatingOverviewOTO salesRatingOverview = salesFacade.getSalesRatingOverview(
							salesTestParameter.getCompetitionId(),
							salesTestParameter.getSalesmanGroupDefinitionId(),
							salesTestParameter.getDistrictId(),
							salesTestParameter.getRegionId(),
							salesTestParameter.getSalesRatingType(),
							salesTestParameter.getSalesRatingFilterType(),
							null);

					return salesRatingOverview;

				}, salesTestParameter.getExpectedExceptions().getExpectedSalesRatingOverviewException());

		if (!methodCallResult.isTestSkipped()) {
			BCiSalesRatingOverviewOTO salesRatingOverviewOTO = methodCallResult.getResult();
			Assert.assertNotNull(salesRatingOverviewOTO.getOverviewItemList());
			Assert.assertEquals(salesTestParameter.getExpectedCurrentEvaluationPeriod(), salesRatingOverviewOTO.getCurrentEvaluationPeriod());
			Assert.assertEquals(salesTestParameter.getExpectedComparedEvaluationPeriod(), salesRatingOverviewOTO.getComparedEvaluationPeriod());
			Assert.assertEquals(
					salesTestParameter.getExpectedOverviewItemCount(),
					Integer.valueOf(salesRatingOverviewOTO.getOverviewItemList().size()));
		}
	}

	/**
	 * Test {@link BCiSalesFacade#modifyCompetitionSalesRatingViewConfiguration(BCcDataId, BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyCompetitionSalesRatingViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = salesFacade.modifyCompetitionSalesRatingViewConfiguration(
						salesTestParameter.getCompetitionId(),
						BCsTestViewConfigurationHelper.createCompetitionSaleRegistrationListViewConfiguration());
				return viewConfigurationOTO;
			}, salesTestParameter.getExpectedSalesWidgetList());

			return null;

		}, salesTestParameter.getExpectedExceptions().getExpectedCompetitionSalesRatingViewConfigurationModificationException());
	}

	/**
	 * Test {@link BCiSalesFacade#getSaleRegistrationBrowseView(BCcDataId, BCiDataFilterITO)}    }
	 */
	@Test
	public void testGetSaleRegistrationBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {

						BCigdExportDataFilterITO<?> filter =
								BCsFilterUtils.createDefaultExportDataFilter(
										new String[] { BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_NAME },
										null);

						BCiCompetitionSaleRegistrationBrowseViewOTO competitionSaleRegistrationBrowseViewOTO =
								salesFacade.getSaleRegistrationBrowseView(salesTestParameter.getCompetitionId(), filter);
						return competitionSaleRegistrationBrowseViewOTO;

					}, salesTestParameter.getExpectedSaleRegistrationBrowseItemCount());

					return null;
				},
				salesTestParameter.getExpectedExceptions().getExpectedSaleRegistrationBrowseViewException());
	}

	/**
	 * Test {@link BCiSalesFacade#getSaleRegistrationBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSaleRegistrationBrowseExportAsyncProcess() {

		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_NAME },
						null);

		assertDataGenerationAsyncMethodCall(
				() -> salesFacade.getSaleRegistrationBrowseExportAsyncProcess(salesTestParameter.getCompetitionId(), filter),
				salesTestParameter.getExpectedExceptions().getExpectedSaleRegistrationBrowseViewException());
	}

	/**
	 * Test {@link BCiSalesFacade#getSaleRegistrationStatistics(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetSaleRegistrationStatistics() {

		BCiMethodCallResult<BCiSaleRegistrationStatisticsOTO> methodCallResult = BCsAssert.assertMethodCall(() -> {

			BCiSaleRegistrationStatisticsOTO saleRegistrationStatisticsOTO = salesFacade.getSaleRegistrationStatistics(
					salesTestParameter.getCompetitionId(),
					salesTestParameter.getSaleRegistrationId());

			return saleRegistrationStatisticsOTO;

		}, salesTestParameter.getExpectedExceptions().getExpectedSaleRegistrationStatisticsViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSaleRegistrationStatisticsOTO saleRegistrationStatisticsOTO = methodCallResult.getResult();
		Assert.assertNotNull(saleRegistrationStatisticsOTO);

		List<BCiSaleRegistrationStatisticsItemOTO> itemList = saleRegistrationStatisticsOTO.getItemList();

		Assert.assertNotNull(itemList);
		Assert.assertEquals(itemList.size(), 1);
		Assert.assertEquals(itemList.get(0).getCompetitionId(), salesTestParameter.getCompetitionId());

	}

	/**
	 * Tests {@link BCiSalesFacade#getInvalidSaleRegistrationReportAsyncProcess(BCcDataId)}  }
	 */
	@Test
	public void testGetInvalidSaleRegistrationReportAsyncProcess() {

		assertDataGenerationAsyncMethodCall(
				() -> salesFacade.getInvalidSaleRegistrationReportAsyncProcess(salesTestParameter.getCompetitionId()),
				salesTestParameter.getExpectedExceptions().getExpectedInvalidSaleRegistrationReportGenerationException());
	}
}
