package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.user.BCiFinancialApprovalUserTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.user.BCsFinancialApprovalUserFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalUserFacadeTest}
 * </p>
 * <p>
 * Description: Financial Approval User Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.08.2022 22:27
 */
public class BCtcFinancialApprovalUserFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFinancialApprovalUserFacade financialApprovalUserFacade;

	private final BCiFinancialApprovalUserTestParameter financialApprovalUserTestParameter;

	/**
	 * Constructs {@link BCtcFinancialApprovalUserFacadeTest}.
	 *
	 * @param aFinancialApprovalUserFacadeTestParameter financial approval user test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsFinancialApprovalUserFacadeTestParameterProvider.class)
	public BCtcFinancialApprovalUserFacadeTest(BCiFinancialApprovalUserTestParameter aFinancialApprovalUserFacadeTestParameter) {
		financialApprovalUserTestParameter = aFinancialApprovalUserFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return financialApprovalUserTestParameter;
	}

	/**
	 * Tests {@link BCiFinancialApprovalUserFacade#getFinancialApprovalUserBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetFinancialApprovalUserBrowseView() {
		testBrowseViewMethod(
				financialApprovalUserFacade::getFinancialApprovalUserBrowseView,
				null,
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.EMAIL,
				financialApprovalUserTestParameter.getExpectedFinancialApprovalUserCount(),
				financialApprovalUserTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalUserFacade#getFinancialApprovalUserBrowseExportAsyncProcess(BCiExportDataFilterITO)} .
	 */
	@Test
	public void testGetFinancialApprovalUserBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(
				financialApprovalUserFacade::getFinancialApprovalUserBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_FINANCE_USER_FINANCIAL_APPROVAL_USER_ITEM_OTO.class,
				financialApprovalUserTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalUserFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = financialApprovalUserFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiFinancialApprovalUserFacade#getAvailableFilterUserRoleList()}.
	 */
	@Test
	public void testGetAvailableFilterUserRoleList() {

		List<BCnUserRole> availableUserRoleList = financialApprovalUserFacade.getAvailableFilterUserRoleList();

		Assert.assertNotNull(availableUserRoleList);
		Assert.assertFalse(availableUserRoleList.isEmpty());
	}

}
