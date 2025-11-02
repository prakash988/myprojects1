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
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.customerorigin.BCiCustomerOriginTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.customerorigin.BCsCustomerOriginFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCcgdChangedCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCcgdNewCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiChangedCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiNewCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCigdChangedCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCigdNewCustomerOriginITO;

/**
 * <p>
 * Title: {@link BCtcCustomerOriginFacadeTest}
 * </p>
 * <p>
 * Description: Customer Origin Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30/04/2021 21:23
 */
public class BCtcCustomerOriginFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerOriginFacade customerOriginFacade;

	private final BCiCustomerOriginTestParameter customerOriginTestParameter;

	/**
	 * Constructs {@link BCtcCustomerOriginFacadeTest}.
	 *
	 * @param aCustomerOriginFacadeTestParameter customer origin test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCustomerOriginFacadeTestParameterProvider.class)
	public BCtcCustomerOriginFacadeTest(BCiCustomerOriginTestParameter aCustomerOriginFacadeTestParameter) {
		customerOriginTestParameter = aCustomerOriginFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return customerOriginTestParameter;
	}

	/**
	 * Tests {@link BCiCustomerOriginFacade#getCustomerOriginBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetCustomerOriginBrowseView() {
		testBrowseViewMethod(
				customerOriginFacade::getCustomerOriginBrowseView,
				null,
				BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.CUSTOMER_ORIGIN_NAME,
				customerOriginTestParameter.getExpectedCustomerOriginCount(),
				customerOriginTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerOriginFacade#getCustomerOriginBrowseExportAsyncProcess(BCiExportDataFilterITO)}.
	 */
	@Test
	public void testGetCustomerOriginBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(customerOriginFacade::getCustomerOriginBrowseExportAsyncProcess, null,
				BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.class, customerOriginTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiCustomerOriginFacade#getCustomerOriginDetail(BCcDataId)}.
	 */
	@Test
	public void testGetCustomerOriginDetail() {
		testViewDetailMethod(
				customerOriginTestParameter.getCustomerOriginId(),
				customerOriginFacade::getCustomerOriginDetail,
				customerOriginTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerOriginFacade#getCustomerOriginDetailForNew()}.
	 */
	@Test
	public void testGetCustomerOriginDetailForNew() {
		BCiMethodCallResult<BCiCustomerOriginDetailOTO> result = BCsAssert.assertMethodCall(
				() -> customerOriginFacade.getCustomerOriginDetailForNew(),
				customerOriginTestParameter.getExpectedExceptions().getExpectedDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiCustomerOriginDetailOTO customerOriginDetailOTO = result.getResult();
		Assert.assertNotNull(customerOriginDetailOTO);
	}

	/**
	 * Tests {@link BCiCustomerOriginFacade#createCustomerOrigin(BCiNewCustomerOriginITO)}.
	 */
	@Test
	public void testCreateCustomerOrigin() {
		final BCigdNewCustomerOriginITO newCustomerOriginITO = new BCcgdNewCustomerOriginITO();
		newCustomerOriginITO.setCustomerOriginName(customerOriginTestParameter.getNewCustomerOriginName());
		newCustomerOriginITO.setCustomerOriginCode(customerOriginTestParameter.getNewCustomerOriginCode());
		newCustomerOriginITO.setMarketId(customerOriginTestParameter.getNewMarketId());
		newCustomerOriginITO.setExternalCustomerOriginCode(customerOriginTestParameter.getNewCustomerOriginExternalCode());
		newCustomerOriginITO.setActive(customerOriginTestParameter.getNewActive());
		newCustomerOriginITO.setCustomerCareType(customerOriginTestParameter.getNewCustomerCareType());

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> customerOriginFacade.createCustomerOrigin(newCustomerOriginITO),
				customerOriginTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId customerOriginId = result.getResult();
		BCiCustomerOriginDetailOTO customerOriginDetailOTO = customerOriginFacade.getCustomerOriginDetail(customerOriginId);

		Assert.assertNotNull(customerOriginDetailOTO);
		Assert.assertEquals(customerOriginDetailOTO.getCustomerOriginName(), customerOriginTestParameter.getNewCustomerOriginName());
		Assert.assertEquals(customerOriginDetailOTO.getCustomerOriginCode(), customerOriginTestParameter.getNewCustomerOriginCode());
		Assert.assertEquals(customerOriginDetailOTO.getMarket().getId(), customerOriginTestParameter.getNewMarketId());
		Assert.assertEquals(
				customerOriginDetailOTO.getExternalCustomerOriginCode(), customerOriginTestParameter.getNewCustomerOriginExternalCode());
		Assert.assertEquals(customerOriginDetailOTO.isActive(), customerOriginTestParameter.getNewActive());
	}

	/**
	 * Tests {@link BCiCustomerOriginFacade#modifyCustomerOrigin(BCiChangedCustomerOriginITO)}.
	 */
	@Test
	public void testModifyCustomerOrigin() {
		BCcDataId customerOriginId = customerOriginTestParameter.getCustomerOriginId();

		if (customerOriginId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerOriginDetailOTO> getCustomerOriginDetailResult = BCsAssert.assertMethodCall(
				() -> customerOriginFacade.getCustomerOriginDetail(customerOriginId),
				customerOriginTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getCustomerOriginDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerOriginDetailOTO customerOriginDetailOTO = getCustomerOriginDetailResult.getResult();

		BCigdChangedCustomerOriginITO changedCustomerOriginITO = new BCcgdChangedCustomerOriginITO();
		changedCustomerOriginITO.setCustomerOriginId(customerOriginDetailOTO.getCustomerOriginId());
		changedCustomerOriginITO.setCustomerOriginName(customerOriginTestParameter.getCustomerOriginName());
		changedCustomerOriginITO.setCustomerOriginCode(customerOriginTestParameter.getCustomerOriginCode());
		changedCustomerOriginITO.setExternalCustomerOriginCode(customerOriginTestParameter.getCustomerOriginExternalCode());
		changedCustomerOriginITO.setActive(customerOriginTestParameter.getActive());
		changedCustomerOriginITO.setCustomerCareType(customerOriginTestParameter.getCustomerCareType());
		changedCustomerOriginITO.setChangeTimestamp(customerOriginDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerOriginResult = BCsAssert.assertMethodCall(
				() -> customerOriginFacade.modifyCustomerOrigin(changedCustomerOriginITO),
				customerOriginTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyCustomerOriginResult.isTestSkipped()) {
			return;
		}

		BCiCustomerOriginDetailOTO modifiedCustomerOriginDetail = customerOriginFacade.getCustomerOriginDetail(customerOriginId);
		Assert.assertNotNull(modifiedCustomerOriginDetail);
		Assert.assertEquals(modifiedCustomerOriginDetail.getCustomerOriginName(), customerOriginTestParameter.getCustomerOriginName());
		Assert.assertEquals(modifiedCustomerOriginDetail.getCustomerOriginCode(), customerOriginTestParameter.getCustomerOriginCode());
		Assert.assertEquals(
				modifiedCustomerOriginDetail.getExternalCustomerOriginCode(), customerOriginTestParameter.getCustomerOriginExternalCode());
		Assert.assertEquals(modifiedCustomerOriginDetail.isActive(), customerOriginTestParameter.getActive());
		Assert.assertEquals(modifiedCustomerOriginDetail.getCustomerCareType(), customerOriginTestParameter.getCustomerCareType());
	}

	/**
	 * Tests {@link BCiCustomerOriginFacade#deleteCustomerOrigin(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteCustomerOrigin() {
		testDeleteMethod(
				customerOriginTestParameter.getCustomerOriginId(),
				customerOriginFacade::deleteCustomerOrigin,
				customerOriginFacade::getCustomerOriginDetail,
				customerOriginTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerOriginFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = customerOriginFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiCustomerOriginFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = customerOriginFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}
}