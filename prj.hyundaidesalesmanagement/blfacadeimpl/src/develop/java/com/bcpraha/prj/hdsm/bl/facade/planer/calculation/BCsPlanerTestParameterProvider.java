package com.bcpraha.prj.hdsm.bl.facade.planer.calculation;

import java.util.Date;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;

/**
 * <p>
 * Title: {@link BCsPlanerTestParameterProvider}
 * </p>
 * <p>
 * Description: Admin facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author
 * @date
 */
public final class BCsPlanerTestParameterProvider {

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcPlanerTestParameter planerTestParameter_1 = new BCcPlanerTestParameter(BCsTestBenutzerHelper.INTERNAL_DEPARTMENTS_ADMIN,
				2020, new Date(), 1006L
		);
		BCcPlanerTestParameter planerTestParameter_2 = new BCcPlanerTestParameter(BCsTestBenutzerHelper.INTERNAL_DEPARTMENTS_ADMIN,
				2020, new Date(), 11008L
		);

		parameterBag.add(planerTestParameter_1);
		parameterBag.add(planerTestParameter_2);

		return parameterBag.getData();
	}
}
