package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdChangedCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdNewCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelDefinitionTypeFilter;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;

/**
 * <p>
 * Title: {@link BCtcCarModelFacadeTest}
 * </p>
 * <p>
 * Description: Car Model facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 31.5.2018 12:30
 */
public class BCtcCarModelFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCarModelFacade carModelFacade;

	private final BCiCarModelFacadeTestParameter carModelFacadeTestParameter;

	/**
	 * Constructs {@link BCtcCarModelFacadeTest}
	 *
	 * @param aCarModelFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCarModelFacadeTestParameterProvider.class)
	public BCtcCarModelFacadeTest(BCiCarModelFacadeTestParameter aCarModelFacadeTestParameter) {
		super();
		carModelFacadeTestParameter = aCarModelFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelSetBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetCarModelSetBrowseView() {

		BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		testBrowseViewMethod(
				carModelFacade::getCarModelSetBrowseView,
				null,
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.CAR_MODEL_SET_NAME,
				carModelSetTestParameter.getExpectedCarModelSetCount(),
				carModelSetTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelSetBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCarModelSetBrowseExportAsyncProcess() {

		BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		testBrowseExportAsyncMethod(
				carModelFacade::getCarModelSetBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_CAR_MODEL_SET_ITEM_OTO.class,
				carModelSetTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelSetDetail(BCcDataId)}
	 */
	@Test
	public void testGetCarModelSetDetail() {
		BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		testViewDetailMethod(
				carModelSetTestParameter.getCarModelSetId(),
				carModelFacade::getCarModelSetDetail,
				carModelSetTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelSetDetailForNew(BCcDataId, BCcDataId, BCcDataId)} (BCcDataId)}
	 */
	@Test
	public void testGetCarModelSetDetailForNew() {
		final BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();
		BCcDataId carModelSetId = carModelSetTestParameter.getCarModelSetId();

		BCiMethodCallResult<BCiCarModelSetDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getCarModelSetDetailForNew(null, null, carModelSetId),
				carModelSetTestParameter.getExpectedExceptions().getExpectedViewDetailForNewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCarModelSetDetailOTO carModelSetDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelSetDetailOTO);

		if (carModelSetId != null) {
			BCiCarModelSetDetailOTO sourceCarModelSetDetailOTO = carModelFacade.getCarModelSetDetail(carModelSetId);
			BCsAssert.assertListsEqual(carModelSetDetailOTO.getCarModelList(), sourceCarModelSetDetailOTO.getCarModelList());
		}
	}

	/**
	 * Tests {@link BCiCarModelFacade#getNewCarModelSetMember(BCcDataId, Integer)}
	 */
	@Test
	public void testGetNewCarModelSetMember() {

		BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();
		if (carModelTestParameter == null || carModelTestParameter.getCarModelId() == null) {
			return;
		}

		BCiCarModelSetMemberItemOTO carModelSetMember = carModelFacade.getNewCarModelSetMember(carModelTestParameter.getCarModelId(), 1);

		Assert.assertNotNull(carModelSetMember);
	}

	/**
	 * Tests {@link BCiCarModelFacade#createCarModelSet(BCiNewCarModelSetITO)}
	 */
	@Test
	public void testCreateCarModelSet() {
		final BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		final BCigdNewCarModelSetITO newCarModelSetITO = new BCcgdNewCarModelSetITO();

		final String testName = "NAME";
		final String testDescription = "DESCRIPTION";
		final Integer testYear = 2018;
		final boolean testActive = false;

		newCarModelSetITO.setMarketId(carModelSetTestParameter.getMarketId());
		newCarModelSetITO.setMandantId(carModelSetTestParameter.getMandantId());
		newCarModelSetITO.setCarModelSetName(testName);
		newCarModelSetITO.setDescription(testDescription);
		newCarModelSetITO.setActive(testActive);
		newCarModelSetITO.setYear(testYear);
		newCarModelSetITO.setCarModelIdList(carModelSetTestParameter.getCarModelIdList());

		BCiMethodCallResult<BCcDataId> callResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.createCarModelSet(newCarModelSetITO),
				carModelSetTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (callResult.isTestSkipped()) {
			return;
		}

		BCcDataId carModelSetId = callResult.getResult();

		BCiCarModelSetDetailOTO carModelSetDetailOTO = carModelFacade.getCarModelSetDetail(carModelSetId);
		Assert.assertNotNull(carModelSetDetailOTO);
		Assert.assertEquals(carModelSetDetailOTO.getCarModelSetName(), testName);
		Assert.assertEquals(carModelSetDetailOTO.getDescription(), testDescription);
		Assert.assertEquals(carModelSetDetailOTO.isActive(), testActive);
		Assert.assertEquals(carModelSetDetailOTO.getYear(), testYear);
		Assert.assertEquals(carModelSetDetailOTO.getCarModelSetCode(), carModelSetTestParameter.getExpectedCarModelSetCodeForCreation());

		List<BCiCarModelSetMemberItemOTO> carModelSetMemberItemList = carModelSetDetailOTO.getCarModelList();
		List<BCcDataId> expectedCarModelIdList = carModelSetTestParameter.getCarModelIdList();
		Assert.assertNotNull(carModelSetMemberItemList);
		Assert.assertEquals(carModelSetMemberItemList.size(), expectedCarModelIdList.size());
		for (int i = 0, j = 1; i < expectedCarModelIdList.size(); ++i, ++j) {
			Assert.assertEquals(carModelSetMemberItemList.get(i).getCarModelId(), expectedCarModelIdList.get(i));
			Assert.assertEquals(carModelSetMemberItemList.get(i).getSortOrder(), Integer.valueOf(j));
		}
	}

	/**
	 * Tests {@link BCiCarModelFacade#modifyCarModelSet(BCiChangedCarModelSetITO)}
	 */
	@Test
	public void testModifyCarModelSet() {

		final BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		final BCcDataId carModelSetId = carModelSetTestParameter.getCarModelSetId();
		if (carModelSetId == null) {
			return;
		}

		BCiMethodCallResult<BCiCarModelSetDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getCarModelSetDetail(carModelSetId),
				carModelSetTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCarModelSetDetailOTO carModelSetDetail = methodCallResult.getResult();

		Assert.assertNotNull(carModelSetDetail);

		final String testDescription = "Modified description";
		final String testName = "Name modified";
		final Integer testYear = 2018;
		final boolean testActive = false;

		final BCigdChangedCarModelSetITO changedCarModelSetITO = new BCcgdChangedCarModelSetITO();
		changedCarModelSetITO.setCarModelSetId(carModelSetDetail.getCarModelSetId());
		changedCarModelSetITO.setCarModelSetName(testName);
		changedCarModelSetITO.setActive(testActive);
		changedCarModelSetITO.setDescription(testDescription);
		changedCarModelSetITO.setYear(testYear);
		changedCarModelSetITO.setChangeTimestamp(carModelSetDetail.getChangeTimestamp());
		changedCarModelSetITO.setCarModelIdList(carModelSetTestParameter.getCarModelIdList());

		BCiMethodCallResult<Void> modifyCarModelSetResult = BCsAssert.assertMethodCall(() -> carModelFacade.modifyCarModelSet(
				changedCarModelSetITO), carModelSetTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyCarModelSetResult.isTestSkipped()) {
			return;
		}

		BCiCarModelSetDetailOTO carModelSetModifiedDetail = carModelFacade.getCarModelSetDetail(carModelSetId);
		Assert.assertNotNull(carModelSetModifiedDetail);
		Assert.assertEquals(carModelSetModifiedDetail.getYear(), testYear);
		Assert.assertEquals(carModelSetModifiedDetail.getCarModelSetName(), testName);
		Assert.assertEquals(carModelSetModifiedDetail.getDescription(), testDescription);
		Assert.assertEquals(
				carModelSetModifiedDetail.getCarModelSetCode(),
				carModelSetTestParameter.getExpectedCarModelSetCodeForModification());

		List<BCiCarModelSetMemberItemOTO> carModelSetMemberItemList = carModelSetModifiedDetail.getCarModelList();
		List<BCcDataId> expectedCarModelIdList = carModelSetTestParameter.getCarModelIdList();
		Assert.assertNotNull(carModelSetMemberItemList);
		Assert.assertEquals(carModelSetMemberItemList.size(), expectedCarModelIdList.size());
		for (int i = 0; i < expectedCarModelIdList.size(); ++i) {
			Assert.assertEquals(carModelSetMemberItemList.get(i).getCarModelId(), expectedCarModelIdList.get(i));
			Assert.assertEquals(carModelSetMemberItemList.get(i).getSortOrder(), Integer.valueOf(i + 1));
		}

		if (expectedCarModelIdList.size() > 0) {
			expectedCarModelIdList.remove(0);
			changedCarModelSetITO.setCarModelIdList(expectedCarModelIdList);

			changedCarModelSetITO.setChangeTimestamp(carModelSetModifiedDetail.getChangeTimestamp());

			modifyCarModelSetResult = BCsAssert.assertMethodCall(
					() -> carModelFacade.modifyCarModelSet(changedCarModelSetITO),
					carModelSetTestParameter.getExpectedExceptions().getExpectedModificationException());

			if (modifyCarModelSetResult.isTestSkipped()) {
				return;
			}

			carModelSetMemberItemList = carModelFacade.getCarModelSetDetail(carModelSetId).getCarModelList();

			Assert.assertEquals(carModelSetMemberItemList.size(), expectedCarModelIdList.size());
			for (int i = 0, j = 1; i < expectedCarModelIdList.size(); ++i, ++j) {
				Assert.assertEquals(carModelSetMemberItemList.get(i).getCarModelId(), expectedCarModelIdList.get(i));
				Assert.assertEquals(carModelSetMemberItemList.get(i).getSortOrder(), Integer.valueOf(j));
			}
		}
	}

	/**
	 * Tests {@link BCiCarModelFacade#deleteCarModelSet(BCcDataId)}
	 */
	@Test
	public void testDeleteCarModelSet() {
		BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		testDeleteMethod(
				carModelSetTestParameter.getCarModelSetId(),
				(carModelSetId, changeTimestamp) -> carModelFacade.deleteCarModelSet(carModelSetId),
				carModelFacade::getCarModelSetDetail,
				carModelSetTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#publishCarModelSet(BCcDataId, boolean)}
	 */
	@Test
	public void testPublishCarModelSet() {

		BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.publishCarModelSet(carModelSetTestParameter.getCarModelSetId(), true),
				carModelSetTestParameter.getExpectedExceptions().getExpectedCarModelSetPublishingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiModificationResultOTO carModelSetPublishingResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelSetPublishingResultOTO);
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelBrowseView(com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelDefinitionTypeFilter, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCarModelBrowseView() {

		BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		testBrowseViewMethod(
				dataFilter -> carModelFacade.getCarModelBrowseView(null, dataFilter),
				carModelTestParameter.getCarModelFilterCondition(),
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME,
				carModelTestParameter.getExpectedCarModelCount(),
				carModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelBrowseExportAsyncProcess(BCnCarModelDefinitionTypeFilter, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCarModelBrowseExportAsyncProcess() {

		BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		testBrowseExportAsyncMethod(
				filter -> carModelFacade.getCarModelBrowseExportAsyncProcess(BCnCarModelDefinitionTypeFilter.PSA, filter),
				carModelTestParameter.getCarModelFilterCondition(),
				BCcgTOMetadata.ADMIN_CAR_MODEL_FLAT_ITEM_OTO.class,
				carModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelDetail(BCcDataId)}
	 */
	@Test
	public void testGetCarModelDetail() {
		BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		testViewDetailMethod(
				carModelTestParameter.getCarModelId(),
				carModelFacade::getCarModelDetail,
				carModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelDetailForNew(BCcDataId, BCcDataId, BCcDataId)} (BCcDataId)}
	 */
	@Test
	public void testGetCarModelDetailForNew() {
		final BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		BCcDataId carModelId = carModelTestParameter.getCarModelId();

		BCiMethodCallResult<BCiCarModelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getCarModelDetailForNew(carModelId, carModelTestParameter.getMarketId(), carModelTestParameter.getMandantId()),
				carModelTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelDetailOTO);

		if (carModelId != null) {
			BCiCarModelDetailOTO sourceCarModelDetailOTO = carModelFacade.getCarModelDetail(carModelId);

			Assert.assertEquals(carModelDetailOTO.getCarLine().getId(), sourceCarModelDetailOTO.getCarLine().getId());
			Assert.assertEquals(carModelDetailOTO.getCarUtilization().getId(), sourceCarModelDetailOTO.getCarUtilization().getId());
			assertCarModelAttributeEquals(carModelDetailOTO.getCarBody(), sourceCarModelDetailOTO.getCarBody());
			assertCarModelAttributeEquals(carModelDetailOTO.getCarCountry(), sourceCarModelDetailOTO.getCarCountry());
			assertCarModelAttributeEquals(carModelDetailOTO.getCarCustomerSegment(), sourceCarModelDetailOTO.getCarCustomerSegment());
			assertCarModelAttributeEquals(carModelDetailOTO.getCarDesign(), sourceCarModelDetailOTO.getCarDesign());
			assertCarModelAttributeEquals(carModelDetailOTO.getCarFuel(), sourceCarModelDetailOTO.getCarFuel());
			assertCarModelAttributeEquals(carModelDetailOTO.getCarGearBox(), sourceCarModelDetailOTO.getCarGearBox());
			assertCarModelAttributeEquals(carModelDetailOTO.getCommercialCarModel(), sourceCarModelDetailOTO.getCommercialCarModel());
			assertCarModelAttributeEquals(
					carModelDetailOTO.getCommercialCarModelVersion(),
					sourceCarModelDetailOTO.getCommercialCarModelVersion());
			assertCarModelAttributeEquals(carModelDetailOTO.getCarSerie(), sourceCarModelDetailOTO.getCarSerie());
			assertCarModelAttributeEquals(carModelDetailOTO.getCarSpecialSerie(), sourceCarModelDetailOTO.getCarSpecialSerie());
		}

	}

	private void assertCarModelAttributeEquals(
			BCiCarModelAttributeOTO aCarModelAttributeOTO,
			BCiCarModelAttributeOTO aExpectedCarModelAttributeOTO) {

		if (aCarModelAttributeOTO == null || aExpectedCarModelAttributeOTO == null) {
			Assert.assertNull(aCarModelAttributeOTO);
			Assert.assertNull(aExpectedCarModelAttributeOTO);
		}
		else {
			Assert.assertEquals(aCarModelAttributeOTO.getCarModelAttributeType(), aExpectedCarModelAttributeOTO.getCarModelAttributeType());
			BCsAssert.assertListsEqual(aCarModelAttributeOTO.getValueList(), aExpectedCarModelAttributeOTO.getValueList());
		}

	}

	/**
	 * Tests {@link BCiCarModelFacade#createCarModel(BCiNewCarModelITO)}
	 */
	@Test
	public void testCreateCarModel() {
		final BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		BCcDataId carLineId = carModelTestParameter.getCarLineId();
		if (carLineId == null) {
			return;
		}

		final String testName = "NAME";
		final String testDescription = "DESCRIPTION";
		final Integer testYear = 2018;
		final boolean testActive = false;

		final BCigdNewCarModelITO newCarModelITO = BCsCarModelTestUtils.fillCarModelITO(
				new BCcgdNewCarModelITO(),
				testName,
				carLineId,
				testDescription,
				testActive,
				testYear,
				carModelTestParameter.getCarModelAttributeTestParameterList(),
				carModelFacade);

		newCarModelITO.setMarketId(carModelTestParameter.getMarketId());
		newCarModelITO.setMandantId(carModelTestParameter.getMandantId());

		BCiMethodCallResult<BCcDataId> callResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.createCarModel(newCarModelITO),
				carModelTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (callResult.isTestSkipped()) {
			return;
		}

		BCcDataId carModelId = callResult.getResult();

		BCiCarModelDetailOTO carModelDetailOTO = carModelFacade.getCarModelDetail(carModelId);
		Assert.assertNotNull(carModelDetailOTO);
		Assert.assertEquals(carModelDetailOTO.getCarModelName(), testName);
		Assert.assertEquals(carModelDetailOTO.getCarLine().getId(), carLineId);
		Assert.assertEquals(carModelDetailOTO.getDescription(), newCarModelITO.getDescription());
		Assert.assertEquals(carModelDetailOTO.isActive(), testActive);
		Assert.assertEquals(carModelDetailOTO.getYear(), testYear);
		Assert.assertEquals(carModelDetailOTO.getCarModelCode(), carModelTestParameter.getExpectedCarModelCodeForCreation());
	}

	/**
	 * Tests {@link BCiCarModelFacade#modifyCarModel(BCiChangedCarModelITO, boolean)}
	 */
	@Test
	public void testModifyCarModel() {

		final BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		final BCcDataId carModelId = carModelTestParameter.getCarModelId();
		if (carModelId == null) {
			return;
		}

		BCiMethodCallResult<BCiCarModelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.getCarModelDetail(carModelId),
				carModelTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailOTO = methodCallResult.getResult();
		BCcDataId carLineId = carModelDetailOTO.getCarLine().getId();

		Assert.assertNotNull(carModelDetailOTO);

		final String testDescription = "Modified description";
		final String testName = "Name modified";
		final Integer testYear = 2018;
		final boolean testActive = false;

		final BCigdChangedCarModelITO changedCarModelITO = BCsCarModelTestUtils.fillCarModelITO(
				new BCcgdChangedCarModelITO(),
				testName,
				carLineId,
				testDescription,
				testActive,
				testYear,
				carModelTestParameter.getCarModelAttributeTestParameterList(),
				carModelFacade);

		changedCarModelITO.setCarModelId(carModelDetailOTO.getCarModelId());
		changedCarModelITO.setChangeTimestamp(carModelDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCarModelResult = BCsAssert.assertMethodCall(() -> {
			carModelFacade.modifyCarModel(changedCarModelITO, false);
		}, carModelTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyCarModelResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelModifiedDetail = carModelFacade.getCarModelDetail(carModelId);
		Assert.assertNotNull(carModelModifiedDetail);
		Assert.assertEquals(carModelModifiedDetail.getYear(), testYear);
		Assert.assertEquals(carModelModifiedDetail.getCarModelName(), testName);
		Assert.assertEquals(carModelModifiedDetail.getDescription(), testDescription);
		Assert.assertEquals(carModelModifiedDetail.isActive(), testActive);
		Assert.assertEquals(carModelModifiedDetail.getDescription(), testDescription);
		Assert.assertEquals(carModelModifiedDetail.getCarModelCode(), carModelTestParameter.getExpectedCarModelCodeForModification());
	}

	/**
	 * Tests {@link BCiCarModelFacade#deleteCarModel(BCcDataId)}
	 */
	@Test
	public void testDeleteCarModel() {

		BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		testDeleteMethod(
				carModelTestParameter.getCarModelId(),
				(carModelId, changeTimestamp) -> carModelFacade.deleteCarModel(carModelId),
				carModelFacade::getCarModelDetail,
				carModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#validateCarModelSet(List)}
	 */
	@Test
	public void testValidateCarModelSet() {

		BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();
		List<BCcDataId> carModelList = carModelSetTestParameter.getCarModelIdList();
		if (carModelList == null) {
			return;
		}


		/* HPTASK Tomas 14. 6. 2018 23:47  Test values
			CarId 	| CAR_LINE |      ENGINE 			| UTILIZATION
			 1			|   2017   |       1.8 				|    1
			 2			|   2017   |    ~1.8, ~1.2	  |    2
			 3			|   2017   | ~1.4,~1.8,~1.2	  |    4
			 4			|   2017   |      EMPTY    		|    4
			 5			|   2017   |       1.4      	|    2

			 Here I try to test special cases I know about.
			 I am not sure if after engine, 4 should be put in the same group as 3 -> I suppose yes.
			 Result: set should not be validated collision 2-5, 3-4
		 */
		BCiCarModelSetValidationResultOTO carModelSetValidationResultOTO = carModelFacade.validateCarModelSet(carModelSetTestParameter.getCarModelIdList());
		Assert.assertEquals(carModelSetValidationResultOTO.isValid(), carModelSetTestParameter.getExpectedCarModelSetIsValid());
		List<BCcDataId> invalidCarModelIdList = carModelSetValidationResultOTO.getInvalidCarModelIdList();
		List<BCcDataId> expectedInvalidCarModelIdList = carModelSetTestParameter.getExpectedInvalidCarModelIdList();
		Assert.assertEquals(invalidCarModelIdList.size(), expectedInvalidCarModelIdList.size());
		BCsAssert.assertListsEqual(invalidCarModelIdList, expectedInvalidCarModelIdList);
	}

	/**
	 * Tests {@link BCiCarModelFacade#validateCarModelSet(List)}
	 */
	@Test
	public void testValidateCarModelSet2() {

		final BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		BCiValidateCarModelSetTestParameter validateCarModelSetTestParameter = carModelTestParameter.getValidateCarModelSetTestParameter();

		if (validateCarModelSetTestParameter == null) {
			return;
		}

		BCcDataId carLineId = validateCarModelSetTestParameter.getCarLineId();
		ArrayList<BCcDataId> carModelIdList = new ArrayList<>();
		int i = 0;
		for (List<BCiCarModelAttributeTestParameter> carModelAttributeTestParameterList : validateCarModelSetTestParameter.getCarModelAttributeTestParameterList()) {
			BCcDataId carModelId = createCarModel(
					carModelTestParameter.getMarketId(),
					carModelTestParameter.getMandantId(),
					carLineId,
					carModelAttributeTestParameterList,
					Integer.toString(i));
			if (carLineId == null) {
				return;
			}
			carModelIdList.add(carModelId);
			i++;
		}

		boolean carModelSetValidation = carModelFacade.validateCarModelSet(carModelIdList).isValid();

		Assert.assertEquals(carModelSetValidation, validateCarModelSetTestParameter.getExpectedCarModelSetValidation());
	}

	private BCcDataId createCarModel(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			List<BCiCarModelAttributeTestParameter> aCarModelAttributeList,
			String aCarModelName) {

		BCigdNewCarModelITO newCarModelITO = BCsCarModelTestUtils.fillCarModelITO(
				new BCcgdNewCarModelITO(),
				aCarModelName,
				aCarLineId,
				"DESCRIPTION",
				true,
				2019,
				aCarModelAttributeList,
				carModelFacade);

		newCarModelITO.setMarketId(aMarketId);
		newCarModelITO.setMandantId(aMandantId);

		BCiMethodCallResult<BCcDataId> callResult = BCsAssert.assertMethodCall(
				() -> carModelFacade.createCarModel(newCarModelITO),
				carModelFacadeTestParameter.getCarModelTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (callResult.isTestSkipped()) {
			return null;
		}

		return callResult.getResult();
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelVersionBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCarModelVersionBrowseView() {

		BCiCarModelVersionTestParameter carModelVersionTestParameter = carModelFacadeTestParameter.getCarModelVersionTestParameter();

		testBrowseViewMethod(
				aDataFilterITO -> carModelFacade.getCarModelVersionBrowseView(carModelVersionTestParameter.getCarModelId(), aDataFilterITO),
				BCsFilterUtils.createAnd(),
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_CODE,
				carModelVersionTestParameter.getExpectedCarModelVersionCount(),
				carModelVersionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelVersionBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCarModelVersionBrowseExportAsyncProcess() {

		BCiCarModelVersionTestParameter carModelVersionTestParameter = carModelFacadeTestParameter.getCarModelVersionTestParameter();

		testBrowseExportAsyncMethod(
				aDataFilterITO -> carModelFacade.getCarModelVersionBrowseExportAsyncProcess(carModelVersionTestParameter.getCarModelId(), aDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.class,
				carModelVersionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelVersionListDetail(BCcDataId)} (BCcDataId)}
	 */
	@Test
	public void testGetCarModelVersionListDetail() {
		BCiCarModelVersionTestParameter carModelVersionTestParameter = carModelFacadeTestParameter.getCarModelVersionTestParameter();
		testViewDetailMethod(
				carModelVersionTestParameter.getCarModelId(),
				carModelFacade::getCarModelVersionListDetail,
				carModelVersionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#modifyDefaultCarModelVersion(BCcDataId, BCcDataId)}}
	 */
	@Test
	public void testModifyDefaultCarModelVersion() {
		BCiCarModelVersionTestParameter carModelVersionTestParameter = carModelFacadeTestParameter.getCarModelVersionTestParameter();
		if (carModelVersionTestParameter.getCarModelId() == null || carModelVersionTestParameter.getCarModelVersionId() == null) {
			return;
		}
		BCsAssert.assertMethodCall(
				() -> carModelFacade.modifyDefaultCarModelVersion(
						carModelVersionTestParameter.getCarModelId(),
						carModelVersionTestParameter.getCarModelVersionId()),
				carModelVersionTestParameter.getExpectedExceptions().getExpectedModificationException());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableCarModelList(Integer, BCcDataId, BCcDataId, BCcDataId, String, List)}
	 */
	@Test
	public void testGetAvailableCarModelList() {

		BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();
		BCcDataId carModelSetId = carModelSetTestParameter.getCarModelSetId();

		if (carModelSetId == null) {
			return;
		}

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();
		BCcCarModelSetEO carModelSetEO = carModelDAO.getCarModelSet(carModelSetId, LockMode.NONE);

		List<BCiKeyValueOTO<BCcDataId, String>> carModelList = carModelFacade.getAvailableCarModelList(
				carModelSetEO.getYear(),
				carModelSetTestParameter.getMarketId(),
				carModelSetTestParameter.getMandantId(),
				carModelSetId,
				null,
				null);

		Assert.assertNotNull(carModelList);
		Assert.assertFalse(carModelList.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableYearList()}
	 */
	@Test
	public void testGetAvailableYearList() {

		List<Integer> availableYearList = carModelFacade.getAvailableYearList();

		Assert.assertNotNull(availableYearList);
		Assert.assertFalse(availableYearList.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableMarketListForNewCarModelSet()}
	 */
	@Test
	public void testGetAvailableMarketListForNewCarModelSet() {

		List<BCiKeyValueOTO<BCcDataId, String>> marketListForNewCarModelSet = carModelFacade.getAvailableMarketListForNewCarModelSet();

		Assert.assertNotNull(marketListForNewCarModelSet);
		Assert.assertFalse(marketListForNewCarModelSet.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableMandantListForNewCarModelSet(BCcDataId)}
	 */
	@Test
	public void testGetAvailableMandantListForNewCarModelSet() {

		BCiCarModelSetTestParameter carModelSetTestParameter = carModelFacadeTestParameter.getCarModelSetTestParameter();

		List<BCiMandantKeyValueOTO> mandantListForNewCarModelSet = carModelFacade.getAvailableMandantListForNewCarModelSet(
				carModelSetTestParameter.getMarketId());

		Assert.assertNotNull(mandantListForNewCarModelSet);
		Assert.assertFalse(mandantListForNewCarModelSet.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableFilterMarketNameListForCarModelSet()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameListForCarModelSet() {

		List<BCiKeyValueOTO<String, String>> marketNameListForCarModelSet = carModelFacade.getAvailableFilterMarketNameListForCarModelSet();

		Assert.assertNotNull(marketNameListForCarModelSet);
		Assert.assertFalse(marketNameListForCarModelSet.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableFilterMandantListForCarModelSet()}
	 */
	@Test
	public void testGetAvailableFilterMandantListForCarModelSet() {

		List<BCnMandant> mandantListForCarModelSet = carModelFacade.getAvailableFilterMandantListForCarModelSet();

		Assert.assertNotNull(mandantListForCarModelSet);
		Assert.assertFalse(mandantListForCarModelSet.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableMarketListForNewCarModel()}
	 */
	@Test
	public void testGetAvailableMarketListForNewCarModel() {

		List<BCiKeyValueOTO<BCcDataId, String>> marketListForNewCarModel = carModelFacade.getAvailableMarketListForNewCarModel();

		Assert.assertNotNull(marketListForNewCarModel);
		Assert.assertFalse(marketListForNewCarModel.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableMandantListForNewCarModel(BCcDataId)}
	 */
	@Test
	public void testGetAvailableMandantListForNewCarModel() {

		BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		List<BCiMandantKeyValueOTO> mandantListForNewCarModel = carModelFacade.getAvailableMandantListForNewCarModel(
				carModelTestParameter.getMarketId());

		Assert.assertNotNull(mandantListForNewCarModel);
		Assert.assertFalse(mandantListForNewCarModel.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableFilterMarketNameListForCarModel()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameListForCarModel() {

		List<BCiKeyValueOTO<String, String>> marketNameListForCarModel = carModelFacade.getAvailableFilterMarketNameListForCarModel();

		Assert.assertNotNull(marketNameListForCarModel);
		Assert.assertFalse(marketNameListForCarModel.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableFilterMandantListForCarModel()}
	 */
	@Test
	public void testGetAvailableFilterMandantListForCarModel() {

		List<BCnMandant> mandantListForCarModel = carModelFacade.getAvailableFilterMandantListForCarModel();

		Assert.assertNotNull(mandantListForCarModel);
		Assert.assertFalse(mandantListForCarModel.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableFilterMarketNameListForCapReference()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameListForCapReference() {

		List<BCiKeyValueOTO<String, String>> marketNameListForCapReference = carModelFacade.getAvailableFilterMarketNameListForCapReference();

		Assert.assertNotNull(marketNameListForCapReference);
		Assert.assertFalse(marketNameListForCapReference.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableFilterMandantListForCapReference()}
	 */
	@Test
	public void testGetAvailableFilterMandantListForCapReference() {

		List<BCnMandant> mandantListForCapReference = carModelFacade.getAvailableFilterMandantListForCapReference();

		Assert.assertNotNull(mandantListForCapReference);
		Assert.assertFalse(mandantListForCapReference.isEmpty());

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAvailableCarModelAttributeValueList(BCnCarModelAttributeType, BCcDataId, BCcDataId, BCnDataOriginType, BCcDataId, BCcDataId, String)} )}
	 */
	@Test
	public void testGetAvailableCarModelAttributeValueList() {

		BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();
		BCcDataId carLineId = carModelTestParameter.getCarLineId();

		if (carLineId == null) {
			return;
		}

		Stream.of(BCnCarModelAttributeType.values()).filter(e -> !BCnCarModelAttributeType.MODEL_YEAR.equals(e)
				&& !BCnCarModelAttributeType.CAR_LINE.equals(e)).forEach(e -> {

			List<BCiKeyValueOTO<String, String>> availableCarModelAttributeValueList = carModelFacade.getAvailableCarModelAttributeValueList(
					e, carModelTestParameter.getMarketId(),
					carModelTestParameter.getMandantId(),
					BCnDataOriginType.APPLICATION,
					carModelTestParameter.getCarLineId(),
					null,
					null);

			Assert.assertNotNull(availableCarModelAttributeValueList);
			//	Assert.assertEquals(availableCarModelAttributeValueList.isEmpty(), BCnCarModelAttributeType.GEAR_BOX.equals(e));

		});

	}

	/**
	 * Tests {@link BCiCarModelFacade#getAffectedCarModelVersionCodesReportAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetAffectedCarModelVersionCodesReportAsyncProcess() {

		BCiCarModelTestParameter carModelTestParameter = carModelFacadeTestParameter.getCarModelTestParameter();

		if (carModelTestParameter.getCarModelId() == null || !carModelTestParameter.isAffectedCarModelVersionCodesReportTestEnabled()) {
			return;
		}

		assertDataGenerationAsyncMethodCall(
				() -> carModelFacade.getAffectedCarModelVersionCodesReportAsyncProcess(carModelTestParameter.getCarModelId()),
				carModelTestParameter.getExpectedExceptions().getExpectedAffectedCarModelVersionCodesReportGenerationException());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelHistoryBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCarModelHistoryBrowseView() {

		BCiCarModelHistoryTestParameter carModelHistoryTestParameter = carModelFacadeTestParameter.getCarModelHistoryTestParameter();

		testBrowseViewMethod(
				(filter) -> carModelFacade.getCarModelHistoryBrowseView(carModelHistoryTestParameter.getCarModelId(), filter),
				null,
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.CAR_MODEL_NAME,
				carModelHistoryTestParameter.getExpectedCarModelHistoryCount(),
				carModelHistoryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCarModelHistoryBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCarModelHistoryBrowseExportAsyncProcess() {

		BCiCarModelHistoryTestParameter carModelHistoryTestParameter = carModelFacadeTestParameter.getCarModelHistoryTestParameter();

		testBrowseExportAsyncMethod(
				(filter) -> carModelFacade.getCarModelHistoryBrowseExportAsyncProcess(carModelHistoryTestParameter.getCarModelId(), filter),
				null,
				BCcgTOMetadata.ADMIN_CAR_MODEL_HISTORY_ITEM_OTO.class,
				carModelHistoryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCapReferenceBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetCapReferenceBrowseView() {

		BCiCapReferenceTestParameter capReferenceTestParameter = carModelFacadeTestParameter.getCapReferenceTestParameter();

		testBrowseViewMethod(
				carModelFacade::getCapReferenceBrowseView,
				null,
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAP_CODE,
				capReferenceTestParameter.getExpectedCapReferenceCount(),
				capReferenceTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCapReferenceBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCapReferenceBrowseExportAsyncProcess() {

		BCiCapReferenceTestParameter capReferenceTestParameter = carModelFacadeTestParameter.getCapReferenceTestParameter();

		testBrowseExportAsyncMethod(
				carModelFacade::getCapReferenceBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.class,
				capReferenceTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCarModelFacade#getCapReferenceDetail(BCcDataId)}
	 */
	@Test
	public void testGetCapReferenceDetail() {
		BCiCapReferenceTestParameter capReferenceTestParameter = carModelFacadeTestParameter.getCapReferenceTestParameter();

		testViewDetailMethod(
				capReferenceTestParameter.getExternalCarModelVersionId(),
				carModelFacade::getCapReferenceDetail,
				capReferenceTestParameter.getExpectedExceptions());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return carModelFacadeTestParameter;
	}

}
