package com.bcpraha.prj.psafs.bl.facade.admin.benefit;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsBenefitFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Benefit facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 28/05/2021 09:33
 */
public final class BCsBenefitFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiBenefitExpectedExceptions readOnlyExpectedExceptions = new BCcBenefitExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcBenefitTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				null,
				"120",
				BCsFacadeTestUtils.createMarketId(2L),
				0,
				new BCcBenefitExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class
				)
		));
		// [1]
		parameterBag.add(new BCcBenefitTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				null,
				"116",
				BCsFacadeTestUtils.createMarketId(2L),
				0,
				readOnlyExpectedExceptions
		));

		// [2]
		parameterBag.add(new BCcBenefitTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				null,
				"116",
				BCsFacadeTestUtils.createMarketId(2L),
				0,
				new BCcBenefitExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [3]
		parameterBag.add(new BCcBenefitTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				null,
				"116",
				BCsFacadeTestUtils.createMarketId(2L),
				0,
				new BCcBenefitExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		return parameterBag.getData();
	}
}
