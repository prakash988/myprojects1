package com.bcpraha.prj.hdsm.bl.facade.planer.ausnahmegenehmigung;

import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcPlanerBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCsLwPlanerFacadeAusnahmegenehmigungTestParameterProvider}
 * </p>
 * <p>
 * Description: LW Planer Ausnahmegenehmigung test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 21/02/2019 16:04
 */
public final class BCsLwPlanerFacadeAusnahmegenehmigungTestParameterProvider {

	/* LPTASK ladislav.nagy 23.06.2020 20:55 This class has not been refacctored yet. Is it for Lw or also Vfw ?? */

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(
				new BCcLwPlanerFacadeAusnahmegenehmigungTestParameter(
						BCsTestBenutzerHelper.INTERNAL_DEPARTMENTS_ADMIN,
						new BCcPlanerBenutzerTestParameter(
								BCsFacadeTestUtils.createUserId(4L),
								1008L,
								Arrays.asList(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN),
								2
						),
						new BCcAusnahmegenehmigungTestParameter(
								null,
								1008L,
								1L,
								BCnAusnahmegenehmigungType.MODELLSET,
								2L,
								new Date(1551965634), //Thursday, March 7, 2019 1:33:54 PM
								new Date(1554925634), //Wednesday, April 10, 2019 7:47:14 PM
								3,
								"this is just dummy description",
								null,
								null,
								null,
								new Date(1554925634) //2019
						)
				)
		);

		parameterBag.add(
				new BCcLwPlanerFacadeAusnahmegenehmigungTestParameter(
						BCsTestBenutzerHelper.INTERNAL_DEPARTMENTS_ADMIN,
						new BCcPlanerBenutzerTestParameter(
								BCsFacadeTestUtils.createUserId(4L),
								1008L,
								Arrays.asList(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN),
								2
						),
						new BCcAusnahmegenehmigungTestParameter(
								84L,
								1008L,
								3L,
								BCnAusnahmegenehmigungType.STICHTAGMESSUNG,
								null,
								null,
								null,
								null,
								"this is just dummy description 2",
								2L,
								4L,
								4L,
								new Date(1554925634) //2019
						)
				)
		);

		return parameterBag.getData();
	}
}
