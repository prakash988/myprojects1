package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.List;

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
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdChangedDealerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdChangedDealerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdChangedDealerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdChangedDealerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaAssigmentOTO;

/**
 * <p>
 * Title: {@link BCtcDealerFacadeTest}
 * </p>
 * <p>
 * Description: Dealer facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 27. 11. 2013 11:03:33
 */
public class BCtcDealerFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiDealerFacade dealerFacade;

	private final BCiDealerFacadeTestParameter dealerFacadeTestParameter;

	/**
	 * Constructs {@link BCtcDealerFacadeTest}
	 *
	 * @param aDealerFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsDealerFacadeTestParametersProvider.class)
	public BCtcDealerFacadeTest(BCiDealerFacadeTestParameter aDealerFacadeTestParameter) {
		super();
		dealerFacadeTestParameter = aDealerFacadeTestParameter;
	}

	// -------------------DEALER TESTING-------------------

	/**
	 * Tests {@link BCiDealerFacade#findDealers(String)}
	 */
	@Test
	public void testFindDealers() {
		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = dealerFacade.findDealers(dealerFacadeTestParameter.getDealerTestParameter().getDealerSearchPattern());
		Assert.assertNotNull(dealerList);

		Assert.assertEquals(dealerList.size(), dealerFacadeTestParameter.getDealerTestParameter().getExpectedDealerCount().intValue());
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerBrowseItem(BCcDataId)}
	 */
	@Test
	public void testGetDealerBrowseItem() {

		BCiDealerTestParameter dealerTestParameter = dealerFacadeTestParameter.getDealerTestParameter();
		final BCcDataId dealerId = dealerTestParameter.getDealerId();

		BCiMethodCallResult<BCiDealerItemOTO> getDealerBrowseItemResult = BCsAssert.assertMethodCall(() -> {

			BCiDealerItemOTO dealerItemOTO = dealerFacade.getDealerBrowseItem(dealerId);

			return dealerItemOTO;
		}, dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedBrowseViewException());

		if (getDealerBrowseItemResult.isTestSkipped()) {
			return;
		}

		BCiDealerItemOTO dealerItemOTO = getDealerBrowseItemResult.getResult();
		Assert.assertNotNull(dealerItemOTO);
	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#getDealerBrowseView(com.bcpraha.common.common.filter.BCiDataFilterITO)}
	 */
	@Test
	public void testGetDealerBrowseView() {

		BCiDealerTestParameter dealerTestParameter = dealerFacadeTestParameter.getDealerTestParameter();

		final BCcFilterBinaryCondition<String> criteria;
		if (dealerTestParameter.getDealerSearchPattern() == null) {
			criteria = null;
		}
		else {
			criteria = BCsFilterUtils.createCondition(
					BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER,
					BCnComparisonOperator.STARTS_WITH,
					dealerTestParameter.getDealerSearchPattern());
		}

		testBrowseViewMethod(
				dealerFacade::getDealerBrowseView,
				criteria,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER,
				dealerTestParameter.getExpectedDealerCount(),
				dealerTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#getDealerBrowseExportAsyncProcess(com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetDealerBrowseExportAsyncProcess() {

		BCiDealerTestParameter dealerTestParameter = dealerFacadeTestParameter.getDealerTestParameter();

		final BCcFilterBinaryCondition<String> criteria;
		if (dealerTestParameter.getDealerSearchPattern() == null) {
			criteria = null;
		}
		else {
			criteria = BCsFilterUtils.createCondition(
					BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER,
					BCnComparisonOperator.STARTS_WITH,
					dealerTestParameter.getDealerSearchPattern());
		}

		testBrowseExportAsyncMethod(
				dealerFacade::getDealerBrowseExportAsyncProcess,
				criteria,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.class,
				dealerTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerInfo(BCcDataId)}
	 */
	@Test
	public void testGetDealerInfo() {

		BCiDealerTestParameter dealerTestParameter = dealerFacadeTestParameter.getDealerTestParameter();

		BCiMethodCallResult<BCiDealerInfoOTO> methodCallResult = BCsAssert.assertMethodCall(() -> {
			BCiDealerInfoOTO dealerInfoOTO = dealerFacade.getDealerInfo(dealerTestParameter.getDealerId());
			return dealerInfoOTO;
		}, dealerTestParameter.getExpectedExceptions().getExpectedDealerInfoViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiDealerInfoOTO dealerInfoOTO = methodCallResult.getResult();

		Assert.assertNotNull(dealerInfoOTO);
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerDetail(BCcDataId)}
	 */
	@Test
	public void testGetDealerDetail() {

		BCiDealerTestParameter dealerTestParameter = dealerFacadeTestParameter.getDealerTestParameter();

		testViewDetailMethod(dealerTestParameter.getDealerId(), dealerFacade::getDealerDetail, dealerTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerCareData(BCcDataId)}
	 */
	@Test
	public void testGetDealerCareData() {

		BCiDealerTestParameter dealerTestParameter = dealerFacadeTestParameter.getDealerTestParameter();

		testViewDetailMethod(dealerTestParameter.getDealerId(), dealerFacade::getDealerCareData, dealerTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#modifyDealerCareData(com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerCareDataITO)}
	 */
	@Test
	public void testModifyDealerCareData() {

		BCiMethodCallResult<BCiDealerCareDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiDealerCareDataOTO dealerCareDataOTO = dealerFacade.getDealerCareData(dealerFacadeTestParameter.getDealerTestParameter().getDealerId());
					return dealerCareDataOTO;
				},
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiDealerCareDataOTO dealerCareDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(dealerCareDataOTO);

		final BCigdChangedDealerCareDataITO changedDealerCareDataITO = new BCcgdChangedDealerCareDataITO();
		changedDealerCareDataITO.setDealerId(dealerCareDataOTO.getDealerId());
		changedDealerCareDataITO.setPreferredSalesAreaId(dealerCareDataOTO.getPreferredSalesArea() == null ? null
				: dealerCareDataOTO.getPreferredSalesArea().getId());
		changedDealerCareDataITO.setIsScoringToolSupported(dealerCareDataOTO.getIsScoringToolSupported());
		changedDealerCareDataITO.setChangeTimestamp(dealerCareDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyDealerCareDataResult = BCsAssert.assertMethodCall(
				() -> dealerFacade.modifyDealerCareData(changedDealerCareDataITO),
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedModificationException());
		if (modifyDealerCareDataResult.isTestSkipped()) {
			return;
		}

		BCiDealerCareDataOTO modifiedDealerCareDataOTO = dealerFacade.getDealerCareData(dealerFacadeTestParameter.getDealerTestParameter().getDealerId());
		Assert.assertNotNull(modifiedDealerCareDataOTO);
	}

	/**
	 * Tests {@link BCiDealerFacade#updateDealers()}
	 */
	@Test
	public void testUpdateDealers() {
		BCsAssert.assertMethodCall(
				() -> dealerFacade.updateDealers(),
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedDealersUpdatingException());
	}

	// -------------------DEALER PERSON TESTING-------------------

	/**
	 * Tests {@link BCiDealerFacade#findDealerPersons(BCcDataId, String, Boolean)}
	 */
	@Test
	public void testFindDealerPersons() {

		BCiDealerPersonTestParameter dealerPersonTestParameter = dealerFacadeTestParameter.getDealerPersonTestParameter();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerPersonList = dealerFacade.findDealerPersons(
				dealerPersonTestParameter.getDealerId(),
				null,
				null);

		Assert.assertNotNull(dealerPersonList);
		Assert.assertEquals(
				dealerPersonList.size(),
				dealerPersonTestParameter.getExpectedDealerPersonCount().intValue());
	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#getDealerPersonBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetDealerPersonBrowseView() {

		BCiDealerPersonTestParameter dealerPersonTestParameter = dealerFacadeTestParameter.getDealerPersonTestParameter();

		testBrowseViewMethod(
				aFilter -> dealerFacade.getDealerPersonBrowseView(dealerPersonTestParameter.getDealerId(), aFilter),
				null,
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.LAST_NAME,
				dealerPersonTestParameter.getExpectedDealerPersonCount(),
				dealerPersonTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerPersonBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetDealerPersonBrowseExportAsyncProcess() {

		BCiDealerPersonTestParameter dealerPersonTestParameter = dealerFacadeTestParameter.getDealerPersonTestParameter();

		testBrowseExportAsyncMethod(
				aFilter -> dealerFacade.getDealerPersonBrowseExportAsyncProcess(dealerPersonTestParameter.getDealerId(), aFilter),
				null,
				BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.class,
				dealerPersonTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerPersonDetail(BCcDataId)}
	 */
	@Test
	public void testGetDealerPersonDetail() {

		BCiDealerPersonTestParameter dealerPersonTestParameter = dealerFacadeTestParameter.getDealerPersonTestParameter();

		testViewDetailMethod(
				dealerPersonTestParameter.getDealerPersonId(),
				dealerFacade::getDealerPersonDetail,
				dealerPersonTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiDealerFacade#modifyDealerPerson(BCiChangedDealerPersonITO)}
	 */
	@Test
	public void testModifyDealerPerson() {

		BCiDealerPersonTestParameter dealerPersonTestParameter = dealerFacadeTestParameter.getDealerPersonTestParameter();
		if (dealerPersonTestParameter.getExpectedExceptions().getExpectedViewDetailException() != null) {
			return;
		}

		BCiDealerPersonDetailOTO dealerPersonDetail = dealerFacade.getDealerPersonDetail(dealerPersonTestParameter.getDealerPersonId());
		Assert.assertNotNull(dealerPersonDetail);

		Assert.assertNotNull(dealerPersonDetail);

		final String testEmail = "test@test.com";
		final String testPhone = "123 456 789";
		final String testMobile = "987 654 321";

		BCiKeyValueOTO<BCcDataId, String> salutation = dealerPersonDetail.getSalutation();
		BCiKeyValueOTO<BCcDataId, String> job = dealerPersonDetail.getJob();

		final BCigdChangedDealerPersonITO changedDealerPersonITO = new BCcgdChangedDealerPersonITO();
		changedDealerPersonITO.setDealerPersonId(dealerPersonDetail.getDealerPersonId());
		changedDealerPersonITO.setSalutationId(salutation == null ? null : salutation.getId());
		changedDealerPersonITO.setEmail(testEmail);
		changedDealerPersonITO.setPhone(testPhone);
		changedDealerPersonITO.setMobile(testMobile);
		changedDealerPersonITO.setJobId(job == null ? null : job.getId());
		changedDealerPersonITO.setChangeTimestamp(dealerPersonDetail.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyDealerPersonResult = BCsAssert.assertMethodCall(
				() -> dealerFacade.modifyDealerPerson(changedDealerPersonITO),
				dealerPersonTestParameter.getExpectedExceptions().getExpectedModificationException());
		if (modifyDealerPersonResult.isTestSkipped()) {
			return;
		}

		BCiDealerPersonDetailOTO dealerPersonModifiedDetail = dealerFacade.getDealerPersonDetail(dealerPersonTestParameter.getDealerPersonId());
		Assert.assertNotNull(dealerPersonModifiedDetail);
		Assert.assertEquals(dealerPersonModifiedDetail.getEmail(), testEmail);
		Assert.assertEquals(dealerPersonModifiedDetail.getPhone(), testPhone);
		Assert.assertEquals(dealerPersonModifiedDetail.getMobile(), testMobile);

	}

	/**
	 * Tests {@link BCiDealerFacade#getAvailableSalesAreaAssigmentList(BCcDataId, String)}}
	 */
	@Test
	public void testGetAvailableSalesAreaAssigmentList() {

		BCiMethodCallResult<List<BCiSalesAreaAssigmentOTO>> dataResult = BCsAssert.assertMethodCall(
				() -> dealerFacade.getAvailableSalesAreaAssigmentList(dealerFacadeTestParameter.getDealerTestParameter().getDealerId(), null),
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedModificationException());

		if (dataResult.isTestSkipped()) {
			return;
		}

		List<BCiSalesAreaAssigmentOTO> salesAreaAssigmentList = dataResult.getResult();

		Assert.assertNotNull(salesAreaAssigmentList);
		Assert.assertFalse(salesAreaAssigmentList.isEmpty());
	}

	/**
	 * Tests {@link BCiDealerFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = dealerFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiDealerFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {
		List<BCnMandant> availableFilterMandantList = dealerFacade.getAvailableFilterMandantList();
		Assert.assertNotNull(availableFilterMandantList);
		Assert.assertFalse(availableFilterMandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiDealerFacade#getAvailableFilterSalesAreaNameList()}
	 */
	@Test
	public void testGetAvailableFilterSalesAreaNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterSalesAreaNameList = dealerFacade.getAvailableFilterSalesAreaNameList();
		Assert.assertNotNull(availableFilterSalesAreaNameList);
		Assert.assertFalse(availableFilterSalesAreaNameList.isEmpty());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return dealerFacadeTestParameter;
	}

}
