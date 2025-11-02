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
import com.bcpraha.prj.psafs.bl.facade.admin.finance.document.BCiFinancialApprovalDocumentTypeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.document.BCsFinancialApprovalDocumentTypeFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCcgdChangedFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCcgdNewFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiChangedFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiNewFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCigdChangedFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCigdNewFinancialApprovalDocumentTypeITO;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalDocumentTypeFacadeTest}
 * </p>
 * <p>
 * Description: Financial Approval Document Type Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2021 09:33
 */
public class BCtcFinancialApprovalDocumentTypeFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFinancialApprovalDocumentTypeFacade financialApprovalDocumentTypeFacade;

	private final BCiFinancialApprovalDocumentTypeTestParameter financialApprovalDocumentTypeTestParameter;

	/**
	 * Constructs {@link BCtcFinancialApprovalDocumentTypeFacadeTest}.
	 *
	 * @param aFinancialApprovalDocumentTypeFacadeTestParameter financial approval document type test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsFinancialApprovalDocumentTypeFacadeTestParameterProvider.class)
	public BCtcFinancialApprovalDocumentTypeFacadeTest(BCiFinancialApprovalDocumentTypeTestParameter aFinancialApprovalDocumentTypeFacadeTestParameter) {
		financialApprovalDocumentTypeTestParameter = aFinancialApprovalDocumentTypeFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return financialApprovalDocumentTypeTestParameter;
	}

	/**
	 * Tests {@link BCiFinancialApprovalDocumentTypeFacade#getFinancialApprovalDocumentTypeBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetFinancialApprovalDocumentTypeBrowseView() {
		testBrowseViewMethod(
				financialApprovalDocumentTypeFacade::getFinancialApprovalDocumentTypeBrowseView, null,
				BCcgTOMetadata.ADMIN_FINANCE_DOCUMENT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ITEM_OTO.FINANCIAL_APPROVAL_DOCUMENT_TYPE_NAME,
				financialApprovalDocumentTypeTestParameter.getExpectedFinancialApprovalDocumentTypeCount(),
				financialApprovalDocumentTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalDocumentTypeFacade#getFinancialApprovalDocumentTypeBrowseExportAsyncProcess(BCiExportDataFilterITO)} (BCiExportDataFilterITO)}.
	 */
	@Test
	public void testGetFinancialApprovalDocumentTypeBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(
				financialApprovalDocumentTypeFacade::getFinancialApprovalDocumentTypeBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_FINANCE_DOCUMENT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ITEM_OTO.class,
				financialApprovalDocumentTypeTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiFinancialApprovalDocumentTypeFacade#getFinancialApprovalDocumentTypeDetail(BCcDataId)}.
	 */
	@Test
	public void testGetFinancialApprovalDocumentTypeDetail() {
		testViewDetailMethod(
				financialApprovalDocumentTypeTestParameter.getFinancialApprovalDocumentTypeId(),
				financialApprovalDocumentTypeFacade::getFinancialApprovalDocumentTypeDetail,
				financialApprovalDocumentTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalDocumentTypeFacade#getFinancialApprovalDocumentTypeDetailForNew()}.
	 */
	@Test
	public void testGetFinancialApprovalDocumentTypeDetailForNew() {
		BCiMethodCallResult<BCiFinancialApprovalDocumentTypeDetailOTO> result = BCsAssert.assertMethodCall(
				() -> financialApprovalDocumentTypeFacade.getFinancialApprovalDocumentTypeDetailForNew(),
				financialApprovalDocumentTypeTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalDocumentTypeDetailOTO financialApprovalDocumentTypeDetailOTO = result.getResult();
		Assert.assertNotNull(financialApprovalDocumentTypeDetailOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalDocumentTypeFacade#createFinancialApprovalDocumentType(BCiNewFinancialApprovalDocumentTypeITO)}.
	 */
	@Test
	public void testCreateFinancialApprovalDocumentType() {
		final BCigdNewFinancialApprovalDocumentTypeITO newFinancialApprovalDocumentTypeITO = new BCcgdNewFinancialApprovalDocumentTypeITO();
		newFinancialApprovalDocumentTypeITO.setFinancialApprovalDocumentTypeName(financialApprovalDocumentTypeTestParameter.getFinancialApprovalDocumentTypeName());

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> financialApprovalDocumentTypeFacade.createFinancialApprovalDocumentType(newFinancialApprovalDocumentTypeITO),
				financialApprovalDocumentTypeTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId financialApprovalDocumentTypeId = result.getResult();
		BCiFinancialApprovalDocumentTypeDetailOTO financialApprovalDocumentTypeDetailOTO = financialApprovalDocumentTypeFacade.getFinancialApprovalDocumentTypeDetail(financialApprovalDocumentTypeId);

		Assert.assertNotNull(financialApprovalDocumentTypeDetailOTO);
		Assert.assertEquals(
				financialApprovalDocumentTypeDetailOTO.getFinancialApprovalDocumentTypeName(),
				newFinancialApprovalDocumentTypeITO.getFinancialApprovalDocumentTypeName());
	}

	/**
	 * Tests {@link BCiFinancialApprovalDocumentTypeFacade#modifyFinancialApprovalDocumentType(BCiChangedFinancialApprovalDocumentTypeITO)}
	 */
	@Test
	public void testModifyFinancialApprovalDocumentType() {
		BCcDataId financialApprovalDocumentTypeId = financialApprovalDocumentTypeTestParameter.getFinancialApprovalDocumentTypeId();

		if (financialApprovalDocumentTypeId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalDocumentTypeDetailOTO> getFinancialApprovalDocumentTypeDetailResult = BCsAssert.assertMethodCall(
				() -> financialApprovalDocumentTypeFacade.getFinancialApprovalDocumentTypeDetail(financialApprovalDocumentTypeId),
				financialApprovalDocumentTypeTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getFinancialApprovalDocumentTypeDetailResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalDocumentTypeDetailOTO financialApprovalDocumentTypeDetailOTO = getFinancialApprovalDocumentTypeDetailResult.getResult();

		BCigdChangedFinancialApprovalDocumentTypeITO changedFinancialApprovalDocumentTypeITO = new BCcgdChangedFinancialApprovalDocumentTypeITO();
		changedFinancialApprovalDocumentTypeITO.setFinancialApprovalDocumentTypeId(financialApprovalDocumentTypeDetailOTO.getFinancialApprovalDocumentTypeId());
		changedFinancialApprovalDocumentTypeITO.setFinancialApprovalDocumentTypeName(financialApprovalDocumentTypeTestParameter.getFinancialApprovalDocumentTypeName());
		changedFinancialApprovalDocumentTypeITO.setChangeTimestamp(financialApprovalDocumentTypeDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyFinancialApprovalDocumentTypeResult = BCsAssert.assertMethodCall(
				() -> financialApprovalDocumentTypeFacade.modifyFinancialApprovalDocumentType(changedFinancialApprovalDocumentTypeITO),
				financialApprovalDocumentTypeTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyFinancialApprovalDocumentTypeResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalDocumentTypeDetailOTO modifiedFinancialApprovalDocumentTypeDetail = financialApprovalDocumentTypeFacade.getFinancialApprovalDocumentTypeDetail(financialApprovalDocumentTypeId);
		Assert.assertNotNull(modifiedFinancialApprovalDocumentTypeDetail);
		Assert.assertEquals(modifiedFinancialApprovalDocumentTypeDetail.getFinancialApprovalDocumentTypeName(), financialApprovalDocumentTypeTestParameter.getFinancialApprovalDocumentTypeName());
	}

	/**
	 * Tests {@link BCiFinancialApprovalDocumentTypeFacade#deleteFinancialApprovalDocumentType(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteFinancialApprovalDocumentType() {
		testDeleteMethod(
				financialApprovalDocumentTypeTestParameter.getFinancialApprovalDocumentTypeId(),
				financialApprovalDocumentTypeFacade::deleteFinancialApprovalDocumentType,
				financialApprovalDocumentTypeFacade::getFinancialApprovalDocumentTypeDetail,
				financialApprovalDocumentTypeTestParameter.getExpectedExceptions());
	}

}