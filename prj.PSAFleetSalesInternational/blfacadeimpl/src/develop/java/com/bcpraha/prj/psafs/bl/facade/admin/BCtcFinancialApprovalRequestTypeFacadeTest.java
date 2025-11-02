package com.bcpraha.prj.psafs.bl.facade.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.request.BCiFinancialApprovalRequestTypeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.request.BCsFinancialApprovalRequestTypeFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCcgdChangedFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCcgdNewFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiChangedFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiNewFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCigdChangedFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCigdNewFinancialApprovalRequestTypeITO;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalRequestTypeFacadeTest}
 * </p>
 * <p>
 * Description: Financial Approval Request Type Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07.08.2022 1:47
 */
public class BCtcFinancialApprovalRequestTypeFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFinancialApprovalRequestTypeFacade financialApprovalRequestTypeFacade;

	private final BCiFinancialApprovalRequestTypeTestParameter financialApprovalRequestTypeTestParameter;

	/**
	 * Constructs {@link BCtcFinancialApprovalRequestTypeFacadeTest}.
	 *
	 * @param aFinancialApprovalRequestTypeFacadeTestParameter financial approval request type test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsFinancialApprovalRequestTypeFacadeTestParameterProvider.class)
	public BCtcFinancialApprovalRequestTypeFacadeTest(BCiFinancialApprovalRequestTypeTestParameter aFinancialApprovalRequestTypeFacadeTestParameter) {
		financialApprovalRequestTypeTestParameter = aFinancialApprovalRequestTypeFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return financialApprovalRequestTypeTestParameter;
	}

	/**
	 * Tests {@link BCiFinancialApprovalRequestTypeFacade#getFinancialApprovalRequestTypeBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetFinancialApprovalRequestTypeBrowseView() {
		testBrowseViewMethod(
				financialApprovalRequestTypeFacade::getFinancialApprovalRequestTypeBrowseView,
				null,
				BCcgTOMetadata.ADMIN_FINANCE_REQUEST_FINANCIAL_APPROVAL_REQUEST_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_REQUEST_TYPE_NAME,
				financialApprovalRequestTypeTestParameter.getExpectedFinancialApprovalRequestTypeCount(),
				financialApprovalRequestTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalRequestTypeFacade#getFinancialApprovalRequestTypeBrowseExportAsyncProcess(BCiExportDataFilterITO)}.
	 */
	@Test
	public void testGetFinancialApprovalRequestTypeBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(
				financialApprovalRequestTypeFacade::getFinancialApprovalRequestTypeBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_FINANCE_REQUEST_FINANCIAL_APPROVAL_REQUEST_TYPE_ITEM_OTO.class,
				financialApprovalRequestTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalRequestTypeFacade#getFinancialApprovalRequestTypeDetail(BCcDataId)}.
	 */
	@Test
	public void testGetFinancialApprovalRequestTypeDetail() {
		testViewDetailMethod(
				financialApprovalRequestTypeTestParameter.getFinancialApprovalRequestTypeId(),
				financialApprovalRequestTypeFacade::getFinancialApprovalRequestTypeDetail,
				financialApprovalRequestTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalRequestTypeFacade#getFinancialApprovalRequestTypeDetailForNew()}.
	 */
	@Test
	public void testGetFinancialApprovalRequestTypeDetailForNew() {
		BCiMethodCallResult<BCiFinancialApprovalRequestTypeDetailOTO> result = BCsAssert.assertMethodCall(
				() -> financialApprovalRequestTypeFacade.getFinancialApprovalRequestTypeDetailForNew(),
				financialApprovalRequestTypeTestParameter.getExpectedExceptions().getExpectedViewDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalRequestTypeDetailOTO financialApprovalRequestTypeDetailOTO = result.getResult();
		Assert.assertNotNull(financialApprovalRequestTypeDetailOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalRequestTypeFacade#createFinancialApprovalRequestType(BCiNewFinancialApprovalRequestTypeITO)}.
	 */
	@Test
	public void testCreateFinancialApprovalRequestType() {
		final BCigdNewFinancialApprovalRequestTypeITO newFinancialApprovalRequestTypeITO = new BCcgdNewFinancialApprovalRequestTypeITO();
		newFinancialApprovalRequestTypeITO.setFinancialApprovalRequestTypeName(financialApprovalRequestTypeTestParameter.getFinancialApprovalRequestTypeName());

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> financialApprovalRequestTypeFacade.createFinancialApprovalRequestType(newFinancialApprovalRequestTypeITO),
				financialApprovalRequestTypeTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId financialApprovalRequestTypeId = result.getResult();
		BCiFinancialApprovalRequestTypeDetailOTO financialApprovalRequestTypeDetailOTO = financialApprovalRequestTypeFacade.getFinancialApprovalRequestTypeDetail(
				financialApprovalRequestTypeId);

		Assert.assertNotNull(financialApprovalRequestTypeDetailOTO);
		Assert.assertEquals(
				financialApprovalRequestTypeDetailOTO.getFinancialApprovalRequestTypeName(),
				newFinancialApprovalRequestTypeITO.getFinancialApprovalRequestTypeName());
	}

	/**
	 * Tests {@link BCiFinancialApprovalRequestTypeFacade#modifyFinancialApprovalRequestType(BCiChangedFinancialApprovalRequestTypeITO)}.
	 */
	@Test
	public void testModifyFinancialApprovalRequestType() {
		BCcDataId financialApprovalRequestTypeId = financialApprovalRequestTypeTestParameter.getFinancialApprovalRequestTypeId();

		if (financialApprovalRequestTypeId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalRequestTypeDetailOTO> getFinancialApprovalRequestTypeDetailResult = BCsAssert.assertMethodCall(
				() -> financialApprovalRequestTypeFacade.getFinancialApprovalRequestTypeDetail(financialApprovalRequestTypeId),
				financialApprovalRequestTypeTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getFinancialApprovalRequestTypeDetailResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalRequestTypeDetailOTO financialApprovalRequestTypeDetailOTO = getFinancialApprovalRequestTypeDetailResult.getResult();

		BCigdChangedFinancialApprovalRequestTypeITO changedFinancialApprovalRequestTypeITO = new BCcgdChangedFinancialApprovalRequestTypeITO();
		changedFinancialApprovalRequestTypeITO.setFinancialApprovalRequestTypeId(financialApprovalRequestTypeDetailOTO.getFinancialApprovalRequestTypeId());
		changedFinancialApprovalRequestTypeITO.setFinancialApprovalRequestTypeName(financialApprovalRequestTypeTestParameter.getFinancialApprovalRequestTypeName());
		changedFinancialApprovalRequestTypeITO.setChangeTimestamp(financialApprovalRequestTypeDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyFinancialApprovalRequestTypeResult = BCsAssert.assertMethodCall(
				() -> financialApprovalRequestTypeFacade.modifyFinancialApprovalRequestType(changedFinancialApprovalRequestTypeITO),
				financialApprovalRequestTypeTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyFinancialApprovalRequestTypeResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalRequestTypeDetailOTO modifiedFinancialApprovalRequestTypeDetail = financialApprovalRequestTypeFacade.getFinancialApprovalRequestTypeDetail(
				financialApprovalRequestTypeId);
		Assert.assertNotNull(modifiedFinancialApprovalRequestTypeDetail);
		Assert.assertEquals(
				modifiedFinancialApprovalRequestTypeDetail.getFinancialApprovalRequestTypeName(),
				financialApprovalRequestTypeTestParameter.getFinancialApprovalRequestTypeName());
	}

	/**
	 * Tests {@link BCiFinancialApprovalRequestTypeFacade#deleteFinancialApprovalRequestType(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteFinancialApprovalRequestType() {
		testDeleteMethod(
				financialApprovalRequestTypeTestParameter.getFinancialApprovalRequestTypeId(),
				financialApprovalRequestTypeFacade::deleteFinancialApprovalRequestType,
				financialApprovalRequestTypeFacade::getFinancialApprovalRequestTypeDetail,
				financialApprovalRequestTypeTestParameter.getExpectedExceptions());
	}
}
