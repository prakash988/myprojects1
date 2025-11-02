package com.bcpraha.prj.psafs.bl.facade.sales;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;

/**
 * <p>
 * Title: {@link BCsSalesFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: sales analysis facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/24/2021 11:46 PM
 */
public final class BCsSalesFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsSalesFacadeTestParameterProvider}}
	 */
	public BCsSalesFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcSalesFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcSalesTestParameter(
						null, /* HPTASK vojtech.foret 12.04.2022 11:39 add sale id */
						new BCcSalesExpectedExceptions(null)),
				new BCcSalesAnalysisTestParameter(
						null,
						0,
						new BCcSalesAnalysisExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcSalesFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcSalesTestParameter(
						null,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)),
				new BCcSalesAnalysisTestParameter(
						null,
						0,
						new BCcSalesAnalysisExpectedExceptions(AccessDeniedException.class))));

		// [2]
		parameterBag.add(new BCcSalesFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcSalesTestParameter(
						null,
						new BCcSalesExpectedExceptions(AccessDeniedException.class)),
				new BCcSalesAnalysisTestParameter(
						null,
						0,
						new BCcSalesAnalysisExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}
}
