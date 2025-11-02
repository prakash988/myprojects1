package com.bcpraha.prj.sdbp.bl.facade.planning;

import java.util.Iterator;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningItemType;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdChangedForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdChangedMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdNewForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCcgdNewMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiChangedForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiChangedMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiForecastPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiMonthlyPlanningInstrumentInputItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiNewForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiNewMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningYearItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPublishedPlanningSheetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdChangedForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdChangedMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdNewForecastPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCigdNewMonthlyPlanningInstrumentInputITO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentInputEO;

/**
 * <p>
 * Title: {@link BCtcPlanningFacadeTest}
 * </p>
 * <p>
 * Description: PromoteActionFacadeTest
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2019 16:48
 */
public class BCtcPlanningFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiPlanningFacade planningFacade;

	private final BCiPlanningTestParameter planningTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcPlanningExpectedExceptions expectedExceptions = new BCcPlanningExpectedExceptions(null);

		// [0]
		parameterBag.add(new BCcPlanningTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createMonthlyPlanningInstrumentId(20001L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(201L),
				BCsFacadeTestUtils.createForecastPlanningInstrumentId(2403L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(31010L),
				BCsFacadeTestUtils.createPlanningSheetId(6000L),
				BCnPlanningItemType.PLANNING_YEAR,
				BCsFacadeTestUtils.createPlanningYearId(1L),
				10,
				1,
				expectedExceptions)
		);
		// [1]
		parameterBag.add(new BCcPlanningTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createMonthlyPlanningInstrumentId(20002L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(202L),
				BCsFacadeTestUtils.createForecastPlanningInstrumentId(1006L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(300102L),
				BCsFacadeTestUtils.createPlanningSheetId(6000L),
				BCnPlanningItemType.PLANNING_INSTRUMENT,
				BCsFacadeTestUtils.createPlanningInstrumentId(200L),
				10,
				12,
				expectedExceptions)
		);
		// [2]
		parameterBag.add(new BCcPlanningTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createMonthlyPlanningInstrumentId(20003L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(203L),
				BCsFacadeTestUtils.createForecastPlanningInstrumentId(1007L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(33001L),
				BCsFacadeTestUtils.createPlanningSheetId(6000L),
				BCnPlanningItemType.MONTHLY_PLANNING_INSTRUMENT,
				BCsFacadeTestUtils.createMonthlyPlanningInstrumentId(20011L),
				10,
				2,
				expectedExceptions)
		);
		// [3]
		parameterBag.add(new BCcPlanningTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createMonthlyPlanningInstrumentId(20003L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(201L),
				BCsFacadeTestUtils.createForecastPlanningInstrumentId(1005L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(19301L),
				BCsFacadeTestUtils.createPlanningSheetId(6000L),
				BCnPlanningItemType.MONTHLY_PLANNING_INSTRUMENT,
				BCsFacadeTestUtils.createMonthlyPlanningInstrumentId(20012L),
				10,
				1,
				expectedExceptions)
		);
		// [4]
		parameterBag.add(new BCcPlanningTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createMonthlyPlanningInstrumentId(20004L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(202L),
				BCsFacadeTestUtils.createForecastPlanningInstrumentId(50002000L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(280001L),
				BCsFacadeTestUtils.createPlanningSheetId(6000L),
				BCnPlanningItemType.MONTHLY_PLANNING_INSTRUMENT_INPUT,
				BCsFacadeTestUtils.createPlanningInstrumentInputId(201L),
				10,
				1,
				expectedExceptions)
		);
		// [5]
		parameterBag.add(new BCcPlanningTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createMonthlyPlanningInstrumentId(20004L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(203L),
				BCsFacadeTestUtils.createForecastPlanningInstrumentId(19301L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(100501L),
				BCsFacadeTestUtils.createPlanningSheetId(6000L),
				BCnPlanningItemType.MONTHLY_PLANNING_INSTRUMENT_INPUT,
				BCsFacadeTestUtils.createPlanningInstrumentInputId(202L),
				10,
				0,
				expectedExceptions)
		);
		// [6]
		parameterBag.add(new BCcPlanningTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createMonthlyPlanningInstrumentId(20004L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(201L),
				BCsFacadeTestUtils.createForecastPlanningInstrumentId(2400L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(240001L),
				BCsFacadeTestUtils.createPlanningSheetId(6000L),
				BCnPlanningItemType.PLANNING_SHEET,
				BCsFacadeTestUtils.createPlanningSheetId(6000L),
				10,
				0,
				new BCcPlanningExpectedExceptions(
						null,
						IllegalStateException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null))
		);

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcPlanningFacadeTest}
	 *
	 * @param aPlanningTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcPlanningFacadeTest(BCiPlanningTestParameter aPlanningTestParameter) {
		super();
		planningTestParameter = aPlanningTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return planningTestParameter;
	}

	/**
	 * Tests {@link BCiPlanningFacade#getPlanningData(BCcDataId)}
	 */
	@Test
	public void testGetPlanningData() {

		BCcDataId planningTreeConfigurationId = resolvePlanningTreeConfigurationId();
		if (planningTreeConfigurationId == null) {
			return;
		}

		BCiMethodCallResult<BCiPlanningDataOTO> result = BCsAssert.assertMethodCall(
				() -> planningFacade.getPlanningData(planningTreeConfigurationId),
				planningTestParameter.getExpectedExceptions().getExpectedGetPlanningDataException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPlanningDataOTO planningDataOTO = result.getResult();

		Assert.assertNotNull(planningDataOTO);
		Assert.assertEquals(planningDataOTO.getPlanningYearList().size(), planningTestParameter.getExpectedPlanningYearCount());

	}

	/**
	 * Tests {@link BCiPlanningFacade#getPublishedPlanningSheetItemList()}
	 */
	@Test
	public void testGetPublishedPlanningSheetItemList() {

		BCiMethodCallResult<List<BCiPublishedPlanningSheetItemOTO>> result = BCsAssert.assertMethodCall(
				() -> planningFacade.getPublishedPlanningSheetItemList(),
				planningTestParameter.getExpectedExceptions().getExpectedGetPlanningDataException());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiPublishedPlanningSheetItemOTO> publishedPlanningSheetItemList = result.getResult();

		Assert.assertNotNull(publishedPlanningSheetItemList);
	}

	/**
	 * Tests {@link BCiPlanningFacade#getPlanningItems(BCcDataId, BCnPlanningItemType, BCcDataId)}
	 */
	@Test
	public void testGetPlanningItems() {

		BCcDataId planningTreeConfigurationId = resolvePlanningTreeConfigurationId();
		if (planningTreeConfigurationId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiPlanningTreeItemOTO>> result = BCsAssert.assertMethodCall(
				() -> planningFacade.getPlanningItems(
						planningTreeConfigurationId,
						planningTestParameter.getPlanningItemType(),
						planningTestParameter.getPlanningItemId()),
				planningTestParameter.getExpectedExceptions().getExpectedGetPlanningItemsException());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiPlanningTreeItemOTO> planningTreeItemList = result.getResult();

		Assert.assertNotNull(planningTreeItemList);
		Assert.assertEquals(planningTreeItemList.size(), planningTestParameter.getExpectedPlanningItemCount());

	}

	/**
	 * Tests {@link BCiPlanningFacade#collapsePlanningItem(BCcDataId, BCnPlanningItemType, BCcDataId)}
	 */
	@Test
	public void testCollapsePlanningItem() {

		BCcDataId planningTreeConfigurationId = resolvePlanningTreeConfigurationId();
		if (planningTreeConfigurationId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> planningFacade.collapsePlanningItem(
						planningTreeConfigurationId,
						planningTestParameter.getPlanningItemType(),
						planningTestParameter.getPlanningItemId()),
				planningTestParameter.getExpectedExceptions().getExpectedCollapsePlanningItemException());

	}

	/**
	 * Tests {@link BCiPlanningFacade#createNextPlanningYear(BCcDataId)}
	 */
	@Test
	public void testCreateNextPlanningYear() {

		BCcDataId planningTreeConfigurationId = resolvePlanningTreeConfigurationId();
		if (planningTreeConfigurationId == null) {
			return;
		}

		BCiMethodCallResult<BCiPlanningYearItemOTO> result = BCsAssert.assertMethodCall(
				() -> planningFacade.createNextPlanningYear(planningTreeConfigurationId),
				planningTestParameter.getExpectedExceptions().getExpectedCreateNextPlanningYearException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPlanningYearItemOTO planningYearItemOTO = result.getResult();

		Assert.assertNotNull(planningYearItemOTO);

	}

	/**
	 * Tests {@link BCiPlanningFacade#createMonthlyPlanningInstrumentInput(BCiNewMonthlyPlanningInstrumentInputITO, BCcDataId)}
	 */
	@Test
	public void testCreateMonthlyPlanningInstrumentInput() {

		if (planningTestParameter.getMonthlyPlanningInstrumentId() == null) {
			return;
		}

		BCcDataId planningTreeConfigurationId = resolvePlanningTreeConfigurationId();
		if (planningTreeConfigurationId == null) {
			return;
		}

		BCigdNewMonthlyPlanningInstrumentInputITO monthlyPlanningInstrumentInputITO = new BCcgdNewMonthlyPlanningInstrumentInputITO();
		monthlyPlanningInstrumentInputITO.setMonthlyPlanningInstrumentId(planningTestParameter.getMonthlyPlanningInstrumentId());
		monthlyPlanningInstrumentInputITO.setInputName("input name");

		BCiMethodCallResult<BCiMonthlyPlanningInstrumentInputItemOTO> result = BCsAssert.assertMethodCall(
				() -> planningFacade.createMonthlyPlanningInstrumentInput(monthlyPlanningInstrumentInputITO, planningTreeConfigurationId),
				planningTestParameter.getExpectedExceptions().getExpectedCreateMonthlyPlanningInstrumentInputException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiMonthlyPlanningInstrumentInputItemOTO monthlyPlanningInstrumentInputItemOTO = result.getResult();

		Assert.assertNotNull(monthlyPlanningInstrumentInputItemOTO);

	}

	/**
	 * Tests {@link BCiPlanningFacade#modifyMonthlyPlanningInstrumentInput(BCiChangedMonthlyPlanningInstrumentInputITO, BCcDataId)}
	 */
	@Test
	public void testModifyMonthlyPlanningInstrumentInput() {

		if (planningTestParameter.getMonthlyPlanningInstrumentInputId() == null) {
			return;
		}

		BCcDataId planningTreeConfigurationId = resolvePlanningTreeConfigurationId();
		if (planningTreeConfigurationId == null) {
			return;
		}

		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInputEO = resolveMonthlyPlanningInstrumentInputEO(planningTestParameter.getMonthlyPlanningInstrumentInputId());

		BCigdChangedMonthlyPlanningInstrumentInputITO monthlyPlanningInstrumentInputITO = new BCcgdChangedMonthlyPlanningInstrumentInputITO();
		monthlyPlanningInstrumentInputITO.setMonthlyPlanningInstrumentInputId(planningTestParameter.getMonthlyPlanningInstrumentInputId());
		monthlyPlanningInstrumentInputITO.setInputName("input name");
		monthlyPlanningInstrumentInputITO.setChangeTimestamp(monthlyPlanningInstrumentInputEO.getChangeTimestamp());

		BCiMethodCallResult<BCiMonthlyPlanningInstrumentInputItemOTO> result = BCsAssert.assertMethodCall(
				() -> planningFacade.modifyMonthlyPlanningInstrumentInput(monthlyPlanningInstrumentInputITO, planningTreeConfigurationId),
				planningTestParameter.getExpectedExceptions().getExpectedModifyMonthlyPlanningInstrumentInputException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiMonthlyPlanningInstrumentInputItemOTO monthlyPlanningInstrumentInputItemOTO = result.getResult();

		Assert.assertNotNull(monthlyPlanningInstrumentInputItemOTO);

	}

	/**
	 * Tests {@link BCiPlanningFacade#createForecastPlanningInstrumentInput(BCiNewForecastPlanningInstrumentInputITO, BCcDataId)}
	 */
	@Test
	public void testCreateForecastPlanningInstrumentInput() {

		if (planningTestParameter.getForecastPlanningInstrumentId() == null) {
			return;
		}

		BCcDataId planningTreeConfigurationId = resolvePlanningTreeConfigurationId();
		if (planningTreeConfigurationId == null) {
			return;
		}

		BCigdNewForecastPlanningInstrumentInputITO forecastPlanningInstrumentInputITO = new BCcgdNewForecastPlanningInstrumentInputITO();
		forecastPlanningInstrumentInputITO.setForecastPlanningInstrumentId(planningTestParameter.getForecastPlanningInstrumentId());
		forecastPlanningInstrumentInputITO.setInputName("input name");

		BCiMethodCallResult<BCiForecastPlanningInstrumentInputItemOTO> result = BCsAssert.assertMethodCall(
				() -> planningFacade.createForecastPlanningInstrumentInput(forecastPlanningInstrumentInputITO, planningTreeConfigurationId),
				planningTestParameter.getExpectedExceptions().getExpectedCreateForecastPlanningInstrumentInputException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiForecastPlanningInstrumentInputItemOTO forecastPlanningInstrumentInputItemOTO = result.getResult();

		Assert.assertNotNull(forecastPlanningInstrumentInputItemOTO);

	}

	/**
	 * Tests {@link BCiPlanningFacade#modifyForecastPlanningInstrumentInput(BCiChangedForecastPlanningInstrumentInputITO, BCcDataId)}
	 */
	@Test
	public void testModifyForecastPlanningInstrumentInput() {

		if (planningTestParameter.getForecastPlanningInstrumentInputId() == null) {
			return;
		}

		BCcDataId planningTreeConfigurationId = resolvePlanningTreeConfigurationId();
		if (planningTreeConfigurationId == null) {
			return;
		}

		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = resolveForecastPlanningInstrumentInputEO(planningTestParameter.getForecastPlanningInstrumentInputId());

		BCigdChangedForecastPlanningInstrumentInputITO forecastPlanningInstrumentInputITO = new BCcgdChangedForecastPlanningInstrumentInputITO();
		forecastPlanningInstrumentInputITO.setForecastPlanningInstrumentInputId(planningTestParameter.getForecastPlanningInstrumentInputId());
		forecastPlanningInstrumentInputITO.setInputName("input name");
		forecastPlanningInstrumentInputITO.setChangeTimestamp(forecastPlanningInstrumentInputEO.getChangeTimestamp());

		BCiMethodCallResult<BCiForecastPlanningInstrumentInputItemOTO> result = BCsAssert.assertMethodCall(
				() -> planningFacade.modifyForecastPlanningInstrumentInput(forecastPlanningInstrumentInputITO, planningTreeConfigurationId),
				planningTestParameter.getExpectedExceptions().getExpectedModifyForecastPlanningInstrumentInputException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiForecastPlanningInstrumentInputItemOTO forecastPlanningInstrumentInputItemOTO = result.getResult();

		Assert.assertNotNull(forecastPlanningInstrumentInputItemOTO);

	}

	/**
	 * Tests {@link BCiPlanningFacade#setPlanningSheetFavouriteFlag(BCcDataId, boolean)}
	 */
	@Test
	public void testSetPlanningSheetFavouriteFlag() {

		BCsAssert.assertMethodCall(
				() -> planningFacade.setPlanningSheetFavouriteFlag(planningTestParameter.getPlanningSheetId(), true),
				planningTestParameter.getExpectedExceptions().getExpectedSetPlanningSheetFavouriteFlagException());
	}

	/**
	 * Tests {@link BCiPlanningFacade#visitPlanningSheet(BCcDataId)}
	 */
	@Test
	public void testVisitPlanningSheet() {

		BCsAssert.assertMethodCall(
				() -> planningFacade.visitPlanningSheet(planningTestParameter.getPlanningSheetId()),
				planningTestParameter.getExpectedExceptions().getExpectedVisitPlanningSheetException());
	}

	private BCcDataId resolvePlanningTreeConfigurationId() {

		BCiMethodCallResult<BCiPlanningDataOTO> result = BCsAssert.assertMethodCall(
				() -> planningFacade.getPlanningData(null),
				planningTestParameter.getExpectedExceptions().getExpectedGetPlanningDataException());

		return result.isTestSkipped() ? null : result.getResult().getPlanningTreeConfigurationId();
	}

	private BCcMonthlyPlanningInstrumentInputEO resolveMonthlyPlanningInstrumentInputEO(BCcDataId aMonthlyPlanningInstrumentInputEO) {
		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcMonthlyPlanningInstrumentInputEO monthlyPlanningInstrumentInput = planningDAO.getMonthlyPlanningInstrumentInput(
				aMonthlyPlanningInstrumentInputEO,
				LockMode.NONE);
		return monthlyPlanningInstrumentInput;
	}

	private BCcForecastPlanningInstrumentInputEO resolveForecastPlanningInstrumentInputEO(BCcDataId aForecastPlanningInstrumentInputEO) {
		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();
		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInput = planningDAO.getForecastPlanningInstrumentInput(
				aForecastPlanningInstrumentInputEO,
				LockMode.NONE);
		return forecastPlanningInstrumentInput;
	}

}
