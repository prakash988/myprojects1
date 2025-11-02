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
import com.bcpraha.prj.psafs.bl.facade.admin.customerbranch.BCiCustomerBranchTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.customerbranch.BCsCustomerBranchFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCcgdChangedCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCcgdNewCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiChangedCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiNewCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCigdChangedCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCigdNewCustomerBranchITO;

/**
 * <p>
 * Title: {@link BCtcCustomerBranchFacadeTest}
 * </p>
 * <p>
 * Description: Customer branch facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 15/04/2021 21:56
 */
public class BCtcCustomerBranchFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerBranchFacade customerBranchFacade;

	private final BCiCustomerBranchTestParameter customerBranchTestParameter;

	/**
	 * Constructs {@link BCtcCustomerBranchFacadeTest}.
	 *
	 * @param aCustomerBranchFacadeTestParameter customer branch test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCustomerBranchFacadeTestParameterProvider.class)
	public BCtcCustomerBranchFacadeTest(BCiCustomerBranchTestParameter aCustomerBranchFacadeTestParameter) {
		customerBranchTestParameter = aCustomerBranchFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return customerBranchTestParameter;
	}

	/**
	 * Tests {@link BCiCustomerBranchFacade#getCustomerBranchBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetCustomerBranchBrowseView() {
		testBrowseViewMethod(
				customerBranchFacade::getCustomerBranchBrowseView,
				null,
				BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.CUSTOMER_BRANCH_NAME,
				customerBranchTestParameter.getExpectedCustomerBranchCount(),
				customerBranchTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerBranchFacade#getCustomerBranchBrowseExportAsyncProcess(BCiExportDataFilterITO)}.
	 */
	@Test
	public void testGetCustomerBranchBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(customerBranchFacade::getCustomerBranchBrowseExportAsyncProcess, null,
				BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.class, customerBranchTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiCustomerBranchFacade#getCustomerBranchDetail(BCcDataId)}.
	 */
	@Test
	public void testGetCustomerBranchDetail() {
		testViewDetailMethod(
				customerBranchTestParameter.getCustomerBranchId(),
				customerBranchFacade::getCustomerBranchDetail,
				customerBranchTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerBranchFacade#getCustomerBranchDetailForNew()}.
	 */
	@Test
	public void testGetCustomerBranchDetailForNew() {
		BCiMethodCallResult<BCiCustomerBranchDetailOTO> result = BCsAssert.assertMethodCall(
				() -> customerBranchFacade.getCustomerBranchDetailForNew(),
				customerBranchTestParameter.getExpectedExceptions().getExpectedDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiCustomerBranchDetailOTO customerBranchDetailOTO = result.getResult();
		Assert.assertNotNull(customerBranchDetailOTO);
	}

	/**
	 * Tests {@link BCiCustomerBranchFacade#createCustomerBranch(BCiNewCustomerBranchITO)}.
	 */
	@Test
	public void testCreateCustomerBranch() {
		final BCigdNewCustomerBranchITO newCustomerBranchITO = new BCcgdNewCustomerBranchITO();
		newCustomerBranchITO.setCustomerBranchName(customerBranchTestParameter.getNewCustomerBranchName());
		newCustomerBranchITO.setCustomerBranchCode(customerBranchTestParameter.getNewCustomerBranchCode());
		newCustomerBranchITO.setMarketId(customerBranchTestParameter.getMarketId());
		newCustomerBranchITO.setExternalCustomerBranchCode(customerBranchTestParameter.getNewCustomerBranchExternalCode());
		newCustomerBranchITO.setActive(customerBranchTestParameter.getNewActive());

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> customerBranchFacade.createCustomerBranch(newCustomerBranchITO),
				customerBranchTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId customerBranchId = result.getResult();
		BCiCustomerBranchDetailOTO customerBranchDetailOTO = customerBranchFacade.getCustomerBranchDetail(customerBranchId);

		Assert.assertNotNull(customerBranchDetailOTO);
		Assert.assertEquals(customerBranchDetailOTO.getCustomerBranchName(), customerBranchTestParameter.getNewCustomerBranchName());
		Assert.assertEquals(customerBranchDetailOTO.getCustomerBranchCode(), customerBranchTestParameter.getNewCustomerBranchCode());
		Assert.assertEquals(customerBranchDetailOTO.getMarket().getId(), customerBranchTestParameter.getMarketId());
		Assert.assertEquals(
				customerBranchDetailOTO.getExternalCustomerBranchCode(),
				customerBranchTestParameter.getNewCustomerBranchExternalCode());
		Assert.assertEquals(customerBranchDetailOTO.isActive(), customerBranchTestParameter.getNewActive());
	}

	/**
	 * Tests {@link BCiCustomerBranchFacade#modifyCustomerBranch(BCiChangedCustomerBranchITO)}.
	 */
	@Test
	public void testModifyCustomerBranch() {
		BCcDataId customerBranchId = customerBranchTestParameter.getCustomerBranchId();

		if (customerBranchId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerBranchDetailOTO> getCustomerBranchDetailResult = BCsAssert.assertMethodCall(
				() -> customerBranchFacade.getCustomerBranchDetail(customerBranchId),
				customerBranchTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getCustomerBranchDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerBranchDetailOTO customerBranchDetailOTO = getCustomerBranchDetailResult.getResult();

		BCigdChangedCustomerBranchITO changedCustomerBranchITO = new BCcgdChangedCustomerBranchITO();
		changedCustomerBranchITO.setCustomerBranchId(customerBranchDetailOTO.getCustomerBranchId());
		changedCustomerBranchITO.setCustomerBranchName(customerBranchTestParameter.getCustomerBranchName());
		changedCustomerBranchITO.setCustomerBranchCode(customerBranchTestParameter.getCustomerBranchCode());
		changedCustomerBranchITO.setExternalCustomerBranchCode(customerBranchTestParameter.getCustomerBranchExternalCode());
		changedCustomerBranchITO.setActive(customerBranchTestParameter.getActive());
		changedCustomerBranchITO.setChangeTimestamp(customerBranchDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerBranchResult = BCsAssert.assertMethodCall(
				() -> customerBranchFacade.modifyCustomerBranch(changedCustomerBranchITO),
				customerBranchTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyCustomerBranchResult.isTestSkipped()) {
			return;
		}

		BCiCustomerBranchDetailOTO modifiedCustomerBranchDetail = customerBranchFacade.getCustomerBranchDetail(customerBranchId);
		Assert.assertNotNull(modifiedCustomerBranchDetail);
		Assert.assertEquals(modifiedCustomerBranchDetail.getCustomerBranchName(), customerBranchTestParameter.getCustomerBranchName());
		Assert.assertEquals(modifiedCustomerBranchDetail.getCustomerBranchCode(), customerBranchTestParameter.getCustomerBranchCode());
		Assert.assertEquals(
				modifiedCustomerBranchDetail.getExternalCustomerBranchCode(), customerBranchTestParameter.getCustomerBranchExternalCode());
		Assert.assertEquals(modifiedCustomerBranchDetail.isActive(), customerBranchTestParameter.getActive());
	}

	/**
	 * Tests {@link BCiCustomerBranchFacade#deleteCustomerBranch(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteCustomerBranch() {
		testDeleteMethod(
				customerBranchTestParameter.getCustomerBranchId(),
				customerBranchFacade::deleteCustomerBranch,
				customerBranchFacade::getCustomerBranchDetail,
				customerBranchTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerBranchFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = customerBranchFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiCustomerBranchFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = customerBranchFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}
}
