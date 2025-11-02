package com.bcpraha.prj.sdsc.bl.facade.sales;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCigdExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationForceValidationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationForceValidationItemITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationItemITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationSearchResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationForceValidationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationForceValidationItemITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSaleRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;

/**
 * <p>
 * Title: {@link BCtcSaleRegistrationFacadeTest}
 * </p>
 * <p>
 * Description: Test case for the BCiSaleRegistrationFacade.getSalesRatingOverview method.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/18/2019 12:43 PM
 */
public class BCtcSaleRegistrationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiSalesRegistrationTestParameter saleRegistrationTestParameter;

	@Autowired
	private BCiSaleRegistrationFacade saleRegistrationFacade;

	/**
	 * @param aTestParameter test parameter.
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSaleRegistrationFacadeTest(BCiSalesRegistrationTestParameter aTestParameter) {
		super();
		saleRegistrationTestParameter = aTestParameter;
	}

	/**
	 * @return user data to be tested.
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						BCsFacadeTestUtils.createSalesmanId(1000103L),
						BCnSaleRegistrationType.MANUAL,
						"867452",
						2011,
						null,
						false,
						true,
						0),
				0,
				6,
				6,
				"867452",
				2011,
				null,
				new BCcSalesRegistrationExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						BCsCommonConsts.IS_SALE_REGISTRATION_FORCE_VALIDATION_DATA_ENABLED ? null : AccessDeniedException.class,
						BCsCommonConsts.IS_SALE_REGISTRATION_FORCE_VALIDATION_DATA_ENABLED ? null : AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [1]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				null,
				BCsFacadeTestUtils.createDistrictId(1L),
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.DISTRICT,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						BCsFacadeTestUtils.createSalesmanId(1000103L),
						BCnSaleRegistrationType.MANUAL,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [2]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				11,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class
				),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [3]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"827462",
						2018,
						null,
						false,
						true,
						0),
				14,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [4]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [5]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [6]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN, 12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [7]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [8]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [9]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN, 12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [10]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN, 12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [11]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [12]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [13]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				null,
				null,
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.SALESMAN,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.NADIN_SALESMAN_CAR,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		// [14]
		parameterBag.add(new BCcSaleRegistrationTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				null,
				BCsFacadeTestUtils.createDistrictId(1L),
				null,
				BCsFacadeTestUtils.createSaleRegistrationId(11L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCnSalesRatingType.CUMULATIVE,
				BCnSalesRatingFilterType.DISTRICT,
				12,
				new BCcSaleRegistrationCreationTestParameter(
						null,
						BCnSaleRegistrationType.MANUAL,
						"867462",
						2018,
						null,
						false,
						true,
						0),
				0,
				0,
				0,
				"867462",
				2018,
				null,
				new BCcSalesRegistrationExpectedExceptions(AccessDeniedException.class),
				BCnSaleRatingCarBrandFilter.ALL)
		);

		return parameterBag.getData();
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return saleRegistrationTestParameter;
	}

	/**
	 * Tests {@link BCiSaleRegistrationFacade#getSalesRatingOverview(
	 *BCcDataId, BCcDataId, BCcDataId, BCnSalesRatingType, BCnSalesRatingFilterType, BCnSaleRatingCarBrandFilter)}
	 */
	@Test
	public void testGetSalesRatingOverview() {

		BCiMethodCallResult<BCiSalesRatingOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {

					BCiSalesRatingOverviewOTO salesRatingOverviewOTO = saleRegistrationFacade.getSalesRatingOverview(
							saleRegistrationTestParameter.getSalesmanGroupDefinitionId(),
							saleRegistrationTestParameter.getDistrictId(),
							saleRegistrationTestParameter.getRegionId(),
							saleRegistrationTestParameter.getSalesRatingType(),
							saleRegistrationTestParameter.getSalesRatingFilterType(),
							saleRegistrationTestParameter.getSaleRatingCarBrandFilter()
					);
					return salesRatingOverviewOTO;

				}, saleRegistrationTestParameter.getExpectedExceptions().getExpectedSalesRatingOverviewException());

		if (!methodCallResult.isTestSkipped()) {
			BCiSalesRatingOverviewOTO salesRatingOverviewOTO = methodCallResult.getResult();

			Assert.assertEquals(
					salesRatingOverviewOTO.getOverviewItemList().size(),
					saleRegistrationTestParameter.getExpectedSaleRegistrationRatingOverviewItemCount().longValue()); // number of evaluated months in a year period.

			// Current evaluation period should be the current year.
			String currentYear = Integer.toString(Calendar.getInstance().get(Calendar.YEAR));
			Assert.assertEquals(salesRatingOverviewOTO.getCurrentEvaluationPeriod(), currentYear);

			// Compared evaluation period should be the previous year.
			String previousYear = Integer.toString(Calendar.getInstance().get(Calendar.YEAR) - 1);
			Assert.assertEquals(salesRatingOverviewOTO.getComparedEvaluationPeriod(), previousYear);
		}
	}

	/**
	 * Tests {@link BCiSaleRegistrationFacade#createSaleRegistration(BCiSaleRegistrationITO, boolean, BCiDataFilterITO)}
	 */
	@Test
	public void testCreateSaleRegistration() {

		BCiSaleRegistrationCreationTestParameter saleRegistrationCreationTestParameter = saleRegistrationTestParameter.getSaleRegistrationCreationTestParameter();
		if (saleRegistrationCreationTestParameter == null) {
			return;
		}

		if (saleRegistrationCreationTestParameter.getEmulatedSalesmanId() != null) {
			changeEmulatedSalesmanContext(saleRegistrationCreationTestParameter.getEmulatedSalesmanId());
		}

		BCiMethodCallResult<BCiSaleRegistrationCreationDataOTO> saleRegistrationCreationDataMethodCallResult = BCsAssert.assertMethodCall(
				() -> saleRegistrationFacade.getSaleRegistrationCreationData(),
				saleRegistrationTestParameter.getExpectedExceptions().getExpectedSaleRegistrationCreationDataViewingException());

		if (saleRegistrationCreationDataMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiSaleRegistrationCreationDataOTO saleRegistrationCreationDataOTO = saleRegistrationCreationDataMethodCallResult.getResult();

		BCigdSaleRegistrationITO saleRegistrationITO = new BCcgdSaleRegistrationITO();
		saleRegistrationITO.setSalesmanId(saleRegistrationCreationDataOTO.getSalesmanId());
		saleRegistrationITO.setSaleRegistrationType(saleRegistrationCreationTestParameter.getSaleRegistrationType());
		saleRegistrationITO.setCommissionNumber(saleRegistrationCreationTestParameter.getCommissionNumber());
		saleRegistrationITO.setCommissionYear(saleRegistrationCreationTestParameter.getCommissionYear());
		saleRegistrationITO.setVin(saleRegistrationCreationTestParameter.getVin());

		BCiMethodCallResult<BCiSaleRegistrationCreationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> saleRegistrationFacade.createSaleRegistration(
						saleRegistrationITO,
						saleRegistrationCreationTestParameter.isSkipExternalCarValidation(),
						BCsFilterUtils.createFilter()),
				saleRegistrationTestParameter.getExpectedExceptions().getExpectedSaleRegistrationCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSaleRegistrationCreationResultOTO saleRegistrationCreationResultOTO = methodCallResult.getResult();
		Assert.assertEquals(saleRegistrationCreationResultOTO.isSuccess(), saleRegistrationCreationTestParameter.isExpectedSuccess());

	}

	/**
	 * Tests {@link BCiSaleRegistrationFacade#getSaleRegistrationBrowseView(BCcDataId, Integer, BCnSaleRegistrationFilterType, BCiDataFilterITO)}
	 */
	@Test
	public void testSaleRegistrationBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {

						BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();

						BCiSaleRegistrationBrowseViewOTO saleRegistrationBrowseViewOTO = saleRegistrationFacade.getSaleRegistrationBrowseView(
								null,
								null,
								BCnSaleRegistrationFilterType.RATED_SALES,
								filter);
						return saleRegistrationBrowseViewOTO;

					}, saleRegistrationTestParameter.getExpectedSaleRegistrationBrowseViewItemCount());

					return null;

				}, saleRegistrationTestParameter.getExpectedExceptions().getExpectedSaleRegistrationBrowseExportException());
	}

	/**
	 * Tests {@link BCiSaleRegistrationFacade#getSaleRegistrationBrowseExportAsyncProcess(Integer, BCnSaleRegistrationFilterType, BCiExportDataFilterITO)}
	 */
	@Test
	public void testSaleRegistrationBrowseExport() {

		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.SALE_REGISTRATION_ID },
						null);

		assertDataGenerationAsyncMethodCall(
				() -> saleRegistrationFacade.getSaleRegistrationBrowseExportAsyncProcess(null, null, filter),
				saleRegistrationTestParameter.getExpectedExceptions().getExpectedSaleRegistrationBrowseExportException());
	}

	/**
	 * Tests {@link BCiSaleRegistrationFacade#getSaleRegistrationStatistics(BCcDataId)}
	 */
	@Test
	public void testSaleRegistrationStatistics() {

		BCiMethodCallResult<BCiSaleRegistrationStatisticsOTO> methodCallResult =
				BCsAssert.assertMethodCall(
						() -> {
							BCiSaleRegistrationStatisticsOTO saleRegistrationStatisticsOTO =
									saleRegistrationFacade.getSaleRegistrationStatistics(saleRegistrationTestParameter.getSaleRegistrationId());
							return saleRegistrationStatisticsOTO;

						}, saleRegistrationTestParameter.getExpectedExceptions().getExpectedSaleRegistrationStatisticsException()
				);

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiSaleRegistrationStatisticsOTO saleRegistrationStatisticsOTO = methodCallResult.getResult();
		Assert.assertNotNull(saleRegistrationStatisticsOTO);

		List<BCiSaleRegistrationStatisticsItemOTO> itemList = saleRegistrationStatisticsOTO.getItemList();

		Assert.assertNotNull(itemList);
		Assert.assertEquals(
				itemList.size(),
				saleRegistrationTestParameter.getExpectedSaleRegistrationStatisticsItemCount().intValue());
	}

	/**
	 * Tests {@link BCiSaleRegistrationFacade#findSaleRegistration }
	 */
	@Test
	public void testFindSaleRegistration() {

		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_NAME },
						null);

		BCsAssert.assertMethodCall(
				() -> {

					BCiSaleRegistrationSearchResultOTO saleRegistrationSearchResultOTO = saleRegistrationFacade.findSaleRegistration(
							saleRegistrationTestParameter.getCommissionNumber(),
							saleRegistrationTestParameter.getCommissionYear(),
							saleRegistrationTestParameter.getVin(),
							filter);

					return saleRegistrationSearchResultOTO;

				}, saleRegistrationTestParameter.getExpectedExceptions().getExpectedFindSaleRegistrationException());
	}

	/**
	 * Test {@link BCiSaleRegistrationFacade#getSaleRegistrationForceValidationData(BCcDataId)}
	 */
	@Test
	public void testGetSaleRegistrationForceValidationData() {

		BCiMethodCallResult<BCiSaleRegistrationForceValidationDataOTO> methodCallResult =
				BCsAssert.assertMethodCall(
						() -> saleRegistrationFacade.getSaleRegistrationForceValidationData(saleRegistrationTestParameter.getSaleRegistrationId()),
						saleRegistrationTestParameter.getExpectedExceptions().getExpectedSaleRegistrationForceValidationDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSaleRegistrationForceValidationDataOTO saleRegistrationForceValidationDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(saleRegistrationForceValidationDataOTO);

		List<BCiSaleRegistrationForceValidationItemOTO> saleForceValidationList =
				saleRegistrationForceValidationDataOTO.getSaleForceValidationList();

		Assert.assertNotNull(saleForceValidationList);
		Assert.assertEquals(
				saleForceValidationList.size(),
				saleRegistrationTestParameter.getExpectedSaleRegistrationForceValidationItemCount());
	}

	/**
	 * Test {@link BCiSaleRegistrationFacade#modifySaleRegistrationForceValidationData(BCiSaleRegistrationForceValidationDataITO)}
	 */
	@Test
	public void testModifySaleRegistrationForceValidationData() {

		BCigdSaleRegistrationForceValidationItemITO saleRegistrationForceValidationItemITO = new BCcgdSaleRegistrationForceValidationItemITO();
		saleRegistrationForceValidationItemITO.setCompetitionId(saleRegistrationTestParameter.getCompetitionId());
		saleRegistrationForceValidationItemITO.setForceValidation(true);
		saleRegistrationForceValidationItemITO.setDescription("TOP VERKÄUFER 2024 CUPRA");

		List<BCiSaleRegistrationForceValidationItemITO> saleRegistrationForceValidationItemList = new ArrayList<>();
		saleRegistrationForceValidationItemList.add(saleRegistrationForceValidationItemITO);

		BCigdSaleRegistrationForceValidationDataITO saleRegistrationForceValidationDataITO = new BCcgdSaleRegistrationForceValidationDataITO();
		saleRegistrationForceValidationDataITO.setSaleRegistrationId(saleRegistrationTestParameter.getSaleRegistrationId());
		saleRegistrationForceValidationDataITO.setSaleForceValidationList(saleRegistrationForceValidationItemList);

		BCsAssert.assertMethodCall(
				() -> saleRegistrationFacade.modifySaleRegistrationForceValidationData(saleRegistrationForceValidationDataITO),
				saleRegistrationTestParameter.getExpectedExceptions().getExpectedModifySaleRegistrationForceValidationDataException());

		BCiMethodCallResult<BCiSaleRegistrationForceValidationDataOTO> methodCallResult =
				BCsAssert.assertMethodCall(
						() -> saleRegistrationFacade.getSaleRegistrationForceValidationData(saleRegistrationTestParameter.getSaleRegistrationId()),
						saleRegistrationTestParameter.getExpectedExceptions().getExpectedSaleRegistrationForceValidationDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSaleRegistrationForceValidationDataOTO saleRegistrationForceValidationDataOTO = methodCallResult.getResult();

		List<BCiSaleRegistrationForceValidationItemOTO> saleRegistrationForceValidationItemOTOList = saleRegistrationForceValidationDataOTO.getSaleForceValidationList();
		Assert.assertTrue(
				saleRegistrationForceValidationItemOTOList.stream()
						.anyMatch(item -> item.getCompetitionId().equals(saleRegistrationTestParameter.getCompetitionId()) &&
								item.getDescription().equals(saleRegistrationForceValidationItemITO.getDescription())));
	}
}
