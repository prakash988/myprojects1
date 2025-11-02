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
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.carbrand.BCiCarBrandConfigurationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.carbrand.BCiCarBrandFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.carbrand.BCiCarBrandTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.carbrand.BCiExternalCarBrandTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.carbrand.BCsCarBrandFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdChangedCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdExternalCarBrandDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdNewCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiChangedCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiExternalCarBrandDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiNewCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCigdChangedCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCigdExternalCarBrandDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCigdNewCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;

/**
 * <p>
 * Title: {@link BCtcCarBrandFacadeTest}
 * </p>
 * <p>
 * Description: Car brand facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 18:14
 */
public class BCtcCarBrandFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCarBrandFacade carBrandFacade;

	private final BCiCarBrandFacadeTestParameter carBrandFacadeTestParameter;

	/**
	 * Constructs {@link BCtcCarBrandFacadeTest}.
	 *
	 * @param aCarBrandFacadeTestParameter car brand facade test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCarBrandFacadeTestParameterProvider.class)
	public BCtcCarBrandFacadeTest(BCiCarBrandFacadeTestParameter aCarBrandFacadeTestParameter) {
		carBrandFacadeTestParameter = aCarBrandFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return carBrandFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiCarBrandFacade#getCarBrandConfigurationBrowseView(BCcDataId, Integer)}.
	 */
	@Test
	public void testGetCarBrandConfigurationBrowseView() {
		BCiCarBrandConfigurationTestParameter carBrandConfigurationTestParameter =
				carBrandFacadeTestParameter.getCarBrandConfigurationTestParameter();

		testBrowseViewMethod(
				(filter) -> carBrandFacade.getCarBrandConfigurationBrowseView(
						carBrandConfigurationTestParameter.getMarketId(), carBrandConfigurationTestParameter.getYear()),
				null,
				BCcgFacadeTOMetadata.ADMIN_CARBRAND_CAR_BRAND_CONFIGURATION_ITEM_OTO.SORT_ORDER,
				carBrandConfigurationTestParameter.getExpectedCarBrandConfigurationCount(),
				carBrandConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarBrandFacade#createCarBrandConfiguration(BCcDataId, BCcDataId, Integer)}.
	 */
	@Test
	public void testCreateCarBrandConfiguration() {
		BCiCarBrandConfigurationTestParameter carBrandConfigurationTestParameter =
				carBrandFacadeTestParameter.getCarBrandConfigurationTestParameter();
		BCiCarBrandTestParameter carBrandTestParameter = carBrandFacadeTestParameter.getCarBrandTestParameter();

		BCiMethodCallResult<BCiCarBrandConfigurationItemOTO> result = BCsAssert.assertMethodCall(
				() -> carBrandFacade.createCarBrandConfiguration(
						carBrandConfigurationTestParameter.getCreationMarketId(),
						carBrandTestParameter.getCarBrandId(),
						carBrandConfigurationTestParameter.getCreationYear()),
				carBrandConfigurationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiCarBrandConfigurationItemOTO carBrandConfigurationItemOTO = result.getResult();

		Assert.assertNotNull(carBrandConfigurationItemOTO);
		Assert.assertEquals(carBrandConfigurationItemOTO.getCarBrandId(), carBrandTestParameter.getCarBrandId());
		Assert.assertEquals(carBrandConfigurationItemOTO.getCarBrandCode(), carBrandTestParameter.getCarBrandCode());
		Assert.assertEquals(carBrandConfigurationItemOTO.getCarBrandName(), carBrandTestParameter.getCarBrandName());
		Assert.assertEquals(carBrandConfigurationItemOTO.getYear(), carBrandConfigurationTestParameter.getCreationYear());
	}

	/**
	 * Tests {@link BCiCarBrandFacade#swapCarBrandConfigurationSortOrder(BCcDataId, BCcDataId)}.
	 */
	@Test
	public void testSwapCarBrandConfigurationSortOrder() {
		BCiCarBrandConfigurationTestParameter carBrandConfigurationTestParameter =
				carBrandFacadeTestParameter.getCarBrandConfigurationTestParameter();

		BCcDataId firstCarBrandConfigurationId = carBrandConfigurationTestParameter.getCarBrandConfigurationId();
		BCcDataId secondCarBrandConfigurationId = carBrandConfigurationTestParameter.getSecondCarBrandConfigurationId();

		if (firstCarBrandConfigurationId == null || secondCarBrandConfigurationId == null) {
			return;
		}

		BCiMethodCallResult<Void> swapCarBrandConfigurationOrderResult = BCsAssert.assertMethodCall(
				() -> carBrandFacade.swapCarBrandConfigurationSortOrder(firstCarBrandConfigurationId, secondCarBrandConfigurationId),
				carBrandConfigurationTestParameter.getExpectedExceptions().getExpectedSwapSortOrderException());

		if (swapCarBrandConfigurationOrderResult.isTestSkipped()) {
			return;
		}

		BCiCarBrandConfigurationBrowseViewOTO carBrandConfigurationBrowseView = carBrandFacade.getCarBrandConfigurationBrowseView(
				carBrandConfigurationTestParameter.getMarketId(), carBrandConfigurationTestParameter.getYear());

		// extract the swapped configurations from the BrowseViewOTO for assertions
		BCiCarBrandConfigurationItemOTO swappedFirstCarBrandConfiguration = null;
		BCiCarBrandConfigurationItemOTO swappedSecondCarBrandConfiguration = null;
		for (BCiCarBrandConfigurationItemOTO carBrandConfigurationItemOTO : carBrandConfigurationBrowseView.getData()) {
			if (carBrandConfigurationItemOTO.getCarBrandConfigurationId().equals(firstCarBrandConfigurationId)) {
				swappedFirstCarBrandConfiguration = carBrandConfigurationItemOTO;
			}
			else if (carBrandConfigurationItemOTO.getCarBrandConfigurationId().equals(secondCarBrandConfigurationId)) {
				swappedSecondCarBrandConfiguration = carBrandConfigurationItemOTO;
			}
		}

		Assert.assertNotNull(swappedFirstCarBrandConfiguration);
		Assert.assertNotNull(swappedSecondCarBrandConfiguration);
		Assert.assertEquals(swappedFirstCarBrandConfiguration.getSortOrder(), carBrandConfigurationTestParameter.getExpectedFirstSortOrder());
		Assert.assertEquals(swappedSecondCarBrandConfiguration.getSortOrder(), carBrandConfigurationTestParameter.getExpectedSecondSortOrder());
	}

	/**
	 * Tests {@link BCiCarBrandFacade#deleteCarBrandConfiguration(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteCarBrandConfiguration() {
		BCiCarBrandConfigurationTestParameter carBrandConfigurationTestParameter =
				carBrandFacadeTestParameter.getCarBrandConfigurationTestParameter();

		BCiCarBrandConfigurationItemOTO carBrandConfigurationItemOTO = resolveCarBrandConfigurationItemOTO(
				carBrandConfigurationTestParameter.getCarBrandConfigurationId(),
				carBrandConfigurationTestParameter.getMarketId(),
				carBrandConfigurationTestParameter.getYear(),
				carBrandConfigurationTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (carBrandConfigurationItemOTO == null) {
			return;
		}

		// not using the testDeleteMethod because we don't have a viewDetail method available
		BCiMethodCallResult<Void> deleteMethodCallResult = BCsAssert.assertMethodCall(
				() -> carBrandFacade.deleteCarBrandConfiguration(
						carBrandConfigurationItemOTO.getCarBrandConfigurationId(),
						carBrandConfigurationItemOTO.getChangeTimestamp()),
				carBrandConfigurationTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (deleteMethodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNull(resolveCarBrandConfigurationItemOTO(
				carBrandConfigurationItemOTO.getCarBrandConfigurationId(),
				carBrandConfigurationTestParameter.getMarketId(),
				carBrandConfigurationItemOTO.getYear(),
				null));
	}

	private BCiCarBrandConfigurationItemOTO resolveCarBrandConfigurationItemOTO(
			BCcDataId aCarBrandConfigurationId,
			BCcDataId aMarketId,
			Integer aYear,
			Class<?> aExpectedException) {
		BCiMethodCallResult<BCiCarBrandConfigurationBrowseViewOTO> browseMethodCall = BCsAssert.assertMethodCall(
				() -> carBrandFacade.getCarBrandConfigurationBrowseView(aMarketId, aYear),
				aExpectedException);

		if (browseMethodCall.isTestSkipped()) {
			return null;
		}

		BCiCarBrandConfigurationBrowseViewOTO browseViewOTO = browseMethodCall.getResult();
		BCiCarBrandConfigurationItemOTO carBrandConfigurationItemOTO = browseViewOTO.getData().stream()
				.filter(x -> x.getCarBrandConfigurationId().equals(aCarBrandConfigurationId)).findFirst().orElse(null);

		return carBrandConfigurationItemOTO;
	}

	/**
	 * Tests {@link BCiCarBrandFacade#copyCarBrandConfigurations(Integer, BCcDataId)}.
	 */
	@Test
	public void testCopyCarBrandConfigurations() {
		BCiCarBrandConfigurationTestParameter carBrandConfigurationTestParameter =
				carBrandFacadeTestParameter.getCarBrandConfigurationTestParameter();

		BCiMethodCallResult<Void> result = BCsAssert.assertMethodCall(
				() -> carBrandFacade.copyCarBrandConfigurations(
						carBrandConfigurationTestParameter.getYear(),
						carBrandConfigurationTestParameter.getMarketId()),
				carBrandConfigurationTestParameter.getExpectedExceptions().getExpectedCopyingException());

		if (result.isTestSkipped()) {
			return;
		}

		Integer targetYear = carBrandConfigurationTestParameter.getTargetYear();

		BCiCarBrandConfigurationBrowseViewOTO sourceYearBrowseViewOTO = carBrandFacade.getCarBrandConfigurationBrowseView(
				carBrandConfigurationTestParameter.getMarketId(), carBrandConfigurationTestParameter.getYear());
		BCiCarBrandConfigurationBrowseViewOTO targetYearBrowseViewOTO = carBrandFacade.getCarBrandConfigurationBrowseView(
				carBrandConfigurationTestParameter.getMarketId(), targetYear);

		Assert.assertNotNull(sourceYearBrowseViewOTO);
		Assert.assertNotNull(targetYearBrowseViewOTO);

		List<BCiCarBrandConfigurationItemOTO> carBrandConfigurationSourceList = sourceYearBrowseViewOTO.getData();
		List<BCiCarBrandConfigurationItemOTO> carBrandConfigurationTargetList = targetYearBrowseViewOTO.getData();

		// both lists are expected to be sorted by the sortOrder field
		Assert.assertNotNull(carBrandConfigurationSourceList);
		Assert.assertNotNull(carBrandConfigurationTargetList);
		Assert.assertEquals(carBrandConfigurationTargetList.size(), carBrandConfigurationSourceList.size());
		for (int i = 0; i < carBrandConfigurationSourceList.size(); ++i) {
			BCiCarBrandConfigurationItemOTO sourceCarBrandConfiguration = carBrandConfigurationSourceList.get(i);
			BCiCarBrandConfigurationItemOTO targetCarBrandConfiguration = carBrandConfigurationTargetList.get(i);

			Assert.assertEquals(targetCarBrandConfiguration.getCarBrandId(), sourceCarBrandConfiguration.getCarBrandId());
		}
	}

	/**
	 * Tests {@link BCiCarBrandFacade#getCarBrandDetail(BCcDataId)}.
	 */
	@Test
	public void testGetCarBrandDetail() {
		BCiCarBrandTestParameter carBrandTestParameter = carBrandFacadeTestParameter.getCarBrandTestParameter();

		testViewDetailMethod(
				carBrandTestParameter.getCarBrandId(),
				carBrandFacade::getCarBrandDetail,
				carBrandTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiCarBrandFacade#getCarBrandDetailForNew()}.
	 */
	@Test
	public void testGetCarBrandDetailForNew() {
		BCiCarBrandTestParameter carBrandTestParameter = carBrandFacadeTestParameter.getCarBrandTestParameter();

		BCiMethodCallResult<BCiCarBrandDetailOTO> result = BCsAssert.assertMethodCall(
				() -> carBrandFacade.getCarBrandDetailForNew(),
				carBrandTestParameter.getExpectedExceptions().getExpectedDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiCarBrandDetailOTO carBrandDetailOTO = result.getResult();
		Assert.assertNotNull(carBrandDetailOTO);
	}

	/**
	 * Tests {@link BCiCarBrandFacade#createCarBrand(BCiNewCarBrandITO)}.
	 */
	@Test
	public void testCreateCarBrand() {
		BCiCarBrandTestParameter carBrandTestParameter = carBrandFacadeTestParameter.getCarBrandTestParameter();

		final BCigdNewCarBrandITO newCarBrandITO = new BCcgdNewCarBrandITO();
		newCarBrandITO.setCarBrandCode(carBrandTestParameter.getCarBrandNewCode());
		newCarBrandITO.setCarBrandName(carBrandTestParameter.getCarBrandNewName());

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> carBrandFacade.createCarBrand(newCarBrandITO),
				carBrandTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId carBrandId = result.getResult();
		BCiCarBrandDetailOTO carBrandDetailOTO = carBrandFacade.getCarBrandDetail(carBrandId);

		Assert.assertNotNull(carBrandDetailOTO);
		Assert.assertEquals(carBrandDetailOTO.getCarBrandCode(), carBrandTestParameter.getCarBrandNewCode());
		Assert.assertEquals(carBrandDetailOTO.getCarBrandName(), carBrandTestParameter.getCarBrandNewName());
	}

	/**
	 * Tests {@link BCiCarBrandFacade#modifyCarBrand(BCiChangedCarBrandITO)}.
	 */
	@Test
	public void testModifyCarBrand() {
		BCiCarBrandTestParameter carBrandTestParameter = carBrandFacadeTestParameter.getCarBrandTestParameter();

		BCcDataId carBrandId = carBrandTestParameter.getCarBrandId();

		if (carBrandId == null) {
			return;
		}

		BCiMethodCallResult<BCiCarBrandDetailOTO> getCarBrandDetailResult = BCsAssert.assertMethodCall(
				() -> carBrandFacade.getCarBrandDetail(carBrandId),
				carBrandTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getCarBrandDetailResult.isTestSkipped()) {
			return;
		}

		BCiCarBrandDetailOTO carBrandDetailOTO = getCarBrandDetailResult.getResult();

		// we'll change the name but keep the code value
		BCigdChangedCarBrandITO changedCarBrandITO = new BCcgdChangedCarBrandITO();
		changedCarBrandITO.setCarBrandId(carBrandDetailOTO.getCarBrandId());
		changedCarBrandITO.setCarBrandCode(carBrandTestParameter.getCarBrandCode());
		changedCarBrandITO.setCarBrandName(carBrandTestParameter.getCarBrandNewName());
		changedCarBrandITO.setChangeTimestamp(carBrandDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCarBrandResult = BCsAssert.assertMethodCall(
				() -> carBrandFacade.modifyCarBrand(changedCarBrandITO),
				carBrandTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyCarBrandResult.isTestSkipped()) {
			return;
		}

		BCiCarBrandDetailOTO modifiedCarBrandDetail = carBrandFacade.getCarBrandDetail(carBrandId);
		Assert.assertNotNull(modifiedCarBrandDetail);
		Assert.assertEquals(modifiedCarBrandDetail.getCarBrandCode(), carBrandTestParameter.getCarBrandCode());
		Assert.assertEquals(modifiedCarBrandDetail.getCarBrandName(), carBrandTestParameter.getCarBrandNewName());
		Assert.assertEquals(modifiedCarBrandDetail.getCarBrandId(), carBrandId);
	}

	/**
	 * Tests {@link BCiCarBrandFacade#deleteCarBrand(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteCarBrand() {
		BCiCarBrandTestParameter carBrandTestParameter = carBrandFacadeTestParameter.getCarBrandTestParameter();

		testDeleteMethod(
				carBrandTestParameter.getCarBrandId(),
				carBrandFacade::deleteCarBrand,
				carBrandFacade::getCarBrandDetail,
				carBrandTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarBrandFacade#getExternalCarBrandData(BCcDataId, BCcDataId)}.
	 */
	@Test
	public void testGetExternalCarBrandData() {
		BCiExternalCarBrandTestParameter carBrandTestParameter = carBrandFacadeTestParameter.getExternalCarBrandTestParameter();

		BCiMethodCallResult<BCiExternalCarBrandDataOTO> result = BCsAssert.assertMethodCall(
				() -> carBrandFacade.getExternalCarBrandData(carBrandTestParameter.getCarBrandId(), carBrandTestParameter.getMarketId()),
				carBrandTestParameter.getExpectedExceptions().getExpectedExternalCarBrandDataViewingException());

		if (result.isTestSkipped()) {
			return;
		}
		BCiExternalCarBrandDataOTO externalCarBrandDataOTO = result.getResult();
		Assert.assertNotNull(externalCarBrandDataOTO);
	}

	/**
	 * Tests {@link BCiCarBrandFacade#modifyCarBrand(BCiChangedCarBrandITO)}.
	 */
	@Test
	public void testModifyExternalCarBrand() {
		BCiExternalCarBrandTestParameter carBrandTestParameter = carBrandFacadeTestParameter.getExternalCarBrandTestParameter();

		BCigdExternalCarBrandDataITO externalCarBrandITO = new BCcgdExternalCarBrandDataITO();
		externalCarBrandITO.setCarBrandId(carBrandTestParameter.getCarBrandId());
		externalCarBrandITO.setExternalCarPoolCarBrandCode(carBrandTestParameter.getExternalCarPoolCarBrandCode());
		externalCarBrandITO.setMarketId(carBrandTestParameter.getMarketId());

		BCiMethodCallResult<Void> modifyCarBrandResult = BCsAssert.assertMethodCall(
				() -> carBrandFacade.modifyExternalCarBrandData(externalCarBrandITO),
				carBrandTestParameter.getExpectedExceptions().getExpectedExternalCarBrandDataModificationException());

		if (modifyCarBrandResult.isTestSkipped()) {
			return;
		}

		BCiExternalCarBrandDataOTO modifiedExternalCarBrandDetail = carBrandFacade.getExternalCarBrandData(
				carBrandTestParameter.getCarBrandId(),
				carBrandTestParameter.getMarketId());

		Assert.assertNotNull(modifiedExternalCarBrandDetail);
		Assert.assertEquals(
				modifiedExternalCarBrandDetail.getExternalCarPoolCarBrandCode(),
				carBrandTestParameter.getExternalCarPoolCarBrandCode());
	}

	/**
	 * Tests {@link BCiCarBrandFacade#getAvailableCarBrandList(BCcDataId, Integer)}.
	 */
	@Test
	public void testGetAvailableCarBrandList() {
		BCiCarBrandTestParameter carBrandTestParameter = carBrandFacadeTestParameter.getCarBrandTestParameter();
		BCiCarBrandConfigurationTestParameter carBrandConfigurationTestParameter =
				carBrandFacadeTestParameter.getCarBrandConfigurationTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> carBrandFacade.getAvailableCarBrandList(
						carBrandConfigurationTestParameter.getMarketId(), carBrandConfigurationTestParameter.getYear()));

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availableCarBrandList = result.getResult();

		Assert.assertNotNull(availableCarBrandList);
		Assert.assertEquals(availableCarBrandList.size(), carBrandTestParameter.getExpectedAvailableCarBrandCount());
	}

	/**
	 * Tests {@link BCiCarBrandFacade#getAvailableCarBrandConfigurationYearList(BCcDataId)}.
	 */
	@Test
	public void testGetAvailableCarBrandConfigurationYearList() {
		BCiCarBrandConfigurationTestParameter carBrandConfigurationTestParameter =
				carBrandFacadeTestParameter.getCarBrandConfigurationTestParameter();

		BCiMethodCallResult<List<Integer>> result = BCsAssert.assertMethodCall(
				() -> carBrandFacade.getAvailableCarBrandConfigurationYearList(carBrandConfigurationTestParameter.getMarketId()));

		if (result.isTestSkipped()) {
			return;
		}

		List<Integer> availableCarBrandConfigurationYearList = result.getResult();

		Assert.assertNotNull(availableCarBrandConfigurationYearList);
		Assert.assertEquals(
				availableCarBrandConfigurationYearList.size(),
				carBrandConfigurationTestParameter.getExpectedAvailableCarBrandConfigurationYearCount());
	}

	/**
	 * Tests {@link BCiCarBrandFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = carBrandFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

}