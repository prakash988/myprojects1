package com.bcpraha.prj.psafs.bl.facade.finance;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.request.BCsFinancialApprovalAuthorizationRequestTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCiFinancialApprovalAuthorizationRequestListOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCnFinancialApprovalAuthorizationRequestFilterType;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalAuthorizationRequestFacadeTest}
 * </p>
 * <p>
 * Description: Financial approval authorization request facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 13:55
 */
public class BCtcFinancialApprovalAuthorizationRequestFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFinancialApprovalAuthorizationRequestFacade financialApprovalAuthorizationRequestFacade;

	private final BCiFinancialApprovalAuthorizationRequestTestParameter financialApprovalAuthorizationRequestTestParameter;

	/**
	 * @param aFinancialApprovalAuthorizationRequestTestParameter test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsFinancialApprovalAuthorizationRequestTestParameterProvider.class)
	public BCtcFinancialApprovalAuthorizationRequestFacadeTest(BCiFinancialApprovalAuthorizationRequestTestParameter aFinancialApprovalAuthorizationRequestTestParameter) {
		financialApprovalAuthorizationRequestTestParameter = aFinancialApprovalAuthorizationRequestTestParameter;
	}

	/**
	 * Tests {@link BCiFinancialApprovalAuthorizationRequestFacade#getFinancialApprovalAuthorizationRequestSummaryList}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationRequestSummaryList() {
		BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRequestFacade.getFinancialApprovalAuthorizationRequestSummaryList(),
				financialApprovalAuthorizationRequestTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationRequestSummaryListViewingException());
	}

	/**
	 * Tests {@link BCiFinancialApprovalAuthorizationRequestFacade#getFinancialApprovalAuthorizationRequestList(BCnFinancialApprovalAuthorizationRequestFilterType)}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationRequestList() {
		BCiMethodCallResult<BCiFinancialApprovalAuthorizationRequestListOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRequestFacade.getFinancialApprovalAuthorizationRequestList(
						financialApprovalAuthorizationRequestTestParameter.getFilterType()),
				financialApprovalAuthorizationRequestTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationRequestListViewingException());
		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalAuthorizationRequestListOTO financialApprovalAuthorizationRequestListOTO = methodCallResult.getResult();
		Assert.assertEquals(
				financialApprovalAuthorizationRequestListOTO.getRequestCount(),
				financialApprovalAuthorizationRequestTestParameter.getExpectedFinancialApprovalAuthorizationRequestCount());
	}

	/**
	 * Tests {@link BCiFinancialApprovalAuthorizationRequestFacade#getFinancialApprovalAuthorizationRequest(BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationRequest() {

		BCcDataId financialApprovalAuthorizationId = financialApprovalAuthorizationRequestTestParameter.getFinancialApprovalAuthorizationId();
		if (financialApprovalAuthorizationId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRequestFacade.getFinancialApprovalAuthorizationRequest(
						financialApprovalAuthorizationId),
				financialApprovalAuthorizationRequestTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationRequestViewingException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return financialApprovalAuthorizationRequestTestParameter;
	}
}
