package com.bcpraha.prj.sdbp.bl.facade.admin;

import java.text.ParseException;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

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
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCcCorrectionPlanningParameterTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCcPlanningParameterFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCcStockPlanningParameterTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCcTransportPlanningParameterTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCiCorrectionPlanningParameterTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCiPlanningParameterFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCiStockPlanningParameterTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCiTransportPlanningParameterTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdChangedCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdChangedStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdChangedTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdNewCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdNewStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdNewTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiChangedCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiChangedStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiChangedTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNewCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNewStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNewTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterOperationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdChangedCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdChangedStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdChangedTransportPlanningParameterITO;

/**
 * <p>
 * Title: {@link BCtcPlanningParameterFacadeTest}
 * </p>
 * <p>
 * Description: Planning parameter facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 14:29
 */
public class BCtcPlanningParameterFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiPlanningParameterFacade planningParameterFacade;

	private final BCiPlanningParameterFacadeTestParameter facadeTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 * @throws ParseException parse exception
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() throws ParseException {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcExpectedExceptions noExpectedExceptions = new BCcExpectedExceptions(null, null, null, null, null, AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcPlanningParameterFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcTransportPlanningParameterTestParameter(
						BCsFacadeTestUtils.createTransportPlanningParameterId(1L),
						BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-07-01"),
						BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-07-31"),
						List.of(BCsFacadeTestUtils.createCarModelId(11L)),
						1,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcStockPlanningParameterTestParameter(
						BCsFacadeTestUtils.createStockPlanningParameterId(1L),
						List.of(BCsFacadeTestUtils.createCarModelId(11L)),
						List.of(BCsFacadeTestUtils.createCustomerCategoryId(15L)),
						BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-07-01"),
						BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-07-31"),
						1,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcCorrectionPlanningParameterTestParameter(
						null,
						BCnPlanningParameterDiscriminator.PR_CODE,
						null,
						List.of("PRC"),
						null,
						BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-07-01"),
						BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-07-31"),
						BCnPlanningParameterType.STOCK,
						0, noExpectedExceptions)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcPlanningParameterFacadeTest}
	 *
	 * @param aTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcPlanningParameterFacadeTest(BCiPlanningParameterFacadeTestParameter aTestParameter) {
		super();
		facadeTestParameter = aTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return facadeTestParameter;
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getTransportPlanningParameterBrowseView(BCiDataFilterITO)} (BCiDataFilterITO)}
	 */
	@Test
	public void testGetTransportPlanningParameterBrowseView() {
		BCiTransportPlanningParameterTestParameter testParameter = facadeTestParameter.getTransportPlanningParameterTestParameter();
		testBrowseViewMethod(
				planningParameterFacade::getTransportPlanningParameterBrowseView,
				null,
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.ACTIVE,
				testParameter.getExpectedTransportPlanningParameterCount(),
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getTransportPlanningParameterBrowseExport(BCiExportDataFilterITO)} (BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetTransportPlanningParameterBrowseExport() {
		BCiTransportPlanningParameterTestParameter testParameter = facadeTestParameter.getTransportPlanningParameterTestParameter();
		testBrowseExportMethod(
				planningParameterFacade::getTransportPlanningParameterBrowseExport,
				null,
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.class,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getTransportPlanningParameterDetail(BCcDataId)}
	 */
	@Test
	public void testGetTransportPlanningParameterDetail() {
		BCiTransportPlanningParameterTestParameter testParameter = facadeTestParameter.getTransportPlanningParameterTestParameter();
		testViewDetailMethod(
				testParameter.getTransportPlanningParameterId(),
				planningParameterFacade::getTransportPlanningParameterDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getTransportPlanningParameterDetailForNew(BCcDataId)}
	 */
	@Test
	public void testGetTransportPlanningParameterDetailForNew() {
		BCiTransportPlanningParameterTestParameter testParameter = facadeTestParameter.getTransportPlanningParameterTestParameter();

		BCiMethodCallResult<BCiTransportPlanningParameterDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.getTransportPlanningParameterDetailForNew(testParameter.getTransportPlanningParameterId()),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiTransportPlanningParameterDetailOTO transportPlanningParameterDetailOTO = methodCallResult.getResult();

		Assert.assertNotNull(transportPlanningParameterDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiPlanningParameterFacade#createTransportPlanningParameter(BCiNewTransportPlanningParameterITO)}
	 */
	@Test
	public void testCreateTransportPlanningParameter() {

		BCiTransportPlanningParameterTestParameter testParameter = facadeTestParameter.getTransportPlanningParameterTestParameter();

		BCcgdNewTransportPlanningParameterITO transportPlanningParameterITO = new BCcgdNewTransportPlanningParameterITO();
		transportPlanningParameterITO.setCarModelList(testParameter.getCarModelIdList());
		transportPlanningParameterITO.setTransshipPointId(null);
		transportPlanningParameterITO.setValidSince(testParameter.getValidSince());
		transportPlanningParameterITO.setValidUntil(testParameter.getValidUntil());
		transportPlanningParameterITO.setTransitInDays(3);
		transportPlanningParameterITO.setTransshipInDays(14);
		transportPlanningParameterITO.setTransitToDealerInDays(5);
		transportPlanningParameterITO.setActive(true);

		BCiMethodCallResult<BCiPlanningParameterOperationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.createTransportPlanningParameter(transportPlanningParameterITO),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiPlanningParameterOperationResultOTO operationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(operationResultOTO);
		Assert.assertTrue(operationResultOTO.isSuccess());
	}

	/**
	 * Tests
	 * {@link BCiPlanningParameterFacade#modifyTransportPlanningParameter(BCiChangedTransportPlanningParameterITO)}
	 */
	@Test
	public void testModifyTransportPlanningParameter() {

		BCiTransportPlanningParameterTestParameter testParameter = facadeTestParameter.getTransportPlanningParameterTestParameter();

		if (testParameter.getTransportPlanningParameterId() == null) {
			return;
		}

		BCiMethodCallResult<BCiTransportPlanningParameterDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.getTransportPlanningParameterDetail(testParameter.getTransportPlanningParameterId()),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}
		BCiTransportPlanningParameterDetailOTO transportPlanningParameterDetailOTO = detailResult.getResult();

		List<BCcDataId> carModelList = transportPlanningParameterDetailOTO.getCarModelList().stream().map(BCiKeyValueOTO::getId).collect(
				Collectors.toList());

		BCigdChangedTransportPlanningParameterITO transportPlanningParameterITO = new BCcgdChangedTransportPlanningParameterITO();
		transportPlanningParameterITO.setTransportPlanningParameterId(transportPlanningParameterDetailOTO.getTransportPlanningParameterId());
		transportPlanningParameterITO.setChangeTimestamp(transportPlanningParameterDetailOTO.getChangeTimestamp());

		transportPlanningParameterITO.setCarModelList(carModelList);
		transportPlanningParameterITO.setTransshipPointId(null);
		transportPlanningParameterITO.setValidSince(transportPlanningParameterDetailOTO.getValidSince());
		transportPlanningParameterITO.setValidUntil(transportPlanningParameterDetailOTO.getValidUntil());
		transportPlanningParameterITO.setTransitInDays(3);
		transportPlanningParameterITO.setTransshipInDays(14);
		transportPlanningParameterITO.setTransitToDealerInDays(5);
		transportPlanningParameterITO.setActive(true);

		BCiMethodCallResult<BCiPlanningParameterOperationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.modifyTransportPlanningParameter(transportPlanningParameterITO),
				testParameter.getExpectedExceptions().getExpectedModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiPlanningParameterOperationResultOTO operationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(operationResultOTO);
		Assert.assertTrue(operationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#deleteTransportPlanningParameter(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteTransportPlanningParameter() {
		BCiTransportPlanningParameterTestParameter testParameter = facadeTestParameter.getTransportPlanningParameterTestParameter();
		testDeleteMethod(
				testParameter.getTransportPlanningParameterId(),
				planningParameterFacade::deleteTransportPlanningParameter,
				planningParameterFacade::getTransportPlanningParameterDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getStockPlanningParameterBrowseView(BCiDataFilterITO)} (BCiDataFilterITO)}
	 */
	@Test
	public void testGetStockPlanningParameterBrowseView() {
		BCiStockPlanningParameterTestParameter testParameter = facadeTestParameter.getStockPlanningParameterTestParameter();
		testBrowseViewMethod(
				planningParameterFacade::getStockPlanningParameterBrowseView,
				null,
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.ACTIVE,
				testParameter.getExpectedStockPlanningParameterCount(),
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getStockPlanningParameterBrowseExport(BCiExportDataFilterITO)} (BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetStockPlanningParameterBrowseExport() {
		BCiStockPlanningParameterTestParameter testParameter = facadeTestParameter.getStockPlanningParameterTestParameter();
		testBrowseExportMethod(
				planningParameterFacade::getStockPlanningParameterBrowseExport,
				null,
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.class,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getStockPlanningParameterDetail(BCcDataId)}
	 */
	@Test
	public void testGetStockPlanningParameterDetail() {
		BCiStockPlanningParameterTestParameter testParameter = facadeTestParameter.getStockPlanningParameterTestParameter();
		testViewDetailMethod(
				testParameter.getStockPlanningParameterId(),
				planningParameterFacade::getStockPlanningParameterDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#createStockPlanningParameter(BCiNewStockPlanningParameterITO)}
	 */
	@Test
	public void testCreateStockPlanningParameter() {

		BCiStockPlanningParameterTestParameter testParameter = facadeTestParameter.getStockPlanningParameterTestParameter();

		BCcgdNewStockPlanningParameterITO stockPlanningParameterITO = new BCcgdNewStockPlanningParameterITO();
		stockPlanningParameterITO.setCarModelList(testParameter.getCarModelIdList());
		stockPlanningParameterITO.setCustomerCategoryList(testParameter.getCustomerCategoryIdList());
		stockPlanningParameterITO.setValidSince(testParameter.getValidSince());
		stockPlanningParameterITO.setValidUntil(testParameter.getValidUntil());
		stockPlanningParameterITO.setStockInDays(3);
		stockPlanningParameterITO.setActive(true);

		BCiMethodCallResult<BCiPlanningParameterOperationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.createStockPlanningParameter(stockPlanningParameterITO),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiPlanningParameterOperationResultOTO operationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(operationResultOTO);
		Assert.assertTrue(operationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#modifyStockPlanningParameter(BCiChangedStockPlanningParameterITO)}
	 */
	@Test
	public void testModifyStockPlanningParameter() {

		BCiStockPlanningParameterTestParameter testParameter = facadeTestParameter.getStockPlanningParameterTestParameter();

		if (testParameter.getStockPlanningParameterId() == null) {
			return;
		}

		BCiMethodCallResult<BCiStockPlanningParameterDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.getStockPlanningParameterDetail(testParameter.getStockPlanningParameterId()),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}

		BCiStockPlanningParameterDetailOTO stockPlanningParameterDetailOTO = detailResult.getResult();
		List<BCcDataId> carModelList = stockPlanningParameterDetailOTO.getCarModelList().stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());
		List<BCcDataId> customerCategoryIdList = stockPlanningParameterDetailOTO.getCustomerCategoryList().stream().map(BCiKeyValueOTO::getId).collect(
				Collectors.toList());

		BCigdChangedStockPlanningParameterITO stockPlanningParameterITO = new BCcgdChangedStockPlanningParameterITO();
		stockPlanningParameterITO.setStockPlanningParameterId(stockPlanningParameterDetailOTO.getStockPlanningParameterId());
		stockPlanningParameterITO.setChangeTimestamp(stockPlanningParameterDetailOTO.getChangeTimestamp());

		stockPlanningParameterITO.setCarModelList(carModelList);
		stockPlanningParameterITO.setCustomerCategoryList(customerCategoryIdList);
		stockPlanningParameterITO.setValidSince(stockPlanningParameterDetailOTO.getValidSince());
		stockPlanningParameterITO.setValidUntil(stockPlanningParameterDetailOTO.getValidUntil());
		stockPlanningParameterITO.setStockInDays(3);
		stockPlanningParameterITO.setActive(true);

		BCiMethodCallResult<BCiPlanningParameterOperationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.modifyStockPlanningParameter(stockPlanningParameterITO),
				testParameter.getExpectedExceptions().getExpectedModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiPlanningParameterOperationResultOTO operationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(operationResultOTO);
		Assert.assertTrue(operationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#deleteStockPlanningParameter(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteStockPlanningParameter() {
		BCiStockPlanningParameterTestParameter testParameter = facadeTestParameter.getStockPlanningParameterTestParameter();
		testDeleteMethod(
				testParameter.getStockPlanningParameterId(),
				planningParameterFacade::deleteStockPlanningParameter,
				planningParameterFacade::getStockPlanningParameterDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getCorrectionPlanningParameterBrowseView(BCiDataFilterITO)} (BCiDataFilterITO)}
	 */
	@Test
	public void testGetCorrectionPlanningParameterBrowseView() {
		BCiCorrectionPlanningParameterTestParameter testParameter = facadeTestParameter.getCorrectionPlanningParameterTestParameter();
		testBrowseViewMethod(
				planningParameterFacade::getCorrectionPlanningParameterBrowseView,
				null,
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.CORRECTION_PLANNING_PARAMETER_CODE,
				testParameter.getExpectedCorrectionPlanningParameterCount(),
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getCorrectionPlanningParameterBrowseExport(BCiExportDataFilterITO)} (BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCorrectionPlanningParameterBrowseExport() {
		BCiCorrectionPlanningParameterTestParameter testParameter = facadeTestParameter.getCorrectionPlanningParameterTestParameter();
		testBrowseExportMethod(
				planningParameterFacade::getCorrectionPlanningParameterBrowseExport,
				null,
				BCcgTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITEM_OTO.class,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getCorrectionPlanningParameterDetail(BCcDataId)}
	 */
	@Test
	public void testGetCorrectionPlanningParameterDetail() {
		BCiCorrectionPlanningParameterTestParameter testParameter = facadeTestParameter.getCorrectionPlanningParameterTestParameter();
		testViewDetailMethod(
				testParameter.getCorrectionPlanningParameterId(),
				planningParameterFacade::getCorrectionPlanningParameterDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#createCorrectionPlanningParameter(BCiNewCorrectionPlanningParameterITO)}
	 */
	@Test
	public void testCreateCorrectionPlanningParameter() {

		BCiCorrectionPlanningParameterTestParameter testParameter = facadeTestParameter.getCorrectionPlanningParameterTestParameter();

		BCcgdNewCorrectionPlanningParameterITO correctionPlanningParameterITO = new BCcgdNewCorrectionPlanningParameterITO();
		correctionPlanningParameterITO.setParameterDiscriminator(testParameter.getParameterDiscriminator());
		correctionPlanningParameterITO.setNadinActionList(testParameter.getNadinActionList());
		correctionPlanningParameterITO.setPrCodeList(testParameter.getPrCodeList());
		correctionPlanningParameterITO.setCustomerCategoryList(testParameter.getCustomerCategoryIdList());
		/* HPTASK roman.kunovsky 31.10.2023 11:01 Add to the parameters */
		correctionPlanningParameterITO.setCarModelCondition(null);
		correctionPlanningParameterITO.setValidSince(testParameter.getValidSince());
		correctionPlanningParameterITO.setValidUntil(testParameter.getValidUntil());
		correctionPlanningParameterITO.setCorrectionInDays(3);
		correctionPlanningParameterITO.setDescription(null);
		correctionPlanningParameterITO.setParameterType(testParameter.getParameterType());
		correctionPlanningParameterITO.setActive(true);

		BCiMethodCallResult<BCiPlanningParameterOperationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.createCorrectionPlanningParameter(correctionPlanningParameterITO),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiPlanningParameterOperationResultOTO operationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(operationResultOTO);
		Assert.assertTrue(operationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#modifyCorrectionPlanningParameter(BCiChangedCorrectionPlanningParameterITO)}
	 */
	@Test
	public void testModifyCorrectionPlanningParameter() {

		BCiCorrectionPlanningParameterTestParameter testParameter = facadeTestParameter.getCorrectionPlanningParameterTestParameter();

		if (testParameter.getCorrectionPlanningParameterId() == null) {
			return;
		}

		BCiMethodCallResult<BCiCorrectionPlanningParameterDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.getCorrectionPlanningParameterDetail(testParameter.getCorrectionPlanningParameterId()),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}
		BCiCorrectionPlanningParameterDetailOTO correctionPlanningParameterDetailOTO = detailResult.getResult();

		BCigdChangedCorrectionPlanningParameterITO correctionPlanningParameterITO = new BCcgdChangedCorrectionPlanningParameterITO();
		correctionPlanningParameterITO.setCorrectionPlanningParameterId(correctionPlanningParameterDetailOTO.getCorrectionPlanningParameterId());
		correctionPlanningParameterITO.setChangeTimestamp(correctionPlanningParameterDetailOTO.getChangeTimestamp());

		correctionPlanningParameterITO.setParameterDiscriminator(testParameter.getParameterDiscriminator());
		correctionPlanningParameterITO.setNadinActionList(testParameter.getNadinActionList());
		correctionPlanningParameterITO.setPrCodeList(testParameter.getPrCodeList());
		correctionPlanningParameterITO.setCustomerCategoryList(testParameter.getCustomerCategoryIdList());
		/* HPTASK roman.kunovsky 31.10.2023 11:02 Add the car model condition */
		correctionPlanningParameterITO.setCarModelCondition(null);
		correctionPlanningParameterITO.setValidSince(testParameter.getValidSince());
		correctionPlanningParameterITO.setValidUntil(testParameter.getValidUntil());
		correctionPlanningParameterITO.setCorrectionInDays(3);
		correctionPlanningParameterITO.setDescription("test");
		correctionPlanningParameterITO.setParameterType(testParameter.getParameterType());
		correctionPlanningParameterITO.setActive(true);

		BCiMethodCallResult<BCiPlanningParameterOperationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> planningParameterFacade.modifyCorrectionPlanningParameter(correctionPlanningParameterITO),
				testParameter.getExpectedExceptions().getExpectedModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiPlanningParameterOperationResultOTO operationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(operationResultOTO);
		Assert.assertTrue(operationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiPlanningParameterFacade#getAffectedCarCount(BCnPlanningParameterDefinitionType, BCcDataId)}
	 */
	@Test
	public void testAffectedCarCount() {

		BCiStockPlanningParameterTestParameter stockPlanningParameterTestParameter = facadeTestParameter.getStockPlanningParameterTestParameter();

		planningParameterFacade.getAffectedCarCount(
				BCnPlanningParameterDefinitionType.STOCK,
				stockPlanningParameterTestParameter.getStockPlanningParameterId());
	}

}
