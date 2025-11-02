package com.bcpraha.prj.sdbp.bl.facade.admin;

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
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.admin.carmodel.BCcCarModelFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.carmodel.BCcCarModelSetExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.admin.carmodel.BCcCarModelSetTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.carmodel.BCcCarModelTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.carmodel.BCiCarModelFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.carmodel.BCiCarModelSetTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.carmodel.BCiCarModelTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdChangedCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdChangedCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdNewCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdNewCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiAvailableCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiChangedCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiChangedCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiNewCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiNewCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdChangedCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdChangedCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdNewCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCigdNewCarModelSetITO;

/**
 * <p>
 * Title: {@link BCtcCarModelFacadeTest}
 * </p>
 * <p>
 * Description: Test class for car model facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/12/2023 2:23 PM
 */
public class BCtcCarModelFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCarModelFacade carModelFacade;

	private final BCiCarModelFacadeTestParameter carModelFacadeTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.ADMINISTRATOR_BROWN,
						new BCcCarModelTestParameter(
								53,
								BCsFacadeTestUtils.createCarModelId(1L),
								BCnCarBrand.SEAT,
								BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
										new BCcExpectedExceptions(
												null,
												null,
												null,
												null,
												null,
												AccessDeniedException.class) :
										new BCcExpectedExceptions(AccessDeniedException.class)
						),
						new BCcCarModelSetTestParameter(
								BCsFacadeTestUtils.createCarModelSetId(8L),
								15,
								List.of(BCsFacadeTestUtils.createCarModelId(1L)),
								BCnPlanningInstrumentType.FINANCIAL_SUPPORTS,
								false,
								BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
										new BCcCarModelSetExpectedExceptions(
												null,
												null,
												null,
												null,
												null,
												null,
												null,
												null,
												null) :
										new BCcCarModelSetExpectedExceptions(AccessDeniedException.class)
						)
				));

		// [1]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
						new BCcCarModelTestParameter(
								0,
								BCsFacadeTestUtils.createCarModelId(1L),
								BCnCarBrand.AUDI,
								BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
										new BCcExpectedExceptions(
												null,
												null,
												AccessDeniedException.class,
												null,
												AccessDeniedException.class,
												AccessDeniedException.class) :
										new BCcExpectedExceptions(AccessDeniedException.class)
						),
						new BCcCarModelSetTestParameter(
								BCsFacadeTestUtils.createCarModelSetId(2201L),
								15,
								List.of(BCsFacadeTestUtils.createCarModelId(1L)),
								BCnPlanningInstrumentType.FINANCIAL_SUPPORTS,
								false,
								BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
										new BCcCarModelSetExpectedExceptions(
												null,
												null,
												null,
												null,
												null,
												null,
												null,
												null,
												null) :
										new BCcCarModelSetExpectedExceptions(AccessDeniedException.class)
						)
				));

		// [2]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
						new BCcCarModelTestParameter(
								0,
								null,
								BCnCarBrand.AUDI,
								BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
										new BCcExpectedExceptions(
												null,
												null,
												AccessDeniedException.class,
												null,
												AccessDeniedException.class,
												AccessDeniedException.class) :
										new BCcExpectedExceptions(AccessDeniedException.class)
						),
						new BCcCarModelSetTestParameter(
								null,
								15,
								List.of(BCsFacadeTestUtils.createCarModelId(1L)),
								BCnPlanningInstrumentType.FINANCIAL_SUPPORTS,
								true,
								BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED ?
										new BCcCarModelSetExpectedExceptions(
												null,
												null,
												null,
												null,
												null,
												null,
												null,
												null,
												null) :
										new BCcCarModelSetExpectedExceptions(AccessDeniedException.class)
						)
				));

		return parameterBag.getData();

	}

	/**
	 * Constructs {@link BCtcCarModelFacadeTest}
	 *
	 * @param aCarModelFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcCarModelFacadeTest(BCiCarModelFacadeTestParameter aCarModelFacadeTestParameter) {
		super();
		carModelFacadeTestParameter = aCarModelFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return carModelFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetCarModelBrowseView() {

		BCiCarModelTestParameter testParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		testBrowseViewMethod(
				carModelFacade::getCarModelBrowseView,
				null,
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.CAR_MODEL_ID,
				testParameter.getExpectedCarModelCount(),
				testParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelBrowseExport(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCarModelBrowseExport() {
		BCiCarModelTestParameter testParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		testBrowseExportMethod(
				carModelFacade::getCarModelBrowseExport,
				null,
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_ITEM_OTO.class,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelDetail(BCcDataId)}
	 */
	@Test
	public void testGetCarModelDetail() {
		BCiCarModelTestParameter testParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		testViewDetailMethod(
				testParameter.getCarModelId(),
				carModelFacade::getCarModelDetail,
				testParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelDetailForNew()}
	 */
	@Test
	public void testGetCarModelDetailForNew() {

		BCiCarModelTestParameter testParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		BCiMethodCallResult<BCiCarModelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getCarModelDetailForNew(),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiCarModelDetailOTO carModelDetailOTO = methodCallResult.getResult();

		Assert.assertNotNull(carModelDetailOTO);
	}

	/**
	 * Tests {@link BCiCarModelFacade#createCarModel(BCiNewCarModelITO)}
	 */
	@Test
	public void testCreateCarModel() {

		BCiCarModelTestParameter testParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		BCigdNewCarModelITO carModelITO = new BCcgdNewCarModelITO();
		carModelITO.setCarBrand(testParameter.getCarBrand());
		carModelITO.setCarModelCode("XYZ");
		carModelITO.setCarModelName("Auto");
		carModelITO.setActive(true);

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.createCarModel(carModelITO),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId newCarModelId = methodCallResult.getResult();
		Assert.assertNotNull(newCarModelId);
	}

	/**
	 * Tests {@link BCiCarModelFacade#modifyCarModel(BCiChangedCarModelITO)}
	 */
	@Test
	public void testModifyCarModel() {

		BCiCarModelTestParameter testParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		if (testParameter.getCarModelId() == null) {
			return;
		}

		BCiMethodCallResult<BCiCarModelDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getCarModelDetail(testParameter.getCarModelId()),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}
		BCiCarModelDetailOTO carModelDetailOTO = detailResult.getResult();

		BCigdChangedCarModelITO carModelITO = new BCcgdChangedCarModelITO();
		carModelITO.setCarModelId(carModelDetailOTO.getCarModelId());
		carModelITO.setChangeTimestamp(carModelDetailOTO.getChangeTimestamp());

		carModelITO.setCarBrand(getModifiedValue(
				carModelDetailOTO.getCarBrand(),
				testParameter.getCarBrand(),
				carModelDetailOTO.getCarBrandFieldPermissionLevel()));
		carModelITO.setCarModelCode(getModifiedValue(
				carModelDetailOTO.getCarModelCode(),
				"ABC",
				carModelDetailOTO.getCarModelCodeFieldPermissionLevel()));
		carModelITO.setCarModelName("Vozidlo");
		carModelITO.setActive(getModifiedValue(
				carModelDetailOTO.isActive(),
				true,
				carModelDetailOTO.getActiveFieldPermissionLevel()));

		BCsAssert.assertMethodCall(
				() -> carModelFacade.modifyCarModel(carModelITO),
				testParameter.getExpectedExceptions().getExpectedModificationException());

	}

	private <T> T getModifiedValue(T aOriginalValue, T aNewValue, BCnPermissionLevel aPermissionLevel) {

		if (BCnPermissionLevel.ENABLED.equals(aPermissionLevel)) {
			return aNewValue;
		}
		else {
			return aOriginalValue;
		}
	}

	/**
	 * Tests {@link BCiCarModelFacade#deleteCarModel(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteCarModel() {

		BCiCarModelTestParameter testParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		testDeleteMethod(
				testParameter.getCarModelId(),
				carModelFacade::deleteCarModel,
				carModelFacade::getCarModelDetail,
				testParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableCarBrandList()}
	 */
	@Test
	public void testGetAvailableCarBrandList() {

		List<BCnCarBrand> carBrandList = carModelFacade.getAvailableCarBrandList();

		Assert.assertNotNull(carBrandList);
		Assert.assertFalse(carBrandList.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelSetBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetCarModelSetBrowseView() {

		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		testBrowseViewMethod(
				carModelFacade::getCarModelSetBrowseView,
				null,
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_ID,
				testParameter.getExpectedCarModelSetCount(),
				testParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelSetBrowseExport(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCarModelSetBrowseExport() {

		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		testBrowseExportMethod(
				carModelFacade::getCarModelSetBrowseExport,
				null,
				BCcgTOMetadata.ADMIN_CAR_CAR_MODEL_SET_ITEM_OTO.class,
				testParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelSetDetail(BCcDataId)}
	 */
	@Test
	public void testGetCarModelSetDetail() {

		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		testViewDetailMethod(
				testParameter.getCarModelSetId(),
				carModelFacade::getCarModelSetDetail,
				testParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelSetDetailForNew()}
	 */
	@Test
	public void testGetCarModelSetDetailForNew() {

		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		BCiMethodCallResult<BCiCarModelSetDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getCarModelSetDetailForNew(),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiCarModelSetDetailOTO carModelSetDetailOTO = methodCallResult.getResult();

		Assert.assertNotNull(carModelSetDetailOTO);
	}

	/**
	 * Tests {@link BCiCarModelFacade#createCarModelSet(BCiNewCarModelSetITO)}
	 */
	@Test
	public void testCreateCarModelSet() {

		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		BCigdNewCarModelSetITO carModelSetITO = new BCcgdNewCarModelSetITO();
		carModelSetITO.setActive(true);
		carModelSetITO.setCarModelIdList(testParameter.getCarModelIdList());
		carModelSetITO.setYear(2024);
		carModelSetITO.setPlanningInstrumentType(BCnPlanningInstrumentType.VOLUME_BUDGET);

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.createCarModelSet(carModelSetITO),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId newCarModelSetId = methodCallResult.getResult();
		Assert.assertNotNull(newCarModelSetId);

	}

	/**
	 * Tests {@link BCiCarModelFacade#modifyCarModelSet(BCiChangedCarModelSetITO)}
	 */
	@Test
	public void testModifyCarModelSet() {

		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		if (testParameter.getCarModelSetId() == null) {
			return;
		}

		BCiMethodCallResult<BCiCarModelSetDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getCarModelSetDetail(testParameter.getCarModelSetId()),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}
		BCiCarModelSetDetailOTO carModelDetailOTO = detailResult.getResult();

		BCigdChangedCarModelSetITO carModelSetITO = new BCcgdChangedCarModelSetITO();

		carModelSetITO.setCarModelSetId(carModelDetailOTO.getCarModelSetId());
		carModelSetITO.setChangeTimestamp(carModelDetailOTO.getChangeTimestamp());
		carModelSetITO.setCarModelIdList(testParameter.getCarModelIdList());

		carModelSetITO.setActive(getModifiedValue(
				carModelDetailOTO.isActive(),
				false,
				carModelDetailOTO.getActiveFieldPermissionLevel()
		));
		carModelSetITO.setYear(getModifiedValue(
				carModelDetailOTO.getYear(),
				2024,
				carModelDetailOTO.getYearFieldPermissionLevel()
		));
		carModelSetITO.setPlanningInstrumentType(getModifiedValue(
				carModelDetailOTO.getPlanningInstrumentType(),
				BCnPlanningInstrumentType.SALES_SUPPORT_FORECAST,
				carModelDetailOTO.getPlanningInstrumentTypeFieldPermissionLevel()
		));

		BCsAssert.assertMethodCall(
				() -> carModelFacade.modifyCarModelSet(carModelSetITO),
				testParameter.getExpectedExceptions().getExpectedModificationException());

	}

	/**
	 * Tests {@link BCiCarModelFacade#deleteCarModelSet(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteCarModelSet() {

		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		testDeleteMethod(
				testParameter.getCarModelSetId(),
				carModelFacade::deleteCarModelSet,
				carModelFacade::getCarModelSetDetail,
				testParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCcCarModelFacade#getAvailableYearList(BCcDataId, BCnPlanningInstrumentType)}
	 */
	@Test
	public void testGetAvailableYearList() {

		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		BCiMethodCallResult<List<Integer>> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getAvailableYearList(testParameter.getCarModelSetId(), testParameter.getPlanningInstrumentType()),
				testParameter.getExpectedExceptions().getExpectedAvailableYearListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
		Assert.assertFalse(methodCallResult.getResult().isEmpty());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableCarModelSetMemberItemList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableCarModelSetMemberItemList() {
		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		BCiMethodCallResult<List<BCiAvailableCarModelSetMemberItemOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getAvailableCarModelSetMemberItemList(testParameter.getCarModelSetId()),
				testParameter.getExpectedExceptions().getExpectedAvailableCarModelSetMemberItemListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
		Assert.assertEquals(methodCallResult.getResult().isEmpty(), testParameter.isCarModelSetMemberItemListExpectedEmpty());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailablePlanningInstrumentTypeList(BCcDataId, Integer)}
	 */
	@Test
	public void testGetAvailablePlanningInstrumentTypeList() {

		BCiCarModelSetTestParameter testParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		BCiMethodCallResult<List<BCnPlanningInstrumentType>> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getAvailablePlanningInstrumentTypeList(testParameter.getCarModelSetId(), null),
				testParameter.getExpectedExceptions().getExpectedAvailablePlanningInstrumentTypeListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
		Assert.assertFalse(methodCallResult.getResult().isEmpty());

	}

}
