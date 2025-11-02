package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.request;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request.BCnFinancialApprovalAuthorizationRequestFilterType;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalAuthorizationRequestTestParameterProvider}
 * </p>
 * <p>
 * Description: Financial approval authorization request test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 14:22
 */
public final class BCsFinancialApprovalAuthorizationRequestTestParameterProvider {

	/**
	 * @return test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcFinancialApprovalAuthorizationRequestTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				null,
				BCnFinancialApprovalAuthorizationRequestFilterType.PENDING,
				0,
				new BCcFinancialApprovalAuthorizationRequestExpectedExceptions(null)));

		parameterBag.add(new BCcFinancialApprovalAuthorizationRequestTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				null,
				BCnFinancialApprovalAuthorizationRequestFilterType.PENDING,
				0,
				new BCcFinancialApprovalAuthorizationRequestExpectedExceptions(null)));

		return parameterBag.getData();
	}

}
