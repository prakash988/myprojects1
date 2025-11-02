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
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCigdExportDataFilterITO;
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
import com.bcpraha.prj.sdsc.bl.facade.competition.ranking.BCcRankingExpectedExceptions;
import com.bcpraha.prj.sdsc.bl.facade.competition.ranking.BCcRankingTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.competition.ranking.BCiRankingTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiDistrictRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRankingListDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRegionRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCtcRankingFacadeTest}
 * </p>
 * <p>
 * Description: Test case for the Ranking Facade Interface.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/19/2018 10:30 AM
 */
public class BCtcRankingFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiRankingFacade rankingFacade;

	private final BCiRankingTestParameter rankingTestParameter;

	/**
	 * Constructs {@link BCtcRankingFacadeTest}
	 *
	 * @return competition test parameter.
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnWidgetType> expectedRankingWidgetListForAdministrators = Stream.of(
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
				BCnWidgetType.COMPETITION_RANKING_LIST).collect(
				Collectors.toList());

		List<BCnWidgetType> expectedRankingWidgetListForRegularSalesman = Stream.of(BCnWidgetType.COMPETITION_RANKING_LIST).collect(
				Collectors.toList());

		// [0]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
						BCsFacadeTestUtils.createCompetitionId(52L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(520014L),
						1001,
						5,
						2,
						expectedRankingWidgetListForAdministrators,
						new BCcRankingExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null)
				));

		// [1]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForAdministrators,
						new BCcRankingExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null)
				));

		// [2]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))
		);

		// [3]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)
				));

		// [4]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)
				));

		// [5]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)
				));

		// [6]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)
				));

		// [7]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.SERVICE_MANAGER_HASLER,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(AccessDeniedException.class)
				));

		// [8]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(AccessDeniedException.class)
				));

		// [9]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(AccessDeniedException.class)
				));

		// [10]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(AccessDeniedException.class)
				));

		// [11]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(AccessDeniedException.class)
				));

		// [12]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.SPARE_PARTS_HASTIE,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(AccessDeniedException.class)
				));

		// [13]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(AccessDeniedException.class)
				));

		// [14]
		parameterBag.add(
				new BCcRankingTestParameter(
						BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
						BCsFacadeTestUtils.createCompetitionId(49L),
						BCsFacadeTestUtils.createSalesmanGroupDefinitionId(490012L),
						0,
						0,
						0,
						expectedRankingWidgetListForRegularSalesman,
						new BCcRankingExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)
				));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcRankingFacadeTest}
	 *
	 * @param aRankingTestParameter test parameters.
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcRankingFacadeTest(BCiRankingTestParameter aRankingTestParameter) {
		super();
		rankingTestParameter = aRankingTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return rankingTestParameter;
	}

	/**
	 * Tests {@link BCiRankingFacade#getRankingListData(BCcDataId)}
	 */
	/* HPTASK simon.kohout 13.10.2020 16:10 create special expected exceptions */
	@Test(enabled = false)
	public void testGetRankingListData() {

		BCiRankingListDataOTO rankingListDataOTO = rankingFacade.getRankingListData(rankingTestParameter.getCompetitionId());
		Assert.assertNotNull(rankingListDataOTO);
	}

	/**
	 * Tests {@link BCiRankingFacade#getSalesmanRankingBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSalesmanRankingBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
						BCiSalesmanRankingBrowseViewOTO salesmanRankingBrowseViewOTO = rankingFacade.getSalesmanRankingBrowseView(
								rankingTestParameter.getCompetitionId(),
								rankingTestParameter.getSalesmanGroupDefinitionId(),
								filter);
						return salesmanRankingBrowseViewOTO;

					}, rankingTestParameter.getExpectedSalesmanRankingItemCount());
					return null;
				},
				rankingTestParameter.getExpectedExceptions().getExpectedSalesmanRankingBrowseViewException());
	}

	/**
	 * Tests {@link BCiRankingFacade#getSalesmanRankingBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSalesmanRankingBrowseExportAsyncProcess() {

		BCigdExportDataFilterITO<?> filter = BCsFilterUtils.createDefaultExportDataFilter(
				new String[] { BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.POSITION },
				null);
		Assert.assertNotNull(filter);

		assertDataGenerationAsyncMethodCall(
				() -> rankingFacade.getSalesmanRankingBrowseExportAsyncProcess(
						rankingTestParameter.getCompetitionId(),
						rankingTestParameter.getSalesmanGroupDefinitionId(),
						filter),
				rankingTestParameter.getExpectedExceptions().getExpectedSalesmanRankingBrowseViewException());
	}

	/**
	 * Tests {@link BCiRankingFacade#getDistrictRankingBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetDistrictRankingBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {

						BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();

						BCiDistrictRankingBrowseViewOTO dstRankingBrowseViewOTO =
								rankingFacade.getDistrictRankingBrowseView(
										rankingTestParameter.getCompetitionId(),
										rankingTestParameter.getSalesmanGroupDefinitionId(),
										filter);

						return dstRankingBrowseViewOTO;

					}, rankingTestParameter.getExpectedDistrictRankingBrowseViewCount());

					return null;
				},
				rankingTestParameter.getExpectedExceptions().getExpectedDistrictRankingBrowseViewException());
	}

	/**
	 * Tests {@link BCiRankingFacade#getDistrictRankingBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetDistrictRankingBrowseExportAsyncProcess() {

		BCigdExportDataFilterITO<?> filter = BCsFilterUtils.createDefaultExportDataFilter(
				new String[] { BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.POSITION },
				null);
		Assert.assertNotNull(filter);

		assertDataGenerationAsyncMethodCall(
				() -> rankingFacade.getDistrictRankingBrowseExportAsyncProcess(
						rankingTestParameter.getCompetitionId(), rankingTestParameter.getSalesmanGroupDefinitionId(), filter),
				rankingTestParameter.getExpectedExceptions().getExpectedDistrictRankingBrowseExportException());
	}

	/**
	 * Tests {@link BCiRankingFacade#getRegionRankingBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetRegionRankingBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
						BCiRegionRankingBrowseViewOTO regionRankingBrowseViewOTO =
								rankingFacade.getRegionRankingBrowseView(
										rankingTestParameter.getCompetitionId(),
										rankingTestParameter.getSalesmanGroupDefinitionId(),
										filter);
						return regionRankingBrowseViewOTO;

					}, rankingTestParameter.getExpectedRegionRankingBrowseViewCount());
					return null;
				},
				rankingTestParameter.getExpectedExceptions().getExpectedRegionRankingBrowseViewException());
	}

	/**
	 * Tests {@link BCiRankingFacade#getRegionRankingBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetRegionRankingBrowseExportAsyncProcess() {

		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.POSITION },
						null);

		Assert.assertNotNull(filter);

		assertDataGenerationAsyncMethodCall(
				() -> rankingFacade.getRegionRankingBrowseExportAsyncProcess(
						rankingTestParameter.getCompetitionId(), rankingTestParameter.getSalesmanGroupDefinitionId(), filter),
				rankingTestParameter.getExpectedExceptions().getExpectedRegionRankingBrowseExportException());
	}

	/**
	 * Test {@link BCiRankingFacade#modifyCompetitionRankingListViewConfiguration(BCcDataId, BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyCompetitionRankingListViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {

				BCiViewConfigurationOTO viewConfigurationOTO = rankingFacade.modifyCompetitionRankingListViewConfiguration(
						rankingTestParameter.getCompetitionId(),
						BCsTestViewConfigurationHelper.createCompetitionRankingListViewConfiguration());
				return viewConfigurationOTO;
			}, rankingTestParameter.getExpectedRankingWidgetList());

			return null;

		}, rankingTestParameter.getExpectedExceptions().getExpectedModifyCompetitionRankingListViewConfigurationException());
	}

	/**
	 * Test {@link BCiRankingFacade#getSalesmanRankingListReportAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetSalesmanRankingListReportAsyncProcess() {
		assertDataGenerationAsyncMethodCall(
				() -> rankingFacade.getSalesmanRankingListReportAsyncProcess(rankingTestParameter.getCompetitionId()),
				rankingTestParameter.getExpectedExceptions().getExpectedSalesmanRankingListReportGenerationException());
	}
}