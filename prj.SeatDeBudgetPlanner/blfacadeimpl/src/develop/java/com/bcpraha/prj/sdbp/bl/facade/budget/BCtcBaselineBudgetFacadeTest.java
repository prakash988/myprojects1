package com.bcpraha.prj.sdbp.bl.facade.budget;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.BCcBaselineBudgetExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.BCcBaselineBudgetTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.BCiBaselineBudgetTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdChangedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdCopiedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdNewBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiChangedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiCopiedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiNewBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdChangedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdCopiedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdNewBaselineBudgetITO;

/**
 * <p>
 * Title: {@link BCtcBaselineBudgetFacadeTest}
 * </p>
 * <p>
 * Description: Baseline budget facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 2:01 PM
 */
public class BCtcBaselineBudgetFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiBaselineBudgetFacade baselineBudgetFacade;

	private final BCiBaselineBudgetTestParameter baselineBudgetTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcBaselineBudgetExpectedExceptions readOnlyException = new BCcBaselineBudgetExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null);
		BCcBaselineBudgetExpectedExceptions templateGenerationDeniedExpectedExceptions = new BCcBaselineBudgetExpectedExceptions(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				null);

		// [0]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				6,
				null,
				templateGenerationDeniedExpectedExceptions)

		);
		// [1]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createBaselineBudgetId(212L),
				BCsFacadeTestUtils.createBaselineBudgetId(212L),
				6,
				null,
				new BCcBaselineBudgetExpectedExceptions(null))
		);
		// [2]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ,
				BCsFacadeTestUtils.createBaselineBudgetId(202L),
				BCsFacadeTestUtils.createBaselineBudgetId(202L),
				6,
				null,
				templateGenerationDeniedExpectedExceptions)
		);
		// [3]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.PROMOTION_NOVAK,
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				6,
				null,
				templateGenerationDeniedExpectedExceptions)
		);
		// [4]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.PREMIUM_MANAGER_BRAUER,
				BCsFacadeTestUtils.createBaselineBudgetId(202L),
				BCsFacadeTestUtils.createBaselineBudgetId(202L),
				6,
				null,
				readOnlyException)
		);
		// [5]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.PREMIUM_HEINS,
				BCsFacadeTestUtils.createBaselineBudgetId(211L),
				BCsFacadeTestUtils.createBaselineBudgetId(211L),
				6,
				"baselineBudgetPlanTemplateReportFor211.xlsx",
				readOnlyException)
		);
		// [6]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.FINANCE_MANAGER_BUCHTEL,
				BCsFacadeTestUtils.createBaselineBudgetId(212L),
				BCsFacadeTestUtils.createBaselineBudgetId(212L),
				6,
				null,
				new BCcBaselineBudgetExpectedExceptions(null))
		);
		// [7]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.FINANCE_HINRICHS,
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				6,
				null,
				templateGenerationDeniedExpectedExceptions)
		);
		// [8]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.SALES_MANAGER_PREIS,
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				6,
				null,
				templateGenerationDeniedExpectedExceptions)
		);
		// [9]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.RETAIL_SALES_SCHWEINSTEIGER,
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				6,
				null,
				readOnlyException)
		);
		// [10]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.SALES_MANAGER_PREIS,
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				6,
				null,
				templateGenerationDeniedExpectedExceptions)
		);
		// [11]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.WHOLESALE_MANAGER_DRACHE,
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				6,
				null,
				readOnlyException)
		);
		// [12]
		parameterBag.add(new BCcBaselineBudgetTestParameter(
				BCsTestUserHelper.WHOLESALE_LAUBE,
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				BCsFacadeTestUtils.createBaselineBudgetId(201L),
				6,
				null,
				readOnlyException)
		);

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcBaselineBudgetFacadeTest}
	 *
	 * @param aBaselineBudgetTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcBaselineBudgetFacadeTest(BCiBaselineBudgetTestParameter aBaselineBudgetTestParameter) {
		super();
		baselineBudgetTestParameter = aBaselineBudgetTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return baselineBudgetTestParameter;
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#getBaselineBudgetBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetBaselineBudgetBrowseView() {

		testBrowseViewMethod(
				baselineBudgetFacade::getBaselineBudgetBrowseView,
				null,
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.DESCRIPTION,
				baselineBudgetTestParameter.getExpectedBaselineBudgetCount(),
				baselineBudgetTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#getBaselineBudgetBrowseExport(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetBaselineBudgetBrowseExport() {

		testBrowseExportMethod(
				baselineBudgetFacade::getBaselineBudgetBrowseExport,
				null,
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.class,
				baselineBudgetTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#getBaselineBudgetOverview()}
	 */
	@Test
	public void testGetBaselineBudgetOverview() {

		BCiMethodCallResult<BCiBaselineBudgetOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> baselineBudgetFacade.getBaselineBudgetOverview(),
				baselineBudgetTestParameter.getExpectedExceptions().getExpectedViewBaselineBudgetOverviewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiBaselineBudgetOverviewOTO baselineBudgetOverviewOTO = methodCallResult.getResult();
		Assert.assertNotNull(baselineBudgetOverviewOTO);
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#getBaselineBudgetDetail(BCcDataId)}
	 */
	@Test
	public void testGetBaselineBudgetDetail() {

		testViewDetailMethod(
				baselineBudgetTestParameter.getBaselineBudgetId(),
				baselineBudgetFacade::getBaselineBudgetDetail,
				baselineBudgetTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#getBaselineBudgetDetailForNew(BCcDataId, boolean)}
	 */
	@Test
	public void testGetBaselineBudgetDetailForNew() {

		BCiMethodCallResult<BCiBaselineBudgetDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> baselineBudgetFacade.getBaselineBudgetDetailForNew(baselineBudgetTestParameter.getSourceBaselineBudgetId(), true),
				baselineBudgetTestParameter.getExpectedExceptions().getExpectedViewDetailForNewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiBaselineBudgetDetailOTO baselineBudgetDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(baselineBudgetDetailOTO);
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#copyBaselineBudget(BCiCopiedBaselineBudgetITO)}
	 */
	@Test
	public void testCopyBaselineBudget() {

		BCiMethodCallResult<BCiBaselineBudgetDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> baselineBudgetFacade.getBaselineBudgetDetailForNew(baselineBudgetTestParameter.getSourceBaselineBudgetId(), true),
				baselineBudgetTestParameter.getExpectedExceptions().getExpectedViewDetailForNewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiBaselineBudgetDetailOTO baselineBudgetDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(baselineBudgetDetailOTO);

		BCcDataId documentId = null;
		if (baselineBudgetDetailOTO.getBaselineBudgetPlanDocument() != null) {
			documentId = baselineBudgetDetailOTO.getBaselineBudgetPlanDocument().getId();
		}

		final BCigdCopiedBaselineBudgetITO baselineBudgetITO = new BCcgdCopiedBaselineBudgetITO();
		baselineBudgetITO.setSourceBaselineBudgetId(baselineBudgetTestParameter.getSourceBaselineBudgetId());
		baselineBudgetITO.setPlanningYearId(baselineBudgetDetailOTO.getPlanningYear().getId());
		baselineBudgetITO.setCarBrand(baselineBudgetDetailOTO.getCarBrand());
		baselineBudgetITO.setBaselineBudgetName(baselineBudgetDetailOTO.getBaselineBudgetName());
		baselineBudgetITO.setDescription("Description - copy");
		baselineBudgetITO.setBaselineBudgetPlanDocumentId(documentId);

		BCsAssert.assertMethodCall(
				() -> baselineBudgetFacade.copyBaselineBudget(baselineBudgetITO),
				baselineBudgetTestParameter.getExpectedExceptions().getExpectedCopyingException());

	}

	/**
	 * Tests
	 * {@link BCiBaselineBudgetFacade#createBaselineBudget(BCiNewBaselineBudgetITO)}
	 */
	@Test
	public void testCreateBaselineBudget() {

		/* HPTASK simon.kohout 01.03.2021 10:17 test params */
		final BCigdNewBaselineBudgetITO baselineBudgetITO = new BCcgdNewBaselineBudgetITO();
		baselineBudgetITO.setPlanningYearId(BCsFacadeTestUtils.createPlanningYearId(21L));
		baselineBudgetITO.setCarBrand(BCnCarBrand.SEAT);
		baselineBudgetITO.setBaselineBudgetName("Name");
		baselineBudgetITO.setDescription("Description");
		baselineBudgetITO.setBaselineBudgetPlanDocumentId(null);

		BCiMethodCallResult<BCcDataId> callResult = BCsAssert.assertMethodCall(
				() -> baselineBudgetFacade.createBaselineBudget(baselineBudgetITO),
				baselineBudgetTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests
	 * {@link BCiBaselineBudgetFacade#modifyBaselineBudget(BCiChangedBaselineBudgetITO)}
	 *
	 * @throws Exception e
	 */
	@Test
	public void testModifyBaselineBudget() throws Exception {

		final BCcDataId baselineBudgetId = baselineBudgetTestParameter.getBaselineBudgetId();
		if (baselineBudgetId == null) {
			return;
		}

		BCiMethodCallResult<BCiBaselineBudgetDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> baselineBudgetFacade.getBaselineBudgetDetail(baselineBudgetId),
				baselineBudgetTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiBaselineBudgetDetailOTO baselineBudgetDetailOTO = methodCallResult.getResult();

		Assert.assertNotNull(baselineBudgetDetailOTO);

		BCcDataId documentId = null;
		if (baselineBudgetTestParameter.getBaselineBudgetPlanDocumentPath() != null) {
			documentId = uploadDocument(baselineBudgetTestParameter.getBaselineBudgetPlanDocumentPath());
		}

		final String testDescription = "Modified description";

		final BCigdChangedBaselineBudgetITO changedBaselineBudgetITO = new BCcgdChangedBaselineBudgetITO();
		changedBaselineBudgetITO.setBaselineBudgetId(baselineBudgetId);
		changedBaselineBudgetITO.setPlanningYearId(baselineBudgetDetailOTO.getPlanningYear().getId());
		changedBaselineBudgetITO.setCarBrand(baselineBudgetDetailOTO.getCarBrand());
		changedBaselineBudgetITO.setBaselineBudgetName(baselineBudgetDetailOTO.getBaselineBudgetName());
		changedBaselineBudgetITO.setDescription(testDescription);
		changedBaselineBudgetITO.setBaselineBudgetPlanDocumentId(documentId);
		changedBaselineBudgetITO.setChangeTimestamp(baselineBudgetDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyBaselineBudgetResult = BCsAssert.assertMethodCall(
				() -> baselineBudgetFacade.modifyBaselineBudget(
						changedBaselineBudgetITO),
				baselineBudgetTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyBaselineBudgetResult.isTestSkipped()) {
			return;
		}

		BCiBaselineBudgetDetailOTO baselineBudgetModifiedDetailOTO = baselineBudgetFacade.getBaselineBudgetDetail(
				baselineBudgetId);
		Assert.assertNotNull(baselineBudgetModifiedDetailOTO);
		Assert.assertEquals(baselineBudgetModifiedDetailOTO.getDescription(), testDescription);
		if (baselineBudgetTestParameter.getBaselineBudgetPlanDocumentPath() != null) {
			Assert.assertFalse(baselineBudgetModifiedDetailOTO.getBaselineBudgetPlanData().getCustomerCategoryItemList().isEmpty());
		}
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#deleteBaselineBudget(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteBaselineBudget() {

		testDeleteMethod(
				baselineBudgetTestParameter.getBaselineBudgetId(),
				baselineBudgetFacade::deleteBaselineBudget,
				baselineBudgetFacade::getBaselineBudgetDetail,
				baselineBudgetTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#getBaselineBudgetPlanTemplate(BCcDataId)}
	 */
	@Test
	public void testGetBaselineBudgetPlanTemplate() {

		final BCcDataId baselineBudgetId = baselineBudgetTestParameter.getBaselineBudgetId();
		if (baselineBudgetId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> baselineBudgetFacade.getBaselineBudgetPlanTemplate(
						baselineBudgetId)),
				baselineBudgetTestParameter.getExpectedExceptions().getExpectedBaselineBudgetPlanTemplateGenerationException());
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#getAvailablePlanningYearList()}
	 */
	@Test
	public void testGetAvailablePlanningYearList() {

		List<BCiKeyValueOTO<BCcDataId, Integer>> planningYearList = baselineBudgetFacade.getAvailablePlanningYearList();
		Assert.assertNotNull(planningYearList);
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#getAvailableCarBrandList()}
	 */
	@Test
	public void testGetAvailableCarBrandList() {

		List<BCnCarBrand> availableCarBrandList = baselineBudgetFacade.getAvailableCarBrandList();

		Assert.assertNotNull(availableCarBrandList);
		Assert.assertFalse(availableCarBrandList.isEmpty());
	}

	/**
	 * Tests {@link BCiBaselineBudgetFacade#getAvailableFilterPlanningYearList()}
	 */
	@Test
	public void testGetAvailableFilterPlanningYearList() {

		List<Integer> planningYearList = baselineBudgetFacade.getAvailableFilterPlanningYearList();
		Assert.assertNotNull(planningYearList);
	}

}
