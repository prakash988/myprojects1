package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.tooltip.BCiFinancialApprovalTooltipTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.tooltip.BCsFinancialApprovalTooltipFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCcgdChangedFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCcgdNewFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiChangedFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiNewFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCigdChangedFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCigdNewFinancialApprovalTooltipITO;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalTooltipFacadeTest}
 * </p>
 * <p>
 * Description: Financial Approval Tooltip Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.08.2022 14:45
 */
public class BCtcFinancialApprovalTooltipFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFinancialApprovalTooltipFacade financialApprovalTooltipFacade;

	private final BCiFinancialApprovalTooltipTestParameter financialApprovalTooltipTestParameter;

	/**
	 * Constructs {@link BCtcFinancialApprovalTooltipFacadeTest}.
	 *
	 * @param aFinancialApprovalTooltipFacadeTestParameter financial approval tooltip test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsFinancialApprovalTooltipFacadeTestParameterProvider.class)
	public BCtcFinancialApprovalTooltipFacadeTest(BCiFinancialApprovalTooltipTestParameter aFinancialApprovalTooltipFacadeTestParameter) {
		financialApprovalTooltipTestParameter = aFinancialApprovalTooltipFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return financialApprovalTooltipTestParameter;
	}

	/**
	 * Tests {@link BCiFinancialApprovalTooltipFacade#getFinancialApprovalTooltipBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetFinancialApprovalTooltipBrowseView() {
		testBrowseViewMethod(
				financialApprovalTooltipFacade::getFinancialApprovalTooltipBrowseView,
				null,
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.FINANCIAL_APPROVAL_TOOLTIP_ID,
				financialApprovalTooltipTestParameter.getExpectedFinancialApprovalTooltipCount(),
				financialApprovalTooltipTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTooltipFacade#getFinancialApprovalTooltipBrowseExportAsyncProcess(BCiExportDataFilterITO)}.
	 */
	@Test
	public void testGetFinancialApprovalTooltipBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(
				financialApprovalTooltipFacade::getFinancialApprovalTooltipBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_ITEM_OTO.class,
				financialApprovalTooltipTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTooltipFacade#getFinancialApprovalTooltipDetail(BCcDataId)}.
	 */
	@Test
	public void testGetFinancialApprovalTooltipDetail() {
		testViewDetailMethod(
				financialApprovalTooltipTestParameter.getFinancialApprovalTooltipId(),
				financialApprovalTooltipFacade::getFinancialApprovalTooltipDetail,
				financialApprovalTooltipTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTooltipFacade#getFinancialApprovalTooltipDetailForNew()}.
	 */
	@Test
	public void testGetFinancialApprovalTooltipDetailForNew() {
		BCiMethodCallResult<BCiFinancialApprovalTooltipDetailOTO> result = BCsAssert.assertMethodCall(
				() -> financialApprovalTooltipFacade.getFinancialApprovalTooltipDetailForNew(),
				financialApprovalTooltipTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalTooltipDetailOTO financialApprovalTooltipDetailOTO = result.getResult();
		Assert.assertNotNull(financialApprovalTooltipDetailOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTooltipFacade#createFinancialApprovalTooltip(BCiNewFinancialApprovalTooltipITO)}
	 */
	@Test
	public void testCreateFinancialApprovalTooltip() {
		final BCigdNewFinancialApprovalTooltipITO newFinancialApprovalTooltipITO = new BCcgdNewFinancialApprovalTooltipITO();
		newFinancialApprovalTooltipITO.setTooltip(financialApprovalTooltipTestParameter.getTooltip());
		newFinancialApprovalTooltipITO.setFinancialApprovalFieldType(financialApprovalTooltipTestParameter.getFinancialApprovalFieldType());

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> financialApprovalTooltipFacade.createFinancialApprovalTooltip(newFinancialApprovalTooltipITO),
				financialApprovalTooltipTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId financialApprovalTooltipId = result.getResult();
		BCiFinancialApprovalTooltipDetailOTO financialApprovalTooltipDetailOTO = financialApprovalTooltipFacade.getFinancialApprovalTooltipDetail(
				financialApprovalTooltipId);

		Assert.assertNotNull(financialApprovalTooltipDetailOTO);
		Assert.assertEquals(
				financialApprovalTooltipDetailOTO.getTooltip(),
				newFinancialApprovalTooltipITO.getTooltip());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTooltipFacade#modifyFinancialApprovalTooltip(BCiChangedFinancialApprovalTooltipITO)}
	 */
	@Test
	public void testModifyFinancialApprovalTooltip() {
		BCcDataId financialApprovalTooltipId = financialApprovalTooltipTestParameter.getFinancialApprovalTooltipId();

		if (financialApprovalTooltipId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalTooltipDetailOTO> getFinancialApprovalTooltipDetailResult = BCsAssert.assertMethodCall(
				() -> financialApprovalTooltipFacade.getFinancialApprovalTooltipDetail(financialApprovalTooltipId),
				financialApprovalTooltipTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getFinancialApprovalTooltipDetailResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalTooltipDetailOTO financialApprovalTooltipDetailOTO = getFinancialApprovalTooltipDetailResult.getResult();

		BCigdChangedFinancialApprovalTooltipITO changedFinancialApprovalTooltipITO = new BCcgdChangedFinancialApprovalTooltipITO();
		changedFinancialApprovalTooltipITO.setFinancialApprovalTooltipId(financialApprovalTooltipDetailOTO.getFinancialApprovalTooltipId());
		changedFinancialApprovalTooltipITO.setChangeTimestamp(financialApprovalTooltipDetailOTO.getChangeTimestamp());
		changedFinancialApprovalTooltipITO.setFinancialApprovalFieldType(financialApprovalTooltipDetailOTO.getFinancialApprovalFieldType());
		changedFinancialApprovalTooltipITO.setTooltip(financialApprovalTooltipTestParameter.getTooltip());

		BCiMethodCallResult<Void> modifyFinancialApprovalTooltipResult = BCsAssert.assertMethodCall(
				() -> financialApprovalTooltipFacade.modifyFinancialApprovalTooltip(changedFinancialApprovalTooltipITO),
				financialApprovalTooltipTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyFinancialApprovalTooltipResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalTooltipDetailOTO modifiedFinancialApprovalTooltipDetail = financialApprovalTooltipFacade.getFinancialApprovalTooltipDetail(
				financialApprovalTooltipId);
		Assert.assertNotNull(modifiedFinancialApprovalTooltipDetail);
		Assert.assertEquals(
				modifiedFinancialApprovalTooltipDetail.getTooltip(),
				financialApprovalTooltipTestParameter.getTooltip());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTooltipFacade#deleteFinancialApprovalTooltip(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteFinancialApprovalTooltip() {
		testDeleteMethod(
				financialApprovalTooltipTestParameter.getFinancialApprovalTooltipId(),
				financialApprovalTooltipFacade::deleteFinancialApprovalTooltip,
				financialApprovalTooltipFacade::getFinancialApprovalTooltipDetail,
				financialApprovalTooltipTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTooltipFacade#getAvailableFinancialApprovalFieldTypeList(BCcDataId)} ()}.
	 */
	@Test
	public void testAvailableFinancialApprovalFieldTypeList() {
		List<BCnFinancialApprovalFieldType> availableFinancialApprovalFieldTypeList = financialApprovalTooltipFacade.getAvailableFinancialApprovalFieldTypeList(
				financialApprovalTooltipTestParameter.getFinancialApprovalTooltipId());
		Assert.assertNotNull(availableFinancialApprovalFieldTypeList);
		Assert.assertFalse(availableFinancialApprovalFieldTypeList.isEmpty());
	}
}
