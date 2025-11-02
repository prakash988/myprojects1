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
import com.bcpraha.prj.psafs.bl.facade.admin.finance.notification.BCiFinancialApprovalEmailNotificationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.notification.BCsFinancialApprovalEmailNotificationFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCcgdChangedFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCcgdNewFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiChangedFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiNewFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCigdChangedFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCigdFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCigdNewFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalEmailNotificationFacadeTest}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 11:40
 */
public class BCtcFinancialApprovalEmailNotificationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFinancialApprovalEmailNotificationFacade financialApprovalEmailNotificationFacade;

	private final BCiFinancialApprovalEmailNotificationTestParameter financialApprovalEmailNotificationTestParameter;

	/**
	 * Constructs {@link BCtcFinancialApprovalEmailNotificationFacadeTest}.
	 *
	 * @param aFinancialApprovalEmailNotificationFacadeTestParameter financial approval email notification test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsFinancialApprovalEmailNotificationFacadeTestParameterProvider.class)
	public BCtcFinancialApprovalEmailNotificationFacadeTest(BCiFinancialApprovalEmailNotificationTestParameter aFinancialApprovalEmailNotificationFacadeTestParameter) {
		financialApprovalEmailNotificationTestParameter = aFinancialApprovalEmailNotificationFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return financialApprovalEmailNotificationTestParameter;
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getFinancialApprovalEmailNotificationBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetFinancialApprovalEmailNotificationBrowseView() {
		testBrowseViewMethod(
				financialApprovalEmailNotificationFacade::getFinancialApprovalEmailNotificationBrowseView,
				null,
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.EMAIL,
				financialApprovalEmailNotificationTestParameter.getExpectedFinancialApprovalEmailNotificationCount(),
				financialApprovalEmailNotificationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getFinancialApprovalEmailNotificationBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalEmailNotificationBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(
				financialApprovalEmailNotificationFacade::getFinancialApprovalEmailNotificationBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_FINANCE_NOTIFICATION_FINANCIAL_APPROVAL_EMAIL_NOTIFICATION_ITEM_OTO.class,
				financialApprovalEmailNotificationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getFinancialApprovalEmailNotificationDetail(BCcDataId)}.
	 */
	@Test
	public void testGetFinancialApprovalEmailNotificationDetail() {
		testViewDetailMethod(
				financialApprovalEmailNotificationTestParameter.getFinancialApprovalEmailNotificationId(),
				financialApprovalEmailNotificationFacade::getFinancialApprovalEmailNotificationDetail,
				financialApprovalEmailNotificationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getFinancialApprovalEmailNotificationDetailForNew()}.
	 */
	@Test
	public void testGetFinancialApprovalEmailNotificationDetailForNew() {
		BCiMethodCallResult<BCiFinancialApprovalEmailNotificationDetailOTO> result = BCsAssert.assertMethodCall(
				() -> financialApprovalEmailNotificationFacade.getFinancialApprovalEmailNotificationDetailForNew(),
				financialApprovalEmailNotificationTestParameter.getExpectedExceptions().getExpectedViewDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalEmailNotificationDetailOTO financialApprovalEmailNotificationDetailOTO = result.getResult();
		Assert.assertNotNull(financialApprovalEmailNotificationDetailOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#createFinancialApprovalEmailNotification(BCiNewFinancialApprovalEmailNotificationITO)}.
	 */
	@Test
	public void testCreateFinancialApprovalEmailNotification() {
		final BCigdNewFinancialApprovalEmailNotificationITO newFinancialApprovalEmailNotificationITO = new BCcgdNewFinancialApprovalEmailNotificationITO();
		fillFinancialApprovalEmailNotificationITO(newFinancialApprovalEmailNotificationITO);

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> financialApprovalEmailNotificationFacade.createFinancialApprovalEmailNotification(newFinancialApprovalEmailNotificationITO),
				financialApprovalEmailNotificationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId financialApprovalEmailNotificationId = result.getResult();
		BCiFinancialApprovalEmailNotificationDetailOTO financialApprovalEmailNotificationDetailOTO = financialApprovalEmailNotificationFacade.getFinancialApprovalEmailNotificationDetail(
				financialApprovalEmailNotificationId);

		Assert.assertNotNull(financialApprovalEmailNotificationDetailOTO);
		Assert.assertEquals(financialApprovalEmailNotificationDetailOTO.getEmail(), financialApprovalEmailNotificationTestParameter.getEmail());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#modifyFinancialApprovalEmailNotification(BCiChangedFinancialApprovalEmailNotificationITO)}.
	 */
	@Test
	public void testModifyFinancialApprovalEmailNotification() {
		BCcDataId financialApprovalEmailNotificationId = financialApprovalEmailNotificationTestParameter.getFinancialApprovalEmailNotificationId();

		if (financialApprovalEmailNotificationId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalEmailNotificationDetailOTO> getFinancialApprovalEmailNotificationDetailResult = BCsAssert.assertMethodCall(
				() -> financialApprovalEmailNotificationFacade.getFinancialApprovalEmailNotificationDetail(financialApprovalEmailNotificationId),
				financialApprovalEmailNotificationTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getFinancialApprovalEmailNotificationDetailResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalEmailNotificationDetailOTO financialApprovalEmailNotificationDetailOTO = getFinancialApprovalEmailNotificationDetailResult.getResult();

		BCigdChangedFinancialApprovalEmailNotificationITO changedFinancialApprovalEmailNotificationITO = new BCcgdChangedFinancialApprovalEmailNotificationITO();
		fillFinancialApprovalEmailNotificationITO(changedFinancialApprovalEmailNotificationITO);
		changedFinancialApprovalEmailNotificationITO.setFinancialApprovalEmailNotificationId(financialApprovalEmailNotificationDetailOTO.getFinancialApprovalEmailNotificationId());
		changedFinancialApprovalEmailNotificationITO.setChangeTimestamp(financialApprovalEmailNotificationDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyFinancialApprovalEmailNotificationResult = BCsAssert.assertMethodCall(
				() -> financialApprovalEmailNotificationFacade.modifyFinancialApprovalEmailNotification(changedFinancialApprovalEmailNotificationITO),
				financialApprovalEmailNotificationTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyFinancialApprovalEmailNotificationResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalEmailNotificationDetailOTO modifiedFinancialApprovalEmailNotificationDetail = financialApprovalEmailNotificationFacade.getFinancialApprovalEmailNotificationDetail(
				financialApprovalEmailNotificationId);
		Assert.assertNotNull(modifiedFinancialApprovalEmailNotificationDetail);
		Assert.assertEquals(
				modifiedFinancialApprovalEmailNotificationDetail.getEmail(),
				financialApprovalEmailNotificationTestParameter.getEmail());
	}

	private void fillFinancialApprovalEmailNotificationITO(BCigdFinancialApprovalEmailNotificationITO aFinancialApprovalEmailNotificationITO) {

		aFinancialApprovalEmailNotificationITO.setFinancialApprovalAuthorizationGroupId(financialApprovalEmailNotificationTestParameter.getFinancialApprovalAuthorizationGroupId());
		aFinancialApprovalEmailNotificationITO.setMarketId(financialApprovalEmailNotificationTestParameter.getMarketId());
		aFinancialApprovalEmailNotificationITO.setMandantId(financialApprovalEmailNotificationTestParameter.getMandantId());
		aFinancialApprovalEmailNotificationITO.setFinancialApprovalCustomerCategoryId(financialApprovalEmailNotificationTestParameter.getFinancialApprovalCustomerCategoryId());
		aFinancialApprovalEmailNotificationITO.setFinancialApprovalCarSegmentId(financialApprovalEmailNotificationTestParameter.getFinancialApprovalCarSegmentId());
		aFinancialApprovalEmailNotificationITO.setBuyback(financialApprovalEmailNotificationTestParameter.getBuyback());
		aFinancialApprovalEmailNotificationITO.setF2m(financialApprovalEmailNotificationTestParameter.getF2m());
		aFinancialApprovalEmailNotificationITO.setConfidential(financialApprovalEmailNotificationTestParameter.getConfidential());
		aFinancialApprovalEmailNotificationITO.setEmail(financialApprovalEmailNotificationTestParameter.getEmail());
		aFinancialApprovalEmailNotificationITO.setComment(financialApprovalEmailNotificationTestParameter.getComment());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#deleteFinancialApprovalEmailNotification(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteFinancialApprovalEmailNotification() {
		testDeleteMethod(
				financialApprovalEmailNotificationTestParameter.getFinancialApprovalEmailNotificationId(),
				financialApprovalEmailNotificationFacade::deleteFinancialApprovalEmailNotification,
				financialApprovalEmailNotificationFacade::getFinancialApprovalEmailNotificationDetail,
				financialApprovalEmailNotificationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = financialApprovalEmailNotificationFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = financialApprovalEmailNotificationFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getAvailableMandantList(BCcDataId)}.
	 */
	@Test
	public void testGetAvailableMandantList() {

		if (financialApprovalEmailNotificationTestParameter.getMarketId() == null) {
			return;
		}

		List<BCiMandantKeyValueOTO> availableMandantList = financialApprovalEmailNotificationFacade.getAvailableMandantList(
				financialApprovalEmailNotificationTestParameter.getMarketId());

		Assert.assertNotNull(availableMandantList);
		Assert.assertFalse(availableMandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getAvailableFilterMandantList()}.
	 */
	@Test
	public void testGetAvailableFilterMandantList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMandantList = financialApprovalEmailNotificationFacade.getAvailableFilterMandantList();
		Assert.assertNotNull(availableFilterMandantList);
		Assert.assertFalse(availableFilterMandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getAvailableFinancialApprovalCustomerCategoryList()}.
	 */
	@Test
	public void testGetAvailableFinancialApprovalCustomerCategoryList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableFinancialApprovalCustomerCategoryList =
				financialApprovalEmailNotificationFacade.getAvailableFinancialApprovalCustomerCategoryList();
		Assert.assertNotNull(availableFinancialApprovalCustomerCategoryList);
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getAvailableFilterFinancialApprovalCustomerCategoryNameList()}.
	 */
	@Test
	public void testGetAvailableFilterFinancialApprovalCustomerCategoryNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterFinancialApprovalCustomerCategoryNameList =
				financialApprovalEmailNotificationFacade.getAvailableFilterFinancialApprovalCustomerCategoryNameList();
		Assert.assertNotNull(availableFilterFinancialApprovalCustomerCategoryNameList);
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getAvailableFinancialApprovalCarSegmentList()}.
	 */
	@Test
	public void testGetAvailableFinancialApprovalCarSegmentList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableFinancialApprovalCustomerCategoryList =
				financialApprovalEmailNotificationFacade.getAvailableFinancialApprovalCustomerCategoryList();
		Assert.assertNotNull(availableFinancialApprovalCustomerCategoryList);
	}

	/**
	 * Tests {@link BCiFinancialApprovalEmailNotificationFacade#getAvailableFilterFinancialApprovalCarSegmentList()}.
	 */
	@Test
	public void testGetAvailableFinancialApprovalCarSegmentNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterFinancialApprovalCustomerCategoryNameList =
				financialApprovalEmailNotificationFacade.getAvailableFilterFinancialApprovalCustomerCategoryNameList();
		Assert.assertNotNull(availableFilterFinancialApprovalCustomerCategoryNameList);
	}
}
