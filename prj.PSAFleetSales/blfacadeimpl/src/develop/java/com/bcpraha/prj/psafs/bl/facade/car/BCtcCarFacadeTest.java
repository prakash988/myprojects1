package com.bcpraha.prj.psafs.bl.facade.car;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFinancingType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationAdvertisingSubsidyGridViewType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationFinancingDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdChangedCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdNewCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOpvDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationPaymentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiChangedCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiRetailCarOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationFinancingDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdChangedCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdNewCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelOTO;

/**
 * <p>
 * Title: {@link BCtcCarFacadeTest}
 * </p>
 * <p>
 * Description: Car facade test implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 3. 3. 2014 13:14:22
 */
public class BCtcCarFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCarFacade carFacade;

	private final BCiCarFacadeTestParameter carFacadeTestParameter;

	/**
	 * Constructs {@link BCtcCarFacadeTest}
	 *
	 * @param aCarFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCarFacadeTestParameterProvider.class)
	public BCtcCarFacadeTest(BCiCarFacadeTestParameter aCarFacadeTestParameter) {
		super();
		carFacadeTestParameter = aCarFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiCarFacade#findRetailCarOverviewDealers(String)}
	 *
	 */
	@Test
	public void testFindRetailCarOverviewDealers() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiKeyValueOTO<BCcDataId, String>> findRetailCarOverviewDealers = carFacade.findRetailCarOverviewDealers(null);
					return findRetailCarOverviewDealers;
				},
				carFacadeTestParameter.getCarTestParameter().getExpectedExceptions().getExpectedViewPortletException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> result = methodCallResult.getResult();

		Assert.assertNotNull(result);
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getRetailCarOverview(com.bcpraha.prj.psafs.bl.facade.to.car.BCnRetailCarOverviewType, BCcDataId, BCcDataId)}
	 *
	 */
	@Test
	public void testGetRetailCarOverview() {

		BCiMethodCallResult<BCiRetailCarOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiRetailCarOverviewOTO retailCarOverview = carFacade.getRetailCarOverview(null, null, null);
					return retailCarOverview;
				},
				carFacadeTestParameter.getCarTestParameter().getExpectedExceptions().getExpectedViewPortletException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiRetailCarOverviewOTO result = methodCallResult.getResult();
		Assert.assertNotNull(result);
	}

	/**
	 * Tests {@link BCiCarFacade#getAvailableRetailCarOverviewRegionList()}
	 */
	@Test
	public void testGetAvailableRetailCarOverviewRegionList() {

		List<BCiKeyValueOTO<BCcDataId, String>> availableRetailCarOverviewRegionList = carFacade.getAvailableRetailCarOverviewRegionList();
		Assert.assertNotNull(availableRetailCarOverviewRegionList);
		Assert.assertFalse(availableRetailCarOverviewRegionList.isEmpty());
	}

	/**
	 * Tests {@link BCiCarFacade#getCarBonusApplicationOverview(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationOverview() {

		BCcDataId dealerId = carFacadeTestParameter.getCarBonusApplicationTestParameter().getDealerId();
		BCiMethodCallResult<BCiCarBonusApplicationOverviewOTO> methodResult = BCsAssert.assertMethodCall(
				() -> carFacade.getCarBonusApplicationOverview(dealerId),
				carFacadeTestParameter.getCarBonusApplicationTestParameter().getExpectedExceptions().getExpectedCarBonusApplicationOverviewViewingException());

		if (methodResult.isTestSkipped()) {
			return;
		}

		BCiCarBonusApplicationOverviewOTO result = methodResult.getResult();
		Assert.assertNotNull(result);
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationPositionByFilter(BCcDataId, BCcDataId, com.bcpraha.common.common.filter.BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationPositionByFilter() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();
		final BCcDataId customerId = carBonusApplicationTestParameter.getCustomerId();
		final BCcDataId carBonusApplicationId = carBonusApplicationTestParameter.getCarBonusApplicationId();

		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCiMethodCallResult<BCiRecordPositionInResultSetOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {

					BCiRecordPositionInResultSetOTO recordPositionByFilterOTO = carFacade.getCarBonusApplicationPositionByFilter(
							customerId,
							carBonusApplicationId,
							dataFilterITO);
					return recordPositionByFilterOTO;
				},
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiRecordPositionInResultSetOTO recordPositionByFilterOTO = methodCallResult.getResult();

		Assert.assertNotNull(recordPositionByFilterOTO);
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationBrowseView(BCcDataId, BCcDataId, com.bcpraha.common.common.filter.BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationBrowseView() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(
				() -> assertDataBrowseViewMethodCall(
						() -> carFacade.getCarBonusApplicationBrowseView(
								carBonusApplicationTestParameter.getCustomerId(),
								null,
								dataFilterITO),
						carBonusApplicationTestParameter.getExpectedCarBonusApplicationCount()),
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationBrowseView(BCcDataId, BCcDataId, com.bcpraha.common.common.filter.BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationGlobalBrowseView() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(() -> {

			BCiCarBonusApplicationBrowseViewOTO cbaBrowseViewOTO = carFacade.getCarBonusApplicationBrowseView(null, null, dataFilterITO);
			Assert.assertNotNull(cbaBrowseViewOTO);

		}, carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCarBonusApplicationGlobalBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetCarBonusApplicationBrowseExportAsyncProcess() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		BCsAssert.assertMethodCall(
				() -> {

					final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CAR_BONUS_APPLICATION_ID,
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_VIN
					}, null);

					assertDataGenerationAsyncProcessMethodCall(
							() -> {
								String pId = carFacade.getCarBonusApplicationBrowseExportAsyncProcess(
										carBonusApplicationTestParameter.getCustomerId(),
										filter);
								return pId;
							},
							ASYNC_PROCESS_TIMEOUT_MILLIS);
				},
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationBrowseExport() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		BCsAssert.assertMethodCall(
				() -> {

					final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CAR_BONUS_APPLICATION_ID,
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_VIN
					}, null);

					assertDataGenerationMethodCall(() -> carFacade.getCarBonusApplicationBrowseExport(
							carBonusApplicationTestParameter.getCustomerId(),
							filter));

				},
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiCarFacade#getCarBonusApplicationDetail(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationDetail() {
		BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();
		final BCcDataId carBonusApplicationId = carBonusApplicationTestParameter.getCarBonusApplicationId();

		if (carBonusApplicationId == null) {
			return;
		}

		BCiMethodCallResult<BCiCarBonusApplicationDetailOTO> carBonusApplicationDetailResult = BCsAssert.assertMethodCall(
				() -> carFacade.getCarBonusApplicationDetail(carBonusApplicationId),
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (carBonusApplicationDetailResult.isTestSkipped()) {
			return;
		}

		BCiCarBonusApplicationDetailOTO carBonusApplicationDetailOTO = carBonusApplicationDetailResult.getResult();
		Assert.assertNotNull(carBonusApplicationDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationDetailForNewCarBonusApplication(BCcDataId, BCiCarBonusApplicationOpvDataITO)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationDetailForNewCarBonusApplication() {
		BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();
		final BCcDataId customerId = carBonusApplicationTestParameter.getCustomerId();

		BCiMethodCallResult<BCiCarBonusApplicationDetailOTO> carBonusApplicationDetailResult = BCsAssert.assertMethodCall(
				() -> carFacade.getCarBonusApplicationDetailForNewCarBonusApplication(customerId, carBonusApplicationTestParameter.getOpvData()),
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (carBonusApplicationDetailResult.isTestSkipped()) {
			return;
		}

		BCiCarBonusApplicationDetailOTO carBonusApplicationDetailOTO = carBonusApplicationDetailResult.getResult();
		Assert.assertNotNull(carBonusApplicationDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationPaymentList(BCcDataId, BCnCarBonusApplicationPaymentType)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationPaymentList() {

		BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		BCcDataId carBonusApplicationId = carBonusApplicationTestParameter.getCarBonusApplicationId();
		if (carBonusApplicationId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiCarBonusApplicationPaymentOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> carFacade.getCarBonusApplicationPaymentList(
						carBonusApplicationId,
						carBonusApplicationTestParameter.getCarBonusApplicationPaymentType()),
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCarBonusApplicationPaymentListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiCarBonusApplicationPaymentOTO> carBonusApplicationPaymentList = methodCallResult.getResult();
		Assert.assertNotNull(carBonusApplicationPaymentList);
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#createCarBonusApplication(com.bcpraha.prj.psafs.bl.facade.to.car.BCiNewCarBonusApplicationITO)}
	 *
	 */
	@Test
	public void testCreateCarBonusApplication() {

		BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();
		final BCcDataId customerId = carBonusApplicationTestParameter.getCustomerId();
		BCcDataId dealerId = carBonusApplicationTestParameter.getDealerId();

		String orderNumber = carBonusApplicationTestParameter.getOrderNumber();
		BCiCarBonusApplicationOpvDataITO opvDataITO = carBonusApplicationTestParameter.getOpvData();

		BCiMethodCallResult<BCiCarBonusApplicationValidationResultOTO> validateCarBonusApplicationResult = BCsAssert.assertMethodCall(
				() -> carFacade.validateCarBonusApplication(
						null,
						customerId,
						dealerId,
						orderNumber,
						null,
						opvDataITO),
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (validateCarBonusApplicationResult.isTestSkipped()) {
			return;
		}

		BCiCarBonusApplicationValidationResultOTO carBonusApplicationValidationResultOTO = validateCarBonusApplicationResult.getResult();

		Assert.assertEquals(
				carBonusApplicationValidationResultOTO.isSuccess(),
				carBonusApplicationTestParameter.isExpectedValidationSuccessful());
		if (!carBonusApplicationValidationResultOTO.isSuccess()) {
			return;
		}

		BCiKeyValueOTO<BCcDataId, String> dealerOTO = carBonusApplicationValidationResultOTO.getDealer();
		if (dealerOTO == null) {
			Assert.assertNull(dealerId);
			return;
		}

		BCiKeyValueOTO<String, String> carOrderOTO = carBonusApplicationValidationResultOTO.getCarOrder();
		BCiCustomerContractCarModelOTO customerContractCarModelOTO = carBonusApplicationValidationResultOTO.getCustomerContractCarModel();
		List<BCcDataId> customerContractSpecialBonusList = Collections.emptyList();

		BCigdCarBonusApplicationFinancingDataITO financingDataITO = new BCcgdCarBonusApplicationFinancingDataITO();
		financingDataITO.setBankProductNumber(null);
		financingDataITO.setFinancingProviderId(null);
		financingDataITO.setFinancingType(BCnCarBonusApplicationFinancingType.OTHER);

		final BCigdNewCarBonusApplicationITO newCarBonusApplicationITO = new BCcgdNewCarBonusApplicationITO();
		newCarBonusApplicationITO.setCustomerId(customerId);
		newCarBonusApplicationITO.setDealerId(dealerOTO.getId());
		newCarBonusApplicationITO.setOrderNumber(carOrderOTO.getId());
		newCarBonusApplicationITO.setOpvData(opvDataITO);
		newCarBonusApplicationITO.setCustomerContractCarModelId(customerContractCarModelOTO.getId());
		newCarBonusApplicationITO.setDiscount(customerContractCarModelOTO.getDiscount());
		newCarBonusApplicationITO.setEmployeeCertificateNumber(null);
		newCarBonusApplicationITO.setFinancingData(financingDataITO);
		newCarBonusApplicationITO.setCustomerContractSpecialBonusList(customerContractSpecialBonusList);

		BCiMethodCallResult<BCcDataId> createCarBonusApplicationResult = BCsAssert.assertMethodCall(() -> carFacade.createCarBonusApplication(
				newCarBonusApplicationITO), carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createCarBonusApplicationResult.isTestSkipped()) {
			return;
		}

		BCcDataId carBonusApplicationId = createCarBonusApplicationResult.getResult();
		Assert.assertNotNull(carBonusApplicationId);

		BCiCarBonusApplicationDetailOTO carBonusApplicationDetailOTO = carFacade.getCarBonusApplicationDetail(carBonusApplicationId);
		Assert.assertNotNull(carBonusApplicationDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#deleteCarBonusApplication(BCcDataId)}
	 *
	 */
	@Test
	public void deleteCarBonusApplication() {
		BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		final BCcDataId carBonusApplicationId = carBonusApplicationTestParameter.getCarBonusApplicationId();
		if (carBonusApplicationId == null) {
			return;
		}

		BCiMethodCallResult<Void> deleteCarBonusApplicationResult = BCsAssert.assertMethodCall(() -> carFacade.deleteCarBonusApplication(
				carBonusApplicationId), carBonusApplicationTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (deleteCarBonusApplicationResult.isTestSkipped()) {
			return;
		}

		BCiCarBonusApplicationDetailOTO carBonusApplicationDetailOTO = carFacade.getCarBonusApplicationDetail(carBonusApplicationId);
		Assert.assertNotNull(carBonusApplicationDetailOTO.getDeletedAt());
		Assert.assertNotNull(carBonusApplicationDetailOTO.getDeletedByUserName());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#modifyCarBonusApplication(BCiChangedCarBonusApplicationITO)}
	 *
	 */
	@Test
	public void testModifyCarBonusApplication() {
		BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		final BCcDataId customerId = carBonusApplicationTestParameter.getCustomerId();
		BCcDataId dealerId = carBonusApplicationTestParameter.getDealerId();

		String orderNumber = carBonusApplicationTestParameter.getOrderNumber();
		BCiCarBonusApplicationOpvDataITO opvDataITO = carBonusApplicationTestParameter.getOpvData();

		final BCcDataId carBonusApplicationId = carBonusApplicationTestParameter.getCarBonusApplicationId();
		if (carBonusApplicationId == null) {
			return;
		}

		BCiMethodCallResult<BCiCarBonusApplicationDetailOTO> carBonusApplicationDetailResult = BCsAssert.assertMethodCall(
				() -> carFacade.getCarBonusApplicationDetail(carBonusApplicationId),
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (carBonusApplicationDetailResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCiCarBonusApplicationValidationResultOTO> validateCarBonusApplicationResult = BCsAssert.assertMethodCall(
				() -> carFacade.validateCarBonusApplication(
						carBonusApplicationId,
						customerId,
						dealerId,
						orderNumber,
						null,
						opvDataITO),
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (validateCarBonusApplicationResult.isTestSkipped()) {
			return;
		}

		BCiCarBonusApplicationValidationResultOTO carBonusApplicationValidationResultOTO = validateCarBonusApplicationResult.getResult();

		Assert.assertEquals(
				carBonusApplicationValidationResultOTO.isSuccess(),
				carBonusApplicationTestParameter.isExpectedValidationSuccessful());
		if (!carBonusApplicationValidationResultOTO.isSuccess()) {
			return;
		}

		BCiKeyValueOTO<BCcDataId, String> dealerOTO = carBonusApplicationValidationResultOTO.getDealer();
		if (dealerOTO == null) {
			Assert.assertNull(dealerId);
			return;
		}

		BCiCarBonusApplicationDetailOTO carBonusApplicationDetailOTO = carBonusApplicationDetailResult.getResult();

		BCiKeyValueOTO<String, String> carOrderOTO = carBonusApplicationValidationResultOTO.getCarOrder();
		BCiCustomerContractCarModelOTO customerContractCarModelOTO = carBonusApplicationValidationResultOTO.getCustomerContractCarModel();
		List<BCcDataId> customerContractSpecialBonusList = Collections.emptyList();

		BCigdCarBonusApplicationFinancingDataITO financingDataITO = new BCcgdCarBonusApplicationFinancingDataITO();
		financingDataITO.setBankProductNumber(null);
		financingDataITO.setFinancingProviderId(null);
		financingDataITO.setFinancingType(BCnCarBonusApplicationFinancingType.OTHER);

		final BCigdChangedCarBonusApplicationITO changedCarBonusApplicationITO = new BCcgdChangedCarBonusApplicationITO();
		changedCarBonusApplicationITO.setChangeTimestamp(carBonusApplicationDetailOTO.getChangeTimestamp());
		changedCarBonusApplicationITO.setCarBonusApplicationId(carBonusApplicationId);
		changedCarBonusApplicationITO.setDealerId(dealerOTO.getId());
		changedCarBonusApplicationITO.setOrderNumber(carOrderOTO.getId());
		changedCarBonusApplicationITO.setOpvData(opvDataITO);
		changedCarBonusApplicationITO.setCustomerContractCarModelId(customerContractCarModelOTO.getId());
		changedCarBonusApplicationITO.setDiscount(customerContractCarModelOTO.getDiscount());
		changedCarBonusApplicationITO.setEmployeeCertificateNumber(null);
		changedCarBonusApplicationITO.setFinancingData(financingDataITO);
		changedCarBonusApplicationITO.setCustomerContractSpecialBonusList(customerContractSpecialBonusList);

		BCsAssert.assertMethodCall(() -> carFacade.modifyCarBonusApplication(changedCarBonusApplicationITO), carBonusApplicationTestParameter.getExpectedExceptions().getExpectedModificationException());

	}

	/**
	 * Tests {@link BCiCarFacade#getCarBonusApplicationReport(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationReport() {

		final BCcDataId carBonusApplicationId = this.carFacadeTestParameter.getCarBonusApplicationTestParameter().getCarBonusApplicationId();
		if (carBonusApplicationId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> {
					BCcDataId reportDataId = carFacade.getCarBonusApplicationReport(carBonusApplicationId);
					return reportDataId;
				}),
				this.carFacadeTestParameter.getCarBonusApplicationTestParameter().getExpectedExceptions().getExpectedCarBonusApplicationReportGenerationException());
	}

	/**
	 * Tests {@link BCiCarFacade#getCarBonusApplicationReportAsyncProcess(BCcDataId)}
	 *
	 */
	@Test(enabled = false)
	public void testGetCarBonusApplicationReportAsyncProcess() {

		final BCcDataId carBonusApplicationId = this.carFacadeTestParameter.getCarBonusApplicationTestParameter().getCarBonusApplicationId();
		if (carBonusApplicationId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(() -> {
					String pId = carFacade.getCarBonusApplicationReportAsyncProcess(carBonusApplicationId);
					return pId;
				}, ASYNC_PROCESS_TIMEOUT_MILLIS),
				this.carFacadeTestParameter.getCarBonusApplicationTestParameter().getExpectedExceptions().getExpectedCarBonusApplicationReportGenerationException());
	}

	/**
	 * Tests {@link BCiCarFacade#findCarBonusApplicationDealers(String)}
	 */
	@Test
	public void testFindCarBonusApplicationDealers() {
		List<BCiKeyValueOTO<BCcDataId, String>> result = carFacade.findCarBonusApplicationDealers(null);

		Assert.assertNotNull(result);
	}

	/**
	 * Tests {@link BCiCarFacade#findCarBonusApplicationOrders(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testFindCarBonusApplicationOrders() {

		BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();
		BCcDataId customerId = carBonusApplicationTestParameter.getCustomerId();
		BCcDataId dealerId = carBonusApplicationTestParameter.getDealerId();
		String orderNumber = carBonusApplicationTestParameter.getOrderNumber();

		List<BCiKeyValueOTO<String, String>> result = carFacade.findCarBonusApplicationOrders(customerId, dealerId, orderNumber);

		Assert.assertNotNull(result);
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationAdvertisingSubsidyBrowseView(BCcDataId, BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationAdvertisingSubsidyBrowseView() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(
				() -> assertDataBrowseViewMethodCall(
						() -> carFacade.getCarBonusApplicationAdvertisingSubsidyBrowseView(
								carBonusApplicationTestParameter.getCustomerId(),
								dataFilterITO),
						carBonusApplicationTestParameter.getExpectedCarBonusApplicationAdvertisingSubsidyCount()),
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCarBonusApplicationAdvertisingSubsidyBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#modifyCarBonusApplicationAdvertisingSubsidyGridConfiguration(BCcDataId, BCnCarBonusApplicationAdvertisingSubsidyGridViewType, BCiGridConfigurationOTO)}
	 *
	 */
	@Test
	public void testModifyCarBonusApplicationAdvertisingSubsidyGridConfiguration() {

		BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();
		BCnCarBonusApplicationAdvertisingSubsidyGridViewType viewType = carBonusApplicationTestParameter.getCarBonusApplicationAdvertisingSubsidyGridViewType();
		BCigdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();
		gridConfigurationOTO.setIdGridConfig(null);
		gridConfigurationOTO.setName(null);
		gridConfigurationOTO.setRecordCount(null);
		gridConfigurationOTO.setAdvancedCriteria(null);
		gridConfigurationOTO.setSimpleCriteria(null);
		gridConfigurationOTO.setFields(Collections.emptyList());
		gridConfigurationOTO.setSort(null);
		gridConfigurationOTO.setSimpleCriteria(BCsFilterUtils.createAnd());

		BCsAssert.assertMethodCall(
				() -> {
					carFacade.modifyCarBonusApplicationAdvertisingSubsidyGridConfiguration(
							carBonusApplicationTestParameter.getCustomerId(),
							viewType,
							gridConfigurationOTO);
				},
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCarBonusApplicationAdvertisingSubsidyBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationAdvertisingSubsidyBrowseView(BCcDataId, BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationAdvertisingSubsidyGlobalBrowseView() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(
				() -> {

					BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO cbaasBrowseView = carFacade.getCarBonusApplicationAdvertisingSubsidyBrowseView(
							null,
							dataFilterITO);
					Assert.assertNotNull(cbaasBrowseView);

				},
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCarBonusApplicationAdvertisingSubsidyGlobalBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationAdvertisingSubsidyBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetCarBonusApplicationAdvertisingSubsidyBrowseExportAsyncProcess() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		BCsAssert.assertMethodCall(
				() -> {

					final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.CAR_BONUS_APPLICATION_ID,
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_VIN
					}, null);

					assertDataGenerationAsyncProcessMethodCall(
							() -> {
								String pId = carFacade.getCarBonusApplicationAdvertisingSubsidyBrowseExportAsyncProcess(
										carBonusApplicationTestParameter.getCustomerId(),
										filter);
								return pId;
							},
							ASYNC_PROCESS_TIMEOUT_MILLIS);
				},
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCarBonusApplicationAdvertisingSubsidyBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getCarBonusApplicationAdvertisingSubsidyBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCarBonusApplicationAdvertisingSubsidyBrowseExport() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		BCsAssert.assertMethodCall(
				() -> {

					final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.CAR_BONUS_APPLICATION_ID,
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_VIN
					}, null);

					assertDataGenerationMethodCall(() -> carFacade.getCarBonusApplicationAdvertisingSubsidyBrowseExport(
							carBonusApplicationTestParameter.getCustomerId(),
							filter));

				},
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedCarBonusApplicationAdvertisingSubsidyBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getExternalCarBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetExternalCarBrowseView() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(
				() -> assertDataBrowseViewMethodCall(
						() -> carFacade.getExternalCarBrowseView(dataFilterITO),
						carBonusApplicationTestParameter.getExpectedExternalCarCount()),
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedExternalCarBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#getExternalCarBrowseExport(BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetExternalCarBrowseExport() {

		final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		BCsAssert.assertMethodCall(
				() -> {

					final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(
							new String[] { BCcgTOMetadata.CAR_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_ID },
							null);

					assertDataGenerationMethodCall(() -> carFacade.getExternalCarBrowseExport(filter));

				},
				carBonusApplicationTestParameter.getExpectedExceptions().getExpectedExternalCarBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCarFacade#updateCarBonusApplications(BCnMandant, int)}
	 *
	 */
	@Test
	public void testUpdateCarBonusApplications() {
		BCiCarBonusApplicationTestParameter parameter = carFacadeTestParameter.getCarBonusApplicationTestParameter();

		BCsAssert.assertMethodCall(
				() -> carFacade.updateCarBonusApplications(parameter.getMandant(), parameter.getDeletedCarBonusApplicationsMaxMonths()),
				parameter.getExpectedExceptions().getExpectedCarBonusApplicationsUpdateException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return carFacadeTestParameter;
	}

}
