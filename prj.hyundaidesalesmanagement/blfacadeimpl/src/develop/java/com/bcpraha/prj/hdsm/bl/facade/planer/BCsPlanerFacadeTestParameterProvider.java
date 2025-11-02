package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.Arrays;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsPlanerFacadeTestParameterProvider}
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
 * @author Richard Lipka
 * @date 1/18/2019 9:17 AM
 */
public final class BCsPlanerFacadeTestParameterProvider {

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcPlanerFacadeTestParameter(
				BCsTestBenutzerHelper.INTERNAL_DEPARTMENTS_ADMIN,
				new BCcPlanerBenutzerTestParameter(BCsFacadeTestUtils.createUserId(1L), 11008L, Arrays.asList(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN), 2),
				new BCcPlanerDetailTestParameter(2020, 11008L))

		);

		return parameterBag.getData();
	}
}
