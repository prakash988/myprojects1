package com.bcpraha.prj.psafs.bl.facade.admin.finance.document;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalDocumentTypeFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Financial Approval Document Type facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 09:33
 */
public final class BCsFinancialApprovalDocumentTypeFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcFinancialApprovalDocumentTypeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalDocumentTypeId(1L),
				"Simple Document Type",
				3,
				new BCcFinancialApprovalDocumentTypeExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null
				)
		));

		// [1]
		parameterBag.add(new BCcFinancialApprovalDocumentTypeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalDocumentTypeId(1000L),
				"Simple Document Type 2",
				3,
				new BCcFinancialApprovalDocumentTypeExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class
				)
		));

		// [2]
		parameterBag.add(new BCcFinancialApprovalDocumentTypeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalDocumentTypeId(2L),
				"Some Other Document Type",
				3,
				new BCcFinancialApprovalDocumentTypeExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [3]
		parameterBag.add(new BCcFinancialApprovalDocumentTypeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				BCsFacadeTestUtils.createFinancialApprovalDocumentTypeId(2L),
				"Taube's Document Type",
				3,
				new BCcFinancialApprovalDocumentTypeExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		return parameterBag.getData();
	}
}
