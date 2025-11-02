package com.bcpraha.prj.sdbp.bl.facade.planning.volume;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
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
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential.BCcPotentialVolumePlanningExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential.BCcPotentialVolumePlanningTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential.BCiPotentialVolumePlanningExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential.BCiPotentialVolumePlanningTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdChangedPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdNewPotentialVolumePlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdNewPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionCustomerCategoryConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionDateConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionDealerConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCcgdPotentialVolumePlanningSectionNadinActionConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiChangedPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiChangedPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiNewPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanValidationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanningSectionViewDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdChangedPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdNewPotentialVolumePlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdNewPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionCustomerCategoryConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionDateConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionDealerConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCigdPotentialVolumePlanningSectionNadinActionConditionITO;

/**
 * <p>
 * Title: {@link BCtcPotentialVolumePlanningFacadeTest}
 * </p>
 * <p>
 * Description: Potential volume planning facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.10.2021 16:00
 */
public class BCtcPotentialVolumePlanningFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiPotentialVolumePlanningFacade potentialVolumePlanningFacade;

	private final BCiPotentialVolumePlanningTestParameter potentialVolumePlanningTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcPotentialVolumePlanningExpectedExceptions expectedExceptions = new BCcPotentialVolumePlanningExpectedExceptions(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		// [0]
		parameterBag.add(new BCcPotentialVolumePlanningTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createPlanningSheetId(6000L),
				BCsFacadeTestUtils.createPotentialVolumePlanningSectionId(1L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(201L),
				BCsFacadeTestUtils.createCarModelId(66L),
				BCnPotentialVolumePlanningSectionType.STOCK_ARRIVAL,
				BCnDataSourceType.WHOLESALE,
				parseDate("2022-11-10 00:00:00.000"),
				null,
				null,
				Collections.emptyList(),
				null,
				null,
				expectedExceptions));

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

	/**
	 * Constructs {@link BCtcPotentialVolumePlanningFacadeTest}
	 *
	 * @param aPotentialVolumePlanningTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcPotentialVolumePlanningFacadeTest(BCiPotentialVolumePlanningTestParameter aPotentialVolumePlanningTestParameter) {
		super();
		potentialVolumePlanningTestParameter = aPotentialVolumePlanningTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return potentialVolumePlanningTestParameter;
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getPotentialVolumePlanOverview()}
	 */
	@Test
	public void testGetPotentialVolumePlanOverview() {

		BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.getPotentialVolumePlanOverview(),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedGetPotentialVolumePlanOverviewException());

	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getPotentialVolumePlanTotalData(BCcDataId, List)}
	 */
	@Test
	public void testGetPotentialVolumePlanTotalData() {

		BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.getPotentialVolumePlanTotalData(
						potentialVolumePlanningTestParameter.getPotentialVolumePlanId(),
						null),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedGetPotentialVolumePlanTotalDataException());

	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#createPotentialVolumePlan(BCiNewPotentialVolumePlanITO)}
	 */
	@Test
	public void testCreatePotentialVolumePlan() {

		final BCigdNewPotentialVolumePlanITO newPotentialVolumePlanITO = new BCcgdNewPotentialVolumePlanITO();

		newPotentialVolumePlanITO.setPlanningInstrumentInputId(potentialVolumePlanningTestParameter.getPlanningInstrumentInputId());
		newPotentialVolumePlanITO.setSourcePotentialVolumePlanId(potentialVolumePlanningTestParameter.getPotentialVolumePlanId());
		newPotentialVolumePlanITO.setDataSourceType(potentialVolumePlanningTestParameter.getDataSourceType());

		BCiMethodCallResult<BCcDataId> callResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.createPotentialVolumePlan(newPotentialVolumePlanITO),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedCreatePotentialVolumePlanException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getPotentialVolumePlanDetail(BCcDataId)}
	 */
	@Test
	public void testGetPotentialVolumePlanDetail() {

		BCiMethodCallResult<BCiPotentialVolumePlanDetailOTO> callResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.getPotentialVolumePlanDetail(potentialVolumePlanningTestParameter.getPotentialVolumePlanId()),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedGetPotentialVolumePlanDetailException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getPotentialVolumePlanningSectionData(BCcDataId)}
	 */
	@Test
	public void testGetPotentialVolumePlanningSheetSectionData() {

		BCcDataId potentialVolumePlanningSectionId = potentialVolumePlanningTestParameter.getPotentialVolumePlanningSectionId();
		if (potentialVolumePlanningSectionId == null) {
			return;
		}

		BCiMethodCallResult<BCiPotentialVolumePlanningSectionDataOTO> callResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.getPotentialVolumePlanningSectionData(potentialVolumePlanningSectionId),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedGetPotentialVolumePlanningSectionDataException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getPotentialVolumePlanningSectionDataForNew(BCcDataId)}
	 */
	@Test
	public void testGetPotentialVolumePlanningSheetSectionDataForNew() {

		BCcDataId potentialVolumePlanId = potentialVolumePlanningTestParameter.getPotentialVolumePlanId();
		if (potentialVolumePlanId == null) {
			return;
		}

		BCiMethodCallResult<BCiPotentialVolumePlanningSectionDataOTO> callResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.getPotentialVolumePlanningSectionDataForNew(potentialVolumePlanId),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedGetPotentialVolumePlanningSectionDataForNewException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getChangedPotentialVolumePlanningSectionData(BCcDataId, BCcDataId, BCnPotentialVolumePlanningSectionType, List)}
	 */
	@Test
	public void testGetChangedPotentialVolumePlanningSectionData() {

		BCcDataId potentialVolumePlanId = potentialVolumePlanningTestParameter.getPotentialVolumePlanId();
		BCcDataId potentialVolumePlanningSectionId = potentialVolumePlanningTestParameter.getPotentialVolumePlanningSectionId();
		if (potentialVolumePlanId == null && potentialVolumePlanningSectionId == null) {
			return;
		}

		BCigdPotentialVolumePlanCarModelItemITO carModelItemITO = new BCcgdPotentialVolumePlanCarModelItemITO();
		carModelItemITO.setItemId(potentialVolumePlanningTestParameter.getCarModelId());
		carModelItemITO.setPlannedVolumeRate(BigDecimal.ONE);
		carModelItemITO.setPlannedVolumeValue(10);

		List<BCiPotentialVolumePlanCarModelItemITO> carModelItemList = List.of(carModelItemITO);

		BCiMethodCallResult<BCiChangedPotentialVolumePlanningSectionDataOTO> callResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.getChangedPotentialVolumePlanningSectionData(
						potentialVolumePlanningSectionId,
						potentialVolumePlanId,
						potentialVolumePlanningTestParameter.getPotentialVolumePlanningSectionType(),
						carModelItemList),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedGetChangedPotentialVolumePlanningSectionDataException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#createPotentialVolumePlanningSection(BCiNewPotentialVolumePlanningSectionITO)}
	 */
	@Test
	public void testCreatePotentialVolumePlanningSection() {

		BCiMethodCallResult<BCiPotentialVolumePlanningSectionDataOTO> dataForNewCallResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.getPotentialVolumePlanningSectionDataForNew(potentialVolumePlanningTestParameter.getPotentialVolumePlanId()),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedGetPotentialVolumePlanningSectionDataForNewException());

		if (dataForNewCallResult.isTestSkipped()) {
			return;
		}

		BCigdNewPotentialVolumePlanningSectionITO newPotentialVolumePlanningSectionITO = new BCcgdNewPotentialVolumePlanningSectionITO();
		fillPotentialVolumePlanningSectionITO(newPotentialVolumePlanningSectionITO, dataForNewCallResult.getResult());
		newPotentialVolumePlanningSectionITO.setPotentialVolumePlanId(potentialVolumePlanningTestParameter.getPotentialVolumePlanId());

		BCiMethodCallResult<BCiPotentialVolumePlanningSectionViewDescriptorOTO> callResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.createPotentialVolumePlanningSection(newPotentialVolumePlanningSectionITO),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedCreatePotentialVolumePlanningSectionException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#modifyPotentialVolumePlanningSection(BCiChangedPotentialVolumePlanningSectionITO)}
	 */
	@Test
	public void testModifyPotentialVolumePlanningSection() {

		BCiMethodCallResult<BCiPotentialVolumePlanningSectionDataOTO> getSectionDataCallResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.getPotentialVolumePlanningSectionData(potentialVolumePlanningTestParameter.getPotentialVolumePlanningSectionId()),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedGetPotentialVolumePlanningSectionDataException());

		if (getSectionDataCallResult.isTestSkipped()) {
			return;
		}

		BCiPotentialVolumePlanningSectionDataOTO potentialVolumePlanningSectionDataOTO = getSectionDataCallResult.getResult();

		BCigdChangedPotentialVolumePlanningSectionITO changedPotentialVolumePlanningSectionITO = new BCcgdChangedPotentialVolumePlanningSectionITO();
		fillPotentialVolumePlanningSectionITO(changedPotentialVolumePlanningSectionITO, potentialVolumePlanningSectionDataOTO);
		changedPotentialVolumePlanningSectionITO.setPotentialVolumePlanningSectionId(potentialVolumePlanningTestParameter.getPotentialVolumePlanningSectionId());
		changedPotentialVolumePlanningSectionITO.setChangeTimestamp(potentialVolumePlanningSectionDataOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiPotentialVolumePlanningSectionViewDescriptorOTO> callResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.modifyPotentialVolumePlanningSection(changedPotentialVolumePlanningSectionITO),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedModifyPotentialVolumePlanningSectionException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	private BCigdPotentialVolumePlanningSectionITO fillPotentialVolumePlanningSectionITO(
			BCigdPotentialVolumePlanningSectionITO aPotentialVolumePlanningSectionITO,
			BCiPotentialVolumePlanningSectionDataOTO aPotentialVolumePlanningSectionDataOTO) {

		BCigdPotentialVolumePlanningSectionDateConditionITO stockArrivalDateCondition = null;
		if (potentialVolumePlanningTestParameter.getStockArrivalDate() != null) {
			stockArrivalDateCondition = new BCcgdPotentialVolumePlanningSectionDateConditionITO();
			stockArrivalDateCondition.setComparisonOperator(BCnComparisonOperator.LESS_THAN_OR_EQUALS);
			stockArrivalDateCondition.setDate(potentialVolumePlanningTestParameter.getStockArrivalDate());
		}

		BCigdPotentialVolumePlanningSectionDateConditionITO importerArrivalDateCondition = null;
		if (potentialVolumePlanningTestParameter.getImporterArrivalDate() != null) {
			importerArrivalDateCondition = new BCcgdPotentialVolumePlanningSectionDateConditionITO();
			importerArrivalDateCondition.setComparisonOperator(BCnComparisonOperator.LESS_THAN_OR_EQUALS);
			importerArrivalDateCondition.setDate(potentialVolumePlanningTestParameter.getImporterArrivalDate());
		}

		BCigdPotentialVolumePlanningSectionCustomerCategoryConditionITO customerCategoryCondition = null;
		if (potentialVolumePlanningTestParameter.getCustomerCategoryIdList() != null) {
			customerCategoryCondition = new BCcgdPotentialVolumePlanningSectionCustomerCategoryConditionITO();
			customerCategoryCondition.setAssignmentType(BCnConditionAssignmentType.INCLUDE);
			customerCategoryCondition.setConditionItemList(potentialVolumePlanningTestParameter.getCustomerCategoryIdList());
		}

		BCigdPotentialVolumePlanningSectionNadinActionConditionITO nadinActionCondition = null;
		if (potentialVolumePlanningTestParameter.getNadinActionCodeList() != null) {
			nadinActionCondition = new BCcgdPotentialVolumePlanningSectionNadinActionConditionITO();
			nadinActionCondition.setAssignmentType(BCnConditionAssignmentType.INCLUDE);
			nadinActionCondition.setConditionItemList(potentialVolumePlanningTestParameter.getNadinActionCodeList());
		}

		BCigdPotentialVolumePlanningSectionDealerConditionITO sellingDealerCondition = null;
		if (potentialVolumePlanningTestParameter.getSellingDealerIdList() != null) {
			sellingDealerCondition = new BCcgdPotentialVolumePlanningSectionDealerConditionITO();
			sellingDealerCondition.setAssignmentType(BCnConditionAssignmentType.INCLUDE);
			sellingDealerCondition.setConditionItemList(potentialVolumePlanningTestParameter.getSellingDealerIdList());
		}

		BCigdPotentialVolumePlanningSectionDealerConditionITO supplierDealerCondition = null;
		if (potentialVolumePlanningTestParameter.getSupplierDealerIdList() != null) {
			supplierDealerCondition = new BCcgdPotentialVolumePlanningSectionDealerConditionITO();
			supplierDealerCondition.setAssignmentType(BCnConditionAssignmentType.INCLUDE);
			supplierDealerCondition.setConditionItemList(potentialVolumePlanningTestParameter.getSupplierDealerIdList());
		}

		List<BCiPotentialVolumePlanCarModelItemITO> carModelItemList = aPotentialVolumePlanningSectionDataOTO.getCarModelData().getCarModelList().stream().map(
				e -> {
					BCigdPotentialVolumePlanCarModelItemITO carModelItemITO = new BCcgdPotentialVolumePlanCarModelItemITO();
					carModelItemITO.setItemId(e.getCarModelId());
					carModelItemITO.setPlannedVolumeRate(BigDecimal.ONE);
					carModelItemITO.setPlannedVolumeValue(10);
					return carModelItemITO;
				}).collect(Collectors.toList());

		aPotentialVolumePlanningSectionITO.setPlanningSectionName("Section name");
		aPotentialVolumePlanningSectionITO.setPlanningSectionType(potentialVolumePlanningTestParameter.getPotentialVolumePlanningSectionType());
		aPotentialVolumePlanningSectionITO.setStockArrivalDateCondition(stockArrivalDateCondition);
		aPotentialVolumePlanningSectionITO.setImporterArrivalDateCondition(importerArrivalDateCondition);
		aPotentialVolumePlanningSectionITO.setCustomerCategoryCondition(customerCategoryCondition);
		aPotentialVolumePlanningSectionITO.setNadinActionCondition(nadinActionCondition);
		aPotentialVolumePlanningSectionITO.setSellingDealerCondition(sellingDealerCondition);
		aPotentialVolumePlanningSectionITO.setSupplierDealerCondition(supplierDealerCondition);
		aPotentialVolumePlanningSectionITO.setCarModelList(carModelItemList);

		return aPotentialVolumePlanningSectionITO;
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#deletePotentialVolumePlanningSection(BCcDataId, Long)}
	 */
	@Test
	public void testDeletePotentialVolumePlanningSection() {

		BCiPotentialVolumePlanningExpectedExceptions expectedExceptions = potentialVolumePlanningTestParameter.getExpectedExceptions();

		testDeleteMethod(
				potentialVolumePlanningTestParameter.getPotentialVolumePlanningSectionId(),
				potentialVolumePlanningFacade::deletePotentialVolumePlanningSection,
				potentialVolumePlanningFacade::getPotentialVolumePlanningSectionData,
				expectedExceptions.getExpectedGetPotentialVolumePlanningSectionDataException(),
				expectedExceptions.getExpectedDeletePotentialVolumePlanningSectionException());

	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#calculatePotentialVolumePlanData(BCcDataId)}}
	 */
	@Test
	public void testCalculatePotentialVolumePlanData() {

		BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.calculatePotentialVolumePlanData(potentialVolumePlanningTestParameter.getPotentialVolumePlanId()),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedCalculatePotentialVolumePlanDataException());

	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#validatePotentialVolumePlan(BCcDataId)}}
	 */
	@Test
	public void testValidatePotentialVolumePlan() {

		BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.validatePotentialVolumePlan(potentialVolumePlanningTestParameter.getPotentialVolumePlanId()),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedValidatePotentialVolumePlanException());

	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#publishPotentialVolumePlan(BCcDataId, boolean)}}
	 */
	@Test
	public void testPublishPotentialVolumePlan() {

		BCiMethodCallResult<BCiPotentialVolumePlanValidationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.publishPotentialVolumePlan(
						potentialVolumePlanningTestParameter.getPotentialVolumePlanId(),
						false),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedPublishPotentialVolumePlanException());
		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanValidationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(potentialVolumePlanValidationResultOTO);
		Assert.assertTrue(potentialVolumePlanValidationResultOTO.isValid());
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#freezePotentialVolumePlan(BCcDataId, boolean)} (BCcDataId, boolean)}}
	 */
	@Test
	public void testFreezePotentialVolumePlan() {

		BCiMethodCallResult<BCiPotentialVolumePlanValidationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.freezePotentialVolumePlan(
						potentialVolumePlanningTestParameter.getPotentialVolumePlanId(),
						false),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedFreezePotentialVolumePlanException());
		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPotentialVolumePlanValidationResultOTO potentialVolumePlanValidationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(potentialVolumePlanValidationResultOTO);
		Assert.assertTrue(potentialVolumePlanValidationResultOTO.isValid());
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getPotentialVolumePlanReport(BCcDataId)}
	 */
	@Test
	public void testGetPotentialVolumePlanReport() {

		BCiMethodCallResult<BCcDataId> callResult = BCsAssert.assertMethodCall(
				() -> potentialVolumePlanningFacade.getPotentialVolumePlanReport(
						potentialVolumePlanningTestParameter.getPotentialVolumePlanId()),
				potentialVolumePlanningTestParameter.getExpectedExceptions().getExpectedGetPotentialVolumePlanReportException());

		if (callResult.isTestSkipped()) {
			return;
		}

		BCcDataId result = callResult.getResult();
		Assert.assertNotNull(result);
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getAvailablePotentialVolumePlanList(BCnDataSourceType)}
	 */
	@Test
	public void testGetAvailablePotentialVolumePlanList() {

		BCnDataSourceType dataSourceType = potentialVolumePlanningTestParameter.getDataSourceType();
		if (dataSourceType == null) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availablePotentialVolumePlanList = potentialVolumePlanningFacade.getAvailablePotentialVolumePlanList(
				dataSourceType);

		Assert.assertNotNull(availablePotentialVolumePlanList);
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getAvailableCustomerCategoryList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableCustomerCategoryList() {

		BCcDataId potentialVolumePlanId = potentialVolumePlanningTestParameter.getPotentialVolumePlanId();
		if (potentialVolumePlanId == null) {
			return;
		}

		List<BCiCustomerCategorySelectableTreeItemOTO> availableCustomerCategoryList = potentialVolumePlanningFacade.getAvailableCustomerCategoryList(
				potentialVolumePlanId);

		Assert.assertNotNull(availableCustomerCategoryList);
		Assert.assertFalse(availableCustomerCategoryList.isEmpty());
	}

	/**
	 * Tests {@link BCiPotentialVolumePlanningFacade#getAvailableNadinActionList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableNadinActionList() {

		BCcDataId potentialVolumePlanId = potentialVolumePlanningTestParameter.getPotentialVolumePlanId();
		if (potentialVolumePlanId == null) {
			return;
		}

		List<String> availableNadinActionList = potentialVolumePlanningFacade.getAvailableNadinActionList(
				potentialVolumePlanId);

		Assert.assertNotNull(availableNadinActionList);
		Assert.assertFalse(availableNadinActionList.isEmpty());
	}
}
