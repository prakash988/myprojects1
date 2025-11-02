package com.bcpraha.prj.sdbp.bl.facade.car;

import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarSelectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.common.to.car.BCiCarItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdChangedCarDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdChangedCarPlanningDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiChangedCarDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiChangedCarPlanningDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCcgdDateValueHistoryITO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCnDateValueModificationType;

/**
 * <p>
 * Title: {@link BCtcCarFacadeTest}
 * </p>
 * <p>
 * Description: Car facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 10:45
 */
public class BCtcCarFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCarFacade carFacade;

	private final BCiCarTestParameter carTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcCarExpectedExceptions noExceptions = new BCcCarExpectedExceptions(null);

		// [0]
		parameterBag.add(new BCcCarTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createCarId(1L),
				"carVinData.xlsx",
				BCnCarSelectionDocumentType.VIN,
				1,
				noExceptions,
				BCsFacadeTestUtils.createTransportPlanningParameterId(1L),
				BCnPlanningParameterDefinitionType.TRANSPORT)
		);
		// [1]
		parameterBag.add(new BCcCarTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createCarId(1L),
				"carCommissionYearAndNumberData.xlsx",
				BCnCarSelectionDocumentType.COMMISSION_NUMBER_AND_YEAR,
				1,
				noExceptions,
				BCsFacadeTestUtils.createTransportPlanningParameterId(1L),
				BCnPlanningParameterDefinitionType.TRANSPORT)
		);

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcCarFacadeTest}
	 *
	 * @param aCarTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcCarFacadeTest(BCiCarTestParameter aCarTestParameter) {
		super();
		carTestParameter = aCarTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return carTestParameter;
	}

	/**
	 * Tests {@link BCiCarFacade#getCarBrowseView(BCcDataId, BCiCarFilterITO, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCarBrowseView() {

		testBrowseViewMethod(
				dataFilter -> carFacade.getCarBrowseView(null, null, dataFilter),
				null,
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.COMMISSION_NUMBER,
				carTestParameter.getExpectedCarCount(),
				carTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarFacade#getCarBrowseView(BCcDataId, BCiCarFilterITO, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCarBrowseViewCarSelection() {

		assertCarSelectionTransactionMethod(
				carTestParameter,
				(aTransactionId) -> { // select the given car, then check that only the selected car was returned in the browse view
					BCcFilterBinaryCondition<Boolean> condition = BCsFilterUtils.createCondition(
							BCcgTOMetadata.CAR_CAR_ITEM_OTO.IS_SELECTED,
							BCnComparisonOperator.EQUALS,
							true);
					BCiDataFilterITO<Object> dataFilter = BCsFilterUtils.createFilter(condition);

					BCiCarBrowseViewOTO carBrowseViewOTO = carFacade.getCarBrowseView(aTransactionId, null, dataFilter);
					List<BCiCarItemOTO> filteredResult = carBrowseViewOTO.getData();

					for (BCiCarItemOTO carItemOTO : filteredResult) {
						boolean isValueExpected = BCsObjectUtils.objectsEqual(
								carItemOTO.getCarId(),
								carTestParameter.getCarId());
						Assert.assertTrue(carItemOTO.getIsSelected());
						Assert.assertTrue(isValueExpected);
					}
				},
				carTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests {@link BCiCarFacade#getCarBrowseExport(BCcDataId, BCiCarFilterITO, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCarBrowseExport() {

		testBrowseExportMethod(
				filter -> carFacade.getCarBrowseExport(null, null, filter),
				null,
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.class,
				carTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarFacade#startCarSelectionTransaction(BCiCarFilterITO)} and {@link BCiCarFacade#closeCarSelectionTransaction(BCcDataId, BCiCarFilterITO)}
	 */
	@Test
	public void testCarSelectionTransaction() {
		assertCarTransactionMethod(carTestParameter, (aTransactionId) -> {
		}, null);
	}

	/**
	 * Tests {@link BCiCarFacade#selectCar(BCcDataId, BCiCarFilterITO, BCcDataId)}
	 */
	@Test
	public void testSelectCar() {
		assertCarSelectionTransactionMethod(carTestParameter, (aTransactionId) -> {
		}, null);
	}

	/**
	 * Tests {@link BCiCarFacade#deselectCar(BCcDataId, BCiCarFilterITO, BCcDataId)}
	 */
	@Test
	public void testDeselectCar() {
		assertCarSelectionTransactionMethod(
				carTestParameter,
				(aTransactionId) -> carFacade.deselectCar(aTransactionId, null, carTestParameter.getCarId()),
				carTestParameter.getExpectedExceptions().getExpectedCarDeselectionException());
	}

	/**
	 * Tests {@link BCiCarFacade#selectAllCars(BCcDataId, BCiCarFilterITO, BCiDataFilterITO)}
	 */
	@Test
	public void testSelectAllCars() {

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		assertCarTransactionMethod(
				carTestParameter,
				(aTransactionId) -> carFacade.selectAllCars(
						aTransactionId,
						null,
						dataFilterITO),
				carTestParameter.getExpectedExceptions().getExpectedAllCarsSelectionException());
	}

	/**
	 * Tests {@link BCiCarFacade#selectCars(BCcDataId, BCiCarFilterITO, BCcDataId, BCnCarSelectionDocumentType)}
	 *
	 * @throws IOException e
	 */
	@Test
	public void testSelectCars() throws IOException {

		if (carTestParameter.getCarSelectionDocumentPath() == null) {
			return;
		}

		BCcDataId documentId = uploadDocument(carTestParameter.getCarSelectionDocumentPath());

		assertCarTransactionMethod(
				carTestParameter,
				(aTransactionId) -> carFacade.selectCars(
						aTransactionId,
						null,
						documentId,
						carTestParameter.getCarSelectionDocumentType()),
				carTestParameter.getExpectedExceptions().getExpectedCarsSelectionException());
	}

	/**
	 * Tests {@link BCiCarFacade#selectCars(BCcDataId, BCiCarFilterITO, BCnPlanningParameterDefinitionType, BCcDataId)}
	 */
	@Test
	public void testSelectCarsByPlanningParameter() {

		assertCarTransactionMethod(
				carTestParameter,
				(aTransactionId) -> carFacade.selectCars(
						aTransactionId,
						null,
						carTestParameter.getPlanningParameterDefinitionType(),
						carTestParameter.getPlanningParameterId()),
				carTestParameter.getExpectedExceptions().getExpectedCarsSelectionException());
	}

	/**
	 * Tests {@link BCiCarFacade#deleteCarSelection(BCcDataId, BCiCarFilterITO,)}
	 */
	@Test
	public void testDeleteCarSelection() {
		assertCarTransactionMethod(
				carTestParameter,
				(aTransactionId) -> carFacade.deleteCarSelection(aTransactionId, null),
				carTestParameter.getExpectedExceptions().getExpectedCarSelectionDeletionException());
	}

	/**
	 * Tests {@link BCiCarFacade#getBulkModifyCarData(BCcDataId, BCiCarFilterITO)}
	 */
	@Test
	public void testGetBulkModifyCarData() {

		assertCarTransactionMethod(
				carTestParameter,
				(aTransactionId) -> carFacade.getBulkModifyCarData(aTransactionId, null),
				carTestParameter.getExpectedExceptions().getExpectedGetCarBulkModificationException());

		/* LPTASK Hynek Noll 05.10.2021 17:17 We can't check if the returned OTO is not null ... probably OK */
	}

	/**
	 * Tests {@link BCiCarFacade#bulkModifyCarData(BCcDataId, BCiCarFilterITO, BCiChangedCarDataITO)}
	 */
	@Test
	public void testBulkModifyCarData() {
		/* LPTASK Hynek Noll 05.10.2021 17:21 Move to dataProvider / generalize somehow to be common w/ testModifyCarPlanningData?  */

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcgdDateValueHistoryITO plannedTransshipPointArrivalDateValueITO = new BCcgdDateValueHistoryITO();
		plannedTransshipPointArrivalDateValueITO.setValue(currentDate);
		plannedTransshipPointArrivalDateValueITO.setDeltaInDays(null);
		plannedTransshipPointArrivalDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		plannedTransshipPointArrivalDateValueITO.setDescription("PlannedTransshipPointArrivalDate");

		BCcgdDateValueHistoryITO correctedActualTransshipPointArrivalDateValueITO = new BCcgdDateValueHistoryITO();
		correctedActualTransshipPointArrivalDateValueITO.setValue(currentDate);
		correctedActualTransshipPointArrivalDateValueITO.setDeltaInDays(null);
		correctedActualTransshipPointArrivalDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		correctedActualTransshipPointArrivalDateValueITO.setDescription("CorrectedActualTransshipPointArrivalDate");

		BCcgdDateValueHistoryITO plannedTransshipPointDepartureDateValueITO = new BCcgdDateValueHistoryITO();
		plannedTransshipPointDepartureDateValueITO.setValue(currentDate);
		plannedTransshipPointDepartureDateValueITO.setDeltaInDays(null);
		plannedTransshipPointDepartureDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		plannedTransshipPointDepartureDateValueITO.setDescription("PlannedTransshipPointDepartureDate");

		BCcgdDateValueHistoryITO correctedActualTransshipPointDepartureDateValueITO = new BCcgdDateValueHistoryITO();
		correctedActualTransshipPointDepartureDateValueITO.setValue(currentDate);
		correctedActualTransshipPointDepartureDateValueITO.setDeltaInDays(null);
		correctedActualTransshipPointDepartureDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		correctedActualTransshipPointDepartureDateValueITO.setDescription("CorrectedActualTransshipPointDepartureDate");

		BCcgdDateValueHistoryITO plannedStockArrivalDateValueITO = new BCcgdDateValueHistoryITO();
		plannedStockArrivalDateValueITO.setValue(currentDate);
		plannedStockArrivalDateValueITO.setDeltaInDays(null);
		plannedStockArrivalDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		plannedStockArrivalDateValueITO.setDescription("PlannedStockArrivalDate");

		BCcgdDateValueHistoryITO correctedActualStockArrivalDateValueITO = new BCcgdDateValueHistoryITO();
		correctedActualStockArrivalDateValueITO.setValue(currentDate);
		correctedActualStockArrivalDateValueITO.setDeltaInDays(null);
		correctedActualStockArrivalDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		correctedActualStockArrivalDateValueITO.setDescription("CorrectedActualStockArrivalDate");

		BCcgdDateValueHistoryITO plannedCustomerDeliveryDateValueITO = new BCcgdDateValueHistoryITO();
		plannedCustomerDeliveryDateValueITO.setValue(currentDate);
		plannedCustomerDeliveryDateValueITO.setDeltaInDays(null);
		plannedCustomerDeliveryDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		plannedCustomerDeliveryDateValueITO.setDescription("PlannedCustomerDeliveryDate");

		BCcgdChangedCarDataITO changedCarDataITO = new BCcgdChangedCarDataITO();
		changedCarDataITO.setPlannedTransshipPointArrivalDateValue(plannedTransshipPointArrivalDateValueITO);
		changedCarDataITO.setCorrectedActualTransshipPointArrivalDateValue(correctedActualTransshipPointArrivalDateValueITO);
		changedCarDataITO.setPlannedTransshipPointDepartureDateValue(plannedTransshipPointDepartureDateValueITO);
		changedCarDataITO.setCorrectedActualTransshipPointDepartureDateValue(correctedActualTransshipPointDepartureDateValueITO);
		changedCarDataITO.setPlannedStockArrivalDateValue(plannedStockArrivalDateValueITO);
		changedCarDataITO.setCorrectedActualStockArrivalDateValue(correctedActualStockArrivalDateValueITO);
		changedCarDataITO.setPlannedCustomerDeliveryDateValue(plannedCustomerDeliveryDateValueITO);

		assertCarTransactionMethod(
				carTestParameter,
				(aTransactionId) -> carFacade.bulkModifyCarData(aTransactionId, null, changedCarDataITO),
				carTestParameter.getExpectedExceptions().getExpectedCarBulkModificationException());
	}

	/**
	 * Tests {@link BCiCarFacade#getCarDetail(BCcDataId)}
	 */
	@Test
	public void testGetCarDetail() {

		testViewDetailMethod(
				carTestParameter.getCarId(),
				carFacade::getCarDetail,
				carTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarFacade#getCarBasicData(BCcDataId)}
	 */
	@Test
	public void testGetCarBasicData() {

		testViewDetailMethod(
				carTestParameter.getCarId(),
				carFacade::getCarBasicData,
				carTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarFacade#getCarOrderData(BCcDataId)}
	 */
	@Test
	public void testGetCarOrderData() {

		testViewDetailMethod(
				carTestParameter.getCarId(),
				carFacade::getCarOrderData,
				carTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarFacade#getCarPlanningData(BCcDataId)}
	 */
	@Test
	public void testGetCarPlanningData() {

		testViewDetailMethod(
				carTestParameter.getCarId(),
				carFacade::getCarPlanningData,
				carTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarFacade#modifyCarPlanningData(BCiChangedCarPlanningDataITO)}
	 */
	@Test
	public void testModifyCarPlanningData() {

		BCiMethodCallResult<BCiCarPlanningDataOTO> carPlanningDataResult = BCsAssert.assertMethodCall(
				() -> carFacade.getCarPlanningData(carTestParameter.getCarId()),
				carTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (carPlanningDataResult.isTestSkipped()) {
			return;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCiCarPlanningDataOTO carPlanningDataOTO = carPlanningDataResult.getResult();
		Assert.assertNotNull(carPlanningDataOTO);

		BCcgdDateValueHistoryITO plannedTransshipPointArrivalDateValueITO = new BCcgdDateValueHistoryITO();
		plannedTransshipPointArrivalDateValueITO.setValue(currentDate);
		plannedTransshipPointArrivalDateValueITO.setDeltaInDays(null);
		plannedTransshipPointArrivalDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		plannedTransshipPointArrivalDateValueITO.setDescription("PlannedTransshipPointArrivalDate");

		BCcgdDateValueHistoryITO correctedActualTransshipPointArrivalDateValueITO = new BCcgdDateValueHistoryITO();
		correctedActualTransshipPointArrivalDateValueITO.setValue(currentDate);
		correctedActualTransshipPointArrivalDateValueITO.setDeltaInDays(null);
		correctedActualTransshipPointArrivalDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		correctedActualTransshipPointArrivalDateValueITO.setDescription("CorrectedActualTransshipPointArrivalDate");

		BCcgdDateValueHistoryITO plannedTransshipPointDepartureDateValueITO = new BCcgdDateValueHistoryITO();
		plannedTransshipPointDepartureDateValueITO.setValue(currentDate);
		plannedTransshipPointDepartureDateValueITO.setDeltaInDays(null);
		plannedTransshipPointDepartureDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		plannedTransshipPointDepartureDateValueITO.setDescription("PlannedTransshipPointDepartureDate");

		BCcgdDateValueHistoryITO correctedActualTransshipPointDepartureDateValueITO = new BCcgdDateValueHistoryITO();
		correctedActualTransshipPointDepartureDateValueITO.setValue(currentDate);
		correctedActualTransshipPointDepartureDateValueITO.setDeltaInDays(null);
		correctedActualTransshipPointDepartureDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		correctedActualTransshipPointDepartureDateValueITO.setDescription("CorrectedActualTransshipPointDepartureDate");

		BCcgdDateValueHistoryITO plannedStockArrivalDateValueITO = new BCcgdDateValueHistoryITO();
		plannedStockArrivalDateValueITO.setValue(currentDate);
		plannedStockArrivalDateValueITO.setDeltaInDays(null);
		plannedStockArrivalDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		plannedStockArrivalDateValueITO.setDescription("PlannedStockArrivalDate");

		BCcgdDateValueHistoryITO correctedActualStockArrivalDateValueITO = new BCcgdDateValueHistoryITO();
		correctedActualStockArrivalDateValueITO.setValue(currentDate);
		correctedActualStockArrivalDateValueITO.setDeltaInDays(null);
		correctedActualStockArrivalDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		correctedActualStockArrivalDateValueITO.setDescription("CorrectedActualStockArrivalDate");

		BCcgdDateValueHistoryITO plannedCustomerDeliveryDateValueITO = new BCcgdDateValueHistoryITO();
		plannedCustomerDeliveryDateValueITO.setValue(currentDate);
		plannedCustomerDeliveryDateValueITO.setDeltaInDays(null);
		plannedCustomerDeliveryDateValueITO.setModificationType(BCnDateValueModificationType.ABSOLUTE);
		plannedCustomerDeliveryDateValueITO.setDescription("PlannedCustomerDeliveryDate");

		BCcgdChangedCarPlanningDataITO changedCarPlanningDataITO = new BCcgdChangedCarPlanningDataITO();
		changedCarPlanningDataITO.setCarId(carPlanningDataOTO.getCarId());
		changedCarPlanningDataITO.setChangeTimestamp(carPlanningDataOTO.getChangeTimestamp());
		changedCarPlanningDataITO.setPlannedTransshipPointArrivalDateValue(plannedTransshipPointArrivalDateValueITO);
		changedCarPlanningDataITO.setCorrectedActualTransshipPointArrivalDateValue(correctedActualTransshipPointArrivalDateValueITO);
		changedCarPlanningDataITO.setPlannedTransshipPointDepartureDateValue(plannedTransshipPointDepartureDateValueITO);
		changedCarPlanningDataITO.setCorrectedActualTransshipPointDepartureDateValue(
				correctedActualTransshipPointDepartureDateValueITO);
		changedCarPlanningDataITO.setPlannedStockArrivalDateValue(plannedStockArrivalDateValueITO);
		changedCarPlanningDataITO.setCorrectedActualStockArrivalDateValue(correctedActualStockArrivalDateValueITO);
		changedCarPlanningDataITO.setPlannedCustomerDeliveryDateValue(plannedCustomerDeliveryDateValueITO);

		BCsAssert.assertMethodCall(
				() -> carFacade.modifyCarPlanningData(changedCarPlanningDataITO),
				carTestParameter.getExpectedExceptions().getExpectedCarPlanningDataModificationException());
	}

	/**
	 * Tests {@link BCiCarFacade#getAvailableFilterTransshipPointNameList()}
	 */
	@Test
	public void testGetAvailableFilterTransshipPointNameList() {

		List<String> transshipPointNameList = carFacade.getAvailableFilterTransshipPointNameList();

		Assert.assertNotNull(transshipPointNameList);
		Assert.assertFalse(transshipPointNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiCarFacade#getAvailableFilterCustomerCategoryCodeList()}
	 */
	@Test
	public void testGetAvailableFilterCustomerCategoryCodeList() {

		List<String> availableFilterCustomerCategoryCodeList = carFacade.getAvailableFilterCustomerCategoryCodeList();

		Assert.assertNotNull(availableFilterCustomerCategoryCodeList);
		Assert.assertFalse(availableFilterCustomerCategoryCodeList.isEmpty());
	}

	/**
	 * Tests {@link BCiCarFacade#getAvailableFilterCarBrandList()}
	 */
	@Test
	public void testGetAvailableFilterCarBrandList() {

		List<BCnCarBrand> availableFilterCarBrandList = carFacade.getAvailableFilterCarBrandList();

		Assert.assertNotNull(availableFilterCarBrandList);
		Assert.assertFalse(availableFilterCarBrandList.isEmpty());
	}

	/**
	 * Tests {@link BCiCarFacade#getAvailableFilterCarModelCodeList()}
	 */
	@Test
	public void testGetAvailableFilterCarModelCodeList() {

		List<String> availableFilterCarModelCodeList = carFacade.getAvailableFilterCarModelCodeList();

		Assert.assertNotNull(availableFilterCarModelCodeList);
		Assert.assertFalse(availableFilterCarModelCodeList.isEmpty());
	}

	/**
	 * @param aCarTestParameter car test parameter
	 * @param aCarTransactionConsumerFunction transaction consumer function
	 * @param aExpectedFunctionException function exception
	 */
	private void assertCarTransactionMethod(
			BCiCarTestParameter aCarTestParameter,
			Consumer<BCcDataId> aCarTransactionConsumerFunction,
			Class<?> aExpectedFunctionException) {

		BCiMethodCallResult<BCcDataId> startTransactionResult = BCsAssert.assertMethodCall(
				() -> carFacade.startCarSelectionTransaction(null),
				aCarTestParameter.getExpectedExceptions().getExpectedStartCarTransactionException());

		if (startTransactionResult.isTestSkipped()) {
			return;
		}

		BCcDataId transactionId = startTransactionResult.getResult();
		Assert.assertNotNull(transactionId);

		BCsAssert.assertMethodCall(
				() -> aCarTransactionConsumerFunction.accept(transactionId),
				aExpectedFunctionException);

		BCsAssert.assertMethodCall(
				() -> carFacade.closeCarSelectionTransaction(transactionId, null),
				aCarTestParameter.getExpectedExceptions().getExpectedCloseCarTransactionException());
	}

	/**
	 * @param aCarTestParameter car test parameter
	 * @param aFunction function to be executed before the car selection
	 * @param aExpectedFunctionException function exception
	 */
	private void assertCarSelectionTransactionMethod(
			BCiCarTestParameter aCarTestParameter,
			Consumer<BCcDataId> aFunction,
			Class<?> aExpectedFunctionException) {

		assertCarTransactionMethod(
				aCarTestParameter,
				(aTransactionId) -> {

					if (aCarTestParameter.getCarId() == null) {
						return;
					}

					BCiMethodCallResult<Void> carSelectionResult = BCsAssert.assertMethodCall(
							() -> carFacade.selectCar(
									aTransactionId,
									null,
									aCarTestParameter.getCarId()),
							aCarTestParameter.getExpectedExceptions().getExpectedCarSelectionException());

					if (carSelectionResult.isTestSkipped()) {
						return;
					}

					aFunction.accept(aTransactionId);
				},
				aExpectedFunctionException);
	}
}
