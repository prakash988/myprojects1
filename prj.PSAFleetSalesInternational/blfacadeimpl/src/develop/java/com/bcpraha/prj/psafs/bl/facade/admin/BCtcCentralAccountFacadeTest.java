package com.bcpraha.prj.psafs.bl.facade.admin;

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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.centralaccount.BCiCentralAccountTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.centralaccount.BCsCentralAccountTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCcgdChangedCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCcgdNewCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiChangedCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiNewCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCigdChangedCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCigdNewCentralAccountITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcCentralAccountFacadeTest}
 * </p>
 * <p>
 * Description: Central account facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 12:57
 */
public class BCtcCentralAccountFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCentralAccountFacade centralAccountFacade;

	private final BCiCentralAccountTestParameter centralAccountTestParameter;

	/**
	 * @param aCentralAccountTestParameter central account test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCentralAccountTestParameterProvider.class)
	public BCtcCentralAccountFacadeTest(BCiCentralAccountTestParameter aCentralAccountTestParameter) {
		centralAccountTestParameter = aCentralAccountTestParameter;
	}

	@Override
	protected BCiCentralAccountTestParameter getTestParameter() {
		return centralAccountTestParameter;
	}

	/**
	 * Tests {@link BCiCentralAccountFacade#getCentralAccountBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetCentralAccountBrowseView(){

		testBrowseViewMethod(
				centralAccountFacade::getCentralAccountBrowseView,
				null,
				BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.MARKET_NAME,
				getTestParameter().getExpectedCentralAccountBrowseViewItemCount(),
				getTestParameter().getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCentralAccountFacade#getCentralAccountExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCentralAccountBrowseExport() {

		testBrowseExportAsyncMethod(
				centralAccountFacade::getCentralAccountExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.class,
				getTestParameter().getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCentralAccountFacade#getCentralAccountDetail(BCcDataId)}
	 */
	@Test
	public void testGetCentralAccountDetail() {

		testViewDetailMethod(
				centralAccountTestParameter.getCentralAccountId(),
				centralAccountFacade::getCentralAccountDetail,
				centralAccountTestParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiCentralAccountFacade#getCentralAccountDetailForNew()}
	 */
	@Test
	public void testGetCentralAccountDetailForNew() {

		BCiMethodCallResult<BCiCentralAccountDetailOTO> result = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.getCentralAccountDetailForNew(),
				centralAccountTestParameter.getExpectedExceptions().getExpectedCentralAccountDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(result.getResult());
	}

	/**
	 * Tests {@link BCiCentralAccountFacade#createCentralAccount(BCiNewCentralAccountITO)}
	 */
	@Test
	public void testCreateCentralAccount() {

		final BCigdNewCentralAccountITO newCentralAccountITO = new BCcgdNewCentralAccountITO();
		newCentralAccountITO.setMarketId(centralAccountTestParameter.getMarketId());
		newCentralAccountITO.setMandantId(centralAccountTestParameter.getMandantId());
		newCentralAccountITO.setRrdiNumber(centralAccountTestParameter.getRrdiNumber());
		newCentralAccountITO.setProtocolSalesTypeList(centralAccountTestParameter.getProtocolSalesTypeList());

		BCiMethodCallResult<BCcDataId> createCentralAccountResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.createCentralAccount(newCentralAccountITO),
				centralAccountTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createCentralAccountResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(createCentralAccountResult.getResult());

		BCiMethodCallResult<BCiCentralAccountDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.getCentralAccountDetail(createCentralAccountResult.getResult()),
				centralAccountTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(detailResult.getResult());

		BCiCentralAccountDetailOTO centralAccountDetailOTO = detailResult.getResult();

		Assert.assertNotNull(centralAccountDetailOTO);
		Assert.assertEquals(centralAccountDetailOTO.getMarket().getId(), newCentralAccountITO.getMarketId());
		Assert.assertEquals(centralAccountDetailOTO.getMandant().getId(), newCentralAccountITO.getMandantId());
		Assert.assertEquals(centralAccountDetailOTO.getRrdiNumber(), newCentralAccountITO.getRrdiNumber());
		Assert.assertEqualsNoOrder(centralAccountDetailOTO.getProtocolSalesTypeList(), newCentralAccountITO.getProtocolSalesTypeList());
	}

	/**
	 * Tests {@link BCiCentralAccountFacade#findRrdiNumbers(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testFindRrdiNumbers() {

		BCcDataId marketId = centralAccountTestParameter.getMarketId();
		BCcDataId mandantId = centralAccountTestParameter.getMandantId();
		String searchPattern = centralAccountTestParameter.getSearchPattern();

		BCiMethodCallResult<List<BCiCentralAccountRrdiNumberKeyValueOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.findRrdiNumbers(marketId, mandantId, searchPattern),
				centralAccountTestParameter.getExpectedExceptions().getExpectedCentralAccountFindRrdiNumbersException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(methodCallResult.getResult());

		final List<BCiCentralAccountRrdiNumberKeyValueOTO> rrdiNumberList = methodCallResult.getResult();

		Assert.assertNotNull(rrdiNumberList);
		Assert.assertEquals(rrdiNumberList.size(), centralAccountTestParameter.getExpectedRrdiNumberCount());
	}


	/**
	 * Tests {@link BCiCentralAccountFacade#modifyCentralAccount(BCiChangedCentralAccountITO)}
	 */
	@Test
	public void testModifyCentralAccount() {

		BCiMethodCallResult<BCiCentralAccountDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.getCentralAccountDetail(centralAccountTestParameter.getCentralAccountId()),
				centralAccountTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(detailResult.getResult());
		BCiCentralAccountDetailOTO detail = detailResult.getResult();
		
		final BCigdChangedCentralAccountITO changedCentralAccountITO = new BCcgdChangedCentralAccountITO();
		changedCentralAccountITO.setCentralAccountId(centralAccountTestParameter.getCentralAccountId());
		changedCentralAccountITO.setChangeTimestamp(detail.getChangeTimestamp());
		changedCentralAccountITO.setProtocolSalesTypeList(centralAccountTestParameter.getProtocolSalesTypeList());

		BCiMethodCallResult<Void> modificationResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.modifyCentralAccount(changedCentralAccountITO),
				centralAccountTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modificationResult.isTestSkipped()) {
			return;
		}

		detailResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.getCentralAccountDetail(centralAccountTestParameter.getCentralAccountId()),
				centralAccountTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(detailResult.getResult());
		detail = detailResult.getResult();

		Assert.assertEqualsNoOrder(detail.getProtocolSalesTypeList(), changedCentralAccountITO.getProtocolSalesTypeList());
	}

	/**
	 * Tests {@link BCiCentralAccountFacade#deleteCentralAccount(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteCentralAccount() {

		testDeleteMethod(
				centralAccountTestParameter.getCentralAccountId(),
				centralAccountFacade::deleteCentralAccount,
				centralAccountFacade::getCentralAccountDetail,
				centralAccountTestParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiCentralAccountFacade#getAvailableMarketList()}
	 */
	@Test
	public void testGetAvailableMarketList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.getAvailableMarketList(),
				centralAccountTestParameter.getExpectedExceptions().getExpectedCentralAccountGetAvailableMarketListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(methodCallResult.getResult());

		Assert.assertEquals(methodCallResult.getResult().size(), centralAccountTestParameter.getExpectedAvailableMarketCount());
	}

	/**
	 * Tests {@link BCiCentralAccountFacade#getAvailableMandantList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableMandantList() {

		BCiMethodCallResult<List<BCiMandantKeyValueOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.getAvailableMandantList(centralAccountTestParameter.getMarketId()),
				centralAccountTestParameter.getExpectedExceptions().getExpectedCentralAccountGetAvailableMandantListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(methodCallResult.getResult());

		Assert.assertEquals(methodCallResult.getResult().size(), centralAccountTestParameter.getExpectedAvailableMandantCount());
	}

	/**
	 * Tests {@link BCiCentralAccountFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<String, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.getAvailableFilterMarketNameList(),
				centralAccountTestParameter.getExpectedExceptions().getExpectedCentralAccountGetAvailableFilterMarketNameListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(methodCallResult.getResult());

		Assert.assertEquals(methodCallResult.getResult().size(), centralAccountTestParameter.getExpectedAvailableFilterMarketNameCount());
	}

	/**
	 * Tests {@link BCiCentralAccountFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {

		BCiMethodCallResult<List<BCnMandant>> methodCallResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.getAvailableFilterMandantList(),
				centralAccountTestParameter.getExpectedExceptions().getExpectedCentralAccountGetAvailableFilterMandantListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(methodCallResult.getResult());

		Assert.assertEquals(methodCallResult.getResult().size(), centralAccountTestParameter.getExpectedAvailableFilterMandantCount());

	}

	/**
	 * Tests {@link BCiCentralAccountFacade#getAvailableFilterProtocolSaleTypeList()}
	 */
	@Test
	public void testGetAvailableFilterProtocolSaleTypeList(){

		BCiMethodCallResult<List<BCnProtocolSalesType>> methodCallResult = BCsAssert.assertMethodCall(
				() -> centralAccountFacade.getAvailableFilterProtocolSaleTypeList(),
				centralAccountTestParameter.getExpectedExceptions().getExpectedCentralAccountGetAvailableFilterProtocolSalesTypeListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(methodCallResult.getResult());

		Assert.assertEquals(methodCallResult.getResult().size(), centralAccountTestParameter.getExpectedAvailableFilterProtocolSalesTypeCount());

	}

}
