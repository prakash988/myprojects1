package com.bcpraha.prj.hdsm.bl.facade.planer.jvz;

import java.util.Arrays;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcPlanerBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCsPlanerFacadeJVZTestParameterProvider}
 * </p>
 * <p>
 * Description: JVZ test parameter provider for Planer facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/22/2019 10:37 AM
 */
public final class BCsPlanerFacadeJVZTestParameterProvider {

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		/* First benutzer - Internal Department admin */

		parameterBag.add(new BCcPlanerFacadeJVZTestParameter(
						BCsTestBenutzerHelper.INTERNAL_DEPARTMENTS_ADMIN,
						new BCcPlanerBenutzerTestParameter(
								BCsFacadeTestUtils.createUserId(1L),
								11008L,
								Arrays.asList(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN),
								2),
						new BCcPlanerJVZEinstufungTestParameter(
								2019,
								350,
								500,
								600,
								"Test value",
								0,
								1
						),
				BCnModellSetGruppe.LW)
		);

		parameterBag.add(new BCcPlanerFacadeJVZTestParameter(
				BCsTestBenutzerHelper.INTERNAL_DEPARTMENTS_ADMIN,
				new BCcPlanerBenutzerTestParameter(
						BCsFacadeTestUtils.createUserId(1L),
						11008L,
						Arrays.asList(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN),
						2),
				new BCcPlanerJVZEinstufungTestParameter(
						2019,
						200,
						300,
						400,
						"Test value",
						0,
						1
				),
				BCnModellSetGruppe.VFW)
		);

		return parameterBag.getData();
	}
}
