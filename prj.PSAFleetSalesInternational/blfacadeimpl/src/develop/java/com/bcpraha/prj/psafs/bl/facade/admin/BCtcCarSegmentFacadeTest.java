package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.carsegment.BCiCarSegmentConfigurationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.carsegment.BCiCarSegmentFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.carsegment.BCiCarSegmentTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.carsegment.BCsCarSegmentFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCcgdChangedCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCcgdNewCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiChangedCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiNewCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCigdChangedCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCigdNewCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;

/**
 * <p>
 * Title: {@link BCtcCarSegmentFacadeTest}
 * </p>
 * <p>
 * Description: Car segment facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 10:25
 */
public class BCtcCarSegmentFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCarSegmentFacade carSegmentFacade;

	private final BCiCarSegmentFacadeTestParameter carSegmentFacadeTestParameter;

	/**
	 * Constructs {@link BCtcCarSegmentFacadeTest}.
	 *
	 * @param aCarSegmentFacadeTestParameter car segment facade test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCarSegmentFacadeTestParameterProvider.class)
	public BCtcCarSegmentFacadeTest(BCiCarSegmentFacadeTestParameter aCarSegmentFacadeTestParameter) {
		carSegmentFacadeTestParameter = aCarSegmentFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return carSegmentFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#getCarSegmentConfigurationBrowseView(Integer)}.
	 */
	@Test
	public void testGetCarSegmentConfigurationBrowseView() {
		BCiCarSegmentConfigurationTestParameter carSegmentConfigurationTestParameter =
				carSegmentFacadeTestParameter.getCarSegmentConfigurationTestParameter();

		testBrowseViewMethod(
				(filter) -> carSegmentFacade.getCarSegmentConfigurationBrowseView(carSegmentConfigurationTestParameter.getYear()),
				null,
				BCcgFacadeTOMetadata.ADMIN_CARSEGMENT_CAR_SEGMENT_CONFIGURATION_ITEM_OTO.SORT_ORDER,
				carSegmentConfigurationTestParameter.getExpectedCarSegmentConfigurationCount(),
				carSegmentConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#createCarSegmentConfiguration(BCcDataId, Integer)}.
	 */
	@Test
	public void testCreateCarSegmentConfiguration() {
		BCiCarSegmentConfigurationTestParameter carSegmentConfigurationTestParameter =
				carSegmentFacadeTestParameter.getCarSegmentConfigurationTestParameter();
		BCiCarSegmentTestParameter carSegmentTestParameter = carSegmentFacadeTestParameter.getCarSegmentTestParameter();

		BCiMethodCallResult<BCiCarSegmentConfigurationItemOTO> result = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.createCarSegmentConfiguration(
						carSegmentTestParameter.getCarSegmentId(),
						carSegmentConfigurationTestParameter.getCreationYear()),
				carSegmentConfigurationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiCarSegmentConfigurationItemOTO carSegmentConfigurationItemOTO = result.getResult();

		Assert.assertNotNull(carSegmentConfigurationItemOTO);
		Assert.assertEquals(carSegmentConfigurationItemOTO.getCarSegmentId(), carSegmentTestParameter.getCarSegmentId());
		Assert.assertEquals(carSegmentConfigurationItemOTO.getCarSegmentCode(), carSegmentTestParameter.getCarSegmentCode());
		Assert.assertEquals(carSegmentConfigurationItemOTO.getCarSegmentName(), carSegmentTestParameter.getCarSegmentName());
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#swapCarSegmentConfigurationSortOrder(BCcDataId, BCcDataId)}.
	 */
	@Test
	public void testSwapCarSegmentConfigurationSortOrder() {
		BCiCarSegmentConfigurationTestParameter carSegmentConfigurationTestParameter =
				carSegmentFacadeTestParameter.getCarSegmentConfigurationTestParameter();

		BCcDataId firstCarSegmentConfigurationId = carSegmentConfigurationTestParameter.getCarSegmentConfigurationId();
		BCcDataId secondCarSegmentConfigurationId = carSegmentConfigurationTestParameter.getSecondCarSegmentConfigurationId();

		if (firstCarSegmentConfigurationId == null || secondCarSegmentConfigurationId == null) {
			return;
		}

		BCiMethodCallResult<Void> swapCarSegmentConfigurationOrderResult = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.swapCarSegmentConfigurationSortOrder(firstCarSegmentConfigurationId, secondCarSegmentConfigurationId),
				carSegmentConfigurationTestParameter.getExpectedExceptions().getExpectedSwapSortOrderException());

		if (swapCarSegmentConfigurationOrderResult.isTestSkipped()) {
			return;
		}

		BCiCarSegmentConfigurationBrowseViewOTO carSegmentConfigurationBrowseView = carSegmentFacade.getCarSegmentConfigurationBrowseView(
				carSegmentConfigurationTestParameter.getYear());

		// extract the swapped configurations from the BrowseViewOTO for assertions
		BCiCarSegmentConfigurationItemOTO swappedFirstCarSegmentConfiguration = null;
		BCiCarSegmentConfigurationItemOTO swappedSecondCarSegmentConfiguration = null;
		for (BCiCarSegmentConfigurationItemOTO carSegmentConfigurationItemOTO : carSegmentConfigurationBrowseView.getData()) {
			if (carSegmentConfigurationItemOTO.getCarSegmentConfigurationId().equals(firstCarSegmentConfigurationId)) {
				swappedFirstCarSegmentConfiguration = carSegmentConfigurationItemOTO;
			}
			else if (carSegmentConfigurationItemOTO.getCarSegmentConfigurationId().equals(secondCarSegmentConfigurationId)) {
				swappedSecondCarSegmentConfiguration = carSegmentConfigurationItemOTO;
			}
		}

		Assert.assertNotNull(swappedFirstCarSegmentConfiguration);
		Assert.assertNotNull(swappedSecondCarSegmentConfiguration);
		Assert.assertEquals(
				swappedFirstCarSegmentConfiguration.getSortOrder(),
				carSegmentConfigurationTestParameter.getExpectedFirstSortOrder());
		Assert.assertEquals(
				swappedSecondCarSegmentConfiguration.getSortOrder(),
				carSegmentConfigurationTestParameter.getExpectedSecondSortOrder());
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#deleteCarSegmentConfiguration(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteCarSegmentConfiguration() {
		BCiCarSegmentConfigurationTestParameter carSegmentConfigurationTestParameter =
				carSegmentFacadeTestParameter.getCarSegmentConfigurationTestParameter();

		BCiCarSegmentConfigurationItemOTO carSegmentConfigurationItemOTO = resolveCarSegmentConfigurationItemOTO(
				carSegmentConfigurationTestParameter.getCarSegmentConfigurationId(),
				carSegmentConfigurationTestParameter.getYear(),
				carSegmentConfigurationTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (carSegmentConfigurationItemOTO == null) {
			return;
		}

		// not using the testDeleteMethod because we don't have a viewDetail method available
		BCiMethodCallResult<Void> deleteMethodCallResult = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.deleteCarSegmentConfiguration(
						carSegmentConfigurationItemOTO.getCarSegmentConfigurationId(),
						carSegmentConfigurationItemOTO.getChangeTimestamp()),
				carSegmentConfigurationTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (deleteMethodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNull(resolveCarSegmentConfigurationItemOTO(
				carSegmentConfigurationItemOTO.getCarSegmentConfigurationId(),
				carSegmentConfigurationItemOTO.getYear(),
				null));
	}

	private BCiCarSegmentConfigurationItemOTO resolveCarSegmentConfigurationItemOTO(
			BCcDataId aCarSegmentConfigurationId,
			Integer aYear,
			Class<?> aExpectedException) {
		BCiMethodCallResult<BCiCarSegmentConfigurationBrowseViewOTO> browseMethodCall = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.getCarSegmentConfigurationBrowseView(aYear),
				aExpectedException);

		if (browseMethodCall.isTestSkipped()) {
			return null;
		}

		BCiCarSegmentConfigurationBrowseViewOTO browseViewOTO = browseMethodCall.getResult();
		BCiCarSegmentConfigurationItemOTO carSegmentConfigurationItemOTO = browseViewOTO.getData().stream()
				.filter(x -> x.getCarSegmentConfigurationId().equals(aCarSegmentConfigurationId)).findFirst().orElse(null);

		return carSegmentConfigurationItemOTO;
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#copyCarSegmentConfigurations(Integer)}.
	 */
	@Test
	public void testCopyCarSegmentConfigurations() {
		BCiCarSegmentConfigurationTestParameter carSegmentConfigurationTestParameter =
				carSegmentFacadeTestParameter.getCarSegmentConfigurationTestParameter();

		BCiMethodCallResult<Void> result = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.copyCarSegmentConfigurations(carSegmentConfigurationTestParameter.getYear()),
				carSegmentConfigurationTestParameter.getExpectedExceptions().getExpectedCopyingException());

		if (result.isTestSkipped()) {
			return;
		}

		Integer targetYear = carSegmentConfigurationTestParameter.getTargetYear();

		BCiCarSegmentConfigurationBrowseViewOTO sourceYearBrowseViewOTO = carSegmentFacade.getCarSegmentConfigurationBrowseView(
				carSegmentConfigurationTestParameter.getYear());
		BCiCarSegmentConfigurationBrowseViewOTO targetYearBrowseViewOTO = carSegmentFacade.getCarSegmentConfigurationBrowseView(
				targetYear);

		Assert.assertNotNull(sourceYearBrowseViewOTO);
		Assert.assertNotNull(targetYearBrowseViewOTO);

		List<BCiCarSegmentConfigurationItemOTO> carSegmentConfigurationSourceList = sourceYearBrowseViewOTO.getData();
		List<BCiCarSegmentConfigurationItemOTO> carSegmentConfigurationTargetList = targetYearBrowseViewOTO.getData();

		// both lists are expected to be sorted by the sortOrder field
		Assert.assertNotNull(carSegmentConfigurationSourceList);
		Assert.assertNotNull(carSegmentConfigurationTargetList);
		Assert.assertEquals(carSegmentConfigurationTargetList.size(), carSegmentConfigurationSourceList.size());
		for (int i = 0; i < carSegmentConfigurationSourceList.size(); ++i) {
			BCiCarSegmentConfigurationItemOTO sourceCarSegmentConfiguration = carSegmentConfigurationSourceList.get(i);
			BCiCarSegmentConfigurationItemOTO targetCarSegmentConfiguration = carSegmentConfigurationTargetList.get(i);

			Assert.assertEquals(targetCarSegmentConfiguration.getCarSegmentId(), sourceCarSegmentConfiguration.getCarSegmentId());
		}
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#getCarSegmentDetail(BCcDataId)}.
	 */
	@Test
	public void testGetCarSegmentDetail() {
		BCiCarSegmentTestParameter carSegmentTestParameter = carSegmentFacadeTestParameter.getCarSegmentTestParameter();

		testViewDetailMethod(
				carSegmentTestParameter.getCarSegmentId(),
				carSegmentFacade::getCarSegmentDetail,
				carSegmentTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#getCarSegmentDetailForNew()}.
	 */
	@Test
	public void testGetCarSegmentDetailForNew() {
		BCiCarSegmentTestParameter carSegmentTestParameter = carSegmentFacadeTestParameter.getCarSegmentTestParameter();

		BCiMethodCallResult<BCiCarSegmentDetailOTO> result = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.getCarSegmentDetailForNew(),
				carSegmentTestParameter.getExpectedExceptions().getExpectedDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiCarSegmentDetailOTO carSegmentDetailOTO = result.getResult();
		Assert.assertNotNull(carSegmentDetailOTO);
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#createCarSegment(BCiNewCarSegmentITO)}.
	 */
	@Test
	public void testCreateCarSegment() {
		BCiCarSegmentTestParameter carSegmentTestParameter = carSegmentFacadeTestParameter.getCarSegmentTestParameter();

		final BCigdNewCarSegmentITO newCarSegmentITO = new BCcgdNewCarSegmentITO();
		newCarSegmentITO.setCarSegmentCode(carSegmentTestParameter.getCarSegmentNewCode());
		newCarSegmentITO.setCarSegmentName(carSegmentTestParameter.getCarSegmentNewName());
		newCarSegmentITO.setMarketId(carSegmentTestParameter.getMarketId());
		newCarSegmentITO.setCarUtilizationType(BCnCarUtilizationType.COMMERCIAL_CAR);
		newCarSegmentITO.setMarketCarModels("Car Models");
		newCarSegmentITO.setMarketCarSegmentDescription("Description");

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.createCarSegment(newCarSegmentITO),
				carSegmentTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId carSegmentId = result.getResult();
		BCiCarSegmentDetailOTO carSegmentDetailOTO = carSegmentFacade.getCarSegmentDetail(carSegmentId);

		Assert.assertNotNull(carSegmentDetailOTO);
		Assert.assertEquals(carSegmentDetailOTO.getCarSegmentCode(), carSegmentTestParameter.getCarSegmentNewCode());
		Assert.assertEquals(carSegmentDetailOTO.getCarSegmentName(), carSegmentTestParameter.getCarSegmentNewName());
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#modifyCarSegment(BCiChangedCarSegmentITO)}.
	 */
	@Test
	public void testModifyCarSegment() {
		BCiCarSegmentTestParameter carSegmentTestParameter = carSegmentFacadeTestParameter.getCarSegmentTestParameter();

		BCcDataId carSegmentId = carSegmentTestParameter.getCarSegmentId();

		if (carSegmentId == null) {
			return;
		}

		BCiMethodCallResult<BCiCarSegmentDetailOTO> getCarSegmentDetailResult = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.getCarSegmentDetail(carSegmentId),
				carSegmentTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getCarSegmentDetailResult.isTestSkipped()) {
			return;
		}

		BCiCarSegmentDetailOTO carSegmentDetailOTO = getCarSegmentDetailResult.getResult();

		// we'll change the name but keep the code value
		BCigdChangedCarSegmentITO changedCarSegmentITO = new BCcgdChangedCarSegmentITO();
		changedCarSegmentITO.setCarSegmentId(carSegmentDetailOTO.getCarSegmentId());
		changedCarSegmentITO.setCarSegmentCode(carSegmentTestParameter.getCarSegmentCode());
		changedCarSegmentITO.setCarSegmentName(carSegmentTestParameter.getCarSegmentNewName());
		changedCarSegmentITO.setCarUtilizationType(carSegmentDetailOTO.getCarUtilizationType());
		changedCarSegmentITO.setMarketId(carSegmentTestParameter.getMarketId());
		changedCarSegmentITO.setMarketCarModels("Car Models");
		changedCarSegmentITO.setMarketCarSegmentDescription("Description");
		changedCarSegmentITO.setChangeTimestamp(carSegmentDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCarSegmentResult = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.modifyCarSegment(changedCarSegmentITO),
				carSegmentTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyCarSegmentResult.isTestSkipped()) {
			return;
		}

		BCiCarSegmentDetailOTO modifiedCarSegmentDetail = carSegmentFacade.getCarSegmentDetail(carSegmentId);
		Assert.assertNotNull(modifiedCarSegmentDetail);
		Assert.assertEquals(modifiedCarSegmentDetail.getCarSegmentCode(), carSegmentTestParameter.getCarSegmentCode());
		Assert.assertEquals(modifiedCarSegmentDetail.getCarSegmentName(), carSegmentTestParameter.getCarSegmentNewName());
		Assert.assertEquals(modifiedCarSegmentDetail.getCarSegmentId(), carSegmentId);
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#deleteCarSegment(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteCarSegment() {
		BCiCarSegmentTestParameter carSegmentTestParameter = carSegmentFacadeTestParameter.getCarSegmentTestParameter();

		testDeleteMethod(
				carSegmentTestParameter.getCarSegmentId(),
				carSegmentFacade::deleteCarSegment,
				carSegmentFacade::getCarSegmentDetail,
				carSegmentTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#getAvailableCarSegmentList(Integer)}.
	 */
	@Test
	public void testGetAvailableCarSegmentList() {
		BCiCarSegmentTestParameter carSegmentTestParameter = carSegmentFacadeTestParameter.getCarSegmentTestParameter();
		BCiCarSegmentConfigurationTestParameter carSegmentConfigurationTestParameter =
				carSegmentFacadeTestParameter.getCarSegmentConfigurationTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.getAvailableCarSegmentList(
						carSegmentConfigurationTestParameter.getYear()));

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availableCarSegmentList = result.getResult();

		Assert.assertNotNull(availableCarSegmentList);
		Assert.assertEquals(availableCarSegmentList.size(), carSegmentTestParameter.getExpectedAvailableCarSegmentCount());
	}

	/**
	 * Tests {@link BCiCarSegmentFacade#getAvailableCarSegmentConfigurationYearList()}.
	 */
	@Test
	public void testGetAvailableCarSegmentConfigurationYearList() {
		BCiCarSegmentConfigurationTestParameter carSegmentConfigurationTestParameter =
				carSegmentFacadeTestParameter.getCarSegmentConfigurationTestParameter();

		BCiMethodCallResult<List<Integer>> result = BCsAssert.assertMethodCall(
				() -> carSegmentFacade.getAvailableCarSegmentConfigurationYearList());

		if (result.isTestSkipped()) {
			return;
		}

		List<Integer> availableCarSegmentConfigurationYearList = result.getResult();

		Assert.assertNotNull(availableCarSegmentConfigurationYearList);
		Assert.assertEquals(
				availableCarSegmentConfigurationYearList.size(),
				carSegmentConfigurationTestParameter.getExpectedAvailableCarSegmentConfigurationYearCount());
	}
}